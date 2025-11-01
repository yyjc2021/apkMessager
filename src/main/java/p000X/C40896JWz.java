package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.JWz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40896JWz {
    public J3V A00;
    public final FbUserSession A01;
    public final C39194Iih A02;
    public final C40859JVl A03;
    public final KEJ A04 = (KEJ) C272118f.A01(114901);
    public final View.OnAttachStateChangeListener A05;

    public C40896JWz(FbUserSession fbUserSession, C39194Iih c39194Iih) {
        HUB hub = new HUB(this, 5);
        this.A05 = hub;
        this.A03 = new C40859JVl(this);
        this.A01 = fbUserSession;
        this.A02 = c39194Iih;
        c39194Iih.addOnAttachStateChangeListener(hub);
    }

    public void A00(KEJ kej) {
        int iA05;
        J3V j3v = this.A00;
        if (j3v != null) {
            C42113Jvg c42113Jvg = kej.A00;
            int duration = (c42113Jvg == null || !((kej.A03(j3v) || kej.A02(j3v)) && c42113Jvg.A03)) ? 0 : C42113Jvg.A00(c42113Jvg).getDuration();
            J3V j3v2 = this.A00;
            C24750yX.A0G(j3v2, 0);
            if (kej.A00 == null || !(kej.A03(j3v2) || kej.A02(j3v2))) {
                iA05 = 0;
            } else {
                C42113Jvg c42113Jvg2 = kej.A00;
                C24750yX.A0F(c42113Jvg2);
                iA05 = c42113Jvg2.A05();
            }
            if (kej.A03(this.A00)) {
                this.A02.A0W(duration, iA05);
                return;
            }
            boolean zA02 = kej.A02(this.A00);
            C39194Iih c39194Iih = this.A02;
            if (zA02) {
                c39194Iih.A0V(duration, iA05);
            } else {
                c39194Iih.A0U();
            }
        }
    }
}
