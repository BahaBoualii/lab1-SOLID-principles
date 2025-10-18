package com.directi.training.ocp.exercise;

public class ResourceAllocator
{
    private static final int INVALID_RESOURCE_ID = -1;

    private int[] ResourcesIds = new int[] { 1,2,3,4,5,6,7,8,9 };

    public int allocate(Resource resource)
    {
        int resourceId;
        resourceId = findFree(resource);
        if (resourceId == INVALID_RESOURCE_ID) return INVALID_RESOURCE_ID;
        resource.markBusy(resourceId);
        return resourceId;
    }

    public void free(Resource resource, int resourceId)
    {
        resource.markFree(resourceId);
    }

    public int findFree(Resource resource) {
        for (int i : ResourcesIds) {
            if (resource.isFree(i)) return i;
        }
        return INVALID_RESOURCE_ID;
    }
}
