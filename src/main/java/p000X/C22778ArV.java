package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.widget.ImageView;
import com.facebook.orca.R;

/* renamed from: X.ArV */
/* loaded from: classes6.dex */
public final class C22778ArV implements InterfaceC89214Ea {
    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ Object ABW(Context context, Object obj, Object obj2, Object obj3) {
        C53F c53fA0G;
        C53F c53f;
        ImageView imageView = (ImageView) obj;
        C22772ArP c22772ArP = (C22772ArP) obj2;
        AbstractC93764aE.A13(context, imageView, c22772ArP);
        Rect rect = obj3 instanceof Rect ? (Rect) obj3 : null;
        C1075753k c1075753kA03 = c22772ArP.A01;
        if (c1075753kA03 == null || !C24750yX.areEqual(c22772ArP.A00, rect)) {
            if (rect == null || (c53f = c22772ArP.A05) == null || !((((HTG) c53f).A0E && ((HTG) c53f).A0D) || c53f.A0M)) {
                c53fA0G = c22772ArP.A05;
            } else {
                C53G c53g = new C53G(c53f);
                ((HTF) c53g).A07 = C8AF.A01(rect.width(), rect.height());
                c53fA0G = AbstractC22352AkD.A0G(c53g);
            }
            c1075753kA03 = C1075053c.A03().A03(C18N.A0F(context), rect, c22772ArP.A02, EnumC1076653t.A02, c53fA0G, c22772ArP.A06, c22772ArP.A07, c22772ArP.A09);
            c22772ArP.A01 = c1075753kA03;
            c22772ArP.A00 = rect;
        }
        C7n7 c7n7A00 = AbstractC22773ArQ.A00(imageView);
        InterfaceC164557mN interfaceC164557mNA01 = C1075053c.A01();
        Object obj4 = c22772ArP.A07;
        interfaceC164557mNA01.ATM(rect, c22772ArP.A02, c22772ArP.A03, c7n7A00, c1075753kA03, null, c22772ArP.A04, obj4);
        c7n7A00.AsU().C8l(c7n7A00);
        imageView.setTag(R.id._name_removed__res_0x7f0b0902, c22772ArP.A05);
        imageView.setTag(R.id._name_removed__res_0x7f0b0901, obj4);
        return null;
    }

    @Override // p000X.C4H0
    public /* synthetic */ Object ABe(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3) {
        return AbstractC50392Jv.A00(interfaceC89194Dx, this, obj, obj2, obj3);
    }

    @Override // p000X.C4H0
    public String Ajd() {
        return "FrescoRenderUnit#attachDetach";
    }

    @Override // p000X.C4H0
    public /* synthetic */ InterfaceC90814Lr Aux() {
        return C2GW.A00(this);
    }

    @Override // p000X.C4H0
    public /* bridge */ /* synthetic */ boolean D95(Object obj, Object obj2, Object obj3, Object obj4) {
        C22772ArP c22772ArP = (C22772ArP) obj;
        C22772ArP c22772ArP2 = (C22772ArP) obj2;
        boolean zA0Q = C24750yX.A0Q(0, c22772ArP, c22772ArP2);
        if (C22772ArP.A05(c22772ArP, c22772ArP2) || !C24750yX.areEqual(obj3, obj4)) {
            return zA0Q;
        }
        return false;
    }

    @Override // p000X.C4H0
    public /* synthetic */ void DGK(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3, Object obj4) {
        AbstractC50392Jv.A01(interfaceC89194Dx, this, obj, obj2, obj3, obj4);
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ void DGL(Object obj, Object obj2, Object obj3, Object obj4) {
        ImageView imageView = (ImageView) obj;
        C22772ArP c22772ArP = (C22772ArP) obj2;
        C18P.A1I(imageView, c22772ArP);
        C7n7 c7n7A00 = AbstractC22773ArQ.A00(imageView);
        Object objAXc = c7n7A00.AXc();
        C53F c53f = c22772ArP.A05;
        if ((c53f == null || c53f.A0K) && (objAXc instanceof Animatable)) {
            ((Animatable) objAXc).stop();
        }
        c7n7A00.AsU().C8y(c7n7A00);
        C1075053c.A01().Cmo(c7n7A00);
        imageView.setTag(R.id._name_removed__res_0x7f0b0902, null);
        imageView.setTag(R.id._name_removed__res_0x7f0b0901, null);
    }
}
