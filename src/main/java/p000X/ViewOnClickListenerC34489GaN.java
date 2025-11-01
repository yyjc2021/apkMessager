package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.resources.p103ui.FbFrameLayout;

/* renamed from: X.GaN, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC34489GaN implements View.OnClickListener {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ EJK A01;
    public final /* synthetic */ C41681s6 A02;
    public final /* synthetic */ TVv A03;
    public final /* synthetic */ InterfaceC36408HRi A04;
    public final /* synthetic */ EKN A05;
    public final /* synthetic */ EKN A06;
    public final /* synthetic */ FbFrameLayout A07;

    public ViewOnClickListenerC34489GaN(FbUserSession fbUserSession, EJK ejk, C41681s6 c41681s6, TVv tVv, InterfaceC36408HRi interfaceC36408HRi, EKN ekn, EKN ekn2, FbFrameLayout fbFrameLayout) {
        this.A01 = ejk;
        this.A03 = tVv;
        this.A04 = interfaceC36408HRi;
        this.A00 = fbUserSession;
        this.A02 = c41681s6;
        this.A07 = fbFrameLayout;
        this.A06 = ekn;
        this.A05 = ekn2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05 = C0DX.A05(-1670811802);
        C58462jc c58462jcA0w = this.A01.A0w();
        TVv tVv = this.A03;
        if (tVv.A0C(this.A04) && c58462jcA0w != null && c58462jcA0w.getBooleanValue(-1749366516)) {
            FbFrameLayout fbFrameLayout = this.A07;
            if (tVv.A05 != null) {
                fbFrameLayout.findViewById(R.id._name_removed__res_0x7f0b0852);
            }
        }
        C0DX.A0B(-632993993, iA05);
    }
}
