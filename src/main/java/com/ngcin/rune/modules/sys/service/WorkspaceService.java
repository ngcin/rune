package com.ngcin.rune.modules.sys.service;

import com.ngcin.rune.modules.sys.dto.WorkspaceQuery;
import com.ngcin.rune.modules.sys.dto.WorkspaceRequest;
import com.ngcin.rune.modules.sys.dto.WorkspaceResponse;

import java.util.List;

public interface WorkspaceService {

    List<WorkspaceResponse> selectWorkspaces(WorkspaceQuery query);

    WorkspaceResponse getWorkspaceDetail(Long id);

    boolean createWorkspace(WorkspaceRequest request);

    boolean updateWorkspace(Long id, WorkspaceRequest request);

    boolean deleteWorkspace(Long id);

    boolean checkNameExists(String code, Long excludeId);
}
