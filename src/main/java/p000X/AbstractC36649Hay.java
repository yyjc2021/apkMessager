package p000X;

import android.util.Pair;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.Hay */
/* loaded from: classes8.dex */
public abstract class AbstractC36649Hay {
    public static final C36652Hb1 A00(C36626Hab c36626Hab, C36652Hb1 c36652Hb1, C36651Hb0 c36651Hb0, C36704Hbr c36704Hbr, List list) {
        HTZ htz;
        Map mapA0E;
        AbstractC22360AkL.A1N(c36651Hb0, c36704Hbr);
        HTZ htz2 = c36651Hb0.A01;
        if (c36652Hb1 != null) {
            htz = (HTZ) c36652Hb1.A00;
            mapA0E = (Map) c36652Hb1.A01;
            if (mapA0E == null) {
            }
            C36650Haz c36650Haz = new C36650Haz(c36626Hab, c36704Hbr, AnonymousClass001.A0v(list), mapA0E);
            return new C36652Hb1(A01(htz2, htz, c36650Haz), c36650Haz.A03, list);
        }
        htz = null;
        mapA0E = C05A.A0E();
        C36650Haz c36650Haz2 = new C36650Haz(c36626Hab, c36704Hbr, AnonymousClass001.A0v(list), mapA0E);
        return new C36652Hb1(A01(htz2, htz, c36650Haz2), c36650Haz2.A03, list);
    }

