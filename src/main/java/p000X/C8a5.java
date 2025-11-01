package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Interpolator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.reactions.plugins.reactions.messagenux.transition.NuxTransition;
import com.facebook.messaging.threadview.plugins.interfaceextensions.pill.MessagePillsDecoration;
import com.facebook.messaging.threadview.plugins.interfaceextensions.sendercontext.transition.SenderContextTransition;
import com.facebook.messaging.threadview.plugins.messagedetails.transition.MessageDetailsTransition;
import com.facebook.messaging.threadview.plugins.readstatus.transition.MessageReadStateTransition;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.stickers.model.Sticker;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.8a5 */
/* loaded from: classes5.dex */
public final class C8a5 extends AbstractC63432tz {
    public static final C6T8 A0P = C6T8.A02;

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
    public C0X0 A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC90674Kz A05;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A06;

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
    public C178368a2 A0F;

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

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0M;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0N;
    public C179678cV A0O;

    public C8a5() {
        super("MessageComponent");
        this.A00 = 0;
        this.A01 = 0;
        this.A02 = 0;
        this.A0J = A0P;
    }

    public static C178398a6 A05(C41681s6 c41681s6) {
        return new C178398a6(c41681s6, new C8a5());
    }

    @Override // p000X.AbstractC63432tz
    public InterfaceC75353cu A0K() {
        C179678cV c179678cV = new C179678cV();
        c179678cV.A00 = this.A0H;
        c179678cV.A01 = this.A0N;
        return c179678cV;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v5, types: [X.5rH] */
    /* JADX WARN: Type inference failed for: r9v9, types: [X.5rH] */
    @Override // p000X.AbstractC63432tz
    public AbstractC51872Rq A0P(C41681s6 c41681s6) {
        C51932Rw c123295rH;
        C179678cV c179678cV = this.A0O;
        C2QM c2qm = new C2QM(c179678cV == null ? null : c179678cV.A00, this.A0H);
        Boolean boolValueOf = Boolean.valueOf(this.A0N);
        FbUserSession fbUserSession = this.A04;
        if (boolValueOf == null) {
            boolValueOf = false;
        }
        C179618cL c179618cL = ((C179608cK) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_message_transitions_MessageTransitionsInterfaceSpec", "All", new Object[]{fbUserSession, c2qm, Boolean.valueOf(boolValueOf.booleanValue())})).A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c179618cL.A0A;
        c1ye.A05("messaging.threadview.message.transitions.MessageTransitionsInterfaceSpec", "createTransition");
        try {
            ArrayList arrayList = new ArrayList(C179618cL.A00(c179618cL));
            if (C179618cL.A02(c179618cL)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.threadview.defaults.tileanddeliverystatus.transition.SenderTileTransition", "createTransition");
                try {
                    try {
                        C51932Rw c51932RwA02 = AbstractC51872Rq.A02("sender_tile");
                        c51932RwA02.A03(C2IU.A00);
                        c51932RwA02.A02(0.0f);
                        arrayList.add(c51932RwA02);
                    } catch (Exception e) {
                        throw e;
                    }
                } finally {
                    C18P.A18(c1ye);
                }
            }
            if (C179618cL.A04(c179618cL)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.threadview.messagedetails.transition.MessageDetailsTransition", "createTransition");
                InterfaceC89594Fw interfaceC89594Fw = MessageDetailsTransition.A01;
                EnumC51922Rv enumC51922Rv = EnumC51922Rv.GLOBAL;
                C51932Rw c51932RwA01 = AbstractC51872Rq.A01(enumC51922Rv, "top_detail", "bottom_detail");
                AnonymousClass488 anonymousClass488 = C2IU.A00;
                c51932RwA01.A03(anonymousClass488);
                c51932RwA01.A01(0.0f);
                c51932RwA01.A02 = MessageDetailsTransition.A01;
                C51932Rw c51932RwA012 = AbstractC51872Rq.A01(enumC51922Rv, "top_detail", "bottom_detail");
                c51932RwA012.A03(anonymousClass488);
                c51932RwA012.A02(0.0f);
                c51932RwA012.A02 = MessageDetailsTransition.A02;
                C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv, "detail_content");
                c51932RwA00.A03(C2IU.A08);
                C51912Ru c51912Ru = MessageDetailsTransition.A00;
                c51932RwA00.A02 = c51912Ru;
                C51932Rw c51932RwA002 = AbstractC51872Rq.A00(enumC51922Rv, "msg_parent");
                c51932RwA002.A03(C2IU.A01);
                c51932RwA002.A02 = c51912Ru;
                arrayList.add(new C123295rH(c51932RwA01, c51932RwA012, c51932RwA00, c51932RwA002));
                long j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            }
            if (C179618cL.A03(c179618cL)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.threadview.interfaceextensions.sendercontext.transition.SenderContextTransition", "createTransition");
                SenderContextTransition senderContextTransition = c179618cL.A00;
                EnumC51922Rv enumC51922Rv2 = EnumC51922Rv.GLOBAL;
                C51932Rw c51932RwA003 = AbstractC51872Rq.A00(enumC51922Rv2, "sender_context");
                AnonymousClass488 anonymousClass4882 = C2IU.A00;
                c51932RwA003.A03(anonymousClass4882);
                c51932RwA003.A01(0.0f);
                c51932RwA003.A02 = senderContextTransition.A01;
                C51932Rw c51932RwA004 = AbstractC51872Rq.A00(enumC51922Rv2, "sender_context");
                c51932RwA004.A03(anonymousClass4882);
                c51932RwA004.A02(0.0f);
                c51932RwA004.A02 = senderContextTransition.A02;
                C51932Rw c51932RwA013 = AbstractC51872Rq.A01(enumC51922Rv2, "sender_context_content", "sender_tile");
                c51932RwA013.A03(C2IU.A08);
                C51912Ru c51912Ru2 = senderContextTransition.A00;
                c51932RwA013.A02 = c51912Ru2;
                C51932Rw c51932RwA005 = AbstractC51872Rq.A00(enumC51922Rv2, "msg_parent");
                c51932RwA005.A03(C2IU.A01);
                c51932RwA005.A02 = c51912Ru2;
                arrayList.add(new C123295rH(c51932RwA003, c51932RwA004, c51932RwA013, c51932RwA005));
                long j2 = c1ye.A00;
                if (Systrace.A0F(j2)) {
                    C0CT.A00(j2, 820237276);
                }
            }
            if (C179618cL.A06(c179618cL)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.threadview.sendstatus.transition.MessageSendStateTransition", "createTransition");
                Interpolator interpolator = AbstractC179628cP.A00;
                EnumC51922Rv enumC51922Rv3 = AbstractC51872Rq.A04;
                C2S0 c2s0 = new C2S0(interpolator, MapboxConstants.ANIMATION_DURATION);
                C51932Rw c51932RwA006 = AbstractC51872Rq.A00(EnumC51922Rv.GLOBAL, "send_state_text");
                c51932RwA006.A03(C2IU.A00);
                c51932RwA006.A02(0.0f);
                c51932RwA006.A03(C2IU.A03);
                c51932RwA006.A02(0.8f);
                c51932RwA006.A02 = c2s0;
                arrayList.add(c51932RwA006);
                long j3 = c1ye.A00;
                if (Systrace.A0F(j3)) {
                    C0CT.A00(j3, 820237276);
                }
            }
            if (C179618cL.A05(c179618cL)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.threadview.readstatus.transition.MessageReadStateTransition", "createTransition");
                FbUserSession fbUserSession2 = c179618cL.A08;
                C2QM c2qm2 = c179618cL.A09;
                boolean z = c179618cL.A0B;
                C2U0 c2u0 = MessageReadStateTransition.A00;
                C24750yX.A0G(fbUserSession2, 0);
                C24750yX.A0G(c2qm2, 1);
                C181488gO c181488gO = (C181488gO) c2qm2.A00;
                if (c181488gO == null) {
                    c123295rH = new C123295rH(new AbstractC51872Rq[0]);
                } else {
                    Interpolator interpolator2 = AbstractC179628cP.A00;
                    EnumC51922Rv enumC51922Rv4 = AbstractC51872Rq.A04;
                    C2S0 c2s02 = new C2S0(interpolator2, MapboxConstants.ANIMATION_DURATION);
                    boolean zA0q = ThreadKey.A0q(c181488gO.A03.A0V);
                    InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                    if (zA0q) {
                        boolean z2 = ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36317165418852430L);
                        if (z && z2) {
                            c123295rH = new C123295rH(new AbstractC51872Rq[0]);
                        } else {
                            C51932Rw c51932RwA007 = AbstractC51872Rq.A00(EnumC51922Rv.GLOBAL, "seen_head");
                            c51932RwA007.A03(C2IU.A08);
                            c51932RwA007.A03(C2IU.A03);
                            if (!z) {
                                c51932RwA007.A01(0.1f);
                            }
                            if (!z2) {
                                c51932RwA007.A02(0.1f);
                            }
                            c51932RwA007.A02 = c2s02;
                            c123295rH = c51932RwA007;
                        }
                    } else if (((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36317165418917967L)) {
                        c123295rH = new C123295rH(new AbstractC51872Rq[0]);
                    } else {
                        C51932Rw c51932RwA022 = AbstractC51872Rq.A02("seen_heads_container");
                        c51932RwA022.A03(C2IU.A08);
                        c51932RwA022.A03(C2IU.A01);
                        c51932RwA022.A02(0.0f);
                        c51932RwA022.A03(C2IU.A00);
                        c51932RwA022.A02(0.0f);
                        c51932RwA022.A02 = c2s02;
                        c123295rH = c51932RwA022;
                    }
                }
                arrayList.add(c123295rH);
                long j4 = c1ye.A00;
                if (Systrace.A0F(j4)) {
                    C0CT.A00(j4, 820237276);
                }
            }
            if (C179618cL.A01(c179618cL)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.reactions.reactions.messagenux.transition.NuxTransition", "createTransition");
                C2S0 c2s03 = NuxTransition.A00;
                EnumC51922Rv enumC51922Rv5 = EnumC51922Rv.GLOBAL;
                C51932Rw c51932RwA008 = AbstractC51872Rq.A00(enumC51922Rv5, "message_nux");
                AnonymousClass488 anonymousClass4883 = C2IU.A00;
                c51932RwA008.A03(anonymousClass4883);
                c51932RwA008.A02(0.0f);
                c51932RwA008.A02 = c2s03;
                C51932Rw c51932RwA009 = AbstractC51872Rq.A00(enumC51922Rv5, "message_nux");
                c51932RwA009.A03(anonymousClass4883);
                c51932RwA009.A01(0.0f);
                c51932RwA009.A02 = c2s03;
                arrayList.add(new C123295rH(c51932RwA008, new C179638cR(c51932RwA009, 100)));
                long j5 = c1ye.A00;
                if (Systrace.A0F(j5)) {
                    C0CT.A00(j5, 820237276);
                }
            }
            while (arrayList.size() < C179618cL.A00(c179618cL)) {
                arrayList.add(null);
            }
            c1ye.A00();
            return new C123295rH((AbstractC51872Rq[]) arrayList.toArray(new AbstractC51872Rq[0]));
        } catch (Throwable th) {
            c1ye.A00();
            throw th;
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0S(InterfaceC75353cu interfaceC75353cu) {
        if (interfaceC75353cu == null) {
            this.A0O = null;
            return;
        }
        C179678cV c179678cV = this.A0O;
        if (c179678cV == null) {
            c179678cV = new C179678cV();
            this.A0O = c179678cV;
        }
        C179678cV c179678cV2 = (C179678cV) interfaceC75353cu;
        c179678cV.A00 = c179678cV2.A00;
        c179678cV.A01 = c179678cV2.A01;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0g() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0043  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        boolean zA00;
        View viewA04;
        int i;
        int i2;
        int i3;
        C208999wX c208999wXA00;
        switch (c89744Gn.A01) {
            case -1336101728:
                C41681s6 c41681s6 = c89744Gn.A00.A00;
                MotionEvent motionEvent = ((C112665Pu) obj).A00;
                c41681s6.A0J(C1GB.A01(c41681s6).A00());
                if (motionEvent.getAction() == 0) {
                    Point point = new Point((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                    if (c41681s6.A02 != null) {
                        AbstractC165617oR.A1M(c41681s6, new Object[]{point}, Integer.MIN_VALUE);
                    }
                }
                zA00 = false;
                break;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                break;
            case 1946078690:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s62 = c1gf.A00;
                C8a5 c8a5 = (C8a5) c4aq;
                C178508aI c178508aI = (C178508aI) c41681s62.A0J(C1GB.A01(c41681s62).A00());
                C181488gO c181488gO = c8a5.A0H;
                InterfaceC187048r6 interfaceC187048r6 = c8a5.A09;
                Capabilities capabilities = c8a5.A0L;
                int i4 = c8a5.A00;
                int i5 = c8a5.A01;
                int i6 = c8a5.A02;
                C6ZT c6zt = c8a5.A0G;
                Point point2 = c178508aI.A00;
                boolean z = c181488gO.A0a;
                if (i4 != 0 || i5 != 0 || i6 != 0) {
                    if (point2 != null && (viewA04 = c41681s62.A04("message_content_view_tag")) != null) {
                        Rect rect = new Rect();
                        viewA04.getGlobalVisibleRect(rect);
                        int i7 = rect.left;
                        if (z) {
                            i = i7 - i5;
                            i2 = rect.right + i4;
                        } else {
                            i = i7 - i4;
                            i2 = rect.right + i5;
                        }
                        int i8 = point2.x;
                        if (i8 < i || i8 > i2 || (i3 = point2.y) < rect.top - i6 || i3 > rect.bottom) {
                            if (c6zt != null && (c208999wXA00 = c6zt.A00(interfaceC187048r6, EnumC181448gJ.A0G, capabilities)) != null) {
                                zA00 = c208999wXA00.A00();
                            }
                        }
                    }
                    zA00 = false;
                }
                break;
            case 2082071934:
                C6ZV c6zv = ((C8a5) c89744Gn.A00.A01).A0K;
                if (c6zv != null) {
                    c6zv.A00();
                    break;
                }
                break;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:401:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:692:0x0639  */
    /* JADX WARN: Removed duplicated region for block: B:695:0x0653  */
    /* JADX WARN: Removed duplicated region for block: B:714:0x0699  */
    /* JADX WARN: Type inference failed for: r15v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r16v1, types: [X.1GB] */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        C28u c28u;
        EnumC49622Gn enumC49622Gn;
        int iMax;
        long j;
        InterfaceC22304AjR interfaceC22304AjR;
        C118265hN c118265hNBG0;
        C118275hO c118275hOA0y;
        C138736ef c138736efAyI;
        C119085j7 c119085j7A0x;
        EnumC182458iJ enumC182458iJA00;
        int i;
        InterfaceC22304AjR interfaceC22304AjR2;
        EnumC182458iJ enumC182458iJA002;
        EnumC179498c9 enumC179498c9;
        ImageAttachmentData imageAttachmentData;
        C118265hN c118265hNBG02;
        ImmutableList immutableListBGY;
        VideoAttachmentData videoAttachmentData;
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C178508aI c178508aI = (C178508aI) anonymousClass260A0I.A00();
        FbUserSession fbUserSession = this.A04;
        C181488gO c181488gO = this.A0H;
        EnumC182458iJ enumC182458iJ = this.A0I;
        Capabilities capabilities = this.A0L;
        C178368a2 c178368a2 = this.A0F;
        InterfaceC187048r6 interfaceC187048r6 = this.A09;
        InterfaceC22325Ajm interfaceC22325Ajm = this.A0E;
        InterfaceC165037nE interfaceC165037nE = this.A0D;
        C0X0 c0x0 = this.A03;
        AbstractC90674Kz abstractC90674Kz = this.A05;
        C6T8 c6t8 = this.A0J;
        boolean z = this.A0N;
        C134776Tz c134776Tz = this.A0C;
        InterfaceC141096ir interfaceC141096ir = this.A0B;
        C6ZV c6zv = this.A0K;
        C6ZT c6zt = this.A0G;
        boolean z2 = this.A0M;
        C1GB c1gb = this.A07;
        C1GB c183448kE = this.A06;
        C1GB c1gb2 = this.A08;
        C178178Zh c178178Zh = c178508aI.A01;
        Sticker sticker = c178508aI.A02;
        C84583wT c84583wT = (C84583wT) AbstractC272018e.A05(67372);
        C82Q c82q = (C82Q) C272118f.A01(66521);
        C178518aJ c178518aJ = (C178518aJ) C1C7.A04(fbUserSession, 68333);
        C8Z1 c8z1 = (C8Z1) C1C7.A04(fbUserSession, 68163);
        C178388a4 c178388a4 = (C178388a4) C1C7.A04(fbUserSession, 68317);
        if (c178178Zh != null) {
            c178178Zh.A01 = new InterfaceC21982Adf() { // from class: X.8aK
                public C178528aK() {
                }

                @Override // p000X.InterfaceC21982Adf
                public void CcS(Sticker sticker2, String str) {
                    C41681s6 c41681s62 = c41681s6;
                    if (c41681s62.A02 != null) {
                        c41681s62.A0S(AbstractC165627oS.A0W(sticker2, 1), "updateState:MessageComponent.onUpdateSticker");
                    }
                }
            };
        }
        if (c183448kE != null) {
            Message message = c181488gO.A03;
            ImmutableList immutableList = C2A7.A06;
            if (message.A1V != null && c82q.A01(message)) {
                C2GO c2goA0e = AbstractC165607oQ.A0e(c183448kE, c41681s6);
                c2goA0e.A1i(null);
                c2goA0e.A1e(null);
                c183448kE = c2goA0e.A2N();
            }
            if (c1gb2 == null || (videoAttachmentData = c181488gO.A02) == null) {
                i = -1;
                if (c1gb2 != null) {
                }
                boolean z3 = c1gb != null;
                if (!((C183868ky) AbstractC29061Hl.A06(c178388a4.A00, 115408)).A07(message) && !C2A7.A0c(message) && !((C8ZM) c178388a4.A05.A00.get()).A00(message) && !C2A7.A0X(message) && !C2A7.A0j(message) && (((interfaceC22304AjR2 = message.A09) == null || (c118265hNBG02 = interfaceC22304AjR2.BG0()) == null || (((immutableListBGY = c118265hNBG02.BGY()) == null || !immutableListBGY.contains(C6GL.A0k)) && !immutableListBGY.contains(C6GL.A0N))) && !C2A7.A0u(message) && !C2A7.A0w(message))) {
                    enumC182458iJA002 = ((C6TM) c178388a4.A08.A00.get()).A00(c181488gO);
                    if (EnumC182458iJ.A0O != enumC182458iJA002 || EnumC182458iJ.A0S == enumC182458iJA002) {
                        c178388a4.A0B.A00.get();
                        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312513969722628L)) {
                            if ((!c181488gO.A03() || (imageAttachmentData = (ImageAttachmentData) c181488gO.A0R.get(0)) == null || !imageAttachmentData.A0H) && EnumC182458iJ.A0Q != enumC182458iJA002 && EnumC182458iJ.A0R != enumC182458iJA002) {
                                if (z3) {
                                    enumC179498c9 = EnumC179498c9.A04;
                                    C2GO c2goA00 = C2GL.A00(c41681s6);
                                    c2goA00.A2P(c183448kE);
                                    c2goA00.A0W(1.0f);
                                    c183448kE = c2goA00.A2N();
                                } else {
                                    enumC179498c9 = EnumC179498c9.A03;
                                }
                                ThreadThemeInfo threadThemeInfoBIk = interfaceC187048r6.BIk();
                                C24750yX.A0G(fbUserSession, 0);
                                if (threadThemeInfoBIk == null || threadThemeInfoBIk.A0W == null) {
                                    boolean z4 = c84583wT.A05(fbUserSession, threadThemeInfoBIk) == null;
                                    boolean z5 = true;
                                    if (z4 && (!c181488gO.A0l || !c8z1.A06(enumC182458iJ))) {
                                        z5 = false;
                                    }
                                    c183448kE = new C183448kE(fbUserSession, c183448kE, interfaceC187048r6, enumC179498c9, c181488gO, null, false, true, true, true, true, z5, true, false);
                                }
                            }
                        }
                    }
                }
                if (c1gb != null) {
                    C26u c26uA01 = C26D.A01(c41681s6, null, 0);
                    c26uA01.A2R(C28u.STRETCH);
                    c26uA01.A2P(c1gb);
                    c26uA01.A2P(c183448kE);
                    if (i != -1) {
                        c26uA01.A1D(i);
                    }
                    c183448kE = c26uA01.A00;
                }
                c1gb = c183448kE;
                if (enumC182458iJ == EnumC182458iJ.A0S) {
                    AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                    anonymousClass273A01.A2P(c183448kE);
                    anonymousClass273A01.A0f(100.0f);
                    c1gb = anonymousClass273A01.A00;
                }
            } else {
                int i2 = videoAttachmentData.A0C;
                int i3 = videoAttachmentData.A08;
                Context context = c41681s6.A0C;
                C24750yX.A0G(context, 2);
                i = c178518aJ.A00(context, View.MeasureSpec.makeMeasureSpec(((C5R1) C273418w.A0D(c178518aJ.A03)).A03(), Integer.MIN_VALUE), i2, i3, 0, true).x;
            }
            C26u c26uA0T = AbstractC165627oS.A0T(c183448kE, c1gb2, c41681s6);
            if (i != -1) {
                c26uA0T.A1D(i);
            }
            c183448kE = c26uA0T.A00;
            if (c1gb != null) {
            }
            if (!((C183868ky) AbstractC29061Hl.A06(c178388a4.A00, 115408)).A07(message)) {
                enumC182458iJA002 = ((C6TM) c178388a4.A08.A00.get()).A00(c181488gO);
                if (EnumC182458iJ.A0O != enumC182458iJA002) {
                    c178388a4.A0B.A00.get();
                    if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312513969722628L)) {
                    }
                }
            }
            if (c1gb != null) {
            }
            c1gb = c183448kE;
            if (enumC182458iJ == EnumC182458iJ.A0S) {
            }
        }
        C2GO c2goA002 = C2GL.A00(c41681s6);
        c2goA002.A2P(c1gb);
        c2goA002.A27("message_content_view_tag");
        C1GB c1gbA2N = c2goA002.A2N();
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        C24750yX.A0G(c181488gO, 0);
        C183868ky c183868ky = (C183868ky) AbstractC29061Hl.A06(c178388a4.A00, 115408);
        Message message2 = c181488gO.A03;
        C24750yX.A0B(message2);
        if (!c183868ky.A07(message2) && ((enumC182458iJA00 = ((C6TM) c178388a4.A08.A00.get()).A00(c181488gO)) == EnumC182458iJ.A0Q || enumC182458iJA00 == EnumC182458iJ.A0R || c178388a4.A06(c181488gO))) {
            boolean z6 = c181488gO.A0a;
            ThreadThemeInfo threadThemeInfoBIk2 = interfaceC187048r6.BIk();
            C169397vs c169397vsA02 = z6 ? C84583wT.A02(threadThemeInfoBIk2) : C84583wT.A01(threadThemeInfoBIk2);
            if (c169397vsA02 != null) {
                c1gbA2N = new C183448kE(fbUserSession, c1gbA2N, interfaceC187048r6, EnumC179498c9.A03, c181488gO, c169397vsA02, false, true, true, true, true, false, false, true);
            }
        }
        c26uA012.A2P(c1gbA2N);
        boolean z7 = c181488gO.A0a;
        c26uA012.A2R(z7 ? C28u.FLEX_END : C28u.FLEX_START);
        c26uA012.A2A("message_content_container");
        if (enumC182458iJ == EnumC182458iJ.A0X && (interfaceC22304AjR = message2.A09) != null && (c118265hNBG0 = interfaceC22304AjR.BG0()) != null && (c118275hOA0y = c118265hNBG0.A0y()) != null) {
            int intValue = c118275hOA0y.getIntValue(619724639);
            C272118f.A01(67539);
            if ((AnonymousClass831.A01(fbUserSession) || intValue == 9) && (c138736efAyI = c118265hNBG0.AyI()) != null && (c119085j7A0x = c138736efAyI.A0x()) != null) {
                c26uA012.A0e(c119085j7A0x.getIntValue(113126854));
            }
        }
        C26T c26t = c26uA012.A00;
        if (z7) {
            c28u = C28u.FLEX_END;
            enumC49622Gn = EnumC49622Gn.FLEX_END;
        } else {
            c28u = C28u.FLEX_START;
            enumC49622Gn = EnumC49622Gn.FLEX_START;
        }
        C24750yX.A0G(c26t, 1);
        C24750yX.A0G(c6t8, 3);
        C24750yX.A0G(enumC182458iJ, 4);
        C24750yX.A0G(capabilities, 5);
        C24750yX.A0G(interfaceC187048r6, 6);
        C24750yX.A0G(c178368a2, 9);
        C24750yX.A0G(c0x0, 11);
        C24750yX.A0G(abstractC90674Kz, 12);
        C24750yX.A0G(interfaceC165037nE, 13);
        C24750yX.A0G(interfaceC22325Ajm, 14);
        C24750yX.A0G(fbUserSession, 24);
        Context context2 = c41681s6.A0C;
        C178548aM c178548aM = ((C178538aL) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_message_decorations_wrapper_MessageWrapperDecorationInterfaceSpec", "All", new Object[]{context2, c181488gO, enumC182458iJ, capabilities, interfaceC187048r6, c28u, enumC49622Gn, c178368a2, sticker, c0x0, abstractC90674Kz, c134776Tz, interfaceC165037nE, interfaceC22325Ajm, interfaceC22325Ajm, interfaceC22325Ajm, interfaceC22325Ajm, interfaceC22325Ajm, interfaceC22325Ajm, interfaceC22325Ajm, c6t8, interfaceC141096ir, Boolean.valueOf(z2), Boolean.valueOf(z), fbUserSession})).A00;
        int[] iArr = c178548aM.A01;
        if (iArr == null) {
            int i4 = c178548aM.A00;
            int i5 = i4;
            if (i4 == -1) {
                ?? A1N = AnonymousClass001.A1N(C178548aM.A0V(c178548aM) ? 1 : 0);
                int i6 = A1N;
                if (C178548aM.A0B(c178548aM)) {
                    i6 = A1N + 1;
                }
                int i7 = i6;
                if (C178548aM.A0D(c178548aM)) {
                    i7 = i6 + 1;
                }
                int i8 = i7;
                if (C178548aM.A0E(c178548aM)) {
                    i8 = i7 + 1;
                }
                int i9 = i8;
                if (C178548aM.A0F(c178548aM)) {
                    i9 = i8 + 1;
                }
                int i10 = i9;
                if (C178548aM.A0G(c178548aM)) {
                    i10 = i9 + 1;
                }
                int i11 = i10;
                if (C178548aM.A0Q(c178548aM)) {
                    i11 = i10 + 1;
                }
                int i12 = i11;
                if (C178548aM.A0C(c178548aM)) {
                    i12 = i11 + 1;
                }
                int i13 = i12;
                if (C178548aM.A0N(c178548aM)) {
                    i13 = i12 + 1;
                }
                int i14 = i13;
                if (C178548aM.A0M(c178548aM)) {
                    i14 = i13 + 1;
                }
                int i15 = i14;
                if (C178548aM.A09(c178548aM)) {
                    i15 = i14 + 1;
                }
                int i16 = i15;
                if (C178548aM.A0J(c178548aM)) {
                    i16 = i15 + 1;
                }
                int i17 = i16;
                if (C178548aM.A0T(c178548aM)) {
                    i17 = i16 + 1;
                }
                int i18 = i17;
                if (C178548aM.A0O(c178548aM)) {
                    i18 = i17 + 1;
                }
                int i19 = i18;
                if (C178548aM.A0L(c178548aM)) {
                    i19 = i18 + 1;
                }
                int i20 = i19;
                if (C178548aM.A03(c178548aM)) {
                    i20 = i19 + 1;
                }
                int i21 = i20;
                if (C178548aM.A02(c178548aM)) {
                    i21 = i20 + 1;
                }
                int i22 = i21;
                if (C178548aM.A0K(c178548aM)) {
                    i22 = i21 + 1;
                }
                int i23 = i22;
                if (C178548aM.A0U(c178548aM)) {
                    i23 = i22 + 1;
                }
                int i24 = i23;
                if (C178548aM.A0R(c178548aM)) {
                    i24 = i23 + 1;
                }
                int i25 = i24;
                if (C178548aM.A05(c178548aM)) {
                    i25 = i24 + 1;
                }
                int i26 = i25;
                if (C178548aM.A06(c178548aM)) {
                    i26 = i25 + 1;
                }
                int i27 = i26;
                if (C178548aM.A0I(c178548aM)) {
                    i27 = i26 + 1;
                }
                int i28 = i27;
                if (C178548aM.A07(c178548aM)) {
                    i28 = i27 + 1;
                }
                int i29 = i28;
                if (C178548aM.A04(c178548aM)) {
                    i29 = i28 + 1;
                }
                int i30 = i29;
                if (C178548aM.A0P(c178548aM)) {
                    i30 = i29 + 1;
                }
                int i31 = i30;
                if (C178548aM.A0A(c178548aM)) {
                    i31 = i30 + 1;
                }
                int i32 = i31;
                if (C178548aM.A0S(c178548aM)) {
                    i32 = i31 + 1;
                }
                int i33 = i32;
                if (C178548aM.A0H(c178548aM)) {
                    i33 = i32 + 1;
                }
                int i34 = i33;
                if (C178548aM.A08(c178548aM)) {
                    i34 = i33 + 1;
                }
                int i35 = i34;
                if (C178548aM.A01(c178548aM)) {
                    i35 = i34 + 1;
                }
                c178548aM.A00 = i35;
                i5 = i35;
            }
            iArr = new int[i5];
            int i36 = 0;
            if (C178548aM.A0V(c178548aM)) {
                iArr[0] = 24;
                i36 = 1;
            }
            if (C178548aM.A0B(c178548aM)) {
                iArr[i36] = 22;
                i36++;
            }
            if (C178548aM.A0D(c178548aM)) {
                iArr[i36] = 17;
                i36++;
            }
            if (C178548aM.A0E(c178548aM)) {
                iArr[i36] = 16;
                i36++;
            }
            if (C178548aM.A0F(c178548aM)) {
                iArr[i36] = 15;
                i36++;
            }
            if (C178548aM.A0G(c178548aM)) {
                iArr[i36] = 40;
                i36++;
            }
            if (C178548aM.A0Q(c178548aM)) {
                iArr[i36] = 5;
                i36++;
            }
            if (C178548aM.A0C(c178548aM)) {
                iArr[i36] = 20;
                i36++;
            }
            if (C178548aM.A0N(c178548aM)) {
                iArr[i36] = 4;
                i36++;
            }
            if (C178548aM.A0M(c178548aM)) {
                iArr[i36] = 3;
                i36++;
            }
            if (C178548aM.A09(c178548aM)) {
                iArr[i36] = 57;
                i36++;
            }
            if (C178548aM.A0J(c178548aM)) {
                iArr[i36] = 1;
                i36++;
            }
            if (C178548aM.A0T(c178548aM)) {
                iArr[i36] = 6;
                i36++;
            }
            if (C178548aM.A0O(c178548aM)) {
                iArr[i36] = 7;
                i36++;
            }
            if (C178548aM.A0L(c178548aM)) {
                iArr[i36] = 55;
                i36++;
            }
            if (C178548aM.A03(c178548aM)) {
                iArr[i36] = 67;
                i36++;
            }
            if (C178548aM.A02(c178548aM)) {
                iArr[i36] = 47;
                i36++;
            }
            if (C178548aM.A0K(c178548aM)) {
                iArr[i36] = 8;
                i36++;
            }
            if (C178548aM.A0U(c178548aM)) {
                iArr[i36] = 61;
                i36++;
            }
            if (C178548aM.A0R(c178548aM)) {
                iArr[i36] = 13;
                i36++;
            }
            if (C178548aM.A05(c178548aM)) {
                iArr[i36] = 37;
                i36++;
            }
            if (C178548aM.A06(c178548aM)) {
                iArr[i36] = 39;
                i36++;
            }
            if (C178548aM.A0I(c178548aM)) {
                iArr[i36] = 50;
                i36++;
            }
            if (C178548aM.A07(c178548aM)) {
                iArr[i36] = 48;
                i36++;
            }
            if (C178548aM.A04(c178548aM)) {
                iArr[i36] = 49;
                i36++;
            }
            if (C178548aM.A0P(c178548aM)) {
                iArr[i36] = 10;
                i36++;
            }
            if (C178548aM.A0A(c178548aM)) {
                iArr[i36] = 11;
                i36++;
            }
            if (C178548aM.A0S(c178548aM)) {
                iArr[i36] = 12;
                i36++;
            }
            if (C178548aM.A0H(c178548aM)) {
                iArr[i36] = 46;
                i36++;
            }
            if (C178548aM.A08(c178548aM)) {
                iArr[i36] = 60;
                i36++;
            }
            if (C178548aM.A01(c178548aM)) {
                iArr[i36] = 62;
            }
            c178548aM.A01 = iArr;
        }
        int i37 = 0;
        for (int i38 : iArr) {
            ?? A0W = c178548aM.A0W(c26t, c41681s6, i38, i37);
            if (A0W != 0) {
                context2.getResources();
                AtomicInteger atomicInteger = C1Y5.A04;
                atomicInteger.getAndIncrement();
                C1YE c1ye = c178548aM.A0i;
                c1ye.A05("messaging.threadview.message.decorations.wrapper.MessageWrapperDecorationInterfaceSpec", "getExtraTopMargin");
                c1ye.A00();
                Resources resources = context2.getResources();
                atomicInteger.getAndIncrement();
                c1ye.A05("messaging.threadview.message.decorations.wrapper.MessageWrapperDecorationInterfaceSpec", "getExtraBottomMargin");
                if (i38 == 16) {
                    try {
                        if (C178548aM.A0E(c178548aM)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.powerups.giftbox.overlaydecoration.GiftBoxMessageOverlayDecoration", "getExtraBottomMargin");
                            try {
                                try {
                                    C24750yX.A0G(resources, 0);
                                    iMax = Math.max(0, C0CS.A03(resources, 1.0f) - i37);
                                    j = c1ye.A00;
                                    if (Systrace.A0F(j)) {
                                        C0CT.A00(j, 820237276);
                                    }
                                    i37 += iMax;
                                    c26t = A0W;
                                } catch (Exception e) {
                                    throw e;
                                }
                            } finally {
                            }
                        }
                        c1ye.A00();
                        iMax = 0;
                        i37 += iMax;
                        c26t = A0W;
                    } finally {
                        c1ye.A00();
                    }
                } else {
                    if (i38 == 4 && C178548aM.A0N(c178548aM)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.threadview.interfaceextensions.pill.MessagePillsDecoration", "getExtraBottomMargin");
                        iMax = MessagePillsDecoration.A00(resources, i37);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                        i37 += iMax;
                        c26t = A0W;
                    }
                    c1ye.A00();
                    iMax = 0;
                    i37 += iMax;
                    c26t = A0W;
                }
            }
        }
        C26u c26uA013 = C26D.A01(c41681s6, null, 0);
        c26uA013.A2A("message_container");
        c26uA013.A20(AnonymousClass277.TOP, c26uA013.A02.A04(c178388a4.A01(c181488gO)));
        c26uA013.A2P(c26t);
        c26uA013.A1x(AnonymousClass277.ALL, 12.0f);
        c26uA013.A2C("msg_parent");
        c26uA013.A1n(EnumC51922Rv.GLOBAL);
        c26uA013.A1a(c6zv != null ? c41681s6.A06(C1GE.A03, C8a5.class, "MessageComponent", null, 2082071934) : null);
        c26uA013.A1g(c6zt != null ? c41681s6.A06(C1GE.A03, C8a5.class, "MessageComponent", null, 1946078690) : null);
        c26uA013.A1i(c41681s6.A06(C1GE.A03, C8a5.class, "MessageComponent", null, -1336101728));
        return c26uA013.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C178508aI();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C178508aI c178508aI = (C178508aI) abstractC64162vT;
        C178178Zh c178178Zh = this.A0A;
        c178508aI.A01 = c178178Zh != null ? c178178Zh : null;
        c178508aI.A00 = null;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A06, this.A0L, this.A0K, this.A0B, this.A0D, Integer.valueOf(this.A00), Integer.valueOf(this.A01), Integer.valueOf(this.A02), this.A04, this.A03, this.A0H, this.A0E, this.A0G, this.A0C, Boolean.valueOf(this.A0M), this.A0A, Boolean.valueOf(this.A0N), this.A0I, C18N.A0g(), this.A07, this.A0F, this.A09, this.A05, this.A0J, this.A08};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C8a5 c8a5 = (C8a5) super.makeShallowCopy();
        C1GB c1gb = c8a5.A06;
        c8a5.A06 = c1gb != null ? c1gb.makeShallowCopy() : null;
        C1GB c1gb2 = c8a5.A07;
        c8a5.A07 = c1gb2 != null ? c1gb2.makeShallowCopy() : null;
        C1GB c1gb3 = c8a5.A08;
        c8a5.A08 = c1gb3 != null ? c1gb3.makeShallowCopy() : null;
        return c8a5;
    }
}
