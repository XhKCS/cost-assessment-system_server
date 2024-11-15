package com.neusoft.costAssessmentSystem_server.biz;

import com.neusoft.costAssessmentSystem_server.entity.AtomicFunction;
import com.neusoft.costAssessmentSystem_server.mapper.FunctionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FunctionBiz {
    @Autowired
    private FunctionMapper mapper;

    public void setMapper(FunctionMapper mapper) {
        this.mapper = mapper;
    }

    public boolean addFunction(AtomicFunction function) {
        return mapper.insertFunction(function) > 0;
    }

    public List<AtomicFunction> getFunctionsByProjectId(int projectId) {
        return mapper.selectFunctionsByProjectId(projectId);
    }

    public AtomicFunction getFunctionById(int functionId) {
        return mapper.selectFunctionById(functionId);
    }

    public AtomicFunction getFunctionByName(String functionName) {
        return mapper.selectFunctionByName(functionName);
    }

    public boolean deleteFunctionById(int functionId) {
        return mapper.deleteById(functionId) > 0;
    }

    public boolean updateFunction(AtomicFunction updatedFunction) {
        return mapper.updateFunction(updatedFunction) > 0;
    }
}
