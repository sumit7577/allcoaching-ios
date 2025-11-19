package org.student.allcoaching.data.domain.main

data class Home(
    val id: Long = 0,
    val address: String = "",
    val country: String = "",
    val city: String = "",
    val state: String = "",
    val zipCode: String = ""
){
    fun getFullAddress() = "$state, $city, $address"
    fun getLocation() = if (city.isEmpty()) "No Location!" else "$city, $country"

    fun getShippingAddress() =
        if (address.isEmpty() && city.isEmpty()) "No Location!" else "$address, $state, $city, $country \n$zipCode"
}