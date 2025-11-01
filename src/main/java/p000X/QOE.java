package p000X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public final class QOE {
    public final LiveData A00;
    public final MutableLiveData A01;
    public final InterfaceC55955RtB A02;
    public final Map A03;
    public final EAN A04;

    @NeverInline
    public QOE(InterfaceC55955RtB interfaceC55955RtB, EAN ean, Map map, Map map2) {
        C24750yX.A0G(ean, 4);
        this.A02 = interfaceC55955RtB;
        this.A03 = map2;
        this.A04 = ean;
        MutableLiveData mutableLiveData = new MutableLiveData(map);
        this.A01 = mutableLiveData;
        this.A00 = mutableLiveData;
    }

    public final void A00(P13 p13) {
        int iOrdinal;
        int i;
        Map mapA0E;
        Long l;
        Map mapA0E2;
        Long l2;
        for (PeC peC : p13.A07) {
            try {
                iOrdinal = peC.ordinal();
            } catch (Exception e) {
                EAN ean = this.A04;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Failed to log user flow - funnel = ");
                sbA0k.append(peC);
                ean.DBM(AnonymousClass001.A0Z(p13, ", event = ", sbA0k), e);
            }
            if (iOrdinal == 1) {
                i = 809375963;
            } else if (iOrdinal == 2) {
                i = 809376888;
            } else {
                if (iOrdinal != 0) {
                    throw C18N.A16();
                }
                continue;
            }
            Integer numValueOf = Integer.valueOf(i);
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                AbstractC26054CPx abstractC26054CPx = p13.A00;
                if (abstractC26054CPx instanceof C25798CDk) {
                    LiveData liveData = this.A00;
                    Map map = (Map) liveData.getValue();
                    if (map != null && (l2 = (Long) map.get(numValueOf)) != null) {
                        this.A02.AV2(l2.longValue());
                    }
                    InterfaceC55955RtB interfaceC55955RtB = this.A02;
                    long jAV5 = interfaceC55955RtB.AV5(iIntValue);
                    MutableLiveData mutableLiveData = this.A01;
                    Map map2 = (Map) liveData.getValue();
                    if (map2 != null) {
                        mapA0E2 = new LinkedHashMap(map2);
                        AnonymousClass001.A1B(numValueOf, jAV5, mapA0E2);
                    } else {
                        mapA0E2 = C05A.A0E();
                    }
                    mutableLiveData.setValue(mapA0E2);
                    interfaceC55955RtB.AUz(this.A03, jAV5);
                }
                LiveData liveData2 = this.A00;
                Map map3 = (Map) liveData2.getValue();
                long jLongValue = (map3 == null || (l = (Long) map3.get(numValueOf)) == null) ? 0L : l.longValue();
                InterfaceC55955RtB interfaceC55955RtB2 = this.A02;
                String str = p13.A06;
                ArrayList arrayListA0u = AnonymousClass001.A0u(5);
                AbstractC22356AkH.A1V("action", Q6Q.A00(p13.A04), arrayListA0u);
                AbstractC22356AkH.A1V("type", Q6R.A00(p13.A05), arrayListA0u);
                AbstractC22356AkH.A1V("component", QT0.A01(p13.A03), arrayListA0u);
                InterfaceC09800Mt interfaceC09800Mt = p13.A09;
                AbstractC22356AkH.A1V("state", String.valueOf(interfaceC09800Mt != null ? AbstractC069208n.A01(((C08O) interfaceC09800Mt).A00) : null), arrayListA0u);
                C0MG.A00(AbstractC20990qt.A0J(p13.A08).toArray(new C03R[0]), arrayListA0u);
                interfaceC55955RtB2.AV4(str, C05A.A0D((C03R[]) arrayListA0u.toArray(new C03R[arrayListA0u.size()])), jLongValue);
                if ((abstractC26054CPx instanceof C25797CDj) && (p13.A00 instanceof C25797CDj)) {
                    interfaceC55955RtB2.flowEndSuccess(jLongValue);
                    MutableLiveData mutableLiveData2 = this.A01;
                    Map map4 = (Map) liveData2.getValue();
                    if (map4 != null) {
                        mapA0E = new LinkedHashMap(map4);
                        mapA0E.remove(numValueOf);
                    } else {
                        mapA0E = C05A.A0E();
                    }
                    mutableLiveData2.setValue(mapA0E);
                }
            }
        }
    }
}
