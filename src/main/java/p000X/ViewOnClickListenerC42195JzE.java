package p000X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.google.common.collect.ImmutableList;

/* renamed from: X.JzE, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42195JzE implements View.OnClickListener {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public ViewOnClickListenerC42193JzC A03;
    public K06 A04;
    public JXN A05;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        int iA05 = C0DX.A05(1183487822);
        Context context = this.A00;
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
        CallerContext callerContextA00 = CallerContext.A00(c41681s6A0L.A0C);
        if (callerContextA00 == null) {
            i = -335236960;
        } else {
            Activity activityA00 = C0A0.A00(context);
            if (activityA00 == null) {
                i = -709086345;
            } else {
                int i2 = C18N.A1W(C273418w.A0B(this.A02), AbstractC1735188k.A00) ? 2132033607 : 2132033608;
                JXN jxn = this.A05;
                String str = C24750yX.areEqual(jxn.A0A, "AUTO") ? "Auto" : jxn.A0A;
                JYR jyrA00 = AbstractC41811Jo4.A00(c41681s6A0L);
                jyrA00.A01 = activityA00;
                I0d i0dA00 = JCH.A00(c41681s6A0L);
                I1E i1eA00 = JCF.A00(c41681s6A0L);
                AbstractC42040JuP.A0E(SY2.AAo, i1eA00, AbstractC42040JuP.A05(i1eA00, c41681s6A0L, 2132024777));
                C37934I1e c37934I1e = new C37934I1e();
                c37934I1e.A02 = str;
                i1eA00.A04 = c37934I1e;
                i1eA00.A02 = this.A04;
                C40599JKq c40599JKq = new C40599JKq(i1eA00);
                I1E i1eA002 = JCF.A00(c41681s6A0L);
                AbstractC42040JuP.A0E(SY2.AGj, i1eA002, AbstractC42040JuP.A05(i1eA002, c41681s6A0L, 2132024776));
                i1eA002.A0q(i2);
                i1eA002.A02 = this.A03;
                I0d i0dA0Q = i0dA00.A0Q(ImmutableList.m412of((Object) c40599JKq, (Object) new C40599JKq(i1eA002)));
                I11 i11A00 = JCG.A00(c41681s6A0L);
                i11A00.A0q(2132024775);
                i0dA0Q.A00 = new C40600JKr(i11A00);
                jyrA00.A0C = i0dA0Q;
                jyrA00.A01(callerContextA00).A02();
                i = 411244280;
            }
        }
        C0DX.A0B(i, iA05);
    }
}
