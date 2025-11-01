package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Ey7, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32047Ey7 extends AbstractC63432tz {
    public static final int A02 = View.MeasureSpec.makeMeasureSpec(0, 0);

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C58462jc A01;

    public C32047Ey7() {
        super("EventsStickerOverlayRowTextComponent");
    }

    public static final String A05(C58462jc c58462jc) {
        HT4 ht4A0J = C18N.A0J(c58462jc, C58462jc.class, 446812962, 1745482795);
        if (ht4A0J == null) {
            return "";
        }
        String strA0t = ht4A0J.A0t(1515823801);
        return (strA0t == null && (strA0t = ht4A0J.A0l()) == null) ? "" : strA0t;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        C2H9 c2h9A2N;
        FbUserSession fbUserSession = this.A00;
        C58462jc c58462jc = this.A01;
        AbstractC93764aE.A0k(0, c41681s6, fbUserSession, c58462jc);
        MigColorScheme migColorSchemeA0d = AbstractC22360AkL.A0d(c41681s6, 66203);
        String strA0t = c58462jc.A0t(-1763614670);
        if (strA0t == null) {
            strA0t = "";
        }
        C2HE c2heA0f = AbstractC22353AkE.A0f(c41681s6, strA0t, 0);
        c2heA0f.A2o(C29T.A05);
        c2heA0f.A2n(C29V.A06);
        c2heA0f.A2p(migColorSchemeA0d);
        c2heA0f.A2g(1);
        c2heA0f.A2R();
        C2H9 c2h9A2N2 = c2heA0f.A2N();
        String strA0l = c58462jc.A0l();
        if (strA0l == null) {
            strA0l = "";
        }
        C2HE c2heA0f2 = AbstractC22353AkE.A0f(c41681s6, strA0l, 0);
        c2heA0f2.A2t(false);
        c2heA0f2.A2b();
        c2heA0f2.A2T();
        c2heA0f2.A2p(migColorSchemeA0d);
        c2heA0f2.A2g(2);
        c2heA0f2.A2R();
        c2heA0f2.A01.A0X = false;
        C2H9 c2h9A2N3 = c2heA0f2.A2N();
        C44301x5 c44301x5 = new C44301x5();
        int i3 = A02;
        c2h9A2N3.measure(c41681s6, i3, i3, c44301x5);
        int i4 = c44301x5.A01;
        A05(c58462jc);
        if (i4 <= View.MeasureSpec.getSize(i)) {
            C2HE c2heA05 = C2H9.A05(c41681s6, 0);
            c2heA05.A2q(A05(c58462jc));
            c2heA05.A2Z();
            c2heA05.A2T();
            c2heA05.A2p(migColorSchemeA0d);
            c2heA05.A2g(1);
            c2heA05.A2R();
            c2h9A2N = c2heA05.A2N();
        } else {
            c2h9A2N = null;
        }
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A2V();
        c26uA00.A2P(c2h9A2N2);
        c26uA00.A2P(c2h9A2N3);
        return AbstractC165607oQ.A0X(c26uA00, c2h9A2N);
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00, null};
    }
}
