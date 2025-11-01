package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationApi;
import java.util.LinkedHashMap;

/* renamed from: X.93c */
/* loaded from: classes5.dex */
public abstract class AbstractC1919993c {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00() {
        DialogC39082Ift dialogC39082Ift;
        boolean z;
        EffectItem effectItem;
        if (!(this instanceof C191398zc)) {
            C193749Cl c193749Cl = (C193749Cl) this;
            switch (c193749Cl.f665$t) {
                case 0:
                    D3E.A00((D3E) c193749Cl.A00);
                    return;
                case 1:
                case 2:
                case 3:
                case 4:
                case 7:
                default:
                    return;
                case 5:
                    P1p p1p = (P1p) c193749Cl.A00;
                    ((C200579f6) C273418w.A0D(p1p.A04)).A04.CJy();
                    C53476QJa c53476QJaA00 = P1p.A00(p1p);
                    c53476QJaA00.A03 = false;
                    p1p.A0a(new R5L(c53476QJaA00));
                    return;
                case 6:
                    C197389Rl.A05((C197389Rl) c193749Cl.A00, null);
                    return;
                case 8:
                    C9AM c9am = (C9AM) c193749Cl.A00;
                    C8JB c8jbA0i = AbstractC165627oS.A0i(c9am);
                    int iA03 = C18P.A03(c9am.A0K);
                    C9YI c9yi = C9YI.A06;
                    c9am.A0C(iA03, c9yi);
                    int iA032 = C18P.A03(c8jbA0i.A0E().ordinal() == 8 ? c8jbA0i.A0G(((A2B) C273418w.A0D(c8jbA0i.A0M)).A08) : Integer.valueOf(c8jbA0i.A0A(c8jbA0i.A0D())));
                    c9am.A0C(iA032, c9yi);
                    c9am.A0K = Integer.valueOf(iA032);
                    if (C18N.A1X(AbstractC93744aC.A0L(((C205369ok) C273418w.A0D(c9am.A0A)).A00), 36319050908908435L)) {
                        FbUserSession fbUserSession = c9am.A03;
                        Context context = c9am.A01;
                        C8HU c8hu = (C8HU) AbstractC29061Hl.A04(context, fbUserSession, 66018);
                        C8JB c8jb = (C8JB) AbstractC29061Hl.A04(context, fbUserSession, 66075);
                        int iA0A = c8jb.A0A(c8hu.A00);
                        if (c8jb.A05.isEmpty()) {
                            C8JB.A04(c8jb.A0E(), c8jb);
                        }
                        C92Q c92q = (C92Q) c8jb.A05.get(iA0A);
                        C24750yX.A0F(c92q);
                        C9AM.A03(c92q, c9am, iA0A);
                        return;
                    }
                    return;
            }
        }
        C191398zc c191398zc = (C191398zc) this;
        switch (c191398zc.f604$t) {
            case 1:
                C175468Ha c175468Ha = (C175468Ha) c191398zc.A00;
                EffectItem effectItem2 = AbstractC165627oS.A0O(c175468Ha.A06).A00;
                long jA01 = C273418w.A01(c175468Ha.A04);
                if (effectItem2 == null || C175468Ha.A00(c175468Ha, effectItem2.A01()).size() <= 0) {
                    return;
                }
                LinkedHashMap linkedHashMap = c175468Ha.A0I;
                if (linkedHashMap.containsKey(AbstractC165617oR.A0k(effectItem2))) {
                    return;
                }
                long jA012 = effectItem2.A01();
                LinkedHashMap linkedHashMap2 = c175468Ha.A0H;
                Long lValueOf = Long.valueOf(jA012);
                if (linkedHashMap2.containsKey(lValueOf)) {
                    Object obj = linkedHashMap2.get(lValueOf);
                    if (obj == null) {
                        throw AnonymousClass001.A0O();
                    }
                    if (jA01 - AnonymousClass001.A07(obj) >= 0) {
                        linkedHashMap.put(AbstractC165617oR.A0k(effectItem2), Long.valueOf(jA01));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                C8GI c8gi = (C8GI) c191398zc.A00;
                C8KV c8kvA06 = C8GI.A06(c8gi);
                C273418w c273418w = c8gi.A0K;
                C8HU c8huA0O = AbstractC165627oS.A0O(c273418w);
                if (!c8huA0O.A0C()) {
                    z = c8huA0O.A0D();
                }
                c8kvA06.A0O = z;
                c8kvA06.A05 = c8gi.A06.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190027);
                C8KW.A00(c8kvA06, c8gi);
                if (C18N.A1X(C1CO.A08(), 36323676588626478L) && (effectItem = AbstractC165627oS.A0O(c273418w).A00) != null && effectItem.A13) {
                    c8gi.A0f();
                    return;
                }
                return;
            case 3:
            case 4:
            case 5:
            case 6:
            default:
                return;
            case 7:
                C8Kn.A00((C8Kn) c191398zc.A00);
                return;
            case 8:
                C8Km c8Km = (C8Km) c191398zc.A00;
                C8Km.A02(c8Km);
                DialogC39082Ift dialogC39082Ift2 = c8Km.A00;
                if (dialogC39082Ift2 == null || !dialogC39082Ift2.isShowing() || (dialogC39082Ift = c8Km.A00) == null) {
                    return;
                }
                dialogC39082Ift.dismiss();
                return;
            case 9:
                C176158Ke.A02((C176158Ke) c191398zc.A00);
                return;
            case 10:
                C8HQ.A02(c191398zc.A00);
                return;
        }
    }

