package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.emoji.model.BasicEmoji;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.BxB */
/* loaded from: classes6.dex */
public final class C25473BxB extends AbstractC63432tz {
    public static final int A0B;
    public static final int A0C;
    public static final int A0D;
    public static final int A0E;
    public static final EnumC680338f A0F;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C27533Cwp A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CJO A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC680338f A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadCustomization A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadThemeInfo A06;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableMap A08;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A09;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0A;

    static {
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        A0E = enumC45451zD.A00();
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A05;
        A0C = enumC45451zD2.A00();
        A0D = enumC45451zD2.A00();
        A0B = enumC45451zD.A00();
        A0F = EnumC680338f.A03;
    }

    public C25473BxB() {
        super("ThreadCustomizationPickerComponent");
        this.A03 = A0F;
    }

    public static final int A05(C41681s6 c41681s6, int i, int i2, boolean z) {
        int i3 = (int) (AbstractC22356AkH.A0D().heightPixels * 0.75d);
        int size = View.MeasureSpec.getSize(i);
        Context context = c41681s6.A0C;
        if (AbstractC22358AkJ.A04(context) == 1 && !z) {
            size = Math.min(i3, size);
        }
        return ((size - (C0CS.A00(context, A0E) * 2)) - (C0CS.A00(context, A0C) * (z ? 1 : 2))) - i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:266:0x0337  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        C1GB c1gbA0X;
        C2H9 c2h9A2N;
        C1GB c1gb;
        int i3;
        ThreadThemeInfo threadThemeInfo;
        ThreadThemeInfo threadThemeInfo2;
        C1GB c1gbA2N;
        C1GB c1gbA0g;
        ThreadCustomization threadCustomization = this.A04;
        ThreadThemeInfo threadThemeInfo3 = this.A06;
        ImmutableMap immutableMap = this.A08;
        boolean z = this.A09;
        CJO cjo = this.A02;
        C27533Cwp c27533Cwp = this.A01;
        MigColorScheme migColorScheme = this.A05;
        ImmutableList immutableList = this.A07;
        FbUserSession fbUserSession = this.A00;
        boolean z2 = this.A0A;
        EnumC680338f enumC680338f = this.A03;
        C18O.A1N(c41681s6, 0, immutableMap);
        AbstractC22362AkN.A1U(cjo, c27533Cwp, migColorScheme);
        AbstractC165617oR.A1V(immutableList, 10, fbUserSession);
        C24750yX.A0G(enumC680338f, 13);
        C866741p c866741p = (C866741p) AbstractC272018e.A05(67388);
        D8J d8j = (D8J) AbstractC272018e.A05(82516);
        AbstractC272018e.A05(82592);
        InterfaceC77103i2 interfaceC77103i2A0x = AbstractC165627oS.A0x();
        if (z2) {
            C93934aX c93934aXA05 = C93914aV.A05(c41681s6);
            c93934aXA05.A2c(true);
            c93934aXA05.A2T(migColorScheme);
            c93934aXA05.A2S(2132021259);
            C28261DSh.A03(c93934aXA05, c27533Cwp, 77);
            c93934aXA05.A2a(false);
            c93934aXA05.A2Z(false);
            c1gbA0X = c93934aXA05.A2N();
        } else {
            AnonymousClass273 anonymousClass273A0S = AbstractC22353AkE.A0S(c41681s6);
            C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
            AbstractC22356AkH.A1O(c2heA0o, 2132030953);
            c2heA0o.A2p(migColorScheme);
            AbstractC165617oR.A1E(c2heA0o, EnumC45451zD.A03);
            c2heA0o.A0K();
            AbstractC22355AkG.A1O(anonymousClass273A0S, c2heA0o);
            C195349Jh c195349JhA05 = C196989Pr.A05(c41681s6);
            c195349JhA05.A0L();
            c195349JhA05.A2P(migColorScheme);
            c195349JhA05.A2H(true);
            AbstractC22354AkF.A1H(c195349JhA05, c41681s6, C25473BxB.class, "ThreadCustomizationPickerComponent", -334106531);
            c195349JhA05.A17(2132021277);
            anonymousClass273A0S.A2P(c195349JhA05.A2N());
            anonymousClass273A0S.A0T();
            anonymousClass273A0S.A2U();
            anonymousClass273A0S.A0x(A0D);
            anonymousClass273A0S.A10(A0B);
            c1gbA0X = anonymousClass273A0S.A00;
        }
        C2H9 c2h9A00 = null;
        if (enumC680338f == EnumC680338f.A03 && z && threadThemeInfo3 != null) {
            int i4 = AbstractC26699Ci7.A00;
            String strA0u = AbstractC165617oR.A0u(c41681s6, threadThemeInfo3.A0f, 2132021284);
            C2HE c2heA0o2 = AbstractC165607oQ.A0o(c41681s6, false);
            AbstractC165627oS.A1O(c2heA0o2, strA0u);
            c2heA0o2.A2p(migColorScheme);
            c2heA0o2.A0r(30.0f);
            c2heA0o2.A0u(AbstractC26699Ci7.A00);
            c2h9A2N = c2heA0o2.A2N();
        } else {
            c2h9A2N = null;
        }
        if (C18N.A1X(C1CO.A08(), 36319793940020910L)) {
            int i5 = AbstractC26699Ci7.A00;
            c2h9A00 = AbstractC27672Czh.A00(c41681s6, migColorScheme, AbstractC22352AkD.A0h(C41681s6.A00(c41681s6), DFI.A01(c41681s6, c27533Cwp, 22), migColorScheme, AbstractC165627oS.A0p()));
        }
        if (c2h9A2N == null && c2h9A00 == null) {
            c1gb = c1gbA0X;
        } else {
            C26u c26uA00 = C26D.A00(c41681s6);
            c1gb = c1gbA0X;
            c26uA00.A2P(c1gbA0X);
            c26uA00.A2P(c2h9A2N);
            c1gbA0X = AbstractC165607oQ.A0X(c26uA00, c2h9A00);
        }
        if (c1gbA0X == null) {
            i3 = 0;
        } else {
            C44301x5 c44301x5 = new C44301x5();
            AbstractC22360AkL.A1E(c1gbA0X, c41681s6, c44301x5, 0);
            i3 = c44301x5.A00;
        }
        boolean zA1W = C18O.A1W(C273418w.A0D(c866741p.A01), C02P.A0Q);
        int size = View.MeasureSpec.getSize(i);
        if (size <= 0) {
            size = (int) (AbstractC22356AkH.A0D().widthPixels * (AbstractC22358AkJ.A04(c41681s6.A0C) == 2 ? 0.7d : 1.0d));
            C18960nH.A0G("ThreadCustomizationPickerComponentSpec", "Width calculated is 0. Fallback to screen width percentage.");
        }
        Context contextA00 = C41681s6.A00(c41681s6);
        float f = A0C;
        int iA00 = size - (C0CS.A00(contextA00, f) * 2);
        int iMin = !zA1W ? Math.min(A05(c41681s6, i2, i3, false), C0CS.A00(contextA00, 66.0f) * 4) : A05(c41681s6, i2, i3, z2);
        int iMax = Math.max(1, (iA00 - (C0CS.A00(contextA00, AbstractC26639Ch8.A00) * 2)) / C0CS.A00(contextA00, 66.0f));
        int i6 = iA00 / iMax;
        int iOrdinal = enumC680338f.ordinal();
        if (iOrdinal == 0) {
            if (z2) {
                iMax = 3;
            }
            int i7 = AbstractC26699Ci7.A00;
            int iOrdinal2 = cjo.ordinal();
            if (iOrdinal2 != 1) {
                AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
                anonymousClass273A00.A19(iMin);
                if (iOrdinal2 != 0) {
                    anonymousClass273A00.A2V();
                    C2HE c2heA0o3 = AbstractC165607oQ.A0o(c41681s6, false);
                    c2heA0o3.A0G();
                    AbstractC22358AkJ.A1P(c2heA0o3, c41681s6.A0P(2132023212));
                    c1gbA0g = AbstractC22353AkE.A0g(migColorScheme, c2heA0o3);
                } else {
                    anonymousClass273A00.A2V();
                    C57702iD c57702iDA05 = C57692iC.A05(c41681s6);
                    c57702iDA05.A0G();
                    AbstractC22356AkH.A1E(c57702iDA05);
                    c57702iDA05.A0D();
                    c1gbA0g = c57702iDA05.A01;
                }
                c1gbA2N = AbstractC22352AkD.A0S(c1gbA0g, anonymousClass273A00);
            } else {
                boolean zA01 = ((C131156Fa) C272118f.A01(66149)).A01();
                ImmutableList.Builder builder = ImmutableList.builder();
                ImmutableList.Builder builder2 = ImmutableList.builder();
                C4GG c4ggA0e = C18N.A0e(immutableList);
                while (true) {
                    threadThemeInfo = null;
                    if (!c4ggA0e.hasNext()) {
                        threadThemeInfo2 = null;
                        break;
                    }
                    threadThemeInfo2 = (ThreadThemeInfo) c4ggA0e.next();
                    if ("AI_GENERATED_THEME".equals(threadThemeInfo2.BLV())) {
                        break;
                    }
                }
                if (z2 && threadThemeInfo3 != null) {
                    long j = threadThemeInfo3.A0S;
                    if (j != 1445431836365195L && j != -1 && !z) {
                        C4GG c4ggA0e2 = C18N.A0e(immutableList);
                        while (true) {
                            if (!c4ggA0e2.hasNext()) {
                                break;
                            }
                            ThreadThemeInfo threadThemeInfo4 = (ThreadThemeInfo) c4ggA0e2.next();
                            if (threadThemeInfo4.A0S == j) {
                                if (!"AI_GENERATED_THEME".equals(threadThemeInfo4.BLV())) {
                                    threadThemeInfo = threadThemeInfo4;
                                }
                            }
                        }
                    }
                }
                if (zA01) {
                    if (threadThemeInfo2 != null) {
                        builder.add((Object) threadThemeInfo2);
                    }
                    if (threadThemeInfo != null) {
                        builder.add((Object) threadThemeInfo);
                    }
                } else {
                    if (threadThemeInfo != null) {
                        builder.add((Object) threadThemeInfo);
                    }
                    if (threadThemeInfo2 != null) {
                        builder.add((Object) threadThemeInfo2);
                    }
                }
                C4GG c4ggA0e3 = C18N.A0e(immutableList);
                while (c4ggA0e3.hasNext()) {
                    ThreadThemeInfo threadThemeInfo5 = (ThreadThemeInfo) c4ggA0e3.next();
                    if (z2 && threadThemeInfo3 != null) {
                        long j2 = threadThemeInfo5.A0S;
                        if (j2 == threadThemeInfo3.A0S || j2 == 1445431836365195L || j2 == -1 || "AI_GENERATED_THEME".equals(threadThemeInfo5.BLV())) {
                        }
                    }
                    if ("COLOR_GRADIENT".equals(threadThemeInfo5.BLV())) {
                        builder2.add((Object) threadThemeInfo5);
                    } else {
                        builder.add((Object) threadThemeInfo5);
                    }
                }
                ImmutableList immutableListBuild = builder.build();
                ImmutableList immutableListBuild2 = builder2.build();
                if (!immutableListBuild.isEmpty()) {
                    boolean z3 = immutableListBuild2.isEmpty() ? false : true;
                    AbstractC22352AkD.A1I(c41681s6);
                    C25596BzA c25596BzA = new C25596BzA();
                    c25596BzA.A07 = immutableListBuild;
                    c25596BzA.A06 = immutableListBuild2;
                    c25596BzA.A04 = migColorScheme;
                    c25596BzA.A00 = i6;
                    c25596BzA.A01 = iMax;
                    c25596BzA.A05 = threadThemeInfo3;
                    c25596BzA.A08 = immutableMap;
                    c25596BzA.A03 = c27533Cwp;
                    c25596BzA.A0C = z3;
                    c25596BzA.A0B = z2;
                    boolean z4 = false;
                    if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
                        Iterator<E> it = immutableList.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            if ("AI_GENERATED_THEME".equals(((ThreadThemeInfo) it.next()).BLV())) {
                                z4 = true;
                                break;
                            }
                        }
                    }
                    c25596BzA.A09 = z4;
                    c25596BzA.A0A = zA01;
                    c25596BzA.A02 = fbUserSession;
                    C59F c59f = new C59F();
                    c59f.A02 = 1;
                    c59f.A01 = iMax;
                    C59H c59hACS = c59f.ACS();
                    C2Sd c2SdA05 = C2SV.A05(c41681s6);
                    c2SdA05.A2Y(c59hACS);
                    c2SdA05.A29(AbstractC10760Rg.A0V("cols:", iMax));
                    c2SdA05.A2W(c25596BzA);
                    c2SdA05.A2a(true);
                    c2SdA05.A01.A03 = 2;
                    c2SdA05.A19(iMin);
                    c2SdA05.A0T();
                    c1gbA2N = c2SdA05.A2N();
                    if (threadThemeInfo3 != null && z) {
                        C26u c26uA002 = C26D.A00(c41681s6);
                        String strA0u2 = AbstractC165617oR.A0u(c41681s6, threadThemeInfo3.A0f, 2132021284);
                        C2HE c2heA0o4 = AbstractC165607oQ.A0o(c41681s6, false);
                        AbstractC165627oS.A1O(c2heA0o4, strA0u2);
                        c2heA0o4.A2p(migColorScheme);
                        c2heA0o4.A0r(30.0f);
                        c2heA0o4.A0u(AbstractC26699Ci7.A00);
                        c26uA002.A2P(c2heA0o4.A2N());
                        c1gbA2N = AbstractC165607oQ.A0X(c26uA002, c1gbA2N);
                    }
                }
            }
        } else {
            if (iOrdinal != 1) {
                throw AnonymousClass001.A0L("Unsupported picker tab");
            }
            ImmutableCollection immutableCollection = (ImmutableCollection) C18N.A0q(d8j.A00);
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            C4GG c4ggA0e4 = C18N.A0e(immutableCollection);
            while (c4ggA0e4.hasNext()) {
                BasicEmoji basicEmojiA03 = C2IP.A03((C2IP) interfaceC77103i2A0x, AnonymousClass001.A0h(c4ggA0e4));
                if (basicEmojiA03 != null) {
                    builderA0x.add((Object) basicEmojiA03);
                }
            }
            ImmutableList immutableListA01 = C1C4.A01(builderA0x);
            AbstractC22352AkD.A1I(c41681s6);
            C25619BzX c25619BzX = new C25619BzX();
            c25619BzX.A01 = fbUserSession;
            c25619BzX.A00 = i6;
            c25619BzX.A03 = threadCustomization;
            c25619BzX.A05 = threadThemeInfo3;
            c25619BzX.A04 = migColorScheme;
            c25619BzX.A06 = immutableListA01;
            c25619BzX.A02 = c27533Cwp;
            C59F c59f2 = new C59F();
            c59f2.A02 = 1;
            c59f2.A01 = iMax;
            C59H c59hACS2 = c59f2.ACS();
            C2Sd c2SdA052 = C2SV.A05(c41681s6);
            c2SdA052.A2Y(c59hACS2);
            c2SdA052.A2W(c25619BzX);
            c2SdA052.A2a(true);
            c2SdA052.A01.A03 = 2;
            c2SdA052.A19(iMin);
            c2SdA052.A0T();
            c1gbA2N = c2SdA052.A2N();
        }
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        C26u c26uA0W = AbstractC165607oQ.A0W(c1gb, c41681s6);
        c26uA0W.A2P(c2h9A00);
        c26uA0W.A2P(c1gbA2N);
        c26uA0W.A1Q(AbstractC22357AkI.A0D(contextA00, 18.0f, migColorScheme.AlR()));
        c26uA0W.A11(A0E);
        c26uA0W.A1s(z2 ? AnonymousClass277.BOTTOM : AnonymousClass277.ALL, f);
        c26uA0W.A0T();
        AbstractC22352AkD.A1H(c26uA0W, anonymousClass273A01);
        return anonymousClass273A01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == -334106531) {
            C27533Cwp c27533Cwp = ((C25473BxB) c89744Gn.A00.A01).A01;
            C24750yX.A0G(c27533Cwp, 1);
            C27596CyH c27596CyH = c27533Cwp.A00.A09;
            if (c27596CyH != null) {
                c27596CyH.A02.A10();
            }
        }
        return null;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A07, this.A05, this.A02, this.A00, C18N.A0g(), Boolean.valueOf(this.A09), Boolean.valueOf(this.A0A), this.A01, this.A03, this.A08, this.A04, this.A06};
    }
}
