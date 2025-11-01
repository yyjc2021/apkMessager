package com.facebook.wearable.common.comms.hera.host.intf;

import android.view.Surface;
import kotlin.jvm.functions.Function0;
import p000X.InterfaceC09350Kg;

/* loaded from: classes10.dex */
public interface IHeraHost {
    void configureCameraSourcesCallback(Function0 function0, Function0 function02);

    Object dispatchToStore(Object obj, InterfaceC09350Kg interfaceC09350Kg);

    IHeraCallManager getCallManager();

    String getDebugStats();

    Object init(InterfaceC09350Kg interfaceC09350Kg);

    Object release(InterfaceC09350Kg interfaceC09350Kg);

    void setCameraOutputSurface(Surface surface, int i, int i2);
}
