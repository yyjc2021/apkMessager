package com.instagram.common.bloks.componentquery.cache;

import com.instagram.common.bloks.payload.BloksComponentQueryResources;
import java.io.Serializable;
import p000X.AbstractC22358AkJ;
import p000X.AnonymousClass001;
import p000X.C24750yX;

/* loaded from: classes8.dex */
public final class DiskCacheMetadata implements Serializable {
    public final BloksComponentQueryResources resources;
    public final long responseCreatedTimestampMs;
    public final long serialVersionUID = 1;

    public DiskCacheMetadata(long j, BloksComponentQueryResources bloksComponentQueryResources) {
        this.responseCreatedTimestampMs = j;
        this.resources = bloksComponentQueryResources;
    }

    public static /* synthetic */ DiskCacheMetadata copy$default(DiskCacheMetadata diskCacheMetadata, long j, BloksComponentQueryResources bloksComponentQueryResources, int i, Object obj) {
        if ((i & 1) != 0) {
            j = diskCacheMetadata.responseCreatedTimestampMs;
        }
        if ((i & 2) != 0) {
            bloksComponentQueryResources = diskCacheMetadata.resources;
        }
        return new DiskCacheMetadata(j, bloksComponentQueryResources);
    }

    public final long component1() {
        return this.responseCreatedTimestampMs;
    }

    public final BloksComponentQueryResources component2() {
        return this.resources;
    }

    public final DiskCacheMetadata copy(long j, BloksComponentQueryResources bloksComponentQueryResources) {
        return new DiskCacheMetadata(j, bloksComponentQueryResources);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DiskCacheMetadata) {
                DiskCacheMetadata diskCacheMetadata = (DiskCacheMetadata) obj;
                if (this.responseCreatedTimestampMs != diskCacheMetadata.responseCreatedTimestampMs || !C24750yX.areEqual(this.resources, diskCacheMetadata.resources)) {
                }
            }
            return false;
        }
        return true;
    }

    public final BloksComponentQueryResources getResources() {
        return this.resources;
    }

    public final long getResponseCreatedTimestampMs() {
        return this.responseCreatedTimestampMs;
    }

    public int hashCode() {
        return AbstractC22358AkJ.A03(this.responseCreatedTimestampMs) + AnonymousClass001.A00(this.resources);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DiskCacheMetadata(responseCreatedTimestampMs=");
        sbA0k.append(this.responseCreatedTimestampMs);
        sbA0k.append(", resources=");
        return AnonymousClass001.A0a(this.resources, sbA0k);
    }
}
