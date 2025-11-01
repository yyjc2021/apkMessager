package p000X;

import android.content.Context;
import android.text.SpannedString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.contextualmessage.model.ContextualMessageEntity;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;
import com.facebook.xapp.messaging.threadview.model.inlineentity.InlineEntityMetadata;
import com.facebook.xapp.messaging.threadview.model.inlineentity.aibot.task.ContextualMessageInlineEntity;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: X.7vh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169287vh implements InterfaceC22152Agc {
    public final C273418w A00;
    public final AnonymousClass709 A01;
    public final C0K4 A02;
    public final C188138tl A03;
    public final InterfaceC22051Aen A04;
    public final InterfaceC22290AjA A05;
    public final AbstractC187958sr A06;
    public final AnonymousClass277 A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;

    public C169287vh(C188138tl c188138tl, InterfaceC22051Aen interfaceC22051Aen, InterfaceC22290AjA interfaceC22290AjA, AbstractC187958sr abstractC187958sr, AnonymousClass277 anonymousClass277, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11) {
        C24750yX.A0G(interfaceC22290AjA, 1);
        C24750yX.A0G(anonymousClass277, 16);
        this.A05 = interfaceC22290AjA;
        this.A06 = abstractC187958sr;
        this.A09 = z;
        this.A04 = interfaceC22051Aen;
        this.A08 = z2;
        this.A0H = z3;
        this.A0G = z4;
        this.A0I = z5;
        this.A0C = z6;
        this.A0D = z7;
        this.A0A = z8;
        this.A0B = z9;
        this.A0F = z10;
        this.A07 = anonymousClass277;
        this.A0E = z11;
        this.A03 = c188138tl;
        this.A02 = AnonymousClass016.A00(C0RG.A01, C169297vi.A00);
        this.A00 = C273518x.A00(67659);
        this.A01 = AnonymousClass709.A0e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0195  */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C1GB A00(FbUserSession fbUserSession, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, C5W2 c5w2, C169287vh c169287vh, CharSequence charSequence, int i) {
        C5W2 c5w22;
        boolean z;
        boolean z2;
        int i2;
        boolean z3;
        Map map;
        List list;
        String str;
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        C131006Ej c131006Ej = c131016Ek.A01;
        HeterogeneousMap heterogeneousMap = c131006Ej.A01;
        C169317vk c169317vk = (C169317vk) heterogeneousMap.A00(C169317vk.A01);
        C130986Ec c130986Ec = (C130986Ec) heterogeneousMap.A00(C130986Ec.A01);
        C6Ed c6Ed = c130986Ec != null ? c130986Ec.A00 : null;
        AbstractC187088rA abstractC187088rA = (AbstractC187088rA) c131016Ek.A00;
        C186428py c186428py = (C186428py) abstractC187088rA.B09(AnonymousClass692.A00);
        Capabilities capabilities = c131006Ej.A00;
        if (c186428py == null || (str = c186428py.A00) == null || !c131006Ej.A06) {
            c5w22 = c5w2;
        } else {
            if ((c6Ed != null ? c6Ed.A00 : null) == C0RG.A0C) {
                C113905Vz c113905Vz = new C113905Vz(c5w2);
                c113905Vz.A02 = str;
                c5w22 = new C5W2(c113905Vz);
            }
        }
        if (c169317vk != null && (list = c169317vk.A00) != null) {
            InterfaceC164647mX interfaceC164647mXA6k = c5w22.A6k(C170687y0.A00, new C7y1(ImmutableList.copyOf((Collection) list)));
            C24750yX.A0K(interfaceC164647mXA6k, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.text.TextMessage");
            c5w22 = (C5W2) interfaceC164647mXA6k;
        }
        C169327vl c169327vl = (C169327vl) heterogeneousMap.A00(C169327vl.A02);
        if (c169327vl != null) {
            ContextualMessageEntity contextualMessageEntity = c169327vl.A00;
            C03R c03r = contextualMessageEntity.A02;
            ContextualMessageInlineEntity contextualMessageInlineEntity = new ContextualMessageInlineEntity(contextualMessageEntity);
            C130016Aa c130016Aa = C130016Aa.A00;
            InlineEntityMetadata inlineEntityMetadata = (InlineEntityMetadata) abstractC187088rA.B09(c130016Aa);
            if (inlineEntityMetadata != null) {
                LinkedHashMap linkedHashMapA04 = C05A.A04(inlineEntityMetadata.A00);
                ?? A07 = (List) linkedHashMapA04.get(c03r);
                if (A07 == 0) {
                    A07 = C24750yX.A07(contextualMessageInlineEntity);
                } else if ((A07 instanceof Collection) && A07.isEmpty()) {
                    A07 = AnonymousClass001.A0v(A07);
                    A07.add(contextualMessageInlineEntity);
                } else {
                    Iterator it = A07.iterator();
                    while (it.hasNext()) {
                        if (it.next() instanceof ContextualMessageInlineEntity) {
                            break;
                        }
                    }
                    A07 = AnonymousClass001.A0v(A07);
                    A07.add(contextualMessageInlineEntity);
                }
                linkedHashMapA04.put(c03r, A07);
                z3 = inlineEntityMetadata.A01;
                map = linkedHashMapA04;
            } else {
                Map mapA0x = C18O.A0x(c03r, C24750yX.A07(contextualMessageInlineEntity));
                z3 = c169327vl.A01;
                map = mapA0x;
            }
            InterfaceC164647mX interfaceC164647mXA6k2 = c5w22.A6k(c130016Aa, new InlineEntityMetadata(map, z3));
            C24750yX.A0K(interfaceC164647mXA6k2, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.text.TextMessage");
            c5w22 = (C5W2) interfaceC164647mXA6k2;
        }
        C188138tl c188138tl = c169287vh.A03;
        if (c188138tl != null) {
            C26u c26uA01 = C26D.A01(c44101wk, null, 0);
            AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
            c26uA01.A1t(anonymousClass277, 0.0f);
            c26uA01.A1s(anonymousClass277, 0.0f);
            C169337vm c169337vm = (C169337vm) c169287vh.A02.getValue();
            Integer numValueOf = Integer.valueOf(c169287vh.A04.AzN(c5w2));
            boolean z4 = c169287vh.A09;
            C169357vo c169357vo = C169357vo.A00;
            AbstractC187958sr abstractC187958sr = c169287vh.A06;
            boolean z5 = c169287vh.A08;
            if (c169287vh.A0H) {
                z = c5w2.A0F ? false : true;
            }
            c26uA01.A2P(new C9OV(fbUserSession, c188138tl, c6ba, c169357vo, capabilities, c5w22, c169337vm, abstractC187958sr, c169287vh.A07, charSequence, numValueOf, i, z4, z5, z, c169287vh.A0I, c169287vh.A0C, c169287vh.A0D, c169287vh.A0A, c169287vh.A0B, c169287vh.A0E));
            return c26uA01.A00;
        }
        C169337vm c169337vm2 = (C169337vm) c169287vh.A02.getValue();
        String str2 = c5w22.A08;
        int iAzN = c169287vh.A04.AzN(c5w2);
        boolean z6 = c169287vh.A09;
        C169357vo c169357vo2 = C169357vo.A00;
        AbstractC187958sr abstractC187958sr2 = c169287vh.A06;
        boolean z7 = c169287vh.A08;
        if (c169287vh.A0H) {
            z2 = c5w2.A0F ? false : true;
        }
        boolean z8 = c169287vh.A0I;
        boolean z9 = c169287vh.A0C;
        boolean z10 = c169287vh.A0D;
        boolean z11 = c169287vh.A0A;
        boolean z12 = c169287vh.A0B;
        AnonymousClass277 anonymousClass2772 = c169287vh.A07;
        boolean z13 = c169287vh.A0E;
        if (c5w22.A0F) {
            i2 = c169287vh.A0F ? 0 : 2132344837;
        }
        return C169337vm.A00(fbUserSession, c44101wk, c6ba, c169357vo2, capabilities, c5w22, c169337vm2, abstractC187958sr2, anonymousClass2772, charSequence, null, Integer.valueOf(iAzN), Integer.valueOf(i2), null, str2, Integer.MAX_VALUE, i, z6, z7, z2, z8, z9, z10, z11, z12, z13);
    }

    @Override // p000X.InterfaceC22152Agc
    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
        return this.A01;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C130956Dz c130956Dz;
        CharSequence charSequence;
        AbstractC187088rA abstractC187088rAA01;
        C9HJ c9hj;
        String str;
        boolean zEquals;
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(c6ba, 1);
        C24750yX.A0G(interfaceC21908AcS, 2);
        C24750yX.A0G(list, 4);
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        C5W2 c5w2 = (C5W2) c131016Ek.A00;
        InterfaceC22290AjA interfaceC22290AjA = this.A05;
        Context context = c44101wk.A0C;
        C24750yX.A0C(context);
        int iBIY = interfaceC22290AjA.BIY(context, c5w2);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        if (i == 0) {
            C0M4 c0m4 = this.A00.A00;
            C169307vj c169307vj = (C169307vj) c0m4.get();
            C24750yX.A0G(c5w2, 0);
            if (c169307vj.A03.get() && C6EI.A09(c5w2)) {
                C169307vj c169307vj2 = (C169307vj) c0m4.get();
                C24750yX.A0G(fbUserSessionA06, 0);
                Map map = c169307vj2.A02;
                String str2 = (String) AbstractC12100Xa.A0O(map.keySet());
                if (str2 != null && (c9hj = (C9HJ) map.get(str2)) != null && (str = c9hj.A04) != null && ((zEquals = str.equals("user_message")) || str.equals("pill_question"))) {
                    String str3 = zEquals ? "flow_user_message_end" : "flow_pill_question_end";
                    int iHashCode = str2.hashCode();
                    C169307vj.A00(c169307vj2, "first_bot_reply_received", iHashCode);
                    C169307vj.A00(c169307vj2, str3, iHashCode);
                    Integer num = C0RG.A0N;
                    C273418w c273418w = c169307vj2.A01;
                    AbstractC85643yp.A01(C273418w.A0C(c273418w), num, "default_id", TimeUnit.NANOSECONDS, 730604276, iHashCode);
                    C9HJ c9hj2 = (C9HJ) map.get(str2);
                    if (c9hj2 != null && c9hj2.A04 != null && map.get(str2) != null) {
                        C273418w.A0C(c273418w).markerEnd(730604276, iHashCode, (short) 2);
                        map.remove(str2);
                    }
                    AbstractC168947v7.A00();
                    AbstractC168947v7.A00();
                    AbstractC168947v7.A00();
                    AbstractC168947v7.A00();
                    AbstractC168947v7.A00();
                    AbstractC168947v7.A00();
                    AbstractC168947v7.A00();
                    String str4 = c5w2.A0A;
                    Map mapA0y = AbstractC93754aD.A0y("inbox_session_id", c5w2.A08, C18N.A17("offline_threading_id", str4 != null ? str4 : ""));
                    Locale locale = Locale.ROOT;
                    String strA1B = AbstractC93734aB.A1B(locale, "BOT_REPLY");
                    String strA1B2 = AbstractC93734aB.A1B(locale, "IN_THREAD_BOT_REPLY");
                    C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(AbstractC204409mz.A00), "business_ai_agent_ux");
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A7f("page_id", "");
                        c62112rgA0A.A7f(TraceFieldType.AdhocEventName, strA1B);
                        c62112rgA0A.A7f(AbstractC44809L6o.A00(118), strA1B2);
                        c62112rgA0A.A7f("event_target_id", null);
                        c62112rgA0A.A7f("event_target_index", null);
                        c62112rgA0A.A6Z("event_target_info", mapA0y);
                        c62112rgA0A.A7f("biz_ai_agent_mode", null);
                        c62112rgA0A.A7f("ad_id", null);
                        c62112rgA0A.A7f("pill_id", "");
                        c62112rgA0A.A7f("ad_impression_token", null);
                        c62112rgA0A.A7f("prompt_info", null);
                        C62112rg.A06(c62112rgA0A, "fbm");
                        c62112rgA0A.A7f("voice_session_id", null);
                        c62112rgA0A.Beo();
                    }
                }
            }
        }
        BotResponseMetadata botResponseMetadata = (BotResponseMetadata) c5w2.B09(C1299469t.A00);
        if ((botResponseMetadata != null ? botResponseMetadata.A08 : null) != C0RG.A01) {
            return A00(fbUserSessionA06, c44101wk, c6ba, interfaceC21908AcS, c5w2, this, null, iBIY);
        }
        AbstractC187958sr abstractC187958sr = this.A06;
        if (abstractC187958sr == null || (abstractC187088rAA01 = abstractC187958sr.A01(c131016Ek.A01.A00, c5w2)) == null || (c130956Dz = (C130956Dz) abstractC187088rAA01.B09(C130946Dy.A00)) == null) {
            c130956Dz = (C130956Dz) c5w2.B09(C130946Dy.A00);
        }
        String strAMf = c6ba.AMf(c5w2.A03);
        C24750yX.A0C(strAMf);
        if (c130956Dz == null || (charSequence = c130956Dz.A00) == null) {
            charSequence = strAMf;
        }
        SpannedString spannedString = new SpannedString(charSequence);
        C24750yX.A0G(fbUserSessionA06, 0);
        return new C38547IPo(spannedString, fbUserSessionA06, new C21747AZi(fbUserSessionA06, c44101wk, c6ba, interfaceC21908AcS, c5w2, this, iBIY), iBIY, 16, 1000L);
    }
}
