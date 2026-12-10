package com.coldchain.storage.platform.u202423775.storage.application.queryservices;

import com.coldchain.storage.platform.u202423775.storage.application.queries.GetAllColdRoomsQuery;
import com.coldchain.storage.platform.u202423775.storage.domain.model.aggregates.ColdRoom;

import java.util.List;

public interface ColdRoomQueryService {

    List<ColdRoom> handle(GetAllColdRoomsQuery query);
}