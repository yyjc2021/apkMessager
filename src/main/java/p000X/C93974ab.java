package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.4ab */
/* loaded from: classes4.dex */
public final class C93974ab extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A04;
    public C52052Sj A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C42271tO A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC34121dP A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC36401HRb A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC36401HRb A0A;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "actionButton")
    public List A0B;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0C;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0D;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0E;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0F;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0G;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0H;
    public static final C0K4 A0J = AnonymousClass016.A01(C93984ac.A00);
    public static final EnumC34121dP A0I = EnumC34121dP.A02;

    public C93974ab() {
        super("MigCustomTitleBar");
        this.A0B = Collections.emptyList();
        this.A00 = 0;
        this.A0C = true;
        this.A0D = true;
        this.A08 = A0I;
        this.A01 = 0;
        this.A0E = false;
        this.A0G = true;
        this.A02 = 0;
    }

    public static C93994ad A05(C41681s6 c41681s6) {
        return new C93994ad(c41681s6, new C93974ab());
    }

    /* JADX WARN: Removed duplicated region for block: B:164:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0100  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        boolean z;
        EnumC49622Gn enumC49622Gn;
        int i;
        C1GB c1gb;
        Drawable drawableA0B;
        String string;
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C94004ae c94004ae = (C94004ae) anonymousClass260A0I.A00();
        FbUserSession fbUserSession = this.A03;
        MigColorScheme migColorScheme = this.A07;
        C1GB c1gb2 = this.A04;
        EnumC34121dP enumC34121dP = this.A08;
        InterfaceC36401HRb interfaceC36401HRb = this.A0A;
        InterfaceC36401HRb interfaceC36401HRb2 = this.A09;
        int iB7P = this.A02;
        int i2 = this.A01;
        List list = this.A0B;
        boolean z2 = this.A0C;
        int iBHB = this.A00;
        boolean z3 = this.A0G;
        boolean z4 = this.A0E;
        C42271tO c42271tO = this.A06;
        boolean z5 = this.A0F;
        boolean z6 = this.A0H;
        boolean z7 = c94004ae.A00;
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(migColorScheme, 2);
        C24750yX.A0G(enumC34121dP, 4);
        if (iB7P == 0) {
            iB7P = migColorScheme.B7P();
        }
        if (i2 == 0) {
            i2 = iB7P;
        }
        if (iBHB == 0) {
            iBHB = migColorScheme.BHB();
        }
        if (!z5) {
            Context context = c41681s6.A0C;
            C24750yX.A0C(context);
            if (AbstractC49292Ff.A00(context) && z6) {
                z = true;
                enumC49622Gn = EnumC49622Gn.FLEX_END;
            } else {
                z = false;
                enumC49622Gn = z5 ? EnumC49622Gn.CENTER : EnumC49622Gn.FLEX_START;
            }
        }
        C94024ag c94024agA2N = null;
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A2P(c1gb2);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.START;
        int size = list != null ? list.size() : 0;
        if (!z5) {
            i = 0;
        } else if (enumC34121dP != EnumC34121dP.A06) {
            if (size > 1) {
                size--;
                i = size * 48;
            }
            i = 0;
        } else if (size > 0) {
            i = size * 48;
        }
        EnumC45451zD enumC45451zD = EnumC45451zD.A07;
        anonymousClass273A01.A1s(anonymousClass277, enumC45451zD.A00() + i);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.END;
        anonymousClass273A01.A1s(anonymousClass2772, z ? EnumC45451zD.A05.A00() : 0.0f);
        C28u c28u = C28u.CENTER;
        anonymousClass273A01.A2R(c28u);
        anonymousClass273A01.A2S(enumC49622Gn);
        anonymousClass273A01.A0Y(1.0f);
        C1GB c1gb3 = anonymousClass273A01.A00;
        if (list == null || list.isEmpty()) {
            c1gb = null;
        } else {
            if (list.size() > 3) {
                StringBuilder sb = new StringBuilder();
                sb.append("The number of title bar action buttons exceeds the maximum 3. Actual: ");
                sb.append(list.size());
                sb.append(". actionButtons: ");
                ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AbstractC93944aY) it.next()).A04());
                }
                sb.append(arrayList);
                throw new IllegalStateException(sb.toString());
            }
            C2GK c2gkA05 = C2GI.A05(c41681s6);
            ImmutableList.Builder builderBuilderWithExpectedSize = ImmutableList.builderWithExpectedSize(list.size());
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                C1GB c1gbA03 = ((AbstractC93944aY) it2.next()).A03(c41681s6, iB7P, 48);
                if (c1gbA03 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                builderBuilderWithExpectedSize.add((Object) c1gbA03);
            }
            ImmutableList immutableListBuild = builderBuilderWithExpectedSize.build();
            C24750yX.A0C(immutableListBuild);
            c2gkA05.A2Q(immutableListBuild);
            c2gkA05.A0Z(0.0f);
            c2gkA05.A0D();
            c1gb = c2gkA05.A01;
        }
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
        if (enumC34121dP.iconName != EnumC34131dQ.A4X) {
            drawableA0B = ((C45761zk) C272118f.A01(16710)).A0B(enumC34121dP.iconName, EnumC45771zl.SIZE_32, migColorScheme.B7P());
            if (AbstractC94014af.A01(enumC34121dP.iconName)) {
                Context context2 = c41681s6.A0C;
                C24750yX.A0C(context2);
                if (AbstractC49292Ff.A00(context2)) {
                    drawableA0B = HV4.A00(drawableA0B);
                }
            }
        } else {
            drawableA0B = null;
        }
        int i3 = enumC34121dP.contentDescriptionResId;
        if (drawableA0B != null) {
            if (interfaceC36401HRb == null) {
                throw AnonymousClass001.A0P("MigTitleBar must have an MigOnUpListener");
            }
            C94034ah c94034ahA05 = C94024ag.A05(c41681s6);
            c94034ahA05.A2T(migColorScheme);
            c94034ahA05.A28("android.widget.Button");
            c94034ahA05.A2P(48.0f);
            c94034ahA05.A2R(i2);
            StringBuilder sb2 = new StringBuilder();
            Context context3 = c41681s6.A0C;
            String string2 = context3.getString(i3);
            C24750yX.A0C(string2);
            sb2.append(string2);
            if (c42271tO != null) {
                string = context3.getString(2132029093, AnonymousClass001.A1Z(c42271tO.A00));
                if (string == null) {
                    C24750yX.A0F(string);
                }
            } else {
                string = "";
            }
            if (string.length() != 0) {
                AnonymousClass001.A1G(sb2);
                sb2.append(string);
            }
            String string3 = sb2.toString();
            C24750yX.A0C(string3);
            c94034ahA05.A2L(string3);
            C94024ag c94024ag = c94034ahA05.A01;
            c94024ag.A09 = z3;
            c94034ahA05.A0Z(0.0f);
            c94034ahA05.A2A("nav_button");
            c94024ag.A08 = z4;
            c94034ahA05.A2S(new DS0(interfaceC36401HRb, 1));
            c94024ag.A04 = interfaceC36401HRb2 != null ? new DS0(interfaceC36401HRb2, 2) : null;
            c94024ag.A0A = true;
            if (c42271tO != null) {
                c94024ag.A02 = C2G7.A00(context3, AbstractC45891zx.A00(drawableA0B, 20, -2, 22, 4), c42271tO, migColorScheme);
            } else {
                c94024ag.A02 = drawableA0B;
            }
            c94024agA2N = c94034ahA05.A2N();
        }
        anonymousClass273A013.A2P(c94024agA2N);
        anonymousClass273A013.A0Z(0.0f);
        anonymousClass273A012.A2P(anonymousClass273A013.A00);
        C1GB c1gb4 = c1gb3;
        if (z) {
            c1gb4 = c1gb;
        }
        anonymousClass273A012.A2P(c1gb4);
        if (z) {
            c1gb = c1gb3;
        }
        anonymousClass273A012.A2P(c1gb);
        anonymousClass273A012.A0Z(0.0f);
        anonymousClass273A012.A1t(anonymousClass277, enumC45451zD.A00());
        anonymousClass273A012.A1t(anonymousClass2772, (list == null || list.isEmpty()) ? (!z5 || enumC34121dP == EnumC34121dP.A06) ? ((Number) A0J.getValue()).intValue() : 48 : ((AbstractC93944aY) list.get(list.size() - 1)).A02());
        anonymousClass273A012.A0a(56.0f);
        anonymousClass273A012.A2R(c28u);
        anonymousClass273A012.A2S(EnumC49622Gn.CENTER);
        anonymousClass273A012.A2F(false);
        if (z2) {
            anonymousClass273A012.A15(iBHB);
        }
        if (z7) {
            anonymousClass273A012.A0l(enumC45451zD.A00());
            AbstractC1283062i.A00(anonymousClass273A012);
        }
        return anonymousClass273A012.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C94004ae();
    }

    @Override // p000X.AbstractC63432tz
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        if (c52052Sj.A02 == -1671105658) {
            C41681s6 c41681s6 = c52052Sj.A00;
            boolean z = ((C156947Xe) obj).A00;
            C24750yX.A0G(c41681s6, 0);
            if (c41681s6.A02 != null) {
                c41681s6.A0S(new C52122Sr(AbstractC93744aC.A1a(z), 0), "updateState:MigCustomTitleBar.updateElevationValue");
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        C52052Sj c52052Sj = this.A05;
        if (c52052Sj != null) {
            c52052Sj.A00 = c41681s6;
            c52052Sj.A01 = this;
            c44501xT.A02(c52052Sj);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C94004ae) abstractC64162vT).A00 = this.A0D;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A0B, this.A07, Integer.valueOf(this.A00), this.A04, Boolean.valueOf(this.A0C), Boolean.valueOf(this.A0D), this.A03, this.A09, this.A08, this.A06, Integer.valueOf(this.A01), Boolean.valueOf(this.A0E), Boolean.valueOf(this.A0F), Boolean.valueOf(this.A0G), Integer.valueOf(this.A02), this.A0A, Boolean.valueOf(this.A0H)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C93974ab c93974ab = (C93974ab) super.makeShallowCopy();
        c93974ab.A04 = AbstractC93754aD.A0R(c93974ab.A04);
        return c93974ab;
    }
}
