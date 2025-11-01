package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.publicchats.plugins.seencount.customxmalayoutwrapperdecoration.BroadcastChannelSeenCountCustomXMALayoutWrapper;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.BitSet;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.95t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1924995t extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C0X0 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187048r6 A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C181488gO A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Capabilities A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A06;

    public C1924995t() {
        super("CustomXMALayoutComponent");
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03a6 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v27, types: [boolean, int] */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gbA2N;
        long j;
        long j2;
        C1GB c1gb;
        C1GB c1gb2;
        C1GB c1gb3;
        boolean zA0F;
        C181488gO c181488gO = this.A04;
        InterfaceC187048r6 interfaceC187048r6 = this.A03;
        Capabilities capabilities = this.A05;
        C1GB c1gb4 = this.A02;
        C0X0 c0x0 = this.A00;
        FbUserSession fbUserSession = this.A01;
        String str = this.A06;
        C178388a4 c178388a4 = (C178388a4) C1C7.A04(fbUserSession, 68317);
        boolean zEquals = "ADMIN".equals(str);
        if (zEquals) {
            C1289965x c1289965x = new C1289965x();
            c1289965x.A00(AbstractC165627oS.A04(c41681s6.A0C));
            C1290065y c1290065y = new C1290065y(c1289965x);
            C26u c26uA01 = C26D.A01(c41681s6, null, 0);
            Message message = c181488gO.A03;
            String strA13 = AbstractC93734aB.A13(message);
            C8ZU c8zuA2N = null;
            if (!TextUtils.isEmpty(strA13)) {
                C1C7.A04(fbUserSession, 68317);
                if (!C2A7.A0u(message)) {
                    C8ZT c8zt = new C8ZT(null, null, null, strA13, true);
                    C8ZV c8zv = new C8ZV(c41681s6, new C8ZU());
                    C8ZU c8zu = c8zv.A01;
                    c8zu.A00 = fbUserSession;
                    BitSet bitSet = c8zv.A02;
                    bitSet.set(1);
                    c8zu.A02 = c8zt;
                    bitSet.set(3);
                    c8zu.A01 = interfaceC187048r6;
                    bitSet.set(2);
                    c8zu.A04 = capabilities;
                    bitSet.set(0);
                    c8zuA2N = c8zv.A2N();
                }
            }
            c26uA01.A2P(c8zuA2N);
            c26uA01.A0e(270.0f);
            C65w c65wA05 = C1289865v.A05(c41681s6);
            c65wA05.A2Q(fbUserSession);
            c65wA05.A2R(c1gb4);
            c65wA05.A2P(interfaceC187048r6.BJE());
            C1289865v c1289865v = c65wA05.A01;
            c1289865v.A05 = c1290065y;
            c1289865v.A07 = true;
            c1gbA2N = AbstractC165607oQ.A0X(c26uA01, c65wA05.A2N());
        } else {
            C2GO c2goA0e = AbstractC165607oQ.A0e(c1gb4, c41681s6);
            c2goA0e.A0K();
            c1gbA2N = c2goA0e.A2N();
        }
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0T();
        anonymousClass273A01.A2V();
        anonymousClass273A01.A10(zEquals ? 54.0f : 0.0f);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        anonymousClass273A01.A20(anonymousClass277, anonymousClass273A01.A02.A04(c178388a4.A01(c181488gO)));
        anonymousClass273A01.A2P(c1gbA2N);
        C1GB c1gb5 = anonymousClass273A01.A00;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, c1gb5);
        int iA0A = AbstractC165627oS.A0A(c181488gO, capabilities, 2);
        C24750yX.A0G(interfaceC187048r6, 4);
        C18O.A1O(c0x0, 5, fbUserSession);
        Context context = c41681s6.A0C;
        C96M c96m = ((C96N) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_message_decorations_customxmalayoutwrapper_CustomXMALayoutWrapperDecorationInterfaceSpec", "All", new Object[]{context, c181488gO, capabilities, interfaceC187048r6, c0x0, fbUserSession})).A00;
        int[] iArr = c96m.A02;
        if (iArr == null) {
            int i = c96m.A00;
            int i2 = i;
            if (i == -1) {
                ?? A1N = AnonymousClass001.A1N(C96M.A01(c96m) ? 1 : 0);
                int i3 = A1N;
                if (C96M.A03(c96m)) {
                    i3 = A1N + 1;
                }
                int i4 = i3;
                if (C96M.A02(c96m)) {
                    i4 = i3 + 1;
                }
                c96m.A00 = i4;
                i2 = i4;
            }
            iArr = new int[i2];
            int i5 = 0;
            if (C96M.A01(c96m)) {
                iArr[0] = 2;
                i5 = 1;
            }
            if (C96M.A03(c96m)) {
                iArr[i5] = iA0A;
                i5++;
            }
            if (C96M.A02(c96m)) {
                iArr[i5] = zA0Q ? 1 : 0;
            }
            c96m.A02 = iArr;
        }
        for (int i6 : iArr) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c96m.A09;
            c1ye.A05("messaging.threadview.message.decorations.customxmalayoutwrapper.CustomXMALayoutWrapperDecorationInterfaceSpec", "wrapComponent");
            if (i6 == 2) {
                try {
                    if (C96M.A01(c96m)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.pinnedmessages.production.customxmalayoutwrapperdecoration.PinnedCustomXMALayoutWrapperDecorationImplementation", "wrapComponent");
                        try {
                            try {
                                C181488gO c181488gO2 = c96m.A0A;
                                FbUserSession fbUserSession2 = c96m.A07;
                                C24750yX.A0G(c181488gO2, 4);
                                C24750yX.A0G(fbUserSession2, 5);
                                C26u c26uA012 = C26D.A01(c41681s6, null, 0);
                                c26uA012.A2S(EnumC49622Gn.FLEX_END);
                                c26uA012.A2P(c1gb5);
                                boolean z = c181488gO2.A0a;
                                C26u c26uA013 = C26D.A01(c41681s6, null, 0);
                                c26uA013.A0R();
                                c26uA013.A1v(anonymousClass277, 6.0f);
                                c26uA013.A1v(z ? AnonymousClass277.END : AnonymousClass277.START, 12.0f);
                                C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
                                AbstractC272018e.A05(68109);
                                boolean zA1X = C18N.A1X(C1CO.A03(), 72341903693193117L);
                                int i7 = C01892.in_product_creative_assets_messenger_pinned_messages_alpha;
                                if (zA1X) {
                                    i7 = C01892.in_product_creative_assets_msgr_pushpin;
                                }
                                c49312FhA05.A2R(i7);
                                c49312FhA05.A1X(new C45441zC(Float.valueOf(z ? -1.0f : 1.0f)));
                                c49312FhA05.A0p(16.0f);
                                c49312FhA05.A0a(16.0f);
                                C1GB c1gbA0X = AbstractC165607oQ.A0X(c26uA012, AbstractC165607oQ.A0X(c26uA013, c49312FhA05.A2N()));
                                j2 = c1ye.A00;
                                c1gb = c1gbA0X;
                                if (Systrace.A0F(j2)) {
                                    c1gb2 = c1gbA0X;
                                    C0CT.A00(j2, 820237276);
                                    c1gb = c1gb2;
                                }
                                c1ye.A00();
                                c1gb3 = c1gb;
                                if (c1gb3 != null) {
                                    context.getResources();
                                    atomicInteger.getAndIncrement();
                                    c1ye.A05("messaging.threadview.message.decorations.customxmalayoutwrapper.CustomXMALayoutWrapperDecorationInterfaceSpec", "getExtraTopMargin");
                                    c1ye.A00();
                                    context.getResources();
                                    atomicInteger.getAndIncrement();
                                    c1ye.A05("messaging.threadview.message.decorations.customxmalayoutwrapper.CustomXMALayoutWrapperDecorationInterfaceSpec", "getExtraBottomMargin");
                                    c1ye.A00();
                                    c1gb5 = c1gb3;
                                }
                            } catch (Exception e) {
                                throw e;
                            }
                        } catch (Throwable th) {
                            th = th;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            C0CT.A00(j, 820237276);
                            throw th;
                        }
                    }
                    c1ye.A00();
                } catch (Throwable th2) {
                    c1ye.A00();
                    throw th2;
                }
            } else if (i6 == iA0A) {
                if (C96M.A03(c96m)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.threadview.interfaceextensions.customxmalayoutsendercontext.CustomXMALayoutSenderContextDecoration", "wrapComponent");
                    try {
                        try {
                            C181488gO c181488gO3 = c96m.A0A;
                            InterfaceC187048r6 interfaceC187048r62 = c96m.A08;
                            C0X0 c0x02 = c96m.A06;
                            FbUserSession fbUserSession3 = c96m.A07;
                            C24750yX.A0G(c181488gO3, 2);
                            C24750yX.A0G(interfaceC187048r62, iA0A);
                            C24750yX.A0G(c0x02, 4);
                            C24750yX.A0G(fbUserSession3, 5);
                            C177638Wc c177638Wc = null;
                            C8b2 c8b2 = (C8b2) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_message_decorations_sendercontext_SenderContextDecorationInterfaceSpec", "All", new Object[]{context, c181488gO3, interfaceC187048r62, c0x02, fbUserSession3, null});
                            CharSequence charSequenceA02 = c8b2.A02();
                            Resources resources = context.getResources();
                            C24750yX.A0C(resources);
                            int dimensionPixelSize = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190015) + (resources.getDimensionPixelSize(EnumC45451zD.A04.sizeRes) * 2);
                            if (charSequenceA02 != null && !C2TH.A07(c181488gO3.A05)) {
                                C177678Wh c177678Wh = new C177678Wh(c41681s6, new C177638Wc());
                                c177638Wc = c177678Wh.A01;
                                c177638Wc.A00 = fbUserSession3;
                                BitSet bitSet2 = c177678Wh.A02;
                                bitSet2.set(zA0Q ? 1 : 0);
                                boolean z2 = c181488gO3.A0a;
                                c177638Wc.A04 = z2 ? C28u.FLEX_END : C28u.FLEX_START;
                                bitSet2.set(0);
                                c177638Wc.A05 = charSequenceA02;
                                bitSet2.set(2);
                                c177638Wc.A03 = interfaceC187048r62;
                                bitSet2.set(iA0A);
                                c177638Wc.A01 = c8b2.A00();
                                c177638Wc.A06 = c8b2.A05();
                                c8b2.A03();
                                c8b2.A03();
                                c8b2.A03();
                                C178918b3 c178918b3 = c8b2.A00;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye2 = c178918b3.A0W;
                                c1ye2.A05("messaging.threadview.message.decorations.sendercontext.SenderContextDecorationInterfaceSpec", "getImageClickHandler");
                                c1ye2.A00();
                                c177638Wc.A02 = c8b2.A01();
                                c177678Wh.A1y(AnonymousClass277.START, z2 ? dimensionPixelSize : 0);
                                AnonymousClass277 anonymousClass2772 = AnonymousClass277.END;
                                if (z2) {
                                    dimensionPixelSize = 0;
                                }
                                c177678Wh.A1y(anonymousClass2772, dimensionPixelSize);
                                c177678Wh.A2C("sender_context");
                                c177678Wh.A0S();
                                AbstractC165627oS.A1F(c177678Wh, bitSet2, c177678Wh.A03, 4);
                            }
                            c8b2.A04();
                            C26u c26uA014 = C26D.A01(c41681s6, null, 0);
                            c26uA014.A2P(c177638Wc);
                            C2GO c2goA00 = C2GL.A00(c41681s6);
                            c2goA00.A2P(c1gb5);
                            c2goA00.A2C("sender_context_content");
                            c2goA00.A1n(EnumC51922Rv.GLOBAL);
                            c2goA00.A2F(false);
                            c26uA014.A2P(c2goA00.A2N());
                            c26uA014.A2R(C2A7.A0u(c181488gO3.A03) ? C28u.STRETCH : c181488gO3.A0a ? C28u.FLEX_END : C28u.FLEX_START);
                            C1GB c1gb6 = c26uA014.A00;
                            long j3 = c1ye.A00;
                            if (Systrace.A0F(j3)) {
                                C0CT.A00(j3, 820237276);
                            }
                            c1ye.A00();
                            c1gb3 = c1gb6;
                            if (c1gb3 != null) {
                            }
                        } catch (Exception e2) {
                            throw e2;
                        }
                    } finally {
                        th = th;
                        if (!zA0F) {
                        }
                        C0CT.A00(j, 820237276);
                        throw th;
                    }
                }
                c1ye.A00();
            } else {
                if (i6 == zA0Q && C96M.A02(c96m)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.publicchats.seencount.customxmalayoutwrapperdecoration.BroadcastChannelSeenCountCustomXMALayoutWrapper", "wrapComponent");
                    try {
                        try {
                            BroadcastChannelSeenCountCustomXMALayoutWrapper broadcastChannelSeenCountCustomXMALayoutWrapper = c96m.A01;
                            C1GB c1gbA00 = C94Y.A00(broadcastChannelSeenCountCustomXMALayoutWrapper.A00, c1gb5, c41681s6, broadcastChannelSeenCountCustomXMALayoutWrapper.A01, broadcastChannelSeenCountCustomXMALayoutWrapper.A02);
                            j2 = c1ye.A00;
                            c1gb2 = c1gbA00;
                            c1gb = c1gbA00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                                c1gb = c1gb2;
                            }
                            c1ye.A00();
                            c1gb3 = c1gb;
                            if (c1gb3 != null) {
                            }
                        } catch (Exception e3) {
                            throw e3;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        C0CT.A00(j, 820237276);
                        throw th;
                    }
                }
                c1ye.A00();
            }
        }
        return c1gb5;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A05, this.A01, this.A00, this.A04, this.A03, this.A06};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C1924995t c1924995t = (C1924995t) super.makeShallowCopy();
        c1924995t.A02 = AbstractC93754aD.A0R(c1924995t.A02);
        return c1924995t;
    }
}
