package p000X;

import android.content.Context;
import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.google.common.base.Function;
import com.google.common.base.Predicates;
import com.google.common.collect.ImmutableList;
import java.lang.ref.WeakReference;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.88Y */
/* loaded from: classes5.dex */
public final class C88Y extends AbstractC63432tz {
    public static final C6I4 A0X = C6I4.A05;

    @Comparable(type = 0)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public float A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CallerContext A05;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C6I4 A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6I3 A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public PlayerOrigin A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C167227rv A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC22177Ah5 A0B;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC188128tk A0C;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC162837jT A0D;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC22232AiA A0E;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6J9 A0F;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C6IC A0G;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AbstractC1521779z A0H;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C188658uq A0I;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ImmutableList A0J;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Long A0K;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0L;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public List A0M;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "scheduledRunnable")
    public List A0N;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0O;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0P;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0Q;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0R;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0S;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0T;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0U;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0V;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0W;

    public C88Y() {
        super("GrootComponent");
        this.A07 = A0X;
        this.A0P = true;
        this.A0N = Collections.emptyList();
        this.A0R = true;
    }

    public static C88Z A05(C41681s6 c41681s6) {
        return new C88Z(c41681s6, new C88Y());
    }

    @Override // p000X.AbstractC63432tz
    public void A0T(C41681s6 c41681s6) {
        boolean zAcD;
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C1734588a c1734588a = (C1734588a) anonymousClass260A0I.A00();
        C6IC c6ic = c1734588a.A04;
        C186198pb c186198pb = c1734588a.A05;
        if (c6ic != null) {
            C189168vh c189168vh = (C189168vh) C272118f.A01(114768);
            if (c189168vh.A01) {
                zAcD = c189168vh.A00;
            } else {
                zAcD = ((MobileConfigUnsafeContext) c189168vh.A02).AcD(C1DO.A09, 36314433819124162L);
                c189168vh.A00 = zAcD;
                c189168vh.A01 = true;
            }
            if (zAcD) {
                c6ic.Cm7(c186198pb);
            }
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0U(C41681s6 c41681s6) {
        boolean zA1V;
        C1734588a c1734588a = (C1734588a) C1GB.A01(c41681s6).A00();
        C167227rv c167227rv = this.A0A;
        C6IC c6ic = c1734588a.A04;
        C167227rv c167227rv2 = c1734588a.A02;
        C186198pb c186198pb = c1734588a.A05;
        C24750yX.A0G(c167227rv2, 3);
        if (c6ic != null) {
            C189168vh c189168vh = (C189168vh) C272118f.A01(114768);
            if (c189168vh.A01) {
                zA1V = c189168vh.A00;
            } else {
                zA1V = C18N.A1V(C1DO.A09, c189168vh.A02, 36314433819124162L);
                c189168vh.A00 = zA1V;
                c189168vh.A01 = true;
            }
            if (zA1V) {
                c6ic.A0B(c186198pb);
            }
        }
        if (C24750yX.areEqual(c167227rv, c167227rv2)) {
            return;
        }
        c167227rv2.A0L = null;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0a() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0c() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        c45111yWA00.A03(C53582a8.class, new C53582a8(900907473652242L));
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C41681s6 c41681s6 = c89744Gn.A00.A00;
            Exception exc = ((C92444Ty) obj).A01;
            boolean z = ((C1734588a) C1GB.A01(c41681s6).A00()).A0B;
            C24750yX.A0G(c41681s6, 0);
            C0NX c0nxA0X = C18P.A0X();
            C0NH c0nhA0O = C18P.A0O();
            if (!z) {
                if (exc == null) {
                    throw AnonymousClass001.A0L("Required value was null.");
                }
                C89744Gn c89744GnA05 = c41681s6.A05();
                C868242e c868242e = new C868242e();
                c868242e.original = exc;
                c868242e.lastHandler = c89744GnA05;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                throw c868242e;
            }
            for (Throwable cause = exc; cause != null; cause = cause.getCause()) {
                cause.getCause();
            }
            c0nhA0O.CqN(EnumC16870jG.FAIL_FUNCTIONAL, "groot_component_litho_error", "Error in GrootComponentSpec or its child components", exc);
            AbstractC93754aD.A1H(c0nxA0X, "groot_component_litho_error", exc, 817894787);
            if (c41681s6.A02 != null) {
                c41681s6.A0S(new C52122Sr(new Object[]{exc}, 2), "updateState:GrootComponent.updateError");
            }
        } else if (i == 795318045) {
            throw AnonymousClass001.A0R("state");
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v6, types: [X.89I] */
    /* JADX WARN: Type inference failed for: r14v9, types: [X.1GB] */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C8u2 c8u2;
        C26T c26t;
        C26T c26tA2N;
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C1734588a c1734588a = (C1734588a) anonymousClass260A0I.A00();
        AbstractC188128tk abstractC188128tk = this.A0C;
        C6I3 c6i3 = this.A08;
        C6J9 c6j9A01 = this.A0F;
        float f = this.A00;
        boolean z = this.A0S;
        C6I4 c6i4 = this.A07;
        ImmutableList immutableList = this.A0J;
        boolean z2 = this.A0O;
        int i = this.A02;
        InterfaceC22232AiA interfaceC22232AiA = this.A0E;
        AbstractC1521779z abstractC1521779z = this.A0H;
        List list = this.A0M;
        int i2 = this.A01;
        boolean z3 = this.A0P;
        List list2 = this.A0N;
        boolean z4 = this.A0R;
        boolean z5 = this.A0V;
        InterfaceC162837jT interfaceC162837jT = this.A0D;
        boolean z6 = this.A0W;
        InterfaceC22177Ah5 interfaceC22177Ah5 = this.A0B;
        boolean z7 = this.A0Q;
        int i3 = this.A03;
        boolean z8 = this.A0U;
        boolean z9 = this.A0T;
        C188658uq c188658uq = this.A0I;
        String str = this.A0L;
        Long l = this.A0K;
        c41681s6.A0L(C89E.class);
        C88b c88b = c1734588a.A03;
        C89D c89d = c1734588a.A08;
        C167227rv c167227rv = c1734588a.A02;
        boolean z10 = c1734588a.A0C;
        C167327sI c167327sI = c1734588a.A00;
        C89A c89a = c1734588a.A01;
        C89C c89c = c1734588a.A07;
        C6IC c6ic = c1734588a.A04;
        AnonymousClass899 anonymousClass899 = c1734588a.A06;
        Exception exc = c1734588a.A09;
        C24750yX.A0G(c6j9A01, 3);
        C24750yX.A0G(c88b, 65);
        C24750yX.A0G(c89d, 66);
        C24750yX.A0G(c167227rv, 67);
        C24750yX.A0G(c167327sI, 69);
        C24750yX.A0G(c89a, 70);
        C24750yX.A0G(c89c, 71);
        C24750yX.A0G(c6ic, 72);
        C24750yX.A0G(anonymousClass899, 74);
        C271818c c271818c = new C271818c(66689);
        C271818c c271818c2 = new C271818c(66885);
        if (exc != null) {
            C26u c26uA01 = C26D.A01(c41681s6, null, 0);
            c26uA01.A0Z(0.0f);
            c26uA01.A2Q(C28u.FLEX_START);
            return c26uA01.A00;
        }
        if (!c89d.A00.isEmpty()) {
            C6J8 c6j8 = new C6J8(c6j9A01.A01);
            c6j8.A03(c6j9A01);
            c6j8.A04(c89d, AbstractC36434HSp.A00(238));
            c6j9A01 = c6j8.A01();
        }
        VideoPlayerParams videoPlayerParams = c6j9A01.A03;
        if (!videoPlayerParams.A2C) {
            C6J1 c6j1 = new C6J1();
            c6j1.A00(videoPlayerParams);
            c6j1.A2C = true;
            C6J8 c6j82 = new C6J8(c6j9A01.A01);
            c6j82.A03(c6j9A01);
            c6j82.A02 = new VideoPlayerParams(c6j1);
            c6j9A01 = c6j82.A01();
        }
        if (list2 != null) {
            int size = list2.size();
            for (int i4 = 0; i4 < size; i4++) {
                AbstractRunnableC21667AVn abstractRunnableC21667AVn = (AbstractRunnableC21667AVn) list2.get(i4);
                if (abstractRunnableC21667AVn != null) {
                    c167327sI.A1N(abstractRunnableC21667AVn);
                }
            }
        }
        c6ic.Cm7(abstractC1521779z);
        if (immutableList != null) {
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                c6ic.Cm7((AbstractC1521779z) c4ggA0e.next());
            }
        }
        C131276Fw c131276Fw = (C131276Fw) c271818c2.get();
        VideoPlayerParams videoPlayerParams2 = c6j9A01.A03;
        PlayerOrigin playerOrigin = c88b.A00;
        C6I4 c6i42 = c6i4 == null ? C6I4.A05 : c6i4;
        c167227rv.A0H = playerOrigin;
        c167227rv.A04 = new WeakReference(c167327sI);
        c167227rv.A0L = c6j9A01;
        c167227rv.A02 = c131276Fw.A02;
        c167227rv.A0I = videoPlayerParams2;
        c167227rv.A05 = new WeakReference(interfaceC162837jT);
        c167227rv.A0E = c6i42;
        c167227rv.A0F = c6i3;
        c167227rv.A0V = new WeakReference(null);
        c167227rv.A0d = z3;
        c167227rv.A0e = z4;
        c167227rv.A0f = z8;
        c167227rv.A0D.remove(C89744Gn.class);
        String str2 = c88b.A02;
        if (str2 == null) {
            C82N c82n = c88b.A01;
            str2 = c82n != null ? c82n.A04 : null;
        }
        if (list == null) {
            c8u2 = null;
        } else {
            HUa hUa = new HUa();
            hUa.A00(c6ic);
            c8u2 = new C8u2(c41681s6, new HUc());
            FbUserSession fbUserSession = c6j9A01.A01;
            HUc hUc = c8u2.A01;
            hUc.A00 = fbUserSession;
            BitSet bitSet = c8u2.A02;
            bitSet.set(1);
            c8u2.A0Y(1.0f);
            hUc.A0A = "inline";
            bitSet.set(2);
            hUc.A0D = list;
            bitSet.set(5);
            hUc.A04 = c6j9A01;
            bitSet.set(6);
            hUc.A06 = anonymousClass899;
            bitSet.set(7);
            hUc.A05 = hUa;
            bitSet.set(0);
            hUc.A01 = c6i3 == null ? C6I3.A0F : c6i3;
            bitSet.set(4);
            hUc.A02 = playerOrigin;
            bitSet.set(3);
            hUc.A0C = str2;
            hUc.A03 = c167227rv;
            bitSet.set(8);
            hUc.A0E = z;
            hUc.A07 = c188658uq;
            hUc.A0B = str;
            hUc.A09 = l;
        }
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        c26uA012.A0Z(0.0f);
        c26uA012.A0Y(1.0f);
        c26uA012.A2Q(C28u.FLEX_START);
        if (z10 || ((Boolean) c89d.A00(C89F.A09)).booleanValue()) {
            C26u c26uA013 = C26D.A01(c41681s6, null, 0);
            c26uA013.A0K();
            c26uA013.A0Z(0.0f);
            c26uA013.A0V(f);
            c26t = c26uA013.A00;
        } else {
            C24750yX.A0B(c6j9A01.A01);
            if (c6i4 == null) {
                c6i4 = C6I4.A05;
            }
            if (z6) {
                C9JE c9jeA05 = C9Q8.A05(c41681s6);
                C9Q8 c9q8 = c9jeA05.A01;
                c9q8.A0F = str2;
                c9q8.A0B = c6j9A01;
                BitSet bitSet2 = c9jeA05.A02;
                bitSet2.set(6);
                c9q8.A05 = c167327sI;
                bitSet2.set(2);
                c9q8.A03 = c6i3;
                c9q8.A0C = c6ic;
                bitSet2.set(5);
                c9q8.A06 = c89a;
                bitSet2.set(3);
                c9q8.A08 = abstractC188128tk;
                c9q8.A0A = interfaceC22232AiA;
                c9q8.A04 = playerOrigin;
                bitSet2.set(4);
                c9q8.A0J = z5;
                c9q8.A02 = c6i4;
                bitSet2.set(0);
                c9q8.A00 = f;
                bitSet2.set(7);
                c9q8.A01 = i2;
                c9q8.A09 = interfaceC162837jT;
                c9q8.A07 = c167227rv;
                bitSet2.set(1);
                c9q8.A0E = immutableList;
                c9q8.A0H = z2;
                c9q8.A0I = z4;
                if (list2 != null) {
                    if (c9q8.A0G.isEmpty()) {
                        c9q8.A0G = list2;
                    } else {
                        c9q8.A0G.addAll(list2);
                    }
                }
                c9jeA05.A01.A0D = c89c;
                c9jeA05.A0Z(0.0f);
                c9jeA05.A0Y(z9 ? 0.0f : 1.0f);
                c9jeA05.A0r(0.0f);
                c9jeA05.A1y(AnonymousClass277.TOP, i3);
                if (z8) {
                    AbstractC165617oR.A1A(c9jeA05);
                } else if (z9) {
                    int i5 = C18O.A08(c41681s6.A0C).widthPixels;
                    int iA00 = C09670Ly.A00(i5 / f);
                    c9jeA05.A1J(i5);
                    c9jeA05.A19(iA00);
                }
                c26tA2N = c9jeA05.A2N();
            } else {
                C8u3 c8u3 = new C8u3(c41681s6, new C89I());
                ?? r14 = c8u3.A01;
                r14.A0H = str2;
                r14.A0D = c6j9A01;
                BitSet bitSet3 = c8u3.A02;
                bitSet3.set(6);
                r14.A06 = c167327sI;
                bitSet3.set(2);
                r14.A04 = c6i3;
                r14.A0E = c6ic;
                bitSet3.set(5);
                r14.A07 = c89a;
                bitSet3.set(3);
                r14.A0C = interfaceC22232AiA;
                r14.A05 = playerOrigin;
                bitSet3.set(4);
                r14.A0L = z5;
                r14.A03 = c6i4;
                bitSet3.set(0);
                r14.A00 = f;
                bitSet3.set(7);
                r14.A01 = i2;
                r14.A0B = interfaceC162837jT;
                r14.A08 = c167227rv;
                bitSet3.set(1);
                r14.A0G = immutableList;
                r14.A0J = z2;
                r14.A02 = i;
                if (list2 != null) {
                    if (r14.A0I.isEmpty()) {
                        r14.A0I = list2;
                    } else {
                        r14.A0I.addAll(list2);
                    }
                }
                r14.A0K = z4;
                r14.A09 = interfaceC22177Ah5;
                r14.A0F = c89c;
                c8u3.A0Z(0.0f);
                c8u3.A0Y(1.0f);
                c8u3.A1s(AnonymousClass277.BOTTOM, 0.0f);
                c8u3.A1y(AnonymousClass277.TOP, i3);
                if (abstractC188128tk != null) {
                    r14.A0A = abstractC188128tk;
                }
                if (z8) {
                    AbstractC165617oR.A1A(c8u3);
                } else if (z9) {
                    int i6 = C18O.A08(c41681s6.A0C).widthPixels;
                    int iA002 = C09670Ly.A00(i6 / f);
                    c8u3.A1J(i6);
                    c8u3.A19(iA002);
                }
                AbstractC88894Cm.A05(bitSet3, c8u3.A03, 8);
                c26tA2N = r14;
                if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                    c8u3.A0D();
                    c26tA2N = r14;
                }
            }
            C24750yX.A0C(c26tA2N);
            c26t = c26tA2N;
        }
        c26uA012.A2P(c26t);
        c26uA012.A2O(c8u2);
        C89H c89h = new C89H(c41681s6, new C89G());
        FbUserSession fbUserSession2 = c6j9A01.A01;
        C89G c89g = c89h.A01;
        c89g.A00 = fbUserSession2;
        BitSet bitSet4 = c89h.A02;
        bitSet4.set(0);
        c89g.A03 = c89c;
        bitSet4.set(1);
        c89g.A02 = playerOrigin;
        bitSet4.set(2);
        if (c6i3 == null) {
            c6i3 = C6I3.A0N;
        }
        c89g.A01 = c6i3;
        bitSet4.set(3);
        c89g.A04 = c6j9A01.A03();
        bitSet4.set(4);
        c89h.A25(C2GD.ABSOLUTE);
        c89h.A22(AnonymousClass277.ALL, 1);
        c26uA012.A2O(c89h);
        if (z7) {
            c26uA012.A2V();
        }
        C119075j6 c119075j6 = (C119075j6) c271818c.get();
        if (!c119075j6.A00) {
            ((MobileConfigUnsafeContext) c119075j6.A01).AcD(C1DO.A09, 36312711541560778L);
            c119075j6.A00 = true;
        }
        C26T c26t2 = c26uA012.A00;
        C24750yX.A0C(AbstractC203929mD.A00());
        return ((MobileConfigUnsafeContext) C103434sb.A01(c167327sI.A14)).Ac4(36323131128238011L) ? new C196159Mk(c26t2, c167327sI) : c26t2;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C1734588a();
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x0174  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        Pair pairA00;
        boolean zAcD;
        C89C c89c;
        C89D c89d;
        boolean zAcD2;
        boolean zAcD3;
        C1734588a c1734588a = (C1734588a) abstractC64162vT;
        FbUserSession fbUserSession = this.A04;
        PlayerOrigin playerOrigin = this.A09;
        C6I3 c6i3 = this.A08;
        C6J9 c6j9 = this.A0F;
        List list = this.A0M;
        CallerContext callerContext = this.A05;
        C6IC c6ic = this.A0G;
        boolean z = this.A0P;
        boolean z2 = this.A0R;
        boolean z3 = this.A0U;
        InterfaceC162837jT interfaceC162837jT = this.A0D;
        C167227rv c167227rv = this.A0A;
        AbstractC188128tk abstractC188128tk = this.A0C;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(fbUserSession, 13);
        C24750yX.A0G(playerOrigin, 14);
        C24750yX.A0G(c6j9, 16);
        VideoPlayerParams videoPlayerParams = c6j9.A03;
        Integer numValueOf = Integer.valueOf(videoPlayerParams.A0O);
        Pair pairA01 = null;
        if (abstractC188128tk != null) {
            pairA00 = abstractC188128tk.A00();
            pairA01 = abstractC188128tk.A01();
        } else {
            pairA00 = null;
        }
        C88b c88b = new C88b(new BTQ(19, pairA00, pairA01, numValueOf), c6i3, playerOrigin, "playback_default");
        C115585c8 c115585c8A00 = AbstractC203929mD.A00();
        C24750yX.A0C(c115585c8A00);
        C1CI c1ci = (C1CI) C272118f.A01(16424);
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        C82513sD c82513sD = (C82513sD) AbstractC272018e.A07(context, 65726);
        C188368uN c188368uN = (C188368uN) C272118f.A01(69278);
        C103434sb c103434sb = (C103434sb) C272118f.A01(147566);
        C131276Fw c131276Fw = (C131276Fw) C272118f.A01(66885);
        if (c115585c8A00.A2l) {
            zAcD = c115585c8A00.A2k;
        } else {
            zAcD = ((MobileConfigUnsafeContext) c115585c8A00.A4q).AcD(C1DO.A09, 36311624942620136L);
            c115585c8A00.A2k = zAcD;
            c115585c8A00.A2l = true;
        }
        Boolean boolValueOf = Boolean.valueOf(zAcD);
        C167227rv c167227rv2 = c167227rv != null ? c167227rv : new C167227rv(c88b.A01);
        C167327sI c167327sIA00 = c188368uN.A00(fbUserSession, c82513sD, callerContext, z2, z, z3);
        if (c167227rv != null) {
            c167227rv2.A0A(c167327sIA00);
        }
        AnonymousClass899 anonymousClass899 = new AnonymousClass899(c167227rv2, c131276Fw);
        anonymousClass899.A01.set(true);
        if (c6ic == null) {
            c6ic = new C6IC(null, c1ci);
        }
        String str = videoPlayerParams.A0u;
        PlayerOrigin playerOrigin2 = c88b.A00;
        if (str == null) {
            str = "";
        }
        C89A c89a = new C89A(c1ci, c103434sb, c115585c8A00, c167327sIA00, new C167207rt(playerOrigin2, str), c131276Fw, interfaceC162837jT, c6ic);
        boolean z4 = c6j9.A02("ImmersivePluginPack") == C0RG.A0C;
        if (videoPlayerParams.A1R || z4) {
            if (c6i3 == null) {
                c6i3 = C6I3.A0N;
            }
            List listA07 = C24750yX.A07(list);
            Function function = HVN.A00;
            Predicates.ObjectPredicate objectPredicate = Predicates.ObjectPredicate.ALWAYS_TRUE;
            C24750yX.A0G(function, 5);
            c89c = new C89C(c6j9, c6ic, AbstractC53412Zr.A00(new C8u1(new C22428AlS(19, c6j9, playerOrigin2, c6i3, c167227rv2), 3), AbstractC53412Zr.A00(objectPredicate, AbstractC88604Ay.A00(AbstractC53412Zr.A01(function, AbstractC53412Zr.A00(HVN.A02, AbstractC88604Ay.A00(new C54702cC(Predicates.ObjectPredicate.NOT_NULL, listA07))))))));
            c89d = c89c.A00(new AHB(c41681s6), C27C.A05(C89F.A0A, C89F.A07, C89F.A0B)).A00;
            c89c.A01.Cm7((AbstractC1521779z) c89c.A04.getValue());
        } else {
            C119055j4 c119055j4 = (C119055j4) C272118f.A01(66520);
            if (c119055j4.A07) {
                zAcD2 = c119055j4.A06;
            } else {
                zAcD2 = ((MobileConfigUnsafeContext) c119055j4.A0I).AcD(C1DO.A09, 36312140320281076L);
                c119055j4.A06 = zAcD2;
                c119055j4.A07 = true;
            }
            if (!zAcD2) {
                C189008vR c189008vR = (C189008vR) C272118f.A01(66682);
                if (c189008vR.A03) {
                    zAcD3 = c189008vR.A02;
                } else {
                    zAcD3 = ((MobileConfigUnsafeContext) c189008vR.A06).AcD(C1DO.A09, 36316177578273432L);
                    c189008vR.A02 = zAcD3;
                    c189008vR.A03 = true;
                }
                if (!zAcD3) {
                    c89c = new C89C(c6j9, c6ic, C17700kr.A00);
                    c89d = C89D.A01;
                }
            }
        }
        C186198pb c186198pb = new C186198pb(c41681s6);
        c1734588a.A02 = c167227rv2;
        c1734588a.A00 = c167327sIA00;
        c1734588a.A04 = c6ic;
        c1734588a.A01 = c89a;
        c1734588a.A0A = 1;
        c1734588a.A06 = anonymousClass899;
        c1734588a.A0C = false;
        c1734588a.A05 = c186198pb;
        c1734588a.A0B = boolValueOf.booleanValue();
        c1734588a.A07 = c89c;
        c1734588a.A08 = c89d;
        c1734588a.A03 = c88b;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        Object[] objArr = new Object[74];
        System.arraycopy(new Object[]{Boolean.valueOf(this.A0O), this.A0J, this.A0K, null, null, null, this.A05, this.A07, false, false, false, false, 0, this.A0A, null, this.A04, false, false, false, null, null, this.A0E, null, this.A0H, this.A0M, null, null}, 0, objArr, 0, 27);
        AbstractC188128tk abstractC188128tk = this.A0C;
        Integer numValueOf = Integer.valueOf(this.A01);
        Boolean boolValueOf = Boolean.valueOf(this.A0P);
        String str = this.A0L;
        C6IC c6ic = this.A0G;
        Float fValueOf = Float.valueOf(0.0f);
        System.arraycopy(new Object[]{abstractC188128tk, null, numValueOf, null, boolValueOf, false, str, null, c6ic, fValueOf, fValueOf, 0, null, 0, null, null, null, this.A09, this.A08, C18O.A0Z(), "playback_default", null, null, this.A0F, null, Integer.valueOf(this.A02), this.A0N}, 0, objArr, 27, 27);
        System.arraycopy(new Object[]{Boolean.valueOf(this.A0Q), false, Boolean.valueOf(this.A0R), Boolean.valueOf(this.A0S), Boolean.valueOf(this.A0T), Boolean.valueOf(this.A0U), false, false, Boolean.valueOf(this.A0V), Boolean.valueOf(this.A0W), null, this.A06, this.A0D, 0, Integer.valueOf(this.A03), this.A0B, this.A0I, Float.valueOf(this.A00), null, null}, 0, objArr, 54, 20);
        return objArr;
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C88Y c88y = (C88Y) super.makeShallowCopy();
        c88y.A06 = AbstractC93754aD.A0R(c88y.A06);
        return c88y;
    }
}
