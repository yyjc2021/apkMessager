package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.GaT, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC34495GaT implements View.OnClickListener {
    public final /* synthetic */ double A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ EJK A02;
    public final /* synthetic */ C41681s6 A03;
    public final /* synthetic */ G9Y A04;
    public final /* synthetic */ C33168Fl5 A05;
    public final /* synthetic */ C2Pl A06;
    public final /* synthetic */ C27501CwE A07;
    public final /* synthetic */ InterfaceC36408HRi A08;
    public final /* synthetic */ EKN A09;

    public ViewOnClickListenerC34495GaT(FbUserSession fbUserSession, EJK ejk, C41681s6 c41681s6, G9Y g9y, C33168Fl5 c33168Fl5, C2Pl c2Pl, C27501CwE c27501CwE, InterfaceC36408HRi interfaceC36408HRi, EKN ekn, double d) {
        this.A02 = ejk;
        this.A05 = c33168Fl5;
        this.A01 = fbUserSession;
        this.A04 = g9y;
        this.A09 = ekn;
        this.A00 = d;
        this.A03 = c41681s6;
        this.A06 = c2Pl;
        this.A07 = c27501CwE;
        this.A08 = interfaceC36408HRi;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05 = C0DX.A05(1977134086);
        EJK ejk = this.A02;
        String strA0m = ejk.A0m();
        String strA0t = ejk.A0t(-761937713);
        C33168Fl5 c33168Fl5 = this.A05;
        FbUserSession fbUserSession = this.A01;
        C34846GgN c34846GgN = new C34846GgN(c33168Fl5, this.A07, fbUserSession, this.A08, strA0t, strA0m, 0);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "stories_fundraiser_sticker_consumption_launch_tooltip");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("fundraiser_sticker_id", strA0m);
            c62112rgA0A.A7f(Property.SYMBOL_Z_ORDER_SOURCE, "messenger_stories");
            c62112rgA0A.Beo();
        }
        this.A04.A00(fbUserSession, "fundraiser_sticker", strA0t);
        EKN ekn = this.A09;
        ekn.A00(true);
        C24750yX.A0F(view);
        double d = this.A00;
        C32059EyJ.A06(view, fbUserSession, null, new C34840GgH(ekn, 5), c34846GgN, this.A03, this.A06, C18N.A0t(view.getContext(), 2132027002), null, d, true);
        C0DX.A0B(222069910, iA05);
    }
}