    /* JADX WARN: Removed duplicated region for block: B:176:0x0079 A[Catch: all -> 0x01a4, TryCatch #0 {all -> 0x01a4, blocks: (B:173:0x0064, B:174:0x0071, B:176:0x0079, B:178:0x0081, B:180:0x008e, B:185:0x009b, B:186:0x009f, B:189:0x00a7, B:190:0x00ad, B:191:0x00b0, B:194:0x00c2, B:198:0x00d0, B:199:0x00d4, B:201:0x00dc, B:203:0x00e4, B:206:0x00f2, B:209:0x00f8, B:210:0x00fd, B:211:0x0100, B:213:0x0105, B:214:0x0109, B:217:0x0110, B:220:0x0116, B:222:0x011e, B:223:0x0127, B:225:0x012d, B:227:0x0139, B:229:0x014b, B:230:0x0153, B:232:0x0159, B:235:0x015f, B:238:0x016e, B:240:0x0186, B:242:0x018a, B:243:0x0190, B:245:0x0194, B:247:0x019a), top: B:265:0x0064, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x008e A[Catch: all -> 0x01a4, TryCatch #0 {all -> 0x01a4, blocks: (B:173:0x0064, B:174:0x0071, B:176:0x0079, B:178:0x0081, B:180:0x008e, B:185:0x009b, B:186:0x009f, B:189:0x00a7, B:190:0x00ad, B:191:0x00b0, B:194:0x00c2, B:198:0x00d0, B:199:0x00d4, B:201:0x00dc, B:203:0x00e4, B:206:0x00f2, B:209:0x00f8, B:210:0x00fd, B:211:0x0100, B:213:0x0105, B:214:0x0109, B:217:0x0110, B:220:0x0116, B:222:0x011e, B:223:0x0127, B:225:0x012d, B:227:0x0139, B:229:0x014b, B:230:0x0153, B:232:0x0159, B:235:0x015f, B:238:0x016e, B:240:0x0186, B:242:0x018a, B:243:0x0190, B:245:0x0194, B:247:0x019a), top: B:265:0x0064, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x00c2 A[Catch: all -> 0x01a4, TryCatch #0 {all -> 0x01a4, blocks: (B:173:0x0064, B:174:0x0071, B:176:0x0079, B:178:0x0081, B:180:0x008e, B:185:0x009b, B:186:0x009f, B:189:0x00a7, B:190:0x00ad, B:191:0x00b0, B:194:0x00c2, B:198:0x00d0, B:199:0x00d4, B:201:0x00dc, B:203:0x00e4, B:206:0x00f2, B:209:0x00f8, B:210:0x00fd, B:211:0x0100, B:213:0x0105, B:214:0x0109, B:217:0x0110, B:220:0x0116, B:222:0x011e, B:223:0x0127, B:225:0x012d, B:227:0x0139, B:229:0x014b, B:230:0x0153, B:232:0x0159, B:235:0x015f, B:238:0x016e, B:240:0x0186, B:242:0x018a, B:243:0x0190, B:245:0x0194, B:247:0x019a), top: B:265:0x0064, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x011e A[Catch: all -> 0x01a4, TryCatch #0 {all -> 0x01a4, blocks: (B:173:0x0064, B:174:0x0071, B:176:0x0079, B:178:0x0081, B:180:0x008e, B:185:0x009b, B:186:0x009f, B:189:0x00a7, B:190:0x00ad, B:191:0x00b0, B:194:0x00c2, B:198:0x00d0, B:199:0x00d4, B:201:0x00dc, B:203:0x00e4, B:206:0x00f2, B:209:0x00f8, B:210:0x00fd, B:211:0x0100, B:213:0x0105, B:214:0x0109, B:217:0x0110, B:220:0x0116, B:222:0x011e, B:223:0x0127, B:225:0x012d, B:227:0x0139, B:229:0x014b, B:230:0x0153, B:232:0x0159, B:235:0x015f, B:238:0x016e, B:240:0x0186, B:242:0x018a, B:243:0x0190, B:245:0x0194, B:247:0x019a), top: B:265:0x0064, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:248:0x019d A[PHI: r6
      0x019d: PHI (r6v3 X.HTZ) = (r6v2 X.HTZ), (r6v2 X.HTZ), (r6v4 X.HTZ), (r6v4 X.HTZ) binds: [B:221:0x011c, B:239:0x0184, B:247:0x019a, B:246:0x0198] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x01a0 A[Catch: RuntimeException -> 0x01b3, Kc1 -> 0x01bd, TRY_ENTER, TryCatch #3 {Kc1 -> 0x01bd, RuntimeException -> 0x01b3, blocks: (B:147:0x0002, B:149:0x000c, B:152:0x0014, B:154:0x0018, B:156:0x0021, B:158:0x0025, B:159:0x0029, B:161:0x0032, B:163:0x0036, B:166:0x003d, B:167:0x0041, B:169:0x0047, B:171:0x005c, B:250:0x01a0, B:259:0x01b2, B:258:0x01af, B:257:0x01aa, B:173:0x0064, B:174:0x0071, B:176:0x0079, B:178:0x0081, B:180:0x008e, B:185:0x009b, B:186:0x009f, B:189:0x00a7, B:190:0x00ad, B:191:0x00b0, B:194:0x00c2, B:198:0x00d0, B:199:0x00d4, B:201:0x00dc, B:203:0x00e4, B:206:0x00f2, B:209:0x00f8, B:210:0x00fd, B:211:0x0100, B:213:0x0105, B:214:0x0109, B:217:0x0110, B:220:0x0116, B:222:0x011e, B:223:0x0127, B:225:0x012d, B:227:0x0139, B:229:0x014b, B:230:0x0153, B:232:0x0159, B:235:0x015f, B:238:0x016e, B:240:0x0186, B:242:0x018a, B:243:0x0190, B:245:0x0194, B:247:0x019a), top: B:267:0x0002, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0064 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final HTZ A01(HTZ htz, HTZ htz2, C36650Haz c36650Haz) {
        boolean zBc3;
        int i;
        boolean z;
        HTZ htzA00;
        HTZ htzA002;
        int i2;
        HTZ htz3 = htz2;
        try {
            C36626Hab c36626Hab = c36650Haz.A00;
            if (c36626Hab.A01 == null) {
                throw AnonymousClass001.A0O();
            }
            if ((htz.A00 & 2) == 0) {
                return htz;
            }
            if (htz2 == null || htz3.A08 != htz) {
                zBc3 = AbstractC40851qU.A01.Bc3();
                if (zBc3) {
                    try {
                        AbstractC40851qU.A01(AbstractC10760Rg.A0Z("BloksResolveSubTree: ", AbstractC36692Hbf.A02(htz)));
                    } catch (Throwable th) {
                        if (!zBc3) {
                            throw th;
                        }
                        AbstractC40851qU.A00();
                        throw th;
                    }
                }
                i = htz.A05;
                if (AbstractC33121bL.A0R(i)) {
                    z = false;
                } else {
                    AbstractC33121bL.A0F(i);
                    z = true;
                }
                int[] iArrBGb = AbstractC36539HXs.A00().BGb(i);
                htzA00 = htz;
                for (int i3 : iArrBGb) {
                    HTZ htzB0l = htzA00.B0l(i3);
                    if (htzB0l != null) {
                        HTZ htzB0l2 = htz3 != null ? htz3.B0l(i3) : null;
                        HTZ htzA01 = A01(htzB0l, htzB0l2, c36650Haz);
                        z |= htzA01 != htzB0l2;
                        htzA00 = AbstractC36692Hbf.A00(htzA00, htz, htzA01, i3);
                    }
                }
                for (int i4 : AbstractC36539HXs.A00().B6T(htzA00.A05)) {
                    List listAeZ = htzA00.AeZ(i4);
                    C24750yX.A0C(listAeZ);
                    List listAeZ2 = htz3 != null ? htz3.AeZ(i4) : null;
                    int size = listAeZ.size();
                    List arrayList = listAeZ;
                    for (int i5 = 0; i5 < size; i5++) {
                        HTZ htz4 = (HTZ) listAeZ.get(i5);
                        if (htz4 != null) {
                            HTZ htzA012 = AbstractC36692Hbf.A01(htz4, listAeZ2, i5);
                            HTZ htzA013 = A01(htz4, htzA012, c36650Haz);
                            z |= htzA013 != htzA012;
                            if (htzA013 != htz4) {
                                if (arrayList == listAeZ) {
                                    arrayList = new ArrayList(listAeZ);
                                }
                                arrayList.set(i5, htzA013);
                            }
                        }
                    }
                    if (arrayList != listAeZ) {
                        htzA00 = AbstractC36692Hbf.A00(htzA00, htz, arrayList, i4);
                    }
                }
                if (!z || htz3 == null) {
                    htzA002 = htzA00;
                    i2 = htzA002.A05;
                    if (AbstractC33121bL.A0R(i2)) {
                        AbstractC33121bL.A0F(i2);
                        Iterator it = c36650Haz.A02.iterator();
                        while (it.hasNext()) {
                            C42647KFq c42647KFq = (C42647KFq) it.next();
                            int i6 = c42647KFq.A00;
                            if (i6 == htzA002.A04) {
                                Map map = c36650Haz.A03;
                                Integer numValueOf = Integer.valueOf(i6);
                                Object obj = map.get(numValueOf);
                                Object objApply = c42647KFq.A01.apply(obj);
                                if (obj != objApply) {
                                    map.put(numValueOf, objApply);
                                    c36650Haz.A04.add(numValueOf);
                                }
                                it.remove();
                            }
                        }
                        if (htz3 != null && htz3.A08 == htz && htzA002 == htz) {
                            if (!c36650Haz.A04.contains(Integer.valueOf(htz.A04))) {
                                if (zBc3) {
                                    AbstractC40851qU.A00();
                                    return htz3;
                                }
                            }
                        }
                        Map map2 = c36650Haz.A03;
                        Integer numValueOf2 = Integer.valueOf(htz.A04);
                        Pair pairA1C = HY0.A00().A03.A1C(c36626Hab, htzA002, map2.get(numValueOf2));
                        if (pairA1C != null) {
                            Object obj2 = pairA1C.first;
                            if (obj2 != null) {
                                htzA002 = AbstractC36692Hbf.A00(htzA002, htz, obj2, 156);
                            }
                            Object obj3 = pairA1C.second;
                            if (obj3 != null || map2.containsKey(numValueOf2)) {
                                map2.put(numValueOf2, obj3);
                            }
                        }
                        htz3 = htzA002;
                        if (zBc3) {
                        }
                    } else {
                        htz3 = htzA002;
                        if (zBc3) {
                        }
                    }
                } else {
                    htzA002 = htz3;
                    if (htz3.A08 != htz) {
                    }
                    i2 = htzA002.A05;
                    if (AbstractC33121bL.A0R(i2)) {
                    }
                }
            } else {
                List<C42647KFq> list = c36650Haz.A02;
                if (!list.isEmpty()) {
                    Set setEmptySet = htz.A03;
                    if (setEmptySet == null) {
                        setEmptySet = Collections.emptySet();
                    }
                    C24750yX.A0F(setEmptySet);
                    if (!setEmptySet.isEmpty()) {
                        if ((list instanceof Collection) && list.isEmpty()) {
                            return htz3;
                        }
                        for (C42647KFq c42647KFq2 : list) {
                            C24750yX.A0G(c42647KFq2, 0);
                            if (setEmptySet.contains(Integer.valueOf(c42647KFq2.A00))) {
                                zBc3 = AbstractC40851qU.A01.Bc3();
                                if (zBc3) {
                                }
                                i = htz.A05;
                                if (AbstractC33121bL.A0R(i)) {
                                }
                                int[] iArrBGb2 = AbstractC36539HXs.A00().BGb(i);
                                htzA00 = htz;
                                while (i < r10) {
                                }
                                while (i < r0) {
                                }
                                if (z) {
                                    htzA002 = htzA00;
                                    i2 = htzA002.A05;
                                    if (AbstractC33121bL.A0R(i2)) {
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return htz3;
        } catch (C43272Kc1 e) {
            throw e;
        } catch (RuntimeException e2) {
            JGA.A00(htz);
            throw new C43272Kc1(e2);
        }
    }
}
