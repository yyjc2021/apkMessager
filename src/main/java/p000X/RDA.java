package p000X;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RDA implements HOV {
    public final C273418w A00 = C273318u.A00(82937);

    @Override // p000X.HOV
    public /* bridge */ /* synthetic */ Object A4k(Object obj, Object obj2) {
        F8L f8l;
        EnumC52199Pfh enumC52199Pfh;
        Integer num;
        int i;
        FWI fwi = (FWI) obj;
        if (fwi == null || (f8l = fwi.A00) == null) {
            C53672QWe c53672QWe = (C53672QWe) C273418w.A0D(this.A00);
            if (C273418w.A0C(c53672QWe.A02).isMarkerOn(814286340)) {
                C273418w.A0C(c53672QWe.A02).markerAnnotate(814286340, c53672QWe.A00, "initial_state");
            }
            C18960nH.A0F("AIBotEmbodimentGraphAdapter", "Initial status is not available!");
            return null;
        }
        int integer = f8l.mResultSet.getInteger(0, 0);
        P1N p1n = new P1N(Integer.valueOf(f8l.mResultSet.getInteger(0, 1)), Integer.valueOf(f8l.mResultSet.getInteger(0, 2)), Integer.valueOf(f8l.mResultSet.getInteger(0, 3)), Integer.valueOf(f8l.mResultSet.getInteger(0, 4)), 48);
        F8M f8m = fwi.A01;
        int count = f8m != null ? f8m.mResultSet.getCount() : 0;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        if (count == 0) {
            C53672QWe c53672QWe2 = (C53672QWe) C273418w.A0D(this.A00);
            if (C273418w.A0C(c53672QWe2.A02).isMarkerOn(814286340)) {
                C273418w.A0C(c53672QWe2.A02).markerAnnotate(814286340, c53672QWe2.A00, "state_with_no_transition");
            }
        } else {
            for (int i2 = 0; i2 < count; i2++) {
                if (f8m != null) {
                    Integer numValueOf = Integer.valueOf(f8m.mResultSet.getInteger(i2, 0));
                    Integer numValueOf2 = Integer.valueOf(f8m.mResultSet.getInteger(i2, 2));
                    Integer numValueOf3 = Integer.valueOf(f8m.mResultSet.getInteger(i2, 1));
                    Integer numValueOf4 = Integer.valueOf(f8m.mResultSet.getInteger(i2, 3));
                    long j = f8m.mResultSet.getLong(i2, 4);
                    if (numValueOf != null && numValueOf2 != null && numValueOf3 != null) {
                        AbstractMap abstractMapA10 = AbstractC50863Ofy.A10(numValueOf, linkedHashMapA10);
                        if (abstractMapA10 == null) {
                            abstractMapA10 = C18N.A10();
                        }
                        int iIntValue = numValueOf3.intValue();
                        EnumC52199Pfh[] enumC52199PfhArrValues = EnumC52199Pfh.values();
                        int length = enumC52199PfhArrValues.length;
                        int i3 = 0;
                        while (true) {
                            if (i3 < length) {
                                enumC52199Pfh = enumC52199PfhArrValues[i3];
                                if (enumC52199Pfh.value != iIntValue) {
                                    i3++;
                                }
                            } else {
                                enumC52199Pfh = EnumC52199Pfh.A08;
                            }
                        }
                        Object obj3 = abstractMapA10.get(enumC52199Pfh);
                        Object obj4 = obj3;
                        if (obj3 == null) {
                            int iIntValue2 = numValueOf2.intValue();
                            Integer[] numArrA00 = C0RG.A00(3);
                            int length2 = numArrA00.length;
                            int i4 = 0;
                            while (true) {
                                if (i4 < length2) {
                                    num = numArrA00[i4];
                                    switch (num.intValue()) {
                                        case 1:
                                            i = 1;
                                            break;
                                        case 2:
                                            i = 2;
                                            break;
                                        default:
                                            i = 0;
                                            break;
                                    }
                                    if (numValueOf4 == null || i != numValueOf4.intValue()) {
                                        i4++;
                                    }
                                } else {
                                    num = C0RG.A00;
                                }
                            }
                            C51760P0w c51760P0w = new C51760P0w();
                            c51760P0w.A02 = enumC52199Pfh;
                            c51760P0w.A00 = iIntValue2;
                            c51760P0w.A03 = num;
                            c51760P0w.A01 = j;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            obj4 = c51760P0w;
                        }
                        abstractMapA10.put(enumC52199Pfh, obj4);
                        linkedHashMapA10.put(numValueOf, abstractMapA10);
                    }
                }
            }
        }
        F8N f8n = fwi.A02;
        int count2 = f8n != null ? f8n.mResultSet.getCount() : 0;
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (int i5 = 0; i5 < count2; i5++) {
            if (f8n != null) {
                int integer2 = f8n.mResultSet.getInteger(i5, 0);
                int integer3 = f8n.mResultSet.getInteger(i5, 1);
                int integer4 = f8n.mResultSet.getInteger(i5, 2);
                int integer5 = f8n.mResultSet.getInteger(i5, 3);
                boolean z = f8n.mResultSet.getBoolean(i5, 4);
                long j2 = f8n.mResultSet.getLong(i5, 5);
                String string = f8n.mResultSet.getString(i5, 6);
                String string2 = f8n.mResultSet.getString(i5, 7);
                String string3 = f8n.mResultSet.getString(i5, 8);
                long j3 = f8n.mResultSet.getLong(i5, 9);
                boolean z2 = f8n.mResultSet.getBoolean(i5, 10);
                Integer numValueOf5 = Integer.valueOf(integer2);
                C194999Ho c194999Ho = (C194999Ho) linkedHashMapA102.get(numValueOf5);
                if (c194999Ho == null) {
                    LinkedHashMap linkedHashMapA103 = C18N.A10();
                    LinkedHashMap linkedHashMapA104 = (LinkedHashMap) linkedHashMapA10.get(numValueOf5);
                    if (linkedHashMapA104 == null) {
                        linkedHashMapA104 = C18N.A10();
                    }
                    c194999Ho = new C194999Ho(linkedHashMapA103, linkedHashMapA104, integer2);
                }
                LinkedHashMap linkedHashMap = (LinkedHashMap) c194999Ho.A01;
                Integer numValueOf6 = Integer.valueOf(integer3);
                C194999Ho c194999Ho2 = (C194999Ho) linkedHashMap.get(numValueOf6);
                if (c194999Ho2 == null) {
                    c194999Ho2 = new C194999Ho((BTF) null, C18N.A10(), integer3);
                }
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) c194999Ho2.A02;
                Integer numValueOf7 = Integer.valueOf(integer4);
                BTF btf = (BTF) linkedHashMap2.get(numValueOf7);
                if (btf == null) {
                    btf = new BTF(C18N.A10(), integer4);
                }
                LinkedHashMap linkedHashMap3 = (LinkedHashMap) btf.A01;
                Integer numValueOf8 = Integer.valueOf(integer5);
                C51286OpT c51286OpT = (C51286OpT) linkedHashMap3.get(numValueOf8);
                if (c51286OpT == null) {
                    c51286OpT = new C51286OpT((List) AnonymousClass001.A0t(), integer5, 0, 0);
                }
                ArrayList arrayListA0g = AbstractC12100Xa.A0g((Collection) c51286OpT.A02);
                String strValueOf = String.valueOf(j2);
                C24750yX.A0F(string);
                C24750yX.A0F(string2);
                C24750yX.A0G(string, 2);
                C24750yX.A0G(string2, 3);
                C51761P0x c51761P0x = new C51761P0x();
                c51761P0x.A04 = strValueOf;
                c51761P0x.A03 = string;
                c51761P0x.A02 = string2;
                c51761P0x.A01 = string3;
                c51761P0x.A00 = j3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0g.add(c51761P0x);
                if (z2) {
                    arrayListA0t.add(c51761P0x);
                }
                linkedHashMap3.put(numValueOf8, new C51286OpT((List) arrayListA0g, c51286OpT.A00, c51286OpT.A01, 0));
                BTF btf2 = new BTF(linkedHashMap3, btf.A00);
                linkedHashMap2.put(numValueOf7, btf2);
                linkedHashMap.put(numValueOf6, new C194999Ho(z ? btf2 : null, linkedHashMap2, c194999Ho2.A00));
                int i6 = c194999Ho.A00;
                LinkedHashMap linkedHashMap4 = (LinkedHashMap) c194999Ho.A02;
                C24750yX.A0G(linkedHashMap4, 2);
                linkedHashMapA102.put(numValueOf5, new C194999Ho(linkedHashMap, linkedHashMap4, i6));
            }
        }
        return new C23953BSq(p1n, Integer.valueOf(integer), linkedHashMapA102, AbstractC12100Xa.A0m(arrayListA0t), 4);
    }
}
