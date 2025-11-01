package p000X;

import android.graphics.Typeface;
import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.Aml, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22507Aml extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;
    public C89744Gn A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A06;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A07;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A08;

    public C22507Aml() {
        super("GalleryAlbumCurrentAlbum");
        this.A06 = false;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C89744Gn c89744Gn2;
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == -526000293) {
            C1GB c1gbA0M = AbstractC22356AkH.A0M(c89744Gn.A00.A00);
            if (c1gbA0M != null && (c89744Gn2 = ((C22507Aml) c1gbA0M).A03) != null) {
                c89744Gn2.A00(new C26586CgB());
                return null;
            }
        } else if (i == 466811311) {
            C27632Cyy c27632Cyy = (C27632Cyy) obj;
            C4AQ c4aq = c89744Gn.A00.A01;
            View view = c27632Cyy.A00;
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = c27632Cyy.A02;
            C0U5 c0u5 = c27632Cyy.A01;
            boolean z = ((C22507Aml) c4aq).A07;
            C18Q.A0W(view, accessibilityNodeInfoCompat, c0u5);
            c0u5.A0Z(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.A0A(z ? C0QJ.A09 : C0QJ.A0H);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0065  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A02;
        boolean z = this.A07;
        String strA0P = this.A04;
        boolean z2 = this.A08;
        boolean z3 = this.A05;
        int i = this.A01;
        int i2 = this.A00;
        boolean z4 = this.A06;
        C18O.A1K(c41681s6, 0, fbUserSession);
        C24750yX.A0G(strA0P, 3);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        C2GF c2gf = null;
        anonymousClass273A01.A1a(z3 ? c41681s6.A0E(C22507Aml.class, "GalleryAlbumCurrentAlbum", -526000293) : null);
        anonymousClass273A01.A1h(c41681s6.A08(C22507Aml.class, "GalleryAlbumCurrentAlbum"));
        anonymousClass273A01.A0K();
        C28u c28u = C28u.CENTER;
        anonymousClass273A01.A2R(c28u);
        if (!z4) {
            C272118f.A01(147867);
            EnumC49622Gn enumC49622Gn = C18N.A1X(C1CO.A03(), 72342152801362255L) ? EnumC49622Gn.FLEX_START : EnumC49622Gn.CENTER;
            anonymousClass273A01.A2S(enumC49622Gn);
            anonymousClass273A01.A1r(AnonymousClass277.START);
            anonymousClass273A01.A1r(AnonymousClass277.END);
            C26u c26uA01 = C26D.A01(c41681s6, null, 0);
            c26uA01.A2R(c28u);
            c26uA01.A2Q(c28u);
            C2IM c2imA05 = C2IK.A05(c41681s6, 0);
            if (z) {
                C272118f.A01(83245);
                if (C18N.A1X(C1CO.A03(), 72340920145746073L)) {
                    strA0P = c41681s6.A0P(2132023001);
                }
            }
            c2imA05.A34(strA0P);
            c2imA05.A2t(C01882._name_removed__res_0x7f190031);
            c2imA05.A2o(i);
            c2imA05.A2v(Typeface.DEFAULT_BOLD);
            c26uA01.A2P(c2imA05.A2N());
            C2IM c2imA0h = AbstractC165607oQ.A0h(c41681s6, null, 0);
            c2imA0h.A2t(C01882._name_removed__res_0x7f190030);
            c2imA0h.A2o(i2);
            c26uA01.A2P(c2imA0h.A2N());
            AbstractC22352AkD.A1H(c26uA01, anonymousClass273A01);
            if (z2 && z3) {
                C2GG c2ggA05 = C2GF.A05(c41681s6);
                C29Y c29y = C29X.A02;
                AbstractC49322Fi.A00(c2ggA05, AbstractC165647oU.A0P(null, C0RG.A00, 0, AbstractC165627oS.A0E()));
                AbstractC165607oQ.A1M(c2ggA05);
                c2ggA05.A14(R.attr._name_removed__res_0x7f040bca);
                c2ggA05.A2P(i);
                c2ggA05.A17(z ? 2132022996 : 2132023004);
                AbstractC165617oR.A16(c2ggA05, z ? EnumC34131dQ.A1w : EnumC34131dQ.A1r, AbstractC22355AkG.A0F());
                C18Q.A0O(c2ggA05);
                c2gf = c2ggA05.A00;
            }
            return AbstractC22352AkD.A0S(c2gf, anonymousClass273A01);
        }
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Boolean.valueOf(this.A05), Boolean.valueOf(this.A06), this.A02, Boolean.valueOf(this.A07), Boolean.valueOf(this.A08), null, Integer.valueOf(this.A00), this.A04, Integer.valueOf(this.A01)};
    }
}
