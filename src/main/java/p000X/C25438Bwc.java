package p000X;

import android.graphics.Color;
import android.graphics.PointF;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bwc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25438Bwc extends AbstractC63432tz {
    public static final CallerContext A06 = CallerContext.A0B("MontageProfileComposeComponentSpec");

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CLA A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A05;

    public C25438Bwc() {
        super("MontageProfileComposeComponent");
        this.A00 = 1;
    }

    @Override // p000X.AbstractC63432tz
    public AbstractC51872Rq A0P(C41681s6 c41681s6) {
        String str = this.A05;
        C51932Rw c51932RwA02 = AbstractC51872Rq.A02("background");
        AnonymousClass488 anonymousClass488 = C2IU.A00;
        c51932RwA02.A03(anonymousClass488);
        if (str == null) {
            return c51932RwA02;
        }
        C51932Rw c51932RwA022 = AbstractC51872Rq.A02(AbstractC93724aA.A00(196));
        c51932RwA022.A03(anonymousClass488);
        c51932RwA022.A02 = new C2S0(C64O.A00, MapboxConstants.ANIMATION_DURATION_SHORT);
        return AbstractC22357AkI.A0K(c51932RwA022, c51932RwA02);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0100  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        Uri uriA04;
        C190758yW c190758yW;
        Uri uriA042;
        float f;
        c41681s6.A0I();
        FbUserSession fbUserSession = this.A02;
        String str = this.A05;
        int i = this.A01;
        MigColorScheme migColorScheme = this.A04;
        int i2 = this.A00;
        CLA cla = this.A03;
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(migColorScheme, 4);
        if (cla == null) {
            cla = CLA.A02;
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        C2GD c2gd = C2GD.ABSOLUTE;
        c26uA012.A25(c2gd);
        c26uA012.A0Q();
        c26uA012.A15(migColorScheme.AeB());
        c26uA01.A2O(c26uA012);
        if (str == null) {
            uriA04 = null;
        } else {
            try {
                uriA04 = C0C4.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused) {
                uriA04 = null;
            }
        }
        C53E c53eA06 = AbstractC22354AkF.A06(uriA04, c41681s6);
        CallerContext callerContext = A06;
        c53eA06.A2T(callerContext);
        c53eA06.A0Z(0.0f);
        c53eA06.A0q(100.0f);
        c53eA06.A2Q(new C22713AqE(c41681s6, 4));
        c53eA06.A0b(100.0f);
        int iOrdinal = cla.ordinal();
        if (iOrdinal != 3) {
            if (iOrdinal != 2) {
                f = iOrdinal == 1 ? 75.0f : 90.0f;
            }
            c53eA06.A0b(f);
        } else {
            C53G c53gA0E = AbstractC165607oQ.A0E();
            BPA bpa = new BPA();
            bpa.A03 = 70;
            bpa.A00 = 1.0f;
            bpa.A01 = 1.0f;
            bpa.A02 = 3;
            bpa.A04 = 0;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ((HTF) c53gA0E).A0A = bpa;
            AbstractC165617oR.A18(c53eA06, c53gA0E);
        }
        c26uA01.A2O(c53eA06);
        if (cla != CLA.A04) {
            if (cla == CLA.A02) {
                C190758yW c190758yWA05 = C190768yX.A05(c41681s6);
                c190758yWA05.A2P(new int[]{Color.argb(34, 0, 0, 0), 111, 239});
                PointF pointF = new PointF(0.0f, 1.0f);
                C190768yX c190768yX = c190758yWA05.A00;
                c190768yX.A01 = pointF;
                c190768yX.A00 = new PointF(0.0f, 0.0f);
                c190758yWA05.A25(c2gd);
                c190758yWA05.A0Q();
                c190758yW = c190758yWA05;
            }
            C22594AoD c22594AoDA05 = C22593AoC.A05(c41681s6);
            c22594AoDA05.A2X(c26uA01);
            c22594AoDA05.A2Q(i2);
            c22594AoDA05.A00.A00 = cla != CLA.A03 ? migColorScheme.Aw9() : migColorScheme.BHB();
            C22594AoD.A07(c22594AoDA05, migColorScheme);
            c22594AoDA05.A2R(i);
            c22594AoDA05.A2P();
            return c22594AoDA05.A2N();
        }
        if (str == null) {
            uriA042 = null;
        } else {
            try {
                uriA042 = C0C4.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused2) {
                uriA042 = null;
            }
        }
        C53E c53eA062 = C53C.A06(c41681s6);
        C29Y c29y = C29X.A02;
        AbstractC49322Fi.A00(c53eA062, AbstractC165637oT.A0I(C61692qy.A01(null, C0RG.A0Y, c2gd, 1), 0.0d, 1));
        c53eA062.A2P(uriA042);
        c53eA062.A2T(callerContext);
        c53eA062.A0Z(0.0f);
        c53eA062.A0T();
        c53eA062.A2Q(new C22713AqE(c41681s6, 4));
        c53eA062.A0b(50.0f);
        C53G c53gA0E2 = AbstractC165607oQ.A0E();
        BPA bpa2 = new BPA();
        bpa2.A03 = 40;
        bpa2.A00 = 3.0f;
        bpa2.A01 = 0.7f;
        bpa2.A02 = 3;
        bpa2.A04 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ((HTF) c53gA0E2).A0A = bpa2;
        AbstractC165617oR.A18(c53eA062, c53gA0E2);
        c190758yW = c53eA062;
        c26uA01.A2O(c190758yW);
        C22594AoD c22594AoDA052 = C22593AoC.A05(c41681s6);
        c22594AoDA052.A2X(c26uA01);
        c22594AoDA052.A2Q(i2);
        c22594AoDA052.A00.A00 = cla != CLA.A03 ? migColorScheme.Aw9() : migColorScheme.BHB();
        C22594AoD.A07(c22594AoDA052, migColorScheme);
        c22594AoDA052.A2R(i);
        c22594AoDA052.A2P();
        return c22594AoDA052.A2N();
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25522Bxy();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C25522Bxy) abstractC64162vT).A00 = false;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), Integer.valueOf(this.A01), this.A02, this.A05, this.A04, this.A03};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
