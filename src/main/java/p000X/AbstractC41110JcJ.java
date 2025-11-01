package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.JcJ */
/* loaded from: classes8.dex */
public abstract class AbstractC41110JcJ {
    public static final void A00(Context context, FbUserSession fbUserSession, InterfaceC44243KtP interfaceC44243KtP, InterfaceC44244KtQ interfaceC44244KtQ, InterfaceC50615ObV interfaceC50615ObV, Runnable runnable) {
        C24750yX.A0G(fbUserSession, 0);
        if (interfaceC50615ObV != null) {
            String strB7a = interfaceC50615ObV.B7a();
            String strAhP = interfaceC50615ObV.AhP();
            String strAhQ = interfaceC50615ObV.AhQ();
            if (strB7a == null || strAhP == null || strAhQ == null) {
                return;
            }
            C273418w c273418wA00 = C273518x.A00(101175);
            C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
            C41693Jlu c41693JluA00 = AbstractC40386JCd.A00(c41681s6A0L);
            I10 i10A00 = AbstractC40385JCc.A00(c41681s6A0L);
            i10A00.A04.A02 = strB7a;
            I1W i1w = new I1W(c41681s6A0L);
            i1w.A0s(SY2.ABU);
            i10A00.A00 = AbstractC41014Jal.A01(i1w);
            C24750yX.A0G(c41681s6A0L, 0);
            I0W i0w = new I0W(c41681s6A0L);
            ((I16) i0w).A05 = strAhP;
            ((I16) i0w).A04 = strAhP;
            ((I16) i0w).A03 = AbstractC165607oQ.A0b(new HK9(context, runnable, c273418wA00, strAhQ, 16));
            i10A00.A03 = AbstractC40387JCe.A00(i0w);
            c41693JluA00.A00 = i10A00;
            c41693JluA00.A02 = interfaceC44244KtQ;
            c41693JluA00.A01 = interfaceC44243KtP;
            C41693Jlu.A00(c41693JluA00, "QuicksilverToastUtils");
        }
    }

    public static final void A01(Context context, Runnable runnable, String str, String str2) {
        C40127J1q c40127J1qA00;
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
        C41693Jlu c41693JluA00 = AbstractC40386JCd.A00(c41681s6A0L);
        I10 i10A00 = AbstractC40385JCc.A00(c41681s6A0L);
        i10A00.A04.A02 = str;
        if (str2 == null || runnable == null) {
            c40127J1qA00 = null;
        } else {
            C24750yX.A0G(c41681s6A0L, 0);
            I0W i0w = new I0W(c41681s6A0L);
            ((I16) i0w).A05 = str2;
            ((I16) i0w).A04 = str2;
            ((I16) i0w).A03 = AbstractC165607oQ.A0b(new C29976E3r(runnable, 40));
            c40127J1qA00 = AbstractC40387JCe.A00(i0w);
        }
        i10A00.A03 = c40127J1qA00;
        c41693JluA00.A00 = i10A00;
        C41693Jlu.A00(c41693JluA00, "QuicksilverToastUtils");
    }
}
