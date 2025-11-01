package p000X;

import android.util.SparseArray;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.forker.Process;
import com.facebook.litho.ComponentsSystrace;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.messages.Message;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.threadview.model.inlineentity.InlineEntityMetadata;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* renamed from: X.8Zp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C178258Zp extends AbstractC63432tz {
    public static final C6T8 A0R = C6T8.A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public SparseArray A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C0X0 A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC90674Kz A06;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A07;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187048r6 A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C178178Zh A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC141096ir A0B;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C134776Tz A0C;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC165037nE A0D;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22325Ajm A0E;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C209209wz A0F;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C6ZT A0G;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C181488gO A0H;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC182458iJ A0I;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C6T8 A0J;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C6ZV A0K;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Capabilities A0L;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC12750aj A0M;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC12750aj A0N;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0O;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0P;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0Q;

    public C178258Zp() {
        super("MessageCachedTextComponent");
        this.A0J = A0R;
    }

    public static String A05(FbUserSession fbUserSession, C181488gO c181488gO, Capabilities capabilities) {
        boolean zA06 = c181488gO.A06(fbUserSession, capabilities);
        Message message = c181488gO.A03;
        return (zA06 ? message.A0G() : message.A0F()).A00;
    }

    public static boolean A06(final FbUserSession fbUserSession, C41681s6 c41681s6, C178378a3 c178378a3, final C140946iX c140946iX, C178388a4 c178388a4, C178368a2 c178368a2, C181488gO c181488gO, Capabilities capabilities, String str, InterfaceC12750aj interfaceC12750aj, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13) {
        if (c178368a2 != null ? Objects.equal(A05(fbUserSession, c181488gO, capabilities), str) && z == z8 && z2 == z9 && z3 == z10 && z4 == z11 && z6 == z12 && z7 == z13 : !c178388a4.A06(c181488gO)) {
            return false;
        }
        String strA05 = A05(fbUserSession, c181488gO, capabilities);
        synchronized (c178378a3) {
            c178378a3.A02 = interfaceC12750aj;
            c178378a3.A01 = strA05;
            c178378a3.A05 = z;
            c178378a3.A03 = z2;
            c178378a3.A04 = z5;
        }
        AbstractC272018e.A05(66263);
        final C179658cT c179658cT = new C179658cT(c178378a3);
        ((Executor) c140946iX.A01.get()).execute(new Runnable() { // from class: X.8cU
            public static final String __redex_internal_original_name = "MessageComponentSpannableOrchestrator$2";

            @Override // java.lang.Runnable
            public void run() {
                InterfaceC12750aj interfaceC12750aj2;
                C140946iX c140946iX2 = c140946iX;
                C179658cT c179658cT2 = c179658cT;
                if (C179658cT.A00(c179658cT2)) {
                    return;
                }
                C178378a3 c178378a32 = c179658cT2.A01;
                synchronized (c178378a32) {
                    interfaceC12750aj2 = c178378a32.A02;
                }
                c179658cT2.A00 = (C178368a2) interfaceC12750aj2.get();
                AbstractC272018e.A05(66263);
                ArrayDeque arrayDeque = c140946iX2.A03;
                synchronized (arrayDeque) {
                    arrayDeque.addLast(c179658cT2);
                }
                if (c140946iX2.A04.compareAndSet(false, true)) {
                    InterfaceC88614Az interfaceC88614Az = (InterfaceC88614Az) c140946iX2.A00.get();
                    Runnable runnable = c140946iX2.A02;
                    Integer num = C0RG.A01;
                    interfaceC88614Az.DDo(num, num, runnable, "MessageComponentSpannableOrchestrator.updateRunnable");
                }
            }
        });
        if (c41681s6.A02 != null) {
            c41681s6.A0R(new C52122Sr(new Object[]{Boolean.valueOf(z)}, Integer.MIN_VALUE));
        }
        if (c41681s6.A02 != null) {
            c41681s6.A0R(new C52122Sr(new Object[]{Boolean.valueOf(z2)}, -2147483643));
        }
        if (c41681s6.A02 != null) {
            c41681s6.A0R(new C52122Sr(new Object[]{Boolean.valueOf(z3)}, Process.WAIT_RESULT_RUNNING));
        }
        String strA052 = A05(fbUserSession, c181488gO, capabilities);
        if (c41681s6.A02 != null) {
            c41681s6.A0R(new C52122Sr(new Object[]{strA052}, -2147483641));
        }
        if (c41681s6.A02 != null) {
            c41681s6.A0R(new C52122Sr(new Object[]{Boolean.valueOf(z5)}, -2147483642));
        }
        if (c41681s6.A02 != null) {
            c41681s6.A0R(new C52122Sr(new Object[]{Boolean.valueOf(z6)}, -2147483644));
        }
        if (c41681s6.A02 == null) {
            return true;
        }
        c41681s6.A0R(new C52122Sr(new Object[]{Boolean.valueOf(z7)}, Process.WAIT_RESULT_STOPPED));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        Integer num;
        boolean z;
        boolean z2;
        InlineEntityMetadata inlineEntityMetadata;
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        } else if (i == 1803022739) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            C178258Zp c178258Zp = (C178258Zp) c4aq;
            AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
            if (anonymousClass260A0I == null) {
                anonymousClass260A0I = c41681s6.A0I();
            }
            C178288Zs c178288Zs = (C178288Zs) c41681s6.A0J(anonymousClass260A0I.A00());
            FbUserSession fbUserSession = c178258Zp.A05;
            C181488gO c181488gO = c178258Zp.A0H;
            Capabilities capabilities = c178258Zp.A0L;
            InterfaceC12750aj interfaceC12750aj = c178258Zp.A0N;
            boolean z3 = c178258Zp.A0O;
            String str = c178288Zs.A04;
            boolean z4 = c178288Zs.A05;
            boolean z5 = c178288Zs.A0A;
            boolean z6 = c178288Zs.A07;
            boolean z7 = c178288Zs.A08;
            boolean z8 = c178288Zs.A09;
            boolean z9 = c178288Zs.A06;
            C178368a2 c178368a2 = c178288Zs.A03;
            C178298Zt c178298Zt = c178288Zs.A00;
            C178378a3 c178378a3 = c178288Zs.A01;
            C6Z8 c6z8 = (C6Z8) C272118f.A01(68498);
            C82Q c82q = (C82Q) C272118f.A01(66521);
            C140946iX c140946iX = (C140946iX) C272118f.A01(49500);
            C178388a4 c178388a4 = (C178388a4) C1C7.A04(fbUserSession, 68317);
            c178378a3.A00(c41681s6);
            synchronized (c178298Zt) {
                num = c178298Zt.A00;
            }
            if (num == C0RG.A00) {
                if (C2TH.A07(c181488gO.A05)) {
                    boolean z10 = c181488gO.A04.A02("public_channels_is_user_subscribed");
                    if (!z3 || (inlineEntityMetadata = c181488gO.A03.A0t) == null) {
                        z = false;
                        c178298Zt.A00(C0RG.A01);
                        synchronized (c6z8) {
                            z2 = c6z8.A02;
                        }
                        Message message = c181488gO.A03;
                        ImmutableList immutableList = C2A7.A06;
                        if (!A06(fbUserSession, c41681s6, c178378a3, c140946iX, c178388a4, c178368a2, c181488gO, capabilities, str, interfaceC12750aj, z2, message.A1V != null ? c82q.A01(message) : false, !message.A14.isEmpty(), c181488gO.A0m, c181488gO.A06(fbUserSession, capabilities), z10, z, z4, z5, z6, z7, z8, z9)) {
                            c178298Zt.A00(C0RG.A0C);
                            return null;
                        }
                    } else {
                        z = true;
                        if (inlineEntityMetadata.A00.isEmpty()) {
                        }
                        c178298Zt.A00(C0RG.A01);
                        synchronized (c6z8) {
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0109  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        boolean z;
        boolean z2;
        Integer num;
        Integer num2;
        InlineEntityMetadata inlineEntityMetadata;
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C178288Zs c178288Zs = (C178288Zs) anonymousClass260A0I.A00();
        FbUserSession fbUserSession = this.A05;
        C181488gO c181488gO = this.A0H;
        EnumC182458iJ enumC182458iJ = this.A0I;
        Capabilities capabilities = this.A0L;
        InterfaceC187048r6 interfaceC187048r6 = this.A09;
        InterfaceC22325Ajm interfaceC22325Ajm = this.A0E;
        InterfaceC165037nE interfaceC165037nE = this.A0D;
        InterfaceC12750aj interfaceC12750aj = this.A0N;
        C209209wz c209209wz = this.A0F;
        SparseArray sparseArray = this.A03;
        C0X0 c0x0 = this.A04;
        AbstractC90674Kz abstractC90674Kz = this.A06;
        C6T8 c6t8 = this.A0J;
        C134776Tz c134776Tz = this.A0C;
        InterfaceC141096ir interfaceC141096ir = this.A0B;
        boolean z3 = this.A0Q;
        C6ZV c6zv = this.A0K;
        C6ZT c6zt = this.A0G;
        boolean z4 = this.A0P;
        InterfaceC12750aj interfaceC12750aj2 = this.A0M;
        C1GB c1gb = this.A07;
        C1GB c1gb2 = this.A08;
        C178178Zh c178178Zh = this.A0A;
        int i = this.A00;
        int i2 = this.A01;
        int i3 = this.A02;
        boolean z5 = this.A0O;
        String str = c178288Zs.A04;
        boolean z6 = c178288Zs.A05;
        boolean z7 = c178288Zs.A0A;
        boolean z8 = c178288Zs.A07;
        boolean z9 = c178288Zs.A08;
        boolean z10 = c178288Zs.A0B;
        boolean z11 = c178288Zs.A09;
        boolean z12 = c178288Zs.A06;
        C178368a2 c178368a2 = c178288Zs.A03;
        C178368a2 c178368a2A00 = c178288Zs.A02;
        C178298Zt c178298Zt = c178288Zs.A00;
        C178378a3 c178378a3 = c178288Zs.A01;
        C6TE c6teA08 = ((C186188pa) AbstractC272018e.A05(164)).A08(c41681s6.A0C, fbUserSession);
        C6Z8 c6z8 = (C6Z8) C272118f.A01(68498);
        C82Q c82q = (C82Q) C272118f.A01(66521);
        C140946iX c140946iX = (C140946iX) C272118f.A01(49500);
        C178388a4 c178388a4 = (C178388a4) C1C7.A04(fbUserSession, 68317);
        c178378a3.A00(c41681s6);
        boolean z13 = c181488gO.A0m;
        boolean zA06 = c181488gO.A06(fbUserSession, capabilities);
        synchronized (c6z8) {
            z = c6z8.A02;
        }
        Message message = c181488gO.A03;
        ImmutableList immutableList = C2A7.A06;
        boolean zA01 = message.A1V != null ? c82q.A01(message) : false;
        boolean z14 = !message.A14.isEmpty();
        boolean z15 = false;
        if (C2TH.A07(c181488gO.A05)) {
            z2 = c181488gO.A04.A02("public_channels_is_user_subscribed");
        }
        if (z5 && (inlineEntityMetadata = message.A0t) != null && !inlineEntityMetadata.A00.isEmpty()) {
            z15 = true;
        }
        synchronized (c178298Zt) {
            num = c178298Zt.A00;
        }
        Integer num3 = C0RG.A00;
        if (num != num3 || (Objects.equal(A05(fbUserSession, c181488gO, capabilities), str) && zA01 == z7 && z14 == z8 && z13 == z9 && zA06 == z10 && z2 == z11 && z15 == z12)) {
            synchronized (c178298Zt) {
                num2 = c178298Zt.A00;
            }
            if (num2 == C0RG.A0C) {
                A06(fbUserSession, c41681s6, c178378a3, c140946iX, c178388a4, c178368a2, c181488gO, capabilities, str, interfaceC12750aj, z, zA01, z14, z13, zA06, z2, z15, z6, z7, z8, z9, z11, z12);
            }
        } else {
            c178368a2A00 = interfaceC12750aj2 != null ? (C178368a2) interfaceC12750aj2.get() : C6TE.A00(null, null, c6teA08.A01, null, null, interfaceC22325Ajm, c6teA08, c181488gO, null, null, null, null, num3);
            if (c41681s6.A02 != null) {
                AbstractC165617oR.A1M(c41681s6, new Object[]{c178368a2A00}, -2147483640);
            }
            String strA05 = A05(fbUserSession, c181488gO, capabilities);
            if (c41681s6.A02 != null) {
                AbstractC165617oR.A1M(c41681s6, new Object[]{strA05}, -2147483641);
            }
            if (c41681s6.A02 != null) {
                AbstractC165617oR.A1M(c41681s6, AbstractC93744aC.A1a(z), Integer.MIN_VALUE);
            }
            if (c41681s6.A02 != null) {
                AbstractC165617oR.A1M(c41681s6, AbstractC93744aC.A1a(zA01), -2147483643);
            }
            if (c41681s6.A02 != null) {
                AbstractC165617oR.A1M(c41681s6, AbstractC93744aC.A1a(z14), Process.WAIT_RESULT_RUNNING);
            }
            if (c41681s6.A02 != null) {
                AbstractC165617oR.A1M(c41681s6, AbstractC93744aC.A1a(zA06), -2147483642);
            }
            if (c41681s6.A02 != null) {
                AbstractC165617oR.A1M(c41681s6, AbstractC93744aC.A1a(z2), -2147483644);
            }
            if (c41681s6.A02 != null) {
                AbstractC165617oR.A1M(c41681s6, AbstractC93744aC.A1a(z15), Process.WAIT_RESULT_STOPPED);
            }
        }
        if (c178368a2 != null) {
            c178368a2A00 = c178368a2;
        }
        C178398a6 c178398a6A05 = C8a5.A05(c41681s6);
        c178398a6A05.A2Q(fbUserSession);
        c178398a6A05.A2X(c181488gO);
        c178398a6A05.A2Y(enumC182458iJ);
        c178398a6A05.A2Z(capabilities);
        c178398a6A05.A2W(c178368a2A00);
        c178398a6A05.A2T(interfaceC187048r6);
        c178398a6A05.A2V(interfaceC22325Ajm);
        C8a5 c8a5 = c178398a6A05.A01;
        c8a5.A0K = c6zv;
        c8a5.A0G = c6zt;
        c8a5.A0C = c134776Tz;
        c178398a6A05.A2U(interfaceC165037nE);
        c8a5.A0J = c6t8;
        c8a5.A0A = c178178Zh;
        c178398a6A05.A2S(c209209wz.A00(c178368a2A00));
        c8a5.A06 = c1gb == null ? null : c1gb.makeShallowCopy();
        c8a5.A08 = c1gb2 == null ? null : c1gb2.makeShallowCopy();
        c178398a6A05.A1S(sparseArray);
        c178398a6A05.A1l(c41681s6.A06(C1GE.A03, C178258Zp.class, "MessageCachedTextComponent", null, 1803022739));
        c8a5.A0M = z4;
        c178398a6A05.A2P(c0x0);
        c178398a6A05.A2R(abstractC90674Kz);
        c8a5.A00 = i;
        c8a5.A01 = i2;
        c8a5.A02 = i3;
        c8a5.A0N = z3;
        c8a5.A0B = interfaceC141096ir;
        return c178398a6A05.A2N();
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C178288Zs();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x005f  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        boolean z;
        boolean z2;
        boolean z3;
        InlineEntityMetadata inlineEntityMetadata;
        C178288Zs c178288Zs = (C178288Zs) abstractC64162vT;
        FbUserSession fbUserSession = this.A05;
        C181488gO c181488gO = this.A0H;
        Capabilities capabilities = this.A0L;
        InterfaceC22325Ajm interfaceC22325Ajm = this.A0E;
        boolean z4 = this.A0O;
        InterfaceC12750aj interfaceC12750aj = this.A0M;
        C6TE c6teA08 = ((C186188pa) AbstractC272018e.A05(164)).A08(c41681s6.A0C, fbUserSession);
        C6Z8 c6z8 = (C6Z8) C272118f.A01(68498);
        C82Q c82q = (C82Q) C272118f.A01(66521);
        C178298Zt c178298Zt = new C178298Zt();
        ComponentsSystrace.A01("ParseInitialNoLinkMessageText");
        Object objA00 = interfaceC12750aj != null ? interfaceC12750aj.get() : C6TE.A00(null, null, c6teA08.A01, null, null, interfaceC22325Ajm, c6teA08, c181488gO, null, null, null, null, C0RG.A00);
        ComponentsSystrace.A00();
        boolean zA06 = c181488gO.A06(fbUserSession, capabilities);
        if (C2TH.A07(c181488gO.A05)) {
            z = c181488gO.A04.A02("public_channels_is_user_subscribed");
        }
        if (!z4 || (inlineEntityMetadata = c181488gO.A03.A0t) == null) {
            z2 = false;
        } else {
            z2 = true;
            if (inlineEntityMetadata.A00.isEmpty()) {
            }
        }
        synchronized (c6z8) {
            z3 = c6z8.A02;
        }
        Message message = c181488gO.A03;
        ImmutableList immutableList = C2A7.A06;
        boolean zA01 = message.A1V != null ? c82q.A01(message) : false;
        boolean z5 = c181488gO.A0m;
        String strA05 = A05(fbUserSession, c181488gO, capabilities);
        Boolean boolValueOf = Boolean.valueOf(z3);
        Boolean boolValueOf2 = Boolean.valueOf(zA01);
        boolean z6 = !message.A14.isEmpty();
        Boolean boolValueOf3 = Boolean.valueOf(z);
        Boolean boolValueOf4 = Boolean.valueOf(z2);
        boolean zBooleanValue = boolValueOf2.booleanValue();
        C178378a3 c178378a3 = new C178378a3(c178298Zt, message.A1q, strA05, zBooleanValue, zA06);
        c178288Zs.A04 = strA05;
        c178288Zs.A05 = boolValueOf.booleanValue();
        c178288Zs.A0A = zBooleanValue;
        c178288Zs.A07 = z6;
        c178288Zs.A08 = z5;
        c178288Zs.A0B = zA06;
        c178288Zs.A09 = boolValueOf3.booleanValue();
        c178288Zs.A06 = boolValueOf4.booleanValue();
        c178288Zs.A03 = null;
        c178288Zs.A02 = (C178368a2) objA00;
        c178288Zs.A00 = c178298Zt;
        c178288Zs.A01 = c178378a3;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        Object[] objArr = new Object[28];
        System.arraycopy(new Object[]{this.A07, this.A0L, this.A0K, this.A0B, this.A0D, Integer.valueOf(this.A00), Integer.valueOf(this.A01), Integer.valueOf(this.A02), this.A05, this.A04, Boolean.valueOf(this.A0O), this.A0H, this.A0E, this.A0G, this.A0C, Boolean.valueOf(this.A0P), this.A03, this.A0A, this.A0M, Boolean.valueOf(this.A0Q), this.A0I, false, this.A0F, this.A0N, this.A09, this.A06, this.A0J}, 0, objArr, 0, 27);
        System.arraycopy(new Object[]{this.A08}, 0, objArr, 27, 1);
        return objArr;
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C178258Zp c178258Zp = (C178258Zp) super.makeShallowCopy();
        C1GB c1gb = c178258Zp.A07;
        c178258Zp.A07 = c1gb != null ? c1gb.makeShallowCopy() : null;
        C1GB c1gb2 = c178258Zp.A08;
        c178258Zp.A08 = c1gb2 != null ? c1gb2.makeShallowCopy() : null;
        return c178258Zp;
    }
}
