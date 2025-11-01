package p000X;

import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes10.dex */
public final class RV9 implements Runnable {
    public static final String __redex_internal_original_name = "FBSpfSignalOutputEventListener$signalDidUpdate$1";
    public final /* synthetic */ QXV A00;
    public final /* synthetic */ C96224f2 A01;
    public final /* synthetic */ EnumC96304fB A02;
    public final /* synthetic */ String A03;

    public RV9(QXV qxv, C96224f2 c96224f2, EnumC96304fB enumC96304fB, String str) {
        this.A01 = c96224f2;
        this.A00 = qxv;
        this.A02 = enumC96304fB;
        this.A03 = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002e  */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r2v20, types: [java.lang.Double] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws NumberFormatException {
        AtomicReference atomicReference;
        String strName;
        String strA00;
        AtomicReference atomicReference2;
        String str;
        Map map;
        Map mapA0g;
        long j;
        C50978Ohy c50978OhyA00;
        String str2;
        C50978Ohy c50978OhyA002;
        String str3;
        Map mapValueOf;
        Map map2;
        C96224f2 c96224f2 = this.A01;
        QXV qxv = this.A00;
        if (C24750yX.areEqual(c96224f2, qxv.A04)) {
            List list = qxv.A06;
            EnumC96304fB enumC96304fB = this.A02;
            if (list.contains(enumC96304fB)) {
                atomicReference = qxv.A0A;
                Map map3 = (Map) atomicReference.get();
                C24750yX.A0F(map3);
                strName = enumC96304fB.name();
                map2 = map3;
            } else {
                EnumC96304fB enumC96304fB2 = this.A02;
                if (enumC96304fB2 == EnumC96304fB.A0C) {
                    AtomicReference atomicReference3 = qxv.A0B;
                    atomicReference3.set(Integer.valueOf(AnonymousClass001.A01(atomicReference3.get()) + 1));
                    atomicReference = qxv.A0C;
                } else {
                    if (enumC96304fB2 == EnumC96304fB.A0j) {
                        double d = Double.parseDouble(this.A03);
                        AtomicReference atomicReference4 = qxv.A0F;
                        atomicReference4.set(Double.valueOf(AbstractC50863Ofy.A01(atomicReference4.get()) + d));
                        if (C18P.A1Z(QWZ.A02) && c96224f2.A00 == C0RG.A0C && (c50978OhyA002 = QAT.A00(c96224f2.A01)) != null && (str3 = c50978OhyA002.A02) != null) {
                            QWZ qwz = qxv.A03;
                            synchronized (qwz) {
                                double d2 = 1000.0d * d;
                                qwz.A00 += d2;
                                Map map4 = qwz.A01;
                                Integer num = (Integer) map4.get(str3);
                                C18N.A1N(str3, map4, (num != null ? num.intValue() : 0) + ((int) d2));
                            }
                        }
                        if (!C18P.A1Z(QWY.A02) || c96224f2.A00 != C0RG.A0C || (c50978OhyA00 = QAT.A00(c96224f2.A01)) == null || (str2 = c50978OhyA00.A01) == null) {
                            return;
                        }
                        QWY qwy = qxv.A02;
                        synchronized (qwy) {
                            double d3 = 1000.0d * d;
                            qwy.A00 += d3;
                            Map map5 = qwy.A01;
                            Integer num2 = (Integer) map5.get(str2);
                            C18N.A1N(str2, map5, (num2 != null ? num2.intValue() : 0) + ((int) d3));
                        }
                        return;
                    }
                    if (enumC96304fB2 == EnumC96304fB.A0W) {
                        atomicReference = qxv.A0D;
                    } else {
                        if (enumC96304fB2 != EnumC96304fB.A0c) {
                            if (enumC96304fB2 == EnumC96304fB.A0b) {
                                C52328Pkj c52328Pkj = qxv.A01;
                                double d4 = Double.parseDouble(this.A03);
                                do {
                                    j = c52328Pkj.A00.get();
                                } while (!c52328Pkj.A00.compareAndSet(j, Double.doubleToRawLongBits(Double.longBitsToDouble(j) + d4)));
                                return;
                            }
                            if (enumC96304fB2 == EnumC96304fB.A04) {
                                atomicReference2 = qxv.A07;
                                mapA0g = AbstractC18180ln.A0g(this.A03);
                            } else {
                                if (enumC96304fB2 == EnumC96304fB.A0T) {
                                    AtomicReference atomicReference5 = qxv.A09;
                                    List list2 = (List) atomicReference5.get();
                                    list2.add(this.A03);
                                    atomicReference5.set(list2);
                                    strA00 = QXV.A00(list2);
                                    if (strA00 == null) {
                                        return;
                                    }
                                    atomicReference2 = qxv.A0A;
                                    Map map6 = (Map) atomicReference2.get();
                                    C24750yX.A0F(map6);
                                    str = "scroll_stop_post_id_list";
                                    map = map6;
                                } else if (enumC96304fB2 == EnumC96304fB.A0L) {
                                    AtomicReference atomicReference6 = qxv.A08;
                                    List list3 = (List) atomicReference6.get();
                                    list3.add(this.A03);
                                    atomicReference6.set(list3);
                                    strA00 = QXV.A00(list3);
                                    if (strA00 == null) {
                                        return;
                                    }
                                    atomicReference2 = qxv.A0A;
                                    Map map7 = (Map) atomicReference2.get();
                                    C24750yX.A0F(map7);
                                    str = "reels_engagements";
                                    map = map7;
                                } else if (enumC96304fB2 == EnumC96304fB.A0E) {
                                    atomicReference = qxv.A0A;
                                    Map map8 = (Map) atomicReference.get();
                                    C24750yX.A0F(map8);
                                    strName = "cross_surface_signal";
                                    map2 = map8;
                                } else if (enumC96304fB2 == EnumC96304fB.A0H) {
                                    atomicReference = qxv.A0A;
                                    Map map9 = (Map) atomicReference.get();
                                    C24750yX.A0F(map9);
                                    strName = "first_query_id";
                                    map2 = map9;
                                } else {
                                    if (enumC96304fB2 != EnumC96304fB.A0R) {
                                        return;
                                    }
                                    atomicReference = qxv.A0A;
                                    Map map10 = (Map) atomicReference.get();
                                    C24750yX.A0F(map10);
                                    strName = "scroll_speed_avg";
                                    map2 = map10;
                                }
                                map.put(str, strA00);
                                mapA0g = map;
                            }
                            atomicReference2.set(mapA0g);
                            return;
                        }
                        atomicReference = qxv.A0E;
                    }
                }
                mapValueOf = Double.valueOf(AbstractC50863Ofy.A01(atomicReference.get()) + Double.parseDouble(this.A03));
            }
            map2.put(strName, this.A03);
            mapValueOf = map2;
        }
        atomicReference.set(mapValueOf);
    }
}
