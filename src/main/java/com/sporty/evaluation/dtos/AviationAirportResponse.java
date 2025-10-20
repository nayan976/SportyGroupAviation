package com.sporty.evaluation.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown=true)
public class AviationAirportResponse {
    @JsonProperty("site_number")
    public String siteNumber;
    @JsonProperty("type")
    public String type;
    @JsonProperty("facility_name")
    public String facilityName;
    @JsonProperty("faa_ident")
    public String faaIdentifier;
    @JsonProperty("icao_ident")
    public String icaoIdentifier;
    @JsonProperty("district_office")
    public String districtOffice;
    @JsonProperty("state")
    public String state;
    @JsonProperty("state_full")
    public String stateFull;
    @JsonProperty("county")
    public String county;
    @JsonProperty("city")
    public String city;
    @JsonProperty("ownership")
    public String ownership;
    @JsonProperty("use")
    public String use;
    @JsonProperty("manager")
    public String manager;
    @JsonProperty("manager_phone")
    public String managerPhone;
    @JsonProperty("latitude")
    public String latitude;
    @JsonProperty("latitude_sec")
    public String latitudeSec;
    @JsonProperty("longitude")
    public String longitude;
    @JsonProperty("longitude_sec")
    public String longitudeSec;
    @JsonProperty("elevation")
    public String elevation;
    @JsonProperty("magnetic_variation")
    public String magneticVariation;
    @JsonProperty("tpa")
    public String tpa;
    @JsonProperty("vfr_sectional")
    public String vfrSectional;
    @JsonProperty("boundary_artcc")
    public String boundaryArtcc;
    @JsonProperty("boundary_artcc_name")
    public String boundaryArtccName;
    @JsonProperty("responsible_artcc")
    public String responsibleArtcc;
    @JsonProperty("responsible_artcc_name")
    public String responsibleArtccName;
    @JsonProperty("fss_phone_number")
    public String fssPhoneNumber;
    @JsonProperty("fss_phone_numer_tollfree")
    public String fssPhoneNumberTollFree;
    @JsonProperty("notam_facility_ident")
    public String notamFacilityIdent;
    @JsonProperty("status")
    public String status;
    @JsonProperty("certification_typedate")
    public String certificationTypedate;
    @JsonProperty("customs_airport_of_entry")
    public String customsAirportOfEntry;
    @JsonProperty("military_joint_use")
    public String militaryJointUse;
    @JsonProperty("military_landing")
    public String militaryLanding;
    @JsonProperty("lighting_schedule")
    public String lightingSchedule;
    @JsonProperty("beacon_schedule")
    public String beaconSchedule;
    @JsonProperty("control_tower")
    public String controlTower;
    @JsonProperty("unicom")
    public String unicom;
    @JsonProperty("ctaf")
    public String ctaf;
    @JsonProperty("effectiveDate")
    public String effective_date;
}
