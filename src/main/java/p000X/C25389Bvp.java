package p000X;

import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.Bvp, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25389Bvp extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public BSR A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C27035Cnl A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    public C25389Bvp() {
        super("MigNuxListItem");
    }

    public static BYK A05(C41681s6 c41681s6) {
        C25389Bvp c25389Bvp = new C25389Bvp();
        BYK byk = new BYK(c25389Bvp, c41681s6, 0, 0);
        byk.A03 = new String[]{"colorScheme", "data", "fbUserSession", "layoutResolver"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        byk.A02 = bitSetA1D;
        byk.A01 = c25389Bvp;
        byk.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return byk;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00c2, code lost:
    
        if (r5 != null) goto L5;
     */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gbA0F;
        C2H9 c2h9A2N;
        C2H9 c2h9A2N2;
        MigColorScheme migColorScheme = this.A03;
        BSR bsr = this.A01;
        C27035Cnl c27035Cnl = this.A02;
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        EnumC34131dQ enumC34131dQ = bsr.A00;
        if (enumC34131dQ == null) {
            String str = bsr.A05;
            if (str != null) {
                C53E c53eA06 = AbstractC22354AkF.A06(C0C4.A04(str), c41681s6);
                AbstractC22356AkH.A1D(c53eA06);
                AbstractC22354AkF.A1F(c53eA06, "MigNuxListItemSpec");
                c1gbA0F = AbstractC22352AkD.A0F(c53eA06);
            }
            throw AnonymousClass001.A0R("Nux Bullet List Icon Is Null");
        }
        c1gbA0F = new C4A4(ImageView.ScaleType.CENTER_INSIDE, enumC34131dQ, EnumC45771zl.SIZE_32, null, EnumC45781zm.A0I, migColorScheme, C0RG.A01);
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A012.A2P(c1gbA0F);
        anonymousClass273A012.A0u(12.0f);
        anonymousClass273A012.A0L();
        C28u c28u = C28u.CENTER;
        anonymousClass273A012.A2R(c28u);
        anonymousClass273A012.A2Q(c28u);
        AbstractC22352AkD.A1K(anonymousClass273A012, anonymousClass273A01);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        CharSequence charSequence = bsr.A04;
        if (charSequence == null) {
            c2h9A2N = null;
        } else {
            C2HE c2heA0h = AbstractC22359AkK.A0h(c41681s6, migColorScheme, charSequence, 0);
            c2heA0h.A2n(bsr.A01);
            c2heA0h.A2o(bsr.A02);
            c2heA0h.A0r(c27035Cnl.A00 ? 0 : 4);
            c2heA0h.A2D(true);
            c2heA0h.A2I(true);
            c2h9A2N = c2heA0h.A2N();
        }
        c26uA01.A2P(c2h9A2N);
        CharSequence charSequence2 = bsr.A03;
        if (charSequence2 == null) {
            c2h9A2N2 = null;
        } else {
            C2HE c2heA0h2 = AbstractC22359AkK.A0h(c41681s6, migColorScheme, charSequence2, 0);
            c2heA0h2.A2V();
            c2heA0h2.A2Z();
            c2heA0h2.A2s(true);
            c2heA0h2.A2I(true);
            c2h9A2N2 = c2heA0h2.A2N();
        }
        c26uA01.A2P(c2h9A2N2);
        c26uA01.A1t(AnonymousClass277.START, c27035Cnl.A00 ? 4 : 12);
        c26uA01.A0t(c27035Cnl.A00 ? 16 : 24);
        c26uA01.A0K();
        AbstractC22352AkD.A1H(c26uA01, anonymousClass273A01);
        anonymousClass273A01.A2R(c28u);
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A01, this.A00, this.A02};
    }
}
