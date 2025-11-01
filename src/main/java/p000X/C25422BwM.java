package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.BwM, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25422BwM extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    @Deprecated
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    @Deprecated
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A08;

    public C25422BwM() {
        super("MigLargeSectionHeader");
        this.A00 = 2;
        this.A01 = 1;
    }

    public static BZN A05(C41681s6 c41681s6) {
        C25422BwM c25422BwM = new C25422BwM();
        BZN bzn = new BZN(c25422BwM, c41681s6, 0, 0);
        bzn.A03 = new String[]{"colorScheme", "fbUserSession", "title"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        bzn.A02 = bitSetA1D;
        bzn.A01 = c25422BwM;
        bzn.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bzn;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 2036748691) {
            C4AQ c4aq = c89744Gn.A00.A01;
            View view = ((C4b5) obj).A00;
            C25422BwM c25422BwM = (C25422BwM) c4aq;
            View.OnClickListener onClickListener = c25422BwM.A02;
            boolean z = c25422BwM.A08;
            C24750yX.A0G(view, 1);
            if (onClickListener != null && z) {
                onClickListener.onClick(view);
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A03;
        CharSequence charSequence = this.A07;
        MigColorScheme migColorScheme = this.A04;
        CharSequence charSequence2 = this.A06;
        CharSequence charSequence3 = this.A05;
        boolean z = this.A08;
        int i = this.A01;
        int i2 = this.A00;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        int iA0A = AbstractC165627oS.A0A(charSequence, migColorScheme, 2);
        if (i <= 0) {
            throw AnonymousClass001.A0L("Title max lines must be larger than 0");
        }
        if (i2 <= 0) {
            throw AnonymousClass001.A0L("Subtitle max lines must be larger than 0");
        }
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        BuJ buJ = new BuJ();
        BYD byd = new BYD(buJ, c41681s6, 0, 0);
        byd.A03 = new String[]{"colorScheme", "fbUserSession", "subtitleTextColor", "subtitleTextStyle", "title", "titleTextColor", "titleTextStyle"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(7);
        byd.A02 = bitSetA1D;
        byd.A01 = buJ;
        byd.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        buJ.A02 = fbUserSession;
        bitSetA1D.set(zA0Q ? 1 : 0);
        byd.A28("android.view.View");
        buJ.A09 = charSequence;
        bitSetA1D.set(4);
        buJ.A01 = i;
        buJ.A08 = charSequence2;
        buJ.A00 = i2;
        buJ.A06 = C29T.A0D;
        bitSetA1D.set(6);
        buJ.A04 = C29V.A09;
        bitSetA1D.set(5);
        buJ.A05 = C29T.A02;
        bitSetA1D.set(iA0A);
        buJ.A03 = C29V.A0B;
        bitSetA1D.set(2);
        buJ.A07 = migColorScheme;
        bitSetA1D.set(0);
        AbstractC165617oR.A1H(byd, EnumC45451zD.A03);
        byd.A0s(12.0f);
        byd.A0r(10.0f);
        anonymousClass273A01.A2O(byd);
        anonymousClass273A01.A0T();
        anonymousClass273A01.A0g(48.0f);
        anonymousClass273A01.A2D(zA0Q);
        anonymousClass273A01.A2H(zA0Q);
        if (charSequence3 != null && charSequence3.length() != 0) {
            C26u c26uA01 = C26D.A01(c41681s6, null, 0);
            c26uA01.A0f(50.0f);
            c26uA01.A0L();
            BZM bzmA06 = C25491BxT.A06(c41681s6);
            bzmA06.A2R(charSequence3);
            C25491BxT c25491BxT = bzmA06.A01;
            c25491BxT.A03 = null;
            c25491BxT.A05 = z;
            bzmA06.A2Q(migColorScheme);
            bzmA06.A2P(c41681s6.A0E(C25422BwM.class, "MigLargeSectionHeader", 2036748691));
            c26uA01.A2O(bzmA06);
            c26uA01.A0G();
            c26uA01.A0s(12.0f);
            c26uA01.A0r(10.0f);
            anonymousClass273A01.A2P(c26uA01.A00);
        }
        C1GB c1gbA2N = anonymousClass273A01.A2N();
        C24750yX.A0C(c1gbA2N);
        return c1gbA2N;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A05, this.A02, null, null, Boolean.valueOf(this.A08), this.A04, this.A03, this.A06, Integer.valueOf(this.A00), this.A07, Integer.valueOf(this.A01)};
    }
}
