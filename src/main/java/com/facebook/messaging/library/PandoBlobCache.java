package com.facebook.messaging.library;

import com.facebook.messaging.dataclasses.threadmetadata.ThreadMetadataSerializer;
import p000X.C20050pB;
import p000X.C45U;

/* loaded from: classes2.dex */
public class PandoBlobCache {
    static {
        C20050pB.loadLibrary("pandoblobcachejni");
    }

    /* renamed from: _UL__ULSEP_com_facebook_messaging_library_PandoBlobCache_ULSEP_FACTORY_METHOD */
    public static final PandoBlobCache m79x471ba8e4(int i, C45U c45u, Object obj) {
        return new PandoBlobCache();
    }

    public static native void initialize(long j);

    public void initializeWithCapacity(long j) {
        ThreadMetadataSerializer.init();
        if (j > 0) {
            initialize(j);
        }
    }
}
