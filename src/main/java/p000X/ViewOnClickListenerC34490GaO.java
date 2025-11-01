package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.GaO, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC34490GaO implements View.OnClickListener {
    public final /* synthetic */ double A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ HMQ A02;
    public final /* synthetic */ C41681s6 A03;
    public final /* synthetic */ G9Y A04;
    public final /* synthetic */ C2Pl A05;
    public final /* synthetic */ EKN A06;
    public final /* synthetic */ String A07;

    public ViewOnClickListenerC34490GaO(FbUserSession fbUserSession, HMQ hmq, C41681s6 c41681s6, G9Y g9y, C2Pl c2Pl, EKN ekn, String str, double d) {
        this.A04 = g9y;
        this.A01 = fbUserSession;
        this.A07 = str;
        this.A06 = ekn;
        this.A00 = d;
        this.A02 = hmq;
        this.A03 = c41681s6;
        this.A05 = c2Pl;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05 = C0DX.A05(-568693566);
        G9Y g9y = this.A04;
        FbUserSession fbUserSession = this.A01;
        g9y.A00(fbUserSession, "event_sticker", this.A07);
        EKN ekn = this.A06;
        ekn.A00(true);
        C24750yX.A0F(view);
        double d = this.A00;
        C32059EyJ.A06(view, fbUserSession, null, new C34840GgH(ekn, 5), this.A02, this.A03, this.A05, C18N.A0t(view.getContext(), 2132022384), null, d, true);
        C0DX.A0B(-1263706485, iA05);
    }
}
