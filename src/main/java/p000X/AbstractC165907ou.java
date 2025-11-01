package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.List;

/* renamed from: X.7ou, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC165907ou {
    /* JADX WARN: Removed duplicated region for block: B:6:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C140626hx c140626hx) {
        boolean z;
        C149256xQ c149256xQ = (C149256xQ) c140626hx.A07;
        FbUserSession fbUserSessionAo4 = c149256xQ.A0W.Ao4();
        ThreadKey threadKeyBIw = c140626hx.BIw();
        InterfaceC90084Ig interfaceC90084IgAr1 = c140626hx.Ar1();
        List listA0C = AbstractC061004r.A0C(new InterfaceC22188AhH[]{new C165917ov(fbUserSessionAo4, threadKeyBIw, interfaceC90084IgAr1), new C165927ow(fbUserSessionAo4, threadKeyBIw, interfaceC90084IgAr1)});
        MigColorScheme migColorSchemeAf6 = c149256xQ.Af6();
        C165937ox c165937ox = new C165937ox(EnumC51172Oe.A0T);
        C165947oy c165947oy = C165947oy.A01;
        C148056vG c148056vG = C148056vG.A00;
        C165957oz c165957oz = new C165957oz(migColorSchemeAf6, null, c148056vG, c165947oy, c165937ox, listA0C, false, false, true);
        EnumC149266xR enumC149266xR = EnumC149266xR.A0y;
        if (threadKeyBIw.A1F()) {
            z = ((MobileConfigUnsafeContext) ((C79553mp) AbstractC29061Hl.A06(c140626hx.Ao4(), 68591)).A00).Ac4(72343239428024072L) ? false : true;
        }
        C7p2.A00(C186848qi.A01(enumC149266xR, new C7p0(c148056vG, false, false, z), new C186578qG(c165957oz, 11)), c140626hx);
    }
}
