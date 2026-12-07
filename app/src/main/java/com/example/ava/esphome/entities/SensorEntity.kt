package com.example.ava.esphome.entities

import com.example.esphomeproto.api.EntityCategory
import com.example.esphomeproto.api.ListEntitiesRequest
import com.example.esphomeproto.api.listEntitiesSensorResponse
import com.example.esphomeproto.api.sensorStateResponse
import com.google.protobuf.MessageLite
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map

/**
 * A diagnostic sensor. Every value counts as an update in Home Assistant, even if it is unchanged.
 */
class SensorEntity(
    val key: Int,
    val name: String,
    val objectId: String,
    val unitOfMeasurement: String,
    val getState: Flow<Float>
) : Entity {
    override fun handleMessage(message: MessageLite) = flow {
        if (message is ListEntitiesRequest) emit(listEntitiesSensorResponse {
            key = this@SensorEntity.key
            name = this@SensorEntity.name
            objectId = this@SensorEntity.objectId
            unitOfMeasurement = this@SensorEntity.unitOfMeasurement
            accuracyDecimals = 1
            forceUpdate = true
            entityCategory = EntityCategory.ENTITY_CATEGORY_DIAGNOSTIC
        })
    }

    override fun subscribe() = getState.map {
        sensorStateResponse {
            key = this@SensorEntity.key
            state = it
        }
    }
}
