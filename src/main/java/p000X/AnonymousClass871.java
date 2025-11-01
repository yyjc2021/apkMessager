package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;
import com.facebook.xapp.messaging.xma.event.OnXmaCtaClicked;
import com.facebook.xapp.messaging.xma.event.XmaClickEvent;
import com.facebook.xapp.messaging.xma.event.XmaImpressionEvent;
import java.util.List;

/* renamed from: X.871, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass871 implements InterfaceC30531Og {
    public final Context A00;
    public final FbUserSession A01;
    public final AnonymousClass873 A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final ThreadKey A06;
    public final EnumC28021Bz A07;

    public AnonymousClass871(Context context, FbUserSession fbUserSession, ThreadKey threadKey, EnumC28021Bz enumC28021Bz) {
        C24750yX.A0G(threadKey, 1);
        C24750yX.A0G(context, 3);
        C24750yX.A0G(fbUserSession, 4);
        this.A06 = threadKey;
        this.A07 = enumC28021Bz;
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A05 = C273518x.A00(66024);
        this.A04 = C273318u.A00(69108);
        this.A03 = C273318u.A00(69313);
        AbstractC272018e.A05(67714);
        this.A02 = new AnonymousClass873(String.valueOf(threadKey.A0w()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v0, types: [java.util.List] */
    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        Object objA07;
        List list;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        int iHashCode = str.hashCode();
        if (iHashCode != -1475264134) {
            if (iHashCode != -936730476) {
                if (iHashCode == 893449391 && str.equals("com.facebook.xapp.messaging.xma.event.XmaImpressionEvent")) {
                    XmaImpressionEvent xmaImpressionEvent = (XmaImpressionEvent) interfaceC872644c;
                    C24750yX.A0G(xmaImpressionEvent, 0);
                    Integer num = xmaImpressionEvent.A01;
                    EnumC125845w6 enumC125845w6 = (num == null || num.intValue() != 3) ? null : EnumC125845w6.A0X;
                    C5w7 c5w7 = (C5w7) this.A05.A00.get();
                    FbUserSession fbUserSession = this.A01;
                    ThreadKey threadKey = this.A06;
                    Context context = this.A00;
                    C113955Wf c113955Wf = xmaImpressionEvent.A00;
                    C5w7.A0B(context, null, enumC125845w6, EnumC125855w8.XMA_IMPRESSION, fbUserSession, c5w7, threadKey, this.A07, c113955Wf, C83s.A02(c113955Wf) ? C5w7.A06(c113955Wf, null) : null, C5w7.A04(context, c5w7, threadKey, c113955Wf, null));
                    C6XU c6xu = (C6XU) C1C7.A02(null, fbUserSession, 68134);
                    Integer num2 = c113955Wf.A09;
                    if (num2 == null || num2.intValue() != 17) {
                        C6XU.A01(threadKey, c6xu, ((AbstractC187088rA) c113955Wf).A08);
                    }
                    BotResponseMetadata botResponseMetadata = (BotResponseMetadata) c113955Wf.B09(C1299469t.A00);
                    if ((botResponseMetadata != null ? botResponseMetadata.A02 : null) == EnumC142716lv.A02) {
                        ((C27799D4w) C273418w.A0D(this.A03)).A02(threadKey, AbstractC93744aC.A0n(threadKey));
                        return;
                    }
                    return;
                }
            } else if (str.equals("com.facebook.xapp.messaging.xma.event.XmaClickEvent")) {
                XmaClickEvent xmaClickEvent = (XmaClickEvent) interfaceC872644c;
                C24750yX.A0G(xmaClickEvent, 0);
                Integer num3 = xmaClickEvent.A01;
                if (num3 == null || num3.intValue() != 3) {
                    return;
                }
                ((C5w7) C273418w.A0D(this.A05)).A0H(this.A00, EnumC125845w6.A0X, this.A01, this.A06, null, xmaClickEvent.A00);
                return;
            }
        } else if (str.equals("com.facebook.xapp.messaging.xma.event.OnXmaCtaClicked")) {
            OnXmaCtaClicked onXmaCtaClicked = (OnXmaCtaClicked) interfaceC872644c;
            C24750yX.A0G(onXmaCtaClicked, 0);
            InterfaceC1519178w interfaceC1519178w = onXmaCtaClicked.A00;
            EnumC125845w6 enumC125845w62 = interfaceC1519178w instanceof C130906Du ? ((C130906Du) interfaceC1519178w).A02 : null;
            Integer num4 = onXmaCtaClicked.A02;
            C5w7 c5w72 = (C5w7) this.A05.A00.get();
            FbUserSession fbUserSession2 = this.A01;
            C113955Wf c113955Wf2 = onXmaCtaClicked.A01;
            ThreadKey threadKey2 = this.A06;
            if (num4 != null) {
                Context context2 = this.A00;
                String strValueOf = String.valueOf(num4);
                String strValueOf2 = String.valueOf(enumC125845w62);
                EnumC28021Bz enumC28021Bz = this.A07;
                C24750yX.A0G(strValueOf, 4);
                if (!C5w7.A0E(c5w72)) {
                    C5w7.A09();
                    if (C83s.A02(c113955Wf2)) {
                        objA07 = C5w7.A06(c113955Wf2, strValueOf);
                    } else {
                        C186288pk c186288pk = (C186288pk) c113955Wf2.B09(C69U.A00);
                        if (c186288pk != null && (list = (List) c186288pk.A00) != null && !list.isEmpty()) {
                            Integer numA0f = AbstractC18180ln.A0f(strValueOf, 10);
                            int iIntValue = numA0f != null ? numA0f.intValue() : -1;
                            C186318pn c186318pn = (C186318pn) AbstractC12100Xa.A0a(list, iIntValue);
                            if (c186318pn != null) {
                                C193529Be c193529Be = new C193529Be();
                                c193529Be.A06("index", C18N.A0l(iIntValue));
                                C130906Du c130906Du = (C130906Du) c186318pn.A00;
                                c193529Be.A07("id", String.valueOf(c130906Du != null ? c130906Du.A05 : null));
                                objA07 = C24750yX.A07(c193529Be);
                            }
                        }
                    }
                    C5w7.A0B(context2, C83W.CLICK, C5w7.A01(strValueOf2), EnumC125855w8.XMA_CLICK, fbUserSession2, c5w72, threadKey2, enumC28021Bz, c113955Wf2, objA07, C5w7.A04(null, c5w72, threadKey2, c113955Wf2, strValueOf));
                    ((C6XU) C1C7.A02(null, fbUserSession2, 68134)).A02(threadKey2, ((AbstractC187088rA) c113955Wf2).A08);
                }
            } else {
                c5w72.A0H(this.A00, enumC125845w62, fbUserSession2, threadKey2, this.A07, c113955Wf2);
            }
            if (AbstractC169707wP.A00(c113955Wf2)) {
                C120065lK c120065lK = (C120065lK) C273418w.A0D(this.A04);
                String strA0n = AbstractC93744aC.A0n(threadKey2);
                int iA00 = ThreadKey.A00(threadKey2.A06);
                AbstractC22555Ana.A01(c120065lK.A00, null, Integer.valueOf(iA00) != null ? C18N.A0l(iA00) : null, null, strA0n, 3L, 9L);
            }
            BotResponseMetadata botResponseMetadata2 = (BotResponseMetadata) c113955Wf2.B09(C1299469t.A00);
            if ((botResponseMetadata2 != null ? botResponseMetadata2.A02 : null) == EnumC142716lv.A02) {
                ((C27799D4w) C273418w.A0D(this.A03)).A01(threadKey2, AbstractC93744aC.A0n(threadKey2));
            }
            if (C83s.A02(c113955Wf2)) {
                this.A02.A00(0, 66, null);
                return;
            }
            return;
        }
        throw C18P.A0c(str);
    }
}
