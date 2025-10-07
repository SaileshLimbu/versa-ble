package com.powersoft.versabluetoothdevice.presentation.viewmodel

import android.Manifest
import android.bluetooth.BluetoothDevice
import androidx.annotation.RequiresPermission
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.powersoft.versabluetoothdevice.domain.model.Device
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class MainActivityViewModel @Inject constructor() : ViewModel() {

    private val _deviceList = MutableStateFlow<List<Device>>(emptyList())
    val deviceList: StateFlow<List<Device>> = _deviceList

    fun addDevice(device: BluetoothDevice) {
        val newDevice = Device(
            name = device.name,
            mac = device.address
        )
        viewModelScope.launch {
            val currentList = _deviceList.value.toMutableList()
            if (currentList.none { it.mac == newDevice.mac }) {
                currentList.add(newDevice)
                _deviceList.value = currentList
            }
        }
    }

    fun clearDevices(){
        _deviceList.value = emptyList()
    }
}