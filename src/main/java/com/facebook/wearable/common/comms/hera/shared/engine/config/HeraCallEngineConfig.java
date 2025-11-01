package com.facebook.wearable.common.comms.hera.shared.engine.config;

import com.facebook.wearable.common.comms.hera.shared.context.HeraContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165637oT;
import p000X.EnumC51229Onp;

/* loaded from: classes10.dex */
public final class HeraCallEngineConfig {
    public final EnumC51229Onp deviceType;
    public final boolean enableRecorder;
    public final HeraContext heraContext;
    public final boolean includeProfilePicture;
    public final String tag;

    public /* synthetic */ HeraCallEngineConfig(String str, HeraContext heraContext, boolean z, EnumC51229Onp enumC51229Onp, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, heraContext, z, enumC51229Onp, (i & 16) != 0 ? false : z2);
    }

    public final EnumC51229Onp getDeviceType() {
        return this.deviceType;
    }

    public final boolean getEnableRecorder() {
        return this.enableRecorder;
    }

    public final HeraContext getHeraContext() {
        return this.heraContext;
    }

    public final boolean getIncludeProfilePicture() {
        return this.includeProfilePicture;
    }

    public final String getTag() {
        return this.tag;
    }

    public HeraCallEngineConfig(String str, HeraContext heraContext, boolean z, EnumC51229Onp enumC51229Onp, boolean z2) {
        AbstractC165637oT.A1P(str, heraContext, enumC51229Onp);
        this.tag = str;
        this.heraContext = heraContext;
        this.includeProfilePicture = z;
        this.deviceType = enumC51229Onp;
        this.enableRecorder = z2;
    }
}
