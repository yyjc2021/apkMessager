package com.facebook.tigon.requestprioritization;

import com.facebook.jni.HybridData;
import com.facebook.tigon.iface.HttpPriorityContext;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C61252q9;
import p000X.C61402qR;
import p000X.EnumC61312qG;
import p000X.EnumC61472qa;

/* loaded from: classes2.dex */
public final class FBHttpPriorityContext extends HttpPriorityContext {
    public static final C61252q9 Companion = new C61252q9();

    static {
        C20050pB.loadLibrary("fbhttpprioritycontext");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FBHttpPriorityContext(EnumC61472qa enumC61472qa, EnumC61312qG enumC61312qG, String str, boolean z, boolean z2) {
        super(null);
        C24750yX.A0G(enumC61472qa, 1);
        C24750yX.A0G(enumC61312qG, 2);
        C24750yX.A0G(str, 3);
        this.mHybridData = initHybrid(enumC61472qa.value, enumC61312qG.value, str, z, z2);
    }

    public static final FBHttpPriorityContext contextFromRequest(C61402qR c61402qR) {
        return C61252q9.A00(c61402qR);
    }

    public static final native HybridData initHybrid(int i, int i2, String str, boolean z, boolean z2);

    public final native void setDistanceToViewport(int i);

    public final native void setEnableShadowModeOnUpdate(boolean z);

    public final native void setVideoAsPaused();

    public final native void setVideoAsPlaying();

    public final native void setVideoPositionAndBufferedDuration(long j, int i);
}
