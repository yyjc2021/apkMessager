package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.message.threadheader.event.OnThreadHeaderDescriptionFullImpressionEvent;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* renamed from: X.85C, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C85C extends AbstractC63432tz {
    public static final C273418w A0P = C273318u.A00(68011);
    public static final C29T A0Q = C29T.A07;
    public static final EnumC53302Zg A0R = EnumC53302Zg.CIRCULAR;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public float A00;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public float A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C0X0 A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadKey A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C144716pH A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC53302Zg A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC51172Oe A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C4H5 A0B;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC875945w A0C;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC22181AhA A0D;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6Fb A0E;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC21908AcS A0F;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22080AfG A0G;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A0H;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0I;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0J;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0K;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0L;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0M;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0N;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0O;

    public C85C() {
        super("ThreadHeaderMessageComponent");
        this.A00 = 1.0f;
        this.A01 = 120.0f;
        this.A0K = false;
        this.A08 = A0R;
        this.A0M = false;
    }

    @Override // p000X.AbstractC63432tz
    public AbstractC51872Rq A0P(C41681s6 c41681s6) {
        final String strA0O = c41681s6.A0O();
        final C6Fb c6Fb = this.A0E;
        Object obj = new Object(c6Fb, strA0O) { // from class: X.85U
            public final C6Fb A00;
            public final String A01;

            {
                this.A01 = strA0O;
                this.A00 = c6Fb;
            }

            public boolean equals(Object obj2) {
                if (this != obj2) {
                    if (obj2 != null && (obj2 instanceof C85U)) {
                        C85U c85u = (C85U) obj2;
                        if (C24750yX.areEqual(this.A01, c85u.A01)) {
                            C6Fb c6Fb2 = this.A00;
                            C6Fb c6Fb3 = c85u.A00;
                            if (c6Fb2 != null) {
                                if (!c6Fb2.equals(c6Fb3)) {
                                }
                            } else if (c6Fb3 != null) {
                                return false;
                            }
                        }
                    }
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return Arrays.hashCode(new Object[]{this.A01, this.A00, getClass()});
            }
        };
        String[] strArr = (String[]) c41681s6.A0N(obj, strA0O, 0);
        if (strArr == null) {
            C6Fb c6Fb2 = this.A0E;
            C24750yX.A0G(c6Fb2, 0);
            int size = c6Fb2.A08.size() + 1;
            strArr = new String[size];
            for (int i = 0; i < size; i++) {
                strArr[i] = AbstractC10760Rg.A0V("context_item", i);
            }
            c41681s6.A0U(obj, strArr, strA0O, 0);
        }
        EnumC51922Rv enumC51922Rv = EnumC51922Rv.LOCAL;
        C51932Rw c51932RwA01 = AbstractC51872Rq.A01(enumC51922Rv, (String[]) Arrays.copyOf(strArr, strArr.length));
        c51932RwA01.A03(C2IU.A00);
        c51932RwA01.A01(0.0f);
        C51932Rw c51932RwA012 = AbstractC51872Rq.A01(enumC51922Rv, "name", "tile");
        c51932RwA012.A03(C2IU.A08);
        return new C123295rH(c51932RwA01, c51932RwA012);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        switch (c89744Gn.A01) {
            case -1936040174:
                C4AQ c4aq = c89744Gn.A00.A01;
                C6FX c6fx = (C6FX) c89744Gn.A03[0];
                InterfaceC875945w interfaceC875945w = ((C85C) c4aq).A0C;
                C24750yX.A0G(interfaceC875945w, 1);
                C24750yX.A0G(c6fx, 2);
                interfaceC875945w.Cjl(new OnThreadHeaderDescriptionFullImpressionEvent(c6fx));
                return null;
            case -1351902487:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq2 = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                View view = ((C4b5) obj).A00;
                C85C c85c = (C85C) c4aq2;
                InterfaceC21908AcS interfaceC21908AcS = c85c.A0F;
                InterfaceC22181AhA interfaceC22181AhA = c85c.A0D;
                C24750yX.A0G(c41681s6, 0);
                C18P.A1J(interfaceC21908AcS, view);
                if (interfaceC22181AhA != null) {
                    interfaceC22181AhA.Bud(C41681s6.A00(c41681s6), view, interfaceC21908AcS);
                    return null;
                }
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 1548104261:
                String str = (String) c89744Gn.A03[0];
                C24750yX.A0G(str, 1);
                C273418w.A0G(A0P);
                AbstractC18180ln.A0g(str);
                return null;
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0392  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gbA00;
        C49302Fg c49302FgA2N;
        C85G c85g;
        Capabilities capabilities;
        Capabilities capabilities2;
        FbUserSession fbUserSession = this.A05;
        C6Fb c6Fb = this.A0E;
        MigColorScheme migColorScheme = this.A09;
        ImmutableList immutableList = this.A0H;
        EnumC51172Oe enumC51172Oe = this.A0A;
        InterfaceC22080AfG interfaceC22080AfG = this.A0G;
        boolean z = this.A0L;
        boolean z2 = this.A0J;
        ThreadKey threadKey = this.A06;
        InterfaceC875945w interfaceC875945w = this.A0C;
        C0X0 c0x0 = this.A04;
        int i = this.A03;
        boolean z3 = this.A0M;
        C144716pH c144716pH = this.A07;
        String str = this.A0I;
        boolean z4 = this.A0K;
        final float f = this.A00;
        float f2 = this.A01;
        EnumC53302Zg enumC53302Zg = this.A08;
        final String strA0O = c41681s6.A0O();
        final FbUserSession fbUserSession2 = this.A05;
        final C6Fb c6Fb2 = this.A0E;
        final boolean z5 = this.A0N;
        final int i2 = this.A02;
        Object obj = new Object(fbUserSession2, c6Fb2, strA0O, i2, z5) { // from class: X.85E
            public final int A00;
            public final FbUserSession A01;
            public final C6Fb A02;
            public final String A03;
            public final boolean A04;

            {
                this.A03 = strA0O;
                this.A01 = fbUserSession2;
                this.A02 = c6Fb2;
                this.A04 = z5;
                this.A00 = i2;
            }

            public boolean equals(Object obj2) {
                if (this != obj2) {
                    if (obj2 != null && (obj2 instanceof C85E)) {
                        C85E c85e = (C85E) obj2;
                        if (C24750yX.areEqual(this.A03, c85e.A03)) {
                            FbUserSession fbUserSession3 = this.A01;
                            FbUserSession fbUserSession4 = c85e.A01;
                            if (fbUserSession3 != null) {
                                if (fbUserSession3.equals(fbUserSession4)) {
                                }
                            } else if (fbUserSession4 != null) {
                                return false;
                            }
                            C6Fb c6Fb3 = this.A02;
                            C6Fb c6Fb4 = c85e.A02;
                            if (c6Fb3 != null) {
                                if (!c6Fb3.equals(c6Fb4)) {
                                    return false;
                                }
                            } else if (c6Fb4 != null) {
                                return false;
                            }
                            if (this.A04 != c85e.A04 || this.A00 != c85e.A00) {
                                return false;
                            }
                        }
                    }
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return Arrays.hashCode(new Object[]{this.A03, this.A01, this.A02, Boolean.valueOf(this.A04), Integer.valueOf(this.A00), getClass()});
            }
        };
        CharSequence charSequence = (CharSequence) c41681s6.A0N(obj, strA0O, 1);
        CharSequence charSequence2 = charSequence;
        if (charSequence == null) {
            C6Fb c6Fb3 = this.A0E;
            boolean z6 = this.A0N;
            int i3 = this.A02;
            C24750yX.A0G(c6Fb3, 2);
            InterfaceC77103i2 interfaceC77103i2 = (InterfaceC77103i2) C272118f.A01(66287);
            String str2 = c6Fb3.A06;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
            SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
            if (z6) {
                Drawable drawableA0A = AbstractC93754aD.A0O().A0A(EnumC34131dQ.A3u, i3);
                int iA04 = C0CS.A04(C18N.A0F(c41681s6.A0C), AbstractC165607oQ.A03(A0Q));
                drawableA0A.setBounds(0, 0, iA04, iA04);
                SpannableStringBuilder spannableStringBuilderA00 = AbstractC204099mU.A00(drawableA0A, AbstractC10760Rg.A0Z("ThreadHeaderMessageComponentSpec.placeholder ", str2), "ThreadHeaderMessageComponentSpec.placeholder");
                spannableStringBuilder2 = spannableStringBuilder;
                if (spannableStringBuilderA00 != null) {
                    spannableStringBuilder2 = spannableStringBuilderA00;
                }
            }
            interfaceC77103i2.A6A(spannableStringBuilder2);
            c41681s6.A0U(obj, spannableStringBuilder2, strA0O, 1);
            charSequence2 = spannableStringBuilder2;
        }
        C4H5 c4h5 = this.A0B;
        boolean z7 = this.A0O;
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c6Fb, 2);
        C24750yX.A0G(migColorScheme, 3);
        C24750yX.A0G(immutableList, 4);
        C24750yX.A0G(enumC51172Oe, 5);
        C24750yX.A0G(interfaceC22080AfG, 6);
        C24750yX.A0G(threadKey, 9);
        C24750yX.A0G(interfaceC875945w, 10);
        C24750yX.A0G(enumC53302Zg, 19);
        C271918d c271918d = new C271918d(101105);
        InterfaceC78183kB interfaceC78183kBBJA = interfaceC22080AfG.BJA(fbUserSession, enumC51172Oe, str, immutableList, i);
        List list = c6Fb.A08;
        C29V c29v = z7 ? C29V.A0A : C29V.A09;
        C29V c29v2 = z7 ? C29V.A0D : C29V.A0B;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C1GE c1ge = C1GE.A03;
        c26uA01.A1a(c41681s6.A06(c1ge, C85C.class, "ThreadHeaderMessageComponent", null, -1351902487));
        C28u c28u = C28u.CENTER;
        c26uA01.A2R(c28u);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
        EnumC45451zD enumC45451zD = EnumC45451zD.A06;
        c26uA01.A1t(anonymousClass277, enumC45451zD.A00());
        c26uA01.A1t(AnonymousClass277.TOP, enumC45451zD.A00());
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.BOTTOM;
        c26uA01.A1t(anonymousClass2772, z2 ? EnumC45451zD.A05.A00() : enumC45451zD.A00());
        c26uA01.A0Y(1.0f);
        if (z4) {
            float f3 = f;
            if (f == 0.0f) {
                f3 = 1.0f;
            }
            C2GO c2goA00 = C2GL.A00(c41681s6);
            c2goA00.A2P(new C1H4(f) { // from class: X.9Ma
                public final float A00;

                {
                    this.A00 = f;
                }

                @Override // p000X.C1H4
                public C1GB render(C479229a c479229a) {
                    boolean zA1b = AbstractC93734aB.A1b(c479229a);
                    return C2H5.A0q(c479229a.A06, C61672qw.A00(C61672qw.A00(AbstractC93754aD.A0S(C0RG.A00, 100.0f, zA1b ? 1 : 0), C0RG.A01, 100.0f, zA1b ? 1 : 0), C0RG.A0Y, this.A00, 1));
                }
            });
            c2goA00.A0p(f2);
            c2goA00.A0a(f2 / f3);
            c1gbA00 = c2goA00.A2N();
        } else {
            c1gbA00 = AbstractC26459Cdt.A00(fbUserSession, c41681s6, threadKey, migColorScheme, interfaceC78183kBBJA, immutableList);
        }
        c26uA01.A2P(c1gbA00);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A2R(c28u);
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2v(false);
        c2heA05.A0n(0.5f);
        c2heA05.A2o(A0Q);
        c2heA05.A2n(c29v);
        c2heA05.A2p(migColorScheme);
        c2heA05.A2g(2);
        c2heA05.A2q(charSequence2);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        c2heA05.A2O(alignment);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A09;
        c2heA05.A1s(anonymousClass2772, enumC45451zD2.A00());
        c2heA05.A2C("name");
        anonymousClass273A01.A2P(c2heA05.A2N());
        C0M4 c0m4 = A0P.A00;
        c0m4.get();
        if (z || immutableList.size() != 1 || (capabilities2 = ((C5W0) immutableList.get(0)).A04) == null || !capabilities2.A00(23)) {
            c49302FgA2N = null;
        } else {
            C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
            c49312FhA05.A2S(((C45761zk) C272118f.A01(16710)).A0A(EnumC34131dQ.A0x, migColorScheme.BMz()));
            c49312FhA05.A0a(24.0f);
            c49312FhA05.A0p(24.0f);
            c49302FgA2N = c49312FhA05.A2N();
        }
        anonymousClass273A01.A2P(c49302FgA2N);
        c26uA01.A2P(anonymousClass273A01.A00);
        c0m4.get();
        if (!z && immutableList.size() == 1 && (capabilities = ((C5W0) immutableList.get(0)).A04) != null && capabilities.A00(23) && C18N.A1X(C1CO.A08(), 36322581372619901L)) {
            AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A012.A2R(c28u);
            C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
            c2heA0o.A0n(0.5f);
            c2heA0o.A2b();
            c2heA0o.A2n(C29V.A07);
            c2heA0o.A2p(migColorScheme);
            c2heA0o.A2g(1);
            c2heA0o.A2q(((C85F) c0m4.get()).A00(C41681s6.A00(c41681s6), fbUserSession, ((C5W0) immutableList.get(0)).A06, migColorScheme.AwF()));
            c2heA0o.A2Q();
            AbstractC165617oR.A1J(c2heA0o, enumC45451zD2, anonymousClass2772);
            c2heA0o.A2C("verified_label");
            c2heA0o.A1l(c41681s6.A0G(C85C.class, "ThreadHeaderMessageComponent", new Object[]{((C5W0) immutableList.get(0)).A06}, 1548104261));
            anonymousClass273A012.A2P(c2heA0o.A2N());
            AbstractC165607oQ.A1K(c26uA01, anonymousClass273A012);
        }
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            C6FX c6fx = (C6FX) list.get(i4);
            CharSequence charSequenceA00 = c6fx.A02;
            if (c6fx.A04 == null) {
                C2HE c2heA052 = C2H9.A05(c41681s6, 0);
                c2heA052.A2v(c6fx.A00 == (C0RG.A01.intValue() == 0 ? 1 : 0));
                c2heA052.A2o(C29T.A02);
                Integer num = c6fx.A03;
                c2heA052.A2g(num == null ? num.intValue() : 4);
                c2heA052.A2p(migColorScheme);
                C29V c29v3 = c29v2;
                if (c6fx.A00 == (C0RG.A00.intValue() == 0 ? 1 : 0)) {
                    c29v3 = c29v;
                }
                c2heA052.A2n(c29v3);
                c2heA052.A2q(charSequenceA00);
                c2heA052.A2O(alignment);
                c2heA052.A2C(AbstractC10760Rg.A0V("context_item", i4));
                c2heA052.A1d(c41681s6.A06(c1ge, C85C.class, "ThreadHeaderMessageComponent", new Object[]{c6fx}, -1936040174));
                c26uA01.A2O(c2heA052);
            } else if (c0x0 != null) {
                String string = c6fx.A02.toString();
                EFW efw = (EFW) c271918d.get();
                Context contextA00 = C41681s6.A00(c41681s6);
                AbstractC30254EFd abstractC30254EFdA01 = efw.A01(contextA00, new A7x(2, c41681s6, fbUserSession, c0x0, c6fx), migColorScheme, C0RG.A00);
                C0DK c0dkA0H = AbstractC165637oT.A0H(contextA00);
                AbstractC165617oR.A15(c0dkA0H, string, abstractC30254EFdA01, 33);
                charSequenceA00 = c0dkA0H.A00();
                C2HE c2heA0522 = C2H9.A05(c41681s6, 0);
                c2heA0522.A2v(c6fx.A00 == (C0RG.A01.intValue() == 0 ? 1 : 0));
                c2heA0522.A2o(C29T.A02);
                Integer num2 = c6fx.A03;
                c2heA0522.A2g(num2 == null ? num2.intValue() : 4);
                c2heA0522.A2p(migColorScheme);
                C29V c29v32 = c29v2;
                if (c6fx.A00 == (C0RG.A00.intValue() == 0 ? 1 : 0)) {
                }
                c2heA0522.A2n(c29v32);
                c2heA0522.A2q(charSequenceA00);
                c2heA0522.A2O(alignment);
                c2heA0522.A2C(AbstractC10760Rg.A0V("context_item", i4));
                c2heA0522.A1d(c41681s6.A06(c1ge, C85C.class, "ThreadHeaderMessageComponent", new Object[]{c6fx}, -1936040174));
                c26uA01.A2O(c2heA0522);
            }
        }
        List list2 = c6Fb.A07;
        if (list2.isEmpty() || c144716pH == null || z3) {
            c85g = null;
        } else {
            C85H c85h = new C85H(c41681s6, new C85G());
            c85g = c85h.A01;
            c85g.A01 = fbUserSession;
            BitSet bitSet = c85h.A02;
            bitSet.set(4);
            c85g.A08 = list2;
            bitSet.set(1);
            c85g.A04 = migColorScheme;
            bitSet.set(2);
            c85g.A03 = c144716pH;
            bitSet.set(0);
            c85g.A07 = c6Fb;
            bitSet.set(5);
            c85g.A02 = threadKey;
            bitSet.set(6);
            c85g.A00 = i;
            c85g.A06 = interfaceC875945w;
            bitSet.set(3);
            c85g.A05 = c4h5;
            AbstractC88894Cm.A05(bitSet, c85h.A03, 7);
            if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                c85h.A0D();
            }
        }
        c26uA01.A2P(c85g);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A07, this.A0B, this.A09, Boolean.valueOf(this.A0J), Float.valueOf(this.A00), Float.valueOf(this.A01), this.A0C, this.A05, this.A04, Integer.valueOf(this.A02), Boolean.valueOf(this.A0K), Boolean.valueOf(this.A0L), this.A0E, this.A0D, this.A08, this.A0F, Boolean.valueOf(this.A0M), Boolean.valueOf(this.A0N), this.A0I, this.A06, this.A0H, this.A0G, Integer.valueOf(this.A03), this.A0A, Boolean.valueOf(this.A0O)};
    }
}
