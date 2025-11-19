package dev.ladibells.weatherapp.data.mappers

interface ApiMapper<Domain, Entity> {
    fun mapToDomain(apiEntity: Entity): Domain
//    fun mapToEntity(domain: Domain): Entity
}
