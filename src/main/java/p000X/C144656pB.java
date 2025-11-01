package p000X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.aibot.threadview.events.OnBotMessagesUpdated;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnInitialMessagesRendered;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnMessageFailedToSent;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnNewMessagesRendered;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnOldMessagesRendered;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnSendingMessageSent;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnSentMessageDelivered;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnSentMessageSeen;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.6pB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144656pB implements LifecycleEventObserver {
    public int A00;
    public int A01;
    public InterfaceC164647mX A02;
    public InterfaceC164647mX A03;
    public InterfaceC164647mX A04;
    public Map A05;
    public List A06;
    public boolean A07;
    public boolean A08;
    public final C4H5 A09;
    public final InterfaceC875945w A0A;
    public final Map A0B;
    public final Map A0C;
    public final Map A0D;

    public C144656pB(C4H5 c4h5, InterfaceC875945w interfaceC875945w) {
        C24750yX.A0G(c4h5, 2);
        this.A0A = interfaceC875945w;
        this.A09 = c4h5;
        this.A05 = new HashMap();
        this.A0D = new HashMap();
        this.A0C = new HashMap();
        this.A0B = new HashMap();
        this.A06 = C17700kr.A00;
        this.A07 = true;
    }

    public static final LinkedHashMap A00(List list) {
        int iA00 = C03S.A00(AnonymousClass177.A1Q(list, 10));
        if (iA00 < 16) {
            iA00 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA00);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C131016Ek c131016Ek = (C131016Ek) ((InterfaceC21908AcS) it.next());
            linkedHashMap.put(((AbstractC187088rA) c131016Ek.A00).A08, c131016Ek.A01.A00);
        }
        return linkedHashMap;
    }

    public final void A01(C147656ub c147656ub, List list) {
        InterfaceC164647mX interfaceC164647mX;
        if (list == null || list.isEmpty()) {
            return;
        }
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (this.A08) {
            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324591416661729L)) {
                this.A06 = list;
                return;
            }
            return;
        }
        if (this.A07) {
            ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((C131016Ek) ((InterfaceC21908AcS) it.next())).A00);
            }
            this.A0A.Cjl(new OnInitialMessagesRendered(arrayList, A00(list)));
            this.A02 = ((C131016Ek) ((InterfaceC21908AcS) AbstractC12100Xa.A0U(list))).A00;
            this.A04 = ((C131016Ek) ((InterfaceC21908AcS) AbstractC12100Xa.A0U(list))).A00;
            this.A03 = ((C131016Ek) ((InterfaceC21908AcS) AbstractC12100Xa.A0W(list))).A00;
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                InterfaceC164647mX interfaceC164647mX2 = ((C131016Ek) ((InterfaceC21908AcS) it2.next())).A00;
                C24750yX.A0G(interfaceC164647mX2, 0);
                AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX2;
                if (abstractC187088rA.A04 == C2ZY.A06) {
                    Map map = this.A0C;
                    String str = abstractC187088rA.A0A;
                    if (str == null) {
                        str = abstractC187088rA.A08;
                    }
                    map.put(str, interfaceC164647mX2);
                }
            }
            this.A07 = false;
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                InterfaceC164647mX interfaceC164647mX3 = ((C131016Ek) ((InterfaceC21908AcS) obj)).A00;
                InterfaceC164647mX interfaceC164647mX4 = this.A02;
                C24750yX.A0G(interfaceC164647mX3, 0);
                if (AbstractC171267z2.A00.compare(interfaceC164647mX3, interfaceC164647mX4) <= 0) {
                    break;
                } else {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                Object next = it3.next();
                if (!(((C131016Ek) ((InterfaceC21908AcS) next)).A00 instanceof C6EX)) {
                    arrayList3.add(next);
                }
            }
            InterfaceC21908AcS interfaceC21908AcS = (InterfaceC21908AcS) AbstractC12100Xa.A0V(arrayList3);
            if (interfaceC21908AcS != null) {
                this.A02 = ((C131016Ek) interfaceC21908AcS).A00;
            }
            if (!arrayList3.isEmpty()) {
                List listA0k = AbstractC12100Xa.A0k(arrayList3);
                ArrayList arrayList4 = new ArrayList(AnonymousClass177.A1Q(listA0k, 10));
                Iterator it4 = listA0k.iterator();
                while (it4.hasNext()) {
                    arrayList4.add(((C131016Ek) ((InterfaceC21908AcS) it4.next())).A00);
                }
                this.A0A.Cjl(new OnNewMessagesRendered(arrayList4, A00(arrayList3)));
            }
            ArrayList arrayList5 = new ArrayList();
            List listA0k2 = AbstractC12100Xa.A0k(list);
            ArrayList arrayList6 = new ArrayList();
            for (Object obj2 : listA0k2) {
                InterfaceC164647mX interfaceC164647mX5 = ((C131016Ek) ((InterfaceC21908AcS) obj2)).A00;
                InterfaceC164647mX interfaceC164647mX6 = this.A03;
                C24750yX.A0G(interfaceC164647mX5, 0);
                if (AbstractC171267z2.A00.compare(interfaceC164647mX5, interfaceC164647mX6) >= 0) {
                    break;
                } else {
                    arrayList6.add(obj2);
                }
            }
            Iterator it5 = arrayList6.iterator();
            while (it5.hasNext()) {
                arrayList5.add(it5.next());
            }
            InterfaceC21908AcS interfaceC21908AcS2 = (InterfaceC21908AcS) AbstractC12100Xa.A0V(arrayList5);
            if (interfaceC21908AcS2 == null || (interfaceC164647mX = ((C131016Ek) interfaceC21908AcS2).A00) == null) {
                interfaceC164647mX = this.A03;
            }
            this.A03 = interfaceC164647mX;
            if (!arrayList5.isEmpty()) {
                InterfaceC875945w interfaceC875945w = this.A0A;
                ArrayList arrayList7 = new ArrayList(AnonymousClass177.A1Q(arrayList5, 10));
                Iterator it6 = arrayList5.iterator();
                while (it6.hasNext()) {
                    arrayList7.add(((C131016Ek) ((InterfaceC21908AcS) it6.next())).A00);
                }
                interfaceC875945w.Cjl(new OnOldMessagesRendered(arrayList7, A00(arrayList5)));
            }
            ArrayList arrayList8 = new ArrayList();
            for (Object obj3 : list) {
                if (C6EI.A09(((C131016Ek) ((InterfaceC21908AcS) obj3)).A00)) {
                    arrayList8.add(obj3);
                }
            }
            InterfaceC875945w interfaceC875945w2 = this.A0A;
            ArrayList arrayList9 = new ArrayList(AnonymousClass177.A1Q(arrayList8, 10));
            Iterator it7 = arrayList8.iterator();
            while (it7.hasNext()) {
                arrayList9.add(((C131016Ek) ((InterfaceC21908AcS) it7.next())).A00);
            }
            interfaceC875945w2.Cjl(new OnBotMessagesUpdated(arrayList9));
            InterfaceC164647mX interfaceC164647mX7 = this.A04;
            HashMap map2 = new HashMap();
            int size = list.size() - this.A00;
            int iIntValue = 0;
            if (size < 0) {
                size = 0;
            }
            int i = size + this.A01;
            ArrayList arrayList10 = new ArrayList();
            for (Object obj4 : list) {
                InterfaceC164647mX interfaceC164647mX8 = ((C131016Ek) ((InterfaceC21908AcS) obj4)).A00;
                C24750yX.A0G(interfaceC164647mX8, 0);
                if (AbstractC171267z2.A00.compare(interfaceC164647mX8, interfaceC164647mX7) < 0 && i < 0) {
                    break;
                } else {
                    arrayList10.add(obj4);
                }
            }
            Iterator it8 = arrayList10.iterator();
            int i2 = 0;
            while (it8.hasNext()) {
                C131016Ek c131016Ek = (C131016Ek) ((InterfaceC21908AcS) it8.next());
                InterfaceC164647mX interfaceC164647mX9 = c131016Ek.A00;
                i2++;
                AbstractC187088rA abstractC187088rA2 = (AbstractC187088rA) interfaceC164647mX9;
                if (abstractC187088rA2.A0F) {
                    if (C6E4.A02(interfaceC164647mX9)) {
                        C24750yX.A0G(interfaceC164647mX9, 0);
                        String str2 = abstractC187088rA2.A0A;
                        if (str2 == null) {
                            str2 = abstractC187088rA2.A08;
                        }
                        map2.put(str2, interfaceC164647mX9);
                        interfaceC164647mX7 = interfaceC164647mX9;
                    }
                    Map map3 = this.A05;
                    C24750yX.A0G(interfaceC164647mX9, 0);
                    String str3 = abstractC187088rA2.A0A;
                    String str4 = str3;
                    if (str3 == null) {
                        str3 = abstractC187088rA2.A08;
                    }
                    if (map3.containsKey(str3) && (!C6E4.A01(interfaceC164647mX9))) {
                        Map map4 = this.A0D;
                        String str5 = str4;
                        if (str4 == null) {
                            str5 = abstractC187088rA2.A08;
                        }
                        if (!map4.containsKey(str5)) {
                            if (c147656ub != null && str4 != null && str4.length() != 0) {
                                int iHashCode = str4.hashCode();
                                if (Integer.valueOf(iHashCode) != null) {
                                    C4H5 c4h5 = this.A09;
                                    C1720181b c1720181b = new C1720181b();
                                    c1720181b.A00 = interfaceC164647mX9;
                                    c1720181b.A01(iHashCode);
                                    c4h5.ARf(new C1720281c(c1720181b));
                                }
                            }
                            interfaceC875945w2.Cjl(new OnSendingMessageSent(c131016Ek.A01.A00, interfaceC164647mX9));
                            String str6 = str4;
                            if (str4 == null) {
                                str6 = abstractC187088rA2.A08;
                            }
                            map4.put(str6, interfaceC164647mX9);
                        }
                    }
                    Map map5 = this.A0C;
                    String str7 = str4;
                    if (str4 == null) {
                        str7 = abstractC187088rA2.A08;
                    }
                    if ((!map5.containsKey(str7)) && abstractC187088rA2.A04 == C2ZY.A06) {
                        String str8 = str4;
                        if (str4 == null) {
                            str8 = abstractC187088rA2.A08;
                        }
                        map5.put(str8, interfaceC164647mX9);
                        interfaceC875945w2.Cjl(new OnSentMessageSeen());
                    }
                    Map map6 = this.A0B;
                    String str9 = str4;
                    if (str4 == null) {
                        str9 = abstractC187088rA2.A08;
                    }
                    if (!map6.containsKey(str9)) {
                        Map map7 = this.A0D;
                        String str10 = str4;
                        if (str4 == null) {
                            str10 = abstractC187088rA2.A08;
                        }
                        if (map7.containsKey(str10) && abstractC187088rA2.A04 == C2ZY.A02) {
                            String str11 = str4;
                            if (str4 == null) {
                                str11 = abstractC187088rA2.A08;
                            }
                            map6.put(str11, interfaceC164647mX9);
                            interfaceC875945w2.Cjl(new OnSentMessageDelivered());
                        }
                    }
                    Map map8 = this.A05;
                    if (str4 == null) {
                        str4 = abstractC187088rA2.A08;
                    }
                    if (map8.containsKey(str4) && C6E4.A00(interfaceC164647mX9)) {
                        interfaceC875945w2.Cjl(new OnMessageFailedToSent());
                    }
                }
            }
            this.A04 = interfaceC164647mX7;
            this.A05 = map2;
            Integer numValueOf = Integer.valueOf(i2);
            if (!map2.isEmpty() && numValueOf != null) {
                iIntValue = numValueOf.intValue();
            }
            this.A01 = iIntValue;
        }
        this.A00 = list.size();
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        C24750yX.A0G(event, 1);
        int iOrdinal = event.ordinal();
        if (iOrdinal == 3) {
            this.A08 = true;
        } else if (iOrdinal == 2) {
            this.A08 = false;
            A01(null, this.A06);
            this.A06 = C17700kr.A00;
        }
    }
}
