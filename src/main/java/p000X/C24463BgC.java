package p000X;

import android.graphics.Matrix;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.BgC, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24463BgC extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public String A02;
    public Map A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Collection collectionValues;
        C24750yX.A0G(c479229a, 0);
        Map map = this.A03;
        if (map == null || (collectionValues = map.values()) == null) {
            return null;
        }
        C51932Rw c51932RwA0P = AbstractC22359AkK.A0P("nametag_transition_key");
        AbstractC22358AkJ.A1J(c51932RwA0P);
        AbstractC165607oQ.A1R(c51932RwA0P, 500);
        C2S1.A00(c479229a, c51932RwA0P);
        String str = this.A02;
        BTO bto = (BTO) map.get(str);
        String str2 = bto != null ? bto.A01 : null;
        Matrix matrix = C111655Li.A03;
        MigColorScheme migColorScheme = this.A01;
        HVG hvg = new HVG(AbstractC22352AkD.A06(migColorScheme.BCK()));
        hvg.D3p(AbstractC165637oT.A05(c479229a, 20.0d));
        hvg.A04(C0RG.A01);
        C29Y c29y = C29X.A02;
        long jA0G = AbstractC165627oS.A0G();
        Integer num = C0RG.A06;
        C29X c29xA0L = AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(num, 0, jA0G), 0, jA0G);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{migColorScheme.BCK(), migColorScheme.BCK(), migColorScheme.Abd(), 0});
        Integer num2 = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(c29xA0L, num2, gradientDrawable, 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        ArrayList arrayListA1S = AnonymousClass177.A1S(collectionValues);
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            C18N.A1L(((BTO) it.next()).A00, arrayListA1S);
        }
        C56812gb c56812gb = new C56812gb(arrayListA1S, null);
        ArrayList arrayListA1S2 = AnonymousClass177.A1S(collectionValues);
        Iterator it2 = collectionValues.iterator();
        while (true) {
            float f = 1.0f;
            if (!it2.hasNext()) {
                break;
            }
            if (!C24750yX.areEqual(((BTO) it2.next()).A02, str)) {
                f = 0.5f;
            }
            arrayListA1S2.add(Float.valueOf(f));
        }
        c2h4A0V.A00(new C56822gc(fbUserSession, null, migColorScheme, c56812gb, Float.valueOf(40.0f), Float.valueOf(2.0f), Float.valueOf(3.0f), arrayListA1S2, 5, 0, false, false));
        if (str2 != null) {
            C29T c29t = C29T.A05;
            C29V c29v = C29V.A0A;
            EnumC49722Gy enumC49722Gy = EnumC49722Gy.A03;
            C29X c29xA0J = AbstractC165637oT.A0J(AbstractC120875mq.A00(AbstractC165627oS.A0X(c2h4A0V.A00, C61692qy.A01(null, num2, hvg, 2), EnumC51922Rv.LOCAL, "nametag_transition_key"), this.A04 ? 1.0f : 0.0f), 30.0d, 0);
            EnumC45451zD enumC45451zD = EnumC45451zD.A04;
            c2h4A0V.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC22362AkN.A0Q(AbstractC22362AkN.A0c(c29xA0J, enumC45451zD, num, 0), AbstractC22352AkD.A00(enumC45451zD), 0), null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, str2, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        }
        return C2H5.A0W(c41681s6, c2h4A0V, c29xA01);
    }
}
