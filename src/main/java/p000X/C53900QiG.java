package p000X;

import android.util.LruCache;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.proxygen.TraceFieldType;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Timer;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: X.QiG */
/* loaded from: classes10.dex */
public final class C53900QiG {
    public LruCache A00;
    public P1A A01;
    public C23953BSq A02;
    public P1N A03;
    public C52789PtP A04;
    public Set A05;
    public Timer A06;
    public ConcurrentLinkedQueue A07;
    public boolean A08;

    /* JADX WARN: Removed duplicated region for block: B:121:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0144  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final BTR A00(C53900QiG c53900QiG, P1N p1n) {
        Long l;
        C194999Ho c194999Ho;
        String str;
        BTF btf;
        AbstractMap abstractMap;
        Number number;
        Object next;
        C51286OpT c51286OpT;
        C23953BSq c23953BSq = c53900QiG.A02;
        if (c23953BSq == null) {
            return null;
        }
        AbstractMap abstractMap2 = (AbstractMap) c23953BSq.A04;
        Object obj = p1n.A03;
        C194999Ho c194999Ho2 = (C194999Ho) abstractMap2.get(obj);
        if (c194999Ho2 == null) {
            c53900QiG.A02(AnonymousClass001.A0Z(obj, "State data doesn't exist for ", AnonymousClass001.A0k()));
            return null;
        }
        Object obj2 = p1n.A00;
        if (obj2 != null) {
            AbstractMap abstractMap3 = (AbstractMap) c194999Ho2.A01;
            c194999Ho = (C194999Ho) abstractMap3.get(obj2);
            if (c194999Ho == null) {
                Collection collectionValues = abstractMap3.values();
                C24750yX.A0C(collectionValues);
                c194999Ho = (C194999Ho) AbstractC12100Xa.A0O(collectionValues);
            }
            l = null;
            str = null;
        } else {
            l = 28003L;
            Collection collectionValues2 = ((AbstractMap) c194999Ho2.A01).values();
            C24750yX.A0C(collectionValues2);
            c194999Ho = (C194999Ho) AbstractC12100Xa.A0O(collectionValues2);
            str = "triggering_action_not_present";
        }
        if (c194999Ho == null) {
            c53900QiG.A02(AnonymousClass001.A0Z(obj2, "Action data doesn't exist for ", AnonymousClass001.A0k()));
            return null;
        }
        AbstractMap abstractMap4 = (AbstractMap) c194999Ho.A02;
        Object obj3 = p1n.A02;
        if (abstractMap4.get(obj3) != null) {
            btf = (BTF) abstractMap4.get(obj3);
        } else {
            if (str == null) {
                str = "sentiment_not_present";
            }
            if (l == null) {
                l = 28004L;
            }
            Object obj4 = c23953BSq.A00;
            if (abstractMap4.get(obj4) == null) {
                l = 28006L;
                Collection collectionValues3 = abstractMap4.values();
                C24750yX.A0C(collectionValues3);
                btf = (BTF) AbstractC12100Xa.A0O(collectionValues3);
                str = "sentiment_global_not_present";
                if (btf == null) {
                    btf = (BTF) c194999Ho.A01;
                }
                abstractMap = (AbstractMap) btf.A01;
                number = (Number) p1n.A01;
                if (abstractMap.get(number) == null) {
                    c51286OpT = (C51286OpT) abstractMap.get(number);
                } else {
                    if (str == null) {
                        str = "intensity_not_carried";
                    }
                    if (l == null) {
                        l = 28005L;
                    }
                    int iA03 = C18P.A03(number);
                    Collection collectionValues4 = abstractMap.values();
                    C24750yX.A0C(collectionValues4);
                    Iterator it = AbstractC12100Xa.A0s(collectionValues4, new C50913Ogt(9)).iterator();
                    if (it.hasNext()) {
                        next = it.next();
                        if (it.hasNext()) {
                            int iA0D = AbstractC36435HSq.A0D(iA03, ((C51286OpT) next).A00);
                            do {
                                Object next2 = it.next();
                                int iA0D2 = AbstractC36435HSq.A0D(iA03, ((C51286OpT) next2).A00);
                                if (iA0D > iA0D2) {
                                    next = next2;
                                    iA0D = iA0D2;
                                }
                            } while (it.hasNext());
                        }
                    } else {
                        next = null;
                    }
                    c51286OpT = (C51286OpT) next;
                }
                if (c51286OpT != null) {
                    c53900QiG.A02(AnonymousClass001.A0Z(number, "Intensity data doesn't exist for ", AnonymousClass001.A0k()));
                    return null;
                }
                if (l != null) {
                    long jLongValue = l.longValue();
                    Iterator it2 = c53900QiG.A05.iterator();
                    while (it2.hasNext()) {
                        C3Iq c3Iq = ((C53434QHd) it2.next()).A01;
                        C27574Cxs c27574Cxs = (C27574Cxs) C273418w.A0D(c3Iq.A09);
                        ThreadKey threadKey = c3Iq.A01;
                        String strValueOf = String.valueOf(threadKey != null ? AbstractC22356AkH.A0k(threadKey) : null);
                        C24750yX.A0G(strValueOf, 1);
                        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(920));
                        if (c62112rgA0A.isSampled()) {
                            c62112rgA0A.A7f("thread_session_id", AnonymousClass001.A0c(strValueOf, c27574Cxs.A00));
                            c62112rgA0A.A7f("thread_id", strValueOf);
                            c62112rgA0A.A6X(TraceFieldType.ErrorCode, Long.valueOf(jLongValue));
                            c62112rgA0A.Beo();
                        }
                    }
                }
                List list = (List) c51286OpT.A02;
                Object objA0T = AbstractC12100Xa.A0T(list, AbstractC08010Dg.A00);
                if (c53900QiG.A08) {
                    if (c51286OpT.A01 >= list.size()) {
                        c51286OpT.A01 = 0;
                    }
                    objA0T = AbstractC12100Xa.A0a(list, c51286OpT.A01);
                    c51286OpT.A01++;
                }
                return new BTR(str, objA0T, 1);
            }
            btf = (BTF) abstractMap4.get(obj4);
        }
        if (btf == null) {
            c53900QiG.A02(AnonymousClass001.A0Z(obj3, "Sentiment data doesn't exist for ", AnonymousClass001.A0k()));
            return null;
        }
        abstractMap = (AbstractMap) btf.A01;
        number = (Number) p1n.A01;
        if (abstractMap.get(number) == null) {
        }
        if (c51286OpT != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(EnumC52199Pfh enumC52199Pfh, C53900QiG c53900QiG, Integer num, int i, int i2) {
        boolean z;
        StringBuilder sbA0k;
        AbstractMap abstractMap;
        C51760P0w c51760P0w;
        long jA0G;
        Integer num2;
        BTR btrA00;
        String str;
        C51761P0x c51761P0x;
        String str2;
        char c;
        AbstractMap abstractMap2;
        Collection collectionValues;
        C194999Ho c194999Ho;
        Integer numValueOf = num;
        C23953BSq c23953BSq = c53900QiG.A02;
        if (c23953BSq != null) {
            if (enumC52199Pfh != EnumC52199Pfh.A03) {
                z = enumC52199Pfh == EnumC52199Pfh.A04;
            }
            Integer num3 = (Integer) c53900QiG.A03.A03;
            C194999Ho c194999Ho2 = (C194999Ho) ((AbstractMap) c23953BSq.A04).get(num3);
            if (c194999Ho2 == null || (abstractMap = (AbstractMap) c194999Ho2.A02) == null || (c51760P0w = (C51760P0w) abstractMap.get(enumC52199Pfh)) == null) {
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Error: Transition for Trigger : ");
                sbA0k.append(enumC52199Pfh.name());
                sbA0k.append(", State : ");
                sbA0k.append(QlV.A04(num3));
                sbA0k.append(", Bot Action : ");
                sbA0k.append(QlV.A01(num));
                sbA0k.append(", Sentiment : ");
                sbA0k.append(QlV.A03(Integer.valueOf(i)));
                sbA0k.append(", Intensity : ");
                sbA0k.append(QlV.A02(Integer.valueOf(i2)));
                sbA0k.append(AbstractC44809L6o.A00(165));
            } else {
                int i3 = c51760P0w.A00;
                if (!z) {
                    C194999Ho c194999Ho3 = (C194999Ho) AbstractC50863Ofy.A0o((AbstractMap) c23953BSq.A04, i3);
                    numValueOf = (c194999Ho3 == null || (abstractMap2 = (AbstractMap) c194999Ho3.A01) == null || (collectionValues = abstractMap2.values()) == null || (c194999Ho = (C194999Ho) AbstractC12100Xa.A0O(collectionValues)) == null) ? null : Integer.valueOf(c194999Ho.A00);
                }
                C54037Qmk c54037Qmk = c53900QiG.A04.A06;
                if (c54037Qmk != null) {
                    jA0G = C54037Qmk.A00(c54037Qmk).A0G() - C54037Qmk.A00(c54037Qmk).A0E();
                    c54037Qmk.A0B.size();
                } else {
                    jA0G = -1;
                }
                int iIntValue = c51760P0w.A03.intValue();
                if (iIntValue == 1) {
                    num2 = C0RG.A01;
                    P1N p1n = new P1N(c51760P0w, enumC52199Pfh, Integer.valueOf(i3), numValueOf, Integer.valueOf(i), Integer.valueOf(i2));
                    c53900QiG.A03 = p1n;
                    btrA00 = A00(c53900QiG, p1n);
                    if (btrA00 == null && (c51761P0x = (C51761P0x) btrA00.A00) != null) {
                        P1N p1n2 = c53900QiG.A03;
                        String str3 = c51761P0x.A04;
                        int iIntValue2 = num2.intValue();
                        switch (iIntValue2) {
                            case 0:
                                str2 = "APPEND_TO_BACK";
                                break;
                            case 1:
                                str2 = "CONTINUE_CURRENT_AND_REMOVE_QUEUED_AND_APPEND_TO_BACK";
                                break;
                            default:
                                str2 = "STOP_CURRENT_AND_REMOVE_ALL_AND_APPEND_TO_BACK";
                                break;
                        }
                        P1A p1aA00 = QlV.A00(p1n2, str3, str2, c51761P0x.A00);
                        P1A p1a = c53900QiG.A01;
                        c53900QiG.A01 = p1aA00;
                        String strA0i = C18P.A0i();
                        c53900QiG.A00.put(strA0i, new BTH(p1a, p1aA00, str3, strA0i, btrA00.A01));
                        C52789PtP c52789PtP = c53900QiG.A04;
                        C53475QIz c53475QIz = new C53475QIz(c51761P0x.A04, c51761P0x.A03, c51761P0x.A02);
                        C54037Qmk c54037Qmk2 = c52789PtP.A06;
                        C132016Je c132016JeA00 = Q80.A00(c54037Qmk2 != null ? new R4D(c54037Qmk2) : null, c53475QIz, strA0i, -1, -1, true);
                        switch (iIntValue2) {
                            case 0:
                                c = 0;
                                break;
                            case 1:
                                c = 1;
                                break;
                            default:
                                c = 2;
                                break;
                        }
                        Integer num4 = C0RG.A00(3)[c];
                        C24750yX.A0C(num4);
                        BTS bts = new BTS(c132016JeA00, num4);
                        C54037Qmk c54037Qmk3 = c52789PtP.A06;
                        if (c54037Qmk3 != null) {
                            c54037Qmk3.A06(bts);
                        }
                        Iterator it = c53900QiG.A05.iterator();
                        while (it.hasNext()) {
                            C1731786q c1731786q = ((C53434QHd) it.next()).A01.A0B;
                            if (c1731786q != null) {
                                C1731786q.A01(c1731786q, p1aA00.toString());
                            }
                        }
                        return;
                    }
                    sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Video doesn't exist! ");
                    P1N p1n3 = c53900QiG.A03;
                    switch (num2.intValue()) {
                        case 0:
                            str = "APPEND_TO_BACK";
                            break;
                        case 1:
                            str = "CONTINUE_CURRENT_AND_REMOVE_QUEUED_AND_APPEND_TO_BACK";
                            break;
                        default:
                            str = "STOP_CURRENT_AND_REMOVE_ALL_AND_APPEND_TO_BACK";
                            break;
                    }
                    sbA0k.append(QlV.A00(p1n3, null, str, 0L));
                } else {
                    if (iIntValue != 2) {
                        num2 = C0RG.A00;
                    } else if (jA0G >= c51760P0w.A01) {
                        num2 = C0RG.A0C;
                    }
                    P1N p1n4 = new P1N(c51760P0w, enumC52199Pfh, Integer.valueOf(i3), numValueOf, Integer.valueOf(i), Integer.valueOf(i2));
                    c53900QiG.A03 = p1n4;
                    btrA00 = A00(c53900QiG, p1n4);
                    if (btrA00 == null) {
                    }
                    sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Video doesn't exist! ");
                    P1N p1n32 = c53900QiG.A03;
                    switch (num2.intValue()) {
                    }
                    sbA0k.append(QlV.A00(p1n32, null, str, 0L));
                }
            }
            c53900QiG.A02(sbA0k.toString());
        }
    }

    private final void A02(String str) {
        C18960nH.A0F("ClientOrchestrator", str);
        for (C53434QHd c53434QHd : this.A05) {
            C24750yX.A0G(str, 0);
            C1731786q c1731786q = c53434QHd.A01.A0B;
            if (c1731786q != null) {
                C1731786q.A01(c1731786q, str);
            }
        }
    }

    public final void A03(EnumC52199Pfh enumC52199Pfh) {
        P1N p1n = this.A03;
        Number number = (Number) p1n.A02;
        Number number2 = (Number) p1n.A01;
        if (number == null || number2 == null) {
            A02(AbstractC10760Rg.A0Z("Sentiment and Intensity are null for ", enumC52199Pfh.name()));
        } else {
            A01(enumC52199Pfh, this, null, number.intValue(), number2.intValue());
        }
    }
}
