package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;

/* renamed from: X.4aV */
/* loaded from: classes4.dex */
public final class C93914aV extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;
    public C52052Sj A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C42271tO A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC93924aW A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC34121dP A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC36401HRb A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC36401HRb A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A0A;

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
    public static final int A0G = EnumC45451zD.A05.A00();
    public static final EnumC34121dP A0I = EnumC34121dP.A02;
    public static final EnumC93924aW A0H = EnumC93924aW.A02;

    public C93914aV() {
        super("MigTitleBar");
        this.A0B = Collections.emptyList();
        this.A0C = true;
        this.A0D = true;
        this.A06 = A0I;
        this.A0E = false;
        this.A0F = true;
        this.A01 = 0;
        this.A05 = A0H;
    }

    public static C93934aX A05(C41681s6 c41681s6) {
        return new C93934aX(c41681s6, new C93914aV());
    }

    public static void A06(C41681s6 c41681s6, C57162hE c57162hE, boolean z) {
        C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, -1786156681, c57162hE);
        if (eventTrigger != null) {
            C156947Xe c156947Xe = new C156947Xe();
            c156947Xe.A00 = z;
            eventTrigger.A00(c156947Xe, C18N.A1Z());
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C26T c26t;
        C22885AtH c22885AtHA2N;
        C2H9 c2h9A2N;
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C93964aa c93964aa = (C93964aa) anonymousClass260A0I.A00();
        MigColorScheme migColorScheme = this.A04;
        CharSequence charSequence = this.A0A;
        CharSequence charSequence2 = this.A09;
        EnumC34121dP enumC34121dP = this.A06;
        boolean z = this.A0F;
        InterfaceC36401HRb interfaceC36401HRb = this.A08;
        InterfaceC36401HRb interfaceC36401HRb2 = this.A07;
        int iB7P = this.A01;
        int i = this.A00;
        List list = this.A0B;
        boolean z2 = this.A0C;
        boolean z3 = this.A0D;
        C42271tO c42271tO = this.A03;
        EnumC93924aW enumC93924aW = this.A05;
        boolean z4 = this.A0E;
        C57162hE c57162hE = c93964aa.A00;
        C24750yX.A0G(migColorScheme, 1);
        C24750yX.A0G(enumC34121dP, 4);
        C24750yX.A0G(enumC93924aW, 14);
        C24750yX.A0G(c57162hE, 16);
        if (iB7P == 0) {
            iB7P = migColorScheme.B7P();
        }
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        C93994ad c93994adA05 = C93974ab.A05(c41681s6);
        c93994adA05.A2P(fbUserSessionA06);
        c93994adA05.A1m(c57162hE);
        if ((charSequence == null || charSequence.length() == 0) && (charSequence2 == null || charSequence2.length() == 0)) {
            c26t = null;
        } else {
            C26u c26uA01 = C26D.A01(c41681s6, null, 0);
            if (charSequence == null || charSequence.length() == 0) {
                c22885AtHA2N = null;
            } else {
                C22884AtG c22884AtG = new C22884AtG(c41681s6, new C22885AtH());
                C22885AtH c22885AtH = c22884AtG.A01;
                c22885AtH.A00 = fbUserSessionA06;
                BitSet bitSet = c22884AtG.A02;
                bitSet.set(1);
                c22885AtH.A01 = enumC93924aW.ordinal() != 1 ? C29T.A08 : C29T.A07;
                bitSet.set(2);
                c22885AtH.A02 = C29T.A0C;
                bitSet.set(3);
                c22885AtH.A03 = migColorScheme;
                bitSet.set(0);
                c22885AtH.A04 = charSequence;
                bitSet.set(4);
                c22885AtHA2N = c22884AtG.A2N();
            }
            c26uA01.A2P(c22885AtHA2N);
            if (charSequence2 == null || charSequence2.length() == 0) {
                c2h9A2N = null;
            } else {
                C2HE c2heA05 = C2H9.A05(c41681s6, 0);
                c2heA05.A2p(migColorScheme);
                c2heA05.A2q(charSequence2);
                c2heA05.A2W();
                c2heA05.A2V();
                c2heA05.A2g(1);
                c2heA05.A01.A0X = false;
                c2heA05.A2e(0.0f);
                c2h9A2N = c2heA05.A2N();
            }
            c26uA01.A2P(c2h9A2N);
            c26uA01.A1s(AnonymousClass277.LEFT, A0G);
            c26t = c26uA01.A00;
        }
        c93994adA05.A2Q(c26t);
        c93994adA05.A2S(enumC34121dP);
        C93974ab c93974ab = c93994adA05.A01;
        c93974ab.A0G = z;
        c93974ab.A02 = iB7P;
        c93974ab.A01 = i;
        c93994adA05.A2R(migColorScheme);
        c93994adA05.A2T(interfaceC36401HRb);
        c93974ab.A09 = interfaceC36401HRb2;
        c93994adA05.A2V(list);
        c93994adA05.A2W(z3);
        c93974ab.A0C = z2;
        c93974ab.A06 = c42271tO;
        c93974ab.A0F = z4;
        return c93994adA05.A2N();
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C93964aa();
    }

    @Override // p000X.AbstractC63432tz
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        if (c52052Sj.A02 == -1786156681) {
            C41681s6 c41681s6 = c52052Sj.A00;
            boolean z = ((C156947Xe) obj).A00;
            AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
            if (anonymousClass260A0I == null) {
                anonymousClass260A0I = c41681s6.A0I();
            }
            C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, -1671105658, ((C93964aa) anonymousClass260A0I.A00()).A00);
            if (eventTrigger != null) {
                C156947Xe c156947Xe = new C156947Xe();
                c156947Xe.A00 = z;
                eventTrigger.A00(c156947Xe, new Object[0]);
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        C52052Sj c52052Sj = this.A02;
        if (c52052Sj != null) {
            c52052Sj.A00 = c41681s6;
            c52052Sj.A01 = this;
            c44501xT.A02(c52052Sj);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C93964aa) abstractC64162vT).A00 = new C57162hE();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A0B, this.A04, Boolean.valueOf(this.A0C), Boolean.valueOf(this.A0D), this.A07, this.A06, this.A03, Integer.valueOf(this.A00), Boolean.valueOf(this.A0E), Boolean.valueOf(this.A0F), this.A09, Integer.valueOf(this.A01), this.A0A, this.A05, this.A08};
    }
}
