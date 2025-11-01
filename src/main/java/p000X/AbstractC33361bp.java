package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messagingconnectivitylogger.mclconfig.MCLConfigBinding;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.1bp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC33361bp {
    public static final void A00() {
        if (AbstractC33371br.A00) {
            return;
        }
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A03();
        boolean zAc4 = mobileConfigUnsafeContext.Ac4(72343192183514806L);
        int iAxI = (int) mobileConfigUnsafeContext.AxI(72624667160348339L);
        boolean zAc42 = mobileConfigUnsafeContext.Ac4(72343192183580343L);
        boolean zAc43 = mobileConfigUnsafeContext.Ac4(72343192183252658L);
        boolean zAc44 = mobileConfigUnsafeContext.Ac4(72343192183449269L);
        boolean zAc45 = mobileConfigUnsafeContext.Ac4(72343192183383732L);
        boolean zAc46 = mobileConfigUnsafeContext.Ac4(72343192183318195L);
        boolean zAc47 = mobileConfigUnsafeContext.Ac4(72343192183908024L);
        C20050pB.loadLibrary("mclconfig-jni");
        MCLConfigBinding.registerSessionNative(zAc4, false, iAxI, zAc42, zAc43, zAc44, zAc45, zAc46, zAc47);
        AbstractC33371br.A00 = true;
    }
}
