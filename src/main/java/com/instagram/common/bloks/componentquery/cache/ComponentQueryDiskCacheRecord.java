package com.instagram.common.bloks.componentquery.cache;

import com.instagram.common.bloks.payload.BloksComponentQueryResources;
import java.io.Serializable;
import p000X.AbstractC22364AkP;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C36926Hfc;
import p000X.C41122JcX;

/* loaded from: classes8.dex */
public final class ComponentQueryDiskCacheRecord implements Serializable {
    public static final C41122JcX Companion = new C41122JcX();
    public final C36926Hfc data;
    public final BloksComponentQueryResources resources;
    public final long responseTimestampMs;

    public ComponentQueryDiskCacheRecord(C36926Hfc c36926Hfc, long j, BloksComponentQueryResources bloksComponentQueryResources) {
        C24750yX.A0G(c36926Hfc, 1);
        this.data = c36926Hfc;
        this.responseTimestampMs = j;
        this.resources = bloksComponentQueryResources;
    }

    public static /* synthetic */ ComponentQueryDiskCacheRecord copy$default(ComponentQueryDiskCacheRecord componentQueryDiskCacheRecord, C36926Hfc c36926Hfc, long j, BloksComponentQueryResources bloksComponentQueryResources, int i, Object obj) {
        if ((i & 1) != 0) {
            c36926Hfc = componentQueryDiskCacheRecord.data;
        }
        if ((i & 2) != 0) {
            j = componentQueryDiskCacheRecord.responseTimestampMs;
        }
        if ((i & 4) != 0) {
            bloksComponentQueryResources = componentQueryDiskCacheRecord.resources;
        }
        return componentQueryDiskCacheRecord.copy(c36926Hfc, j, bloksComponentQueryResources);
    }

    public final C36926Hfc component1() {
        return this.data;
    }

    public final long component2() {
        return this.responseTimestampMs;
    }

    public final BloksComponentQueryResources component3() {
        return this.resources;
    }

    public final ComponentQueryDiskCacheRecord copy(C36926Hfc c36926Hfc, long j, BloksComponentQueryResources bloksComponentQueryResources) {
        C24750yX.A0G(c36926Hfc, 0);
        return new ComponentQueryDiskCacheRecord(c36926Hfc, j, bloksComponentQueryResources);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComponentQueryDiskCacheRecord) {
                ComponentQueryDiskCacheRecord componentQueryDiskCacheRecord = (ComponentQueryDiskCacheRecord) obj;
                if (!C24750yX.areEqual(this.data, componentQueryDiskCacheRecord.data) || this.responseTimestampMs != componentQueryDiskCacheRecord.responseTimestampMs || !C24750yX.areEqual(this.resources, componentQueryDiskCacheRecord.resources)) {
                }
            }
            return false;
        }
        return true;
    }

    public final C36926Hfc getData() {
        return this.data;
    }

    public final BloksComponentQueryResources getResources() {
        return this.resources;
    }

    public final long getResponseTimestampMs() {
        return this.responseTimestampMs;
    }

    public int hashCode() {
        return AbstractC22364AkP.A00(this.responseTimestampMs, C18N.A06(this.data)) + AnonymousClass001.A00(this.resources);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ComponentQueryDiskCacheRecord(data=");
        sbA0k.append(this.data);
        sbA0k.append(", responseTimestampMs=");
        sbA0k.append(this.responseTimestampMs);
        sbA0k.append(", resources=");
        return AnonymousClass001.A0a(this.resources, sbA0k);
    }
}