    public void A01() {
    }

    public void A02() {
        if (!(this instanceof C191398zc)) {
            if (this instanceof C193749Cl) {
                C193749Cl c193749Cl = (C193749Cl) this;
                switch (c193749Cl.f665$t) {
                    case 1:
                        FbUserSession fbUserSession = C19p.A07;
                        C9RY c9ry = (C9RY) c193749Cl.A00;
                        C9RY.A00(C273418w.A04(c9ry.A02), c9ry);
                        return;
                    case 2:
                    case 3:
                    default:
                        return;
                    case 4:
                        C9RZ.A00((C9RZ) c193749Cl.A00);
                        return;
                }
            }
            return;
        }
        C191398zc c191398zc = (C191398zc) this;
        switch (c191398zc.f604$t) {
            case 5:
                C175678Hw c175678Hw = (C175678Hw) c191398zc.A00;
                C49W c49w = c175678Hw.A07;
                if (c49w == null) {
                    C24750yX.A0O("callState");
                    throw C0RU.createAndThrow();
                }
                if (c49w.BYq()) {
                    C175678Hw.A00(c175678Hw);
                    return;
                }
                return;
            case 6:
                C8JB c8jb = (C8JB) c191398zc.A00;
                if (c8jb.A02 != C8JC.A08) {
                    C8JB.A06(c8jb);
                }
                C8I3 c8i3A0E = c8jb.A0E();
                C8JB.A04(c8i3A0E, c8jb);
                if (c8i3A0E == C8I3.THIRD_PARTY) {
                    c8jb.A08 = false;
                    return;
                } else {
                    if (c8i3A0E == C8I3.MULTIPEER) {
                        c8jb.A07 = false;
                        return;
                    }
                    return;
                }
            case 7:
                C8Kn.A00((C8Kn) c191398zc.A00);
                return;
            case 8:
                C8Km.A02((C8Km) c191398zc.A00);
                return;
            default:
                return;
        }
    }

    public void A03(EffectItem effectItem) {
        if (!(this instanceof C193749Cl)) {
            if (this instanceof C191398zc) {
                C191398zc c191398zc = (C191398zc) this;
                if (4 - c191398zc.f604$t == 0) {
                    C8I7 c8i7 = (C8I7) c191398zc.A00;
                    C273418w.A07(c8i7.A0D).A06(new RunnableC21521APx(c8i7));
                    return;
                }
                return;
            }
            return;
        }
        C193749Cl c193749Cl = (C193749Cl) this;
        switch (c193749Cl.f665$t) {
            case 3:
                C273418w.A0G(((C208059uE) c193749Cl.A00).A05);
                VideoEffectCommunicationApi videoEffectCommunicationApiA00 = C209919ym.A00();
                if (videoEffectCommunicationApiA00 != null) {
                    videoEffectCommunicationApiA00.setGroupEffectStatus(effectItem != null ? AbstractC165617oR.A0k(effectItem) : null, 3);
                    break;
                }
                break;
            case 8:
                if (effectItem != null) {
                    C9AM c9am = (C9AM) c193749Cl.A00;
                    AbstractC93754aD.A0I(c9am.A0G).post(new RunnableC21589ASn(c9am, AbstractC165627oS.A0i(c9am).A0B(AbstractC165617oR.A0k(effectItem))));
                    break;
                }
                break;
        }
    }

    public void A04(String str, Throwable th) {
        if (!(this instanceof C193749Cl)) {
            if (this instanceof C191398zc) {
                C191398zc c191398zc = (C191398zc) this;
                if (4 - c191398zc.f604$t == 0) {
                    C8I7 c8i7 = (C8I7) c191398zc.A00;
                    C273418w.A07(c8i7.A0D).A06(new RunnableC21614ATm(c8i7, str, th));
                    return;
                }
                return;
            }
            return;
        }
        C193749Cl c193749Cl = (C193749Cl) this;
        if (3 - c193749Cl.f665$t == 0) {
            C273418w.A0G(((C208059uE) c193749Cl.A00).A05);
            VideoEffectCommunicationApi videoEffectCommunicationApiA00 = C209919ym.A00();
            if (videoEffectCommunicationApiA00 != null) {
                videoEffectCommunicationApiA00.setGroupEffectStatus(AbstractC18180ln.A0g(str), 4);
            }
        }
    }
}
