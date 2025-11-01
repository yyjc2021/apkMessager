package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.7ru, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C167217ru implements InterfaceC44631Kzp {
    public final ThreadKey A00;
    public final HeterogeneousMap A01;

    public C167217ru(ThreadKey threadKey, HeterogeneousMap heterogeneousMap) {
        C24750yX.A0G(threadKey, 1);
        C24750yX.A0G(heterogeneousMap, 2);
        this.A00 = threadKey;
        this.A01 = heterogeneousMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006c  */
    @Override // p000X.InterfaceC44631Kzp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean BZY(InterfaceC21908AcS interfaceC21908AcS, int i) {
        C24750yX.A0G(interfaceC21908AcS, 0);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        if (!(interfaceC164647mX instanceof C5W2)) {
            return false;
        }
        C5W2 c5w2 = (C5W2) interfaceC164647mX;
        if (c5w2.A08.length() <= 0) {
            return false;
        }
        String str = c5w2.A03;
        C169447vx c169447vx = C169447vx.A03;
        C24750yX.A0G(fbUserSessionA06, 0);
        C169447vx.A02.A00.get();
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317474656170564L) && C169447vx.A00(c169447vx, this.A00, this.A01, str, false)) {
            if (((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A0A, 36320429594853715L)) {
            }
        } else if (!c169447vx.A09(fbUserSessionA06, c5w2.A0F, c169447vx.A08(fbUserSessionA06, str), false)) {
            return false;
        }
        return true;
    }
}
