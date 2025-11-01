package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.GaR, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC34493GaR implements View.OnClickListener {
    public final /* synthetic */ double A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ HMQ A02;
    public final /* synthetic */ C41681s6 A03;
    public final /* synthetic */ G9Y A04;
    public final /* synthetic */ C34302GHg A05;
    public final /* synthetic */ C2Pl A06;
    public final /* synthetic */ EKN A07;
    public final /* synthetic */ String A08;

    public ViewOnClickListenerC34493GaR(FbUserSession fbUserSession, HMQ hmq, C41681s6 c41681s6, G9Y g9y, C34302GHg c34302GHg, C2Pl c2Pl, EKN ekn, String str, double d) {
        this.A04 = g9y;
        this.A01 = fbUserSession;
        this.A08 = str;
        this.A07 = ekn;
        this.A05 = c34302GHg;
        this.A00 = d;
        this.A02 = hmq;
        this.A03 = c41681s6;
        this.A06 = c2Pl;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05 = C0DX.A05(-1254814900);
        G9Y g9y = this.A04;
        FbUserSession fbUserSession = this.A01;
        String str = this.A08;
        g9y.A00(fbUserSession, "location_sticker", str);
        EKN ekn = this.A07;
        ekn.A00(true);
        C34302GHg c34302GHg = this.A05;
        if (str == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A0B(2137331047, iA05);
            throw illegalStateExceptionA0O;
        }
        C34302GHg.A00(fbUserSession, c34302GHg, "location_sticker_tapped", str);
        C24750yX.A0F(view);
        double d = this.A00;
        C32059EyJ.A06(view, fbUserSession, null, new C34840GgH(ekn, 5), this.A02, this.A03, this.A06, C18N.A0t(view.getContext(), 2132024849), null, d, true);
        C0DX.A0B(835769410, iA05);
    }
}
