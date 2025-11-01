package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.Qhq */
/* loaded from: classes10.dex */
public final class C53879Qhq {
    public static final C53879Qhq A00 = new C53879Qhq();

    public static final QWL A00(InterfaceC55628Rlq interfaceC55628Rlq, Object obj) {
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        boolean zAc4 = mobileConfigUnsafeContext.Ac4(2342156596924587424L);
        boolean zAc42 = mobileConfigUnsafeContext.Ac4(36313587711614371L);
        boolean zAc43 = mobileConfigUnsafeContext.Ac4(36313587711745444L);
        boolean zAc44 = mobileConfigUnsafeContext.Ac4(36313587712466350L);
        Boolean bool = zAc4 ? false : null;
        QMV qmv = new QMV("messenger_rtc");
        qmv.A00(InterfaceC56146Rwl.A00, true);
        qmv.A00(InterfaceC56061Rv9.A01, true);
        qmv.A00(InterfaceC56061Rv9.A0A, bool);
        qmv.A00(InterfaceC56058Rv6.A02, false);
        qmv.A00(InterfaceC56058Rv6.A01, Boolean.valueOf(zAc44));
        qmv.A00(InterfaceC56061Rv9.A02, Boolean.valueOf(zAc42));
        qmv.A00(InterfaceC56062RvB.A02, obj);
        qmv.A00(InterfaceC56062RvB.A0I, false);
        qmv.A00(InterfaceC56143Rwi.A00, true);
        qmv.A00(InterfaceC56148Rwn.A00, true);
        qmv.A00(InterfaceC56062RvB.A0G, interfaceC55628Rlq);
        qmv.A00(InterfaceC56062RvB.A0C, true);
        qmv.A00(InterfaceC56062RvB.A0L, Boolean.valueOf(zAc43));
        qmv.A00(AbstractC53323QCf.A01, true);
        qmv.A00(AbstractC53323QCf.A00, true);
        return new QWL(qmv);
    }

    public final R7L A01(Context context, FbUserSession fbUserSession, QHC qhc, InterfaceC55628Rlq interfaceC55628Rlq, InterfaceC55699Rn0 interfaceC55699Rn0, Object obj) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, context);
        try {
            C02M.A05("MessengerRtcArEnabledCameraFactory.createLiteCameraWithArController", 624289542);
            QWL qwlA00 = A00(interfaceC55628Rlq, obj);
            C51252OoZ c51252OoZ = new C51252OoZ(interfaceC55699Rn0, 0);
            C51252OoZ c51252OoZ2 = new C51252OoZ(qhc, zA0Q ? 1 : 0);
            R7L r7l = new R7L(QY0.A00.A00(context, qwlA00, new R7I(), c51252OoZ2, c51252OoZ));
            C02M.A00(2043768718);
            return r7l;
        } catch (Throwable th) {
            C02M.A00(1409871897);
            throw th;
        }
    }
}
