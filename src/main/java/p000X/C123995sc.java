package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.rsys.call.gen.CallModel;

/* renamed from: X.5sc */
/* loaded from: classes4.dex */
public final class C123995sc {
    public static final boolean A00() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36319583484788184L);
    }

    public boolean A01(boolean z) {
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C1DO c1do = C1DO.A0A;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        long jAxU = mobileConfigUnsafeContext.AxU(c1do, 36592979628590215L);
        int i = (int) jAxU;
        int i2 = ((long) i) == jAxU ? i : 6;
        C80113nm c80113nmA00 = AbstractC79973nY.A00();
        CallModel callModel = c80113nmA00 != null ? (CallModel) ((C80023nd) c80113nmA00.getState()).A00(CallModel.class) : null;
        if (C8R2.A0A(callModel, true).size() > i2 && C8R2.A0M(callModel, true)) {
            return false;
        }
        if (A00() && z) {
            return true;
        }
        return mobileConfigUnsafeContext.AcD(c1do, 2342154513865379068L);
    }
}
