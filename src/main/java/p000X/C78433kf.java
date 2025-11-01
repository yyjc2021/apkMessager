package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.3kf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C78433kf {
    public final C78413kd A00(InterfaceC90164Io interfaceC90164Io) {
        C24750yX.A0G(interfaceC90164Io, 0);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164Io;
        long jAxI = mobileConfigUnsafeContext.AxI(36598060574773573L);
        long jAxI2 = mobileConfigUnsafeContext.AxI(36597317545299747L);
        C78413kd c78413kd = (C78413kd) C272118f.A01(68436);
        if (jAxI < 0) {
            jAxI2 = 0;
        }
        c78413kd.A03 = ((int) jAxI2) * 1024;
        if (c78413kd.A03 == 0) {
            c78413kd.A01.clear();
        }
        return c78413kd;
    }
}
