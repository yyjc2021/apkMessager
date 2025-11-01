package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.expression.effect.interactive.metadata.InteractiveEffectMetadata;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.effect.interactive.InteractiveEffectNotificationFeature;
import com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationApi;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.8Ha */
/* loaded from: classes5.dex */
public final class C175468Ha {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final LinkedHashMap A0G;
    public final LinkedHashMap A0H;
    public final LinkedHashMap A0I;
    public final Map A0J;
    public final Set A0K;
    public final AbstractC1919993c A0L;
    public final C4H8 A0M;

    public C175468Ha(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 66018);
        this.A08 = AbstractC29061Hl.A02(fbUserSession, 66075);
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 67694);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 67687);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 66475);
        this.A0C = AbstractC29061Hl.A02(fbUserSession, 65713);
        this.A0A = AbstractC29061Hl.A02(fbUserSession, 68177);
        this.A0B = AbstractC29061Hl.A02(fbUserSession, 65714);
        this.A03 = C273318u.A00(16418);
        this.A0E = C273318u.A00(16396);
        this.A04 = C273518x.A00(65750);
        this.A01 = C273318u.A00(67101);
        this.A09 = C273318u.A00(114839);
        this.A0F = C273318u.A00(67257);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A0D = C273318u.A01(contextA00, 69423);
        this.A0K = new CopyOnWriteArraySet();
        this.A0J = new LinkedHashMap();
        this.A0G = new LinkedHashMap();
        this.A0H = new LinkedHashMap();
        this.A0I = new LinkedHashMap();
        this.A0L = new C191398zc(this, 1);
        this.A0M = new C187788sY(this, 1);
    }

    public static final Set A00(C175468Ha c175468Ha, long j) {
        LinkedHashMap linkedHashMap = c175468Ha.A0G;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator itA10 = AnonymousClass001.A10(linkedHashMap);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            if (AnonymousClass001.A07(entryA13.getValue()) == j) {
                AbstractC93754aD.A1P(linkedHashMapA10, entryA13);
            }
        }
        return linkedHashMapA10.keySet();
    }

    public static final void A01(C175468Ha c175468Ha, EffectItem effectItem, Integer num, String str, String str2) {
        if (!((C41753Jmy) C273418w.A0D(c175468Ha.A09)).A03(effectItem)) {
            C8HY c8hy = (C8HY) C273418w.A0D(c175468Ha.A05);
            C2N6.A07(num, "effectTrigger");
            c8hy.A02(new A26(effectItem, num, null, str, str2));
            C8JB c8jbA0h = AbstractC165627oS.A0h(c175468Ha.A08);
            C8I3 c8i3 = ((BaseItem) effectItem).A04;
            C24750yX.A0C(c8i3);
            c8jbA0h.A0J(c8i3);
            return;
        }
        long jA01 = effectItem.A01();
        C273418w.A0G(c175468Ha.A0F);
        VideoEffectCommunicationApi videoEffectCommunicationApiA00 = C209919ym.A00();
        if (videoEffectCommunicationApiA00 != null) {
            videoEffectCommunicationApiA00.setGroupEffectStatus(Long.valueOf(jA01), 4);
        }
        Iterator it = c175468Ha.A0K.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    public static final void A02(C175468Ha c175468Ha, String str, int i, long j, long j2) {
        InterfaceC22260Aig interfaceC22260AigA00;
        long jA01 = C273418w.A01(c175468Ha.A04);
        if (i == 2) {
            j2 = -1;
        }
        boolean zA1T = C18O.A1T((j2 > 0L ? 1 : (j2 == 0L ? 0 : -1)));
        if (zA1T) {
            Long lValueOf = Long.valueOf(j2);
            c175468Ha.A0G.put(str, lValueOf);
            LinkedHashMap linkedHashMap = c175468Ha.A0H;
            if (!linkedHashMap.containsKey(lValueOf)) {
                AnonymousClass001.A1B(lValueOf, jA01, linkedHashMap);
            }
        } else {
            c175468Ha.A0G.remove(str);
        }
        if (j > 0 && A00(c175468Ha, j).size() == 0) {
            c175468Ha.A0H.remove(Long.valueOf(j));
        }
        C0M4 c0m4 = c175468Ha.A06.A00;
        EffectItem effectItem = ((C8HU) c0m4.get()).A00;
        if (effectItem != null && effectItem.A01() == j2) {
            LinkedHashMap linkedHashMap2 = c175468Ha.A0I;
            Long lValueOf2 = Long.valueOf(j2);
            if (!linkedHashMap2.containsKey(lValueOf2)) {
                AnonymousClass001.A1B(lValueOf2, jA01, linkedHashMap2);
            }
        }
        String strValueOf = String.valueOf(j2);
        if (i == 0 && ((C8HU) c0m4.get()).A04(strValueOf) == null && zA1T) {
            C24750yX.A0G(str, 0);
            Map map = c175468Ha.A0J;
            if (!map.containsKey(str)) {
                map.put(str, str);
            }
            Object obj = map.get(str);
            if (obj == null) {
                throw AnonymousClass001.A0O();
            }
            C0M4 c0m42 = c175468Ha.A03.A00;
            ((Handler) c0m42.get()).removeCallbacksAndMessages(obj);
            ((Handler) c0m42.get()).postAtTime(new ATY(c175468Ha, strValueOf, str), obj, SystemClock.uptimeMillis());
        }
        if (AbstractC165637oT.A0m(c175468Ha.A0C).A0N) {
            C273418w.A0G(c175468Ha.A01);
            return;
        }
        for (C9a7 c9a7 : c175468Ha.A0K) {
            if (c9a7 instanceof C193759Cm) {
                C24750yX.A0G(str, 0);
                C9AM c9am = ((C193759Cm) c9a7).A00;
                FbUserSession fbUserSession = c9am.A03;
                Context context = c9am.A01;
                C8JB c8jb = (C8JB) AbstractC29061Hl.A04(context, fbUserSession, 66075);
                c9am.A08(c8jb.A0B(Long.valueOf(j)));
                Map map2 = ((C175468Ha) AbstractC29061Hl.A04(context, fbUserSession, 66472)).A0J;
                if (!map2.containsKey(str)) {
                    map2.put(str, str);
                }
                Object obj2 = map2.get(str);
                if (obj2 == null) {
                    throw AnonymousClass001.A0O();
                }
                Handler handler = c9am.A02;
                handler.removeCallbacksAndMessages(obj2);
                handler.postAtTime(new AUH(c8jb, c9am, j2), obj2, SystemClock.uptimeMillis());
            } else if (c9a7 instanceof C8HZ) {
                C24750yX.A0G(str, 0);
                C8HY c8hy = ((C8HZ) c9a7).A00;
                FbUserSession fbUserSession2 = c8hy.A00;
                EffectItem effectItemA04 = ((C8HU) AbstractC29061Hl.A06(fbUserSession2, 66018)).A04(String.valueOf(j));
                if (effectItemA04 != null && effectItemA04.A05() && effectItemA04.equals(((C8HU) AbstractC29061Hl.A06(fbUserSession2, 66018)).A00) && (interfaceC22260AigA00 = C8QT.A00(c8hy.A02)) != null) {
                    interfaceC22260AigA00.CoE(C0RG.A1G);
                    InteractiveEffectMetadata interactiveEffectMetadata = effectItemA04.A0F;
                    if (interactiveEffectMetadata == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    String str2 = interactiveEffectMetadata.A00;
                    if (str2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    Iterator it = c8hy.A09.iterator();
                    while (it.hasNext()) {
                        InteractiveEffectNotificationFeature interactiveEffectNotificationFeature = ((C1919392p) it.next()).A00;
                        AbstractC165617oR.A0L(interactiveEffectNotificationFeature.A05).A00(interactiveEffectNotificationFeature.A00, interactiveEffectNotificationFeature.A01, C18N.A0a(str)).A02(new C21193ABx(interactiveEffectNotificationFeature, str2));
                    }
                }
            } else {
                continue;
            }
        }
    }

    public void A03(long j, String str, Integer num, String str2) {
        C24750yX.A0G(num, 1);
        String strValueOf = String.valueOf(j);
        C0M4 c0m4 = this.A06.A00;
        EffectItem effectItemA04 = ((C8HU) c0m4.get()).A04(strValueOf);
        C8HU c8hu = (C8HU) c0m4.get();
        EffectItem effectItem = c8hu.A00;
        if (effectItem == null || effectItem.A01() != j) {
            EffectItem effectItem2 = c8hu.A02;
            if (effectItem2 == null || effectItem2.A01() != j) {
                C0M4 c0m42 = this.A02.A00;
                if (((C8I7) c0m42.get()).A03 == C8I9.A03 || ((C8I7) c0m42.get()).A03 == C8I9.A04) {
                    return;
                }
                if (effectItemA04 != null) {
                    A01(this, effectItemA04, num, str2, str);
                } else {
                    AbstractC93754aD.A0I(this.A03).post(new AVH(this, num, strValueOf, str2, str, j));
                }
            }
        }
    }

    public void A04(C9a7 c9a7) {
        C24750yX.A0G(c9a7, 0);
        Set set = this.A0K;
        set.add(c9a7);
        if (set.size() == 1) {
            InterfaceC89804Gu interfaceC89804Gu = (InterfaceC89804Gu) this.A0B.A00.get();
            if (interfaceC89804Gu != null) {
                interfaceC89804Gu.A6Q(this.A0M);
            }
            ((C8HU) this.A06.A00.get()).A09(this.A0L);
        }
    }

    public void A05(C9a7 c9a7) {
        C24750yX.A0G(c9a7, 0);
        Set set = this.A0K;
        set.remove(c9a7);
        if (set.isEmpty()) {
            InterfaceC89804Gu interfaceC89804Gu = (InterfaceC89804Gu) C273418w.A0D(this.A0B);
            if (interfaceC89804Gu != null) {
                interfaceC89804Gu.Coy(this.A0M);
            }
            AbstractC165627oS.A0O(this.A06).A0A(this.A0L);
        }
    }
}
