package p000X;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;

/* loaded from: classes8.dex */
public final class IQK extends C1H4 {
    public Drawable A00;
    public Drawable A01;
    public C29X A02;
    public InterfaceC44195Ksd A03;
    public JAO A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;

    private final C29X A05() {
        C29Y c29y = C29X.A02;
        C29X c29xA0S = AbstractC93754aD.A0S(C0RG.A01, 0.0f, 1);
        Integer num = C0RG.A0C;
        C29X c29xA00 = C61672qw.A00(c29xA0S, num, 0.0f, 1);
        JAO jao = this.A04;
        C29X c29xA002 = C61682qx.A00(c29xA00, C0RG.A0I, 0, AbstractC22352AkD.A05(jao.A00));
        long jA05 = AbstractC22352AkD.A05(jao.A01);
        Integer num2 = C0RG.A00;
        return C61692qy.A01(C61682qx.A00(C61682qx.A00(c29xA002, num2, 0, jA05), num, 0, jA05), num2, C28u.CENTER, 1);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C03R c03rA17;
        C1GB c38525IOs;
        PorterDuffColorFilter porterDuffColorFilter;
        C24750yX.A0G(c479229a, 0);
        boolean z = this.A08;
        Boolean boolValueOf = Boolean.valueOf(z);
        Drawable drawable = (Drawable) C2J4.A00(c479229a, C43763Kkl.A00(c479229a, this, 33), new Object[]{boolValueOf});
        Drawable drawable2 = this.A01;
        C2JG c2jgA00 = C2JB.A00(c479229a, C43763Kkl.A00(AbstractC41132Jch.A00(c479229a, C43745KkT.A00(this, 30), new Object[]{drawable2}), this, 35));
        Drawable drawable3 = (Drawable) C2J4.A00(c479229a, C43763Kkl.A00(c479229a, this, 34), new Object[]{this.A03});
        String str = this.A05;
        C51932Rw c51932RwA0P = AbstractC22359AkK.A0P(AbstractC10760Rg.A0Z("FADE_CONVERSATION_STARTERS_IN", str));
        c51932RwA0P.A01(0.0f);
        AbstractC22358AkJ.A14(new AccelerateDecelerateInterpolator(), c479229a, c51932RwA0P, 500);
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0u, 0, AbstractC22352AkD.A05(this.A04.A02));
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(C61682qx.A00(AbstractC165637oT.A0P(c29xA00, num, 0), C0RG.A02, 0, AbstractC165627oS.A0G()), num, this.A00, 2);
        C41681s6 c41681s6 = c479229a.A06;
        C29X c29xA002 = C61692qy.A01(C61692qy.A01(AbstractC165627oS.A0X(c41681s6, c29xA01, EnumC51922Rv.LOCAL, AbstractC10760Rg.A0Z("FADE_CONVERSATION_STARTERS_IN", str)), C0RG.A01, boolValueOf, 2), C0RG.A0F, boolValueOf, 2).A00(this.A02);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C40327J9w c40327J9w = (C40327J9w) c2jgA00.A00();
        boolean z2 = c40327J9w.A02;
        if (z2) {
            C29X c29xA0P = AbstractC22362AkN.A0P(A05(), 10.0d, 0);
            if (drawable2 != null) {
                c29xA0P = C61692qy.A01(c29xA0P, num, drawable2, 2);
            }
            c03rA17 = C18N.A17(c29xA0P, null);
        } else {
            c03rA17 = C18N.A17(A05(), C53U.A00(AbstractC165637oT.A05(c2h4A0V, 8.0d)));
        }
        C29X c29x = (C29X) c03rA17.first;
        C53V c53v = (C53V) c03rA17.second;
        InterfaceC162197iL interfaceC162197iL = c40327J9w.A01;
        if (interfaceC162197iL instanceof AnonymousClass540) {
            if (drawable3 == null) {
                drawable3 = drawable;
            }
            c38525IOs = new C38525IOs(drawable3, ImageView.ScaleType.CENTER_CROP, c29x);
        } else {
            if (z2) {
                porterDuffColorFilter = new PorterDuffColorFilter(AbstractC42038JuL.A03(c2h4A0V, this.A08 ? EnumC40033Iyx.A2O : EnumC40033Iyx.A1U, null), PorterDuff.Mode.SRC_IN);
            } else {
                porterDuffColorFilter = null;
            }
            c38525IOs = new C38594IRl(porterDuffColorFilter, c40327J9w.A00, null, ImageView.ScaleType.CENTER_CROP, new C42429K7f(c2jgA00, c40327J9w, this), c53v, interfaceC162197iL, null, AbstractC22361AkM.A0O(null, C0RG.A0Y, 1).A00(c29x), "MetaAiVoiceConversationStarterComponent", 0, false, true);
        }
        c2h4A0V.A00(c38525IOs);
        return AbstractC165607oQ.A0c(new IQY(null, C61692qy.A01(null, num, c28u, 1), EnumC65342xb.TEXT_START, null, z ? EnumC40033Iyx.A2Q : EnumC40033Iyx.A1G, EnumC40028Iys.A0A, C39687ItF.A00, this.A07, null, null, null, 2, 0, false), c41681s6, c2h4A0V, c29xA002);
    }
}
