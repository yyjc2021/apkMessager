package com.facebook.prefs.shared.heavy;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p000X.AbstractC061104s;
import p000X.AbstractC12100Xa;
import p000X.AbstractC16250gj;
import p000X.AbstractC18130li;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C02P;
import p000X.C06E;
import p000X.C0RU;
import p000X.C114845ah;
import p000X.C114855ai;
import p000X.C114865aj;
import p000X.C114875ak;
import p000X.C114885al;
import p000X.C114895am;
import p000X.C152667Cc;
import p000X.C16320gt;
import p000X.C187398ri;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C19A;
import p000X.C19N;
import p000X.C1DA;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C62112rg;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class HeavyNodeInstrumentation {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void A00() {
        long length;
        C114895am c114895am;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "android_fb_shared_preferences_heavy_keys");
        if (c62112rgA0A.isSampled() || C18960nH.A01.BYv(4)) {
            C19A c19a = (C19A) C272118f.A01(68421);
            C19N c19n = (C19N) C272118f.A01(65666);
            ReentrantReadWriteLock.ReadLock lock = c19n.A02.readLock();
            lock.lock();
            try {
                TreeMap treeMap = new TreeMap((SortedMap) c19n.A01);
                lock.unlock();
                int i = ((C02P) C273418w.A0D(c19a.A00)).ordinal() == 1 ? C16320gt.A01(C18N.A0D()).A1W : 0;
                C114855ai c114855ai = new C114855ai(C114845ah.A00, i);
                C114855ai c114855ai2 = new C114855ai(C114865aj.A00, i);
                C114855ai c114855ai3 = new C114855ai(C114875ak.A00, i);
                C114855ai c114855ai4 = new C114855ai(C114885al.A00, i);
                C06E c06e = new C06E();
                C114895am c114895am2 = new C114895am();
                c114895am2.A04 = "ROOT";
                c114895am2.A00 = 0L;
                c114895am2.A01 = 0L;
                c114895am2.A02 = 0L;
                c114895am2.A03 = 0L;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c06e.add(c114895am2);
                Iterator itA10 = AnonymousClass001.A10(treeMap);
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    String strA0j = AnonymousClass001.A0j(entryA13);
                    int i2 = 1;
                    int length2 = 0;
                    do {
                        C24750yX.A0F(strA0j);
                        int iA04 = AbstractC18130li.A04(strA0j, '/', length2);
                        length2 = iA04 == -1 ? strA0j.length() : iA04 + 1;
                        String strA05 = C24750yX.A05(strA0j, 0, length2);
                        if (c06e.size() > i2 && !C24750yX.areEqual(((C114895am) c06e.get(i2)).A04, strA05)) {
                            do {
                                C114895am c114895am3 = (C114895am) c06e.removeLast();
                                C114895am c114895am4 = (C114895am) c06e.A0S();
                                if (c114895am4 != null) {
                                    c114895am4.A02 += c114895am3.A02;
                                    c114895am4.A03 += c114895am3.A03;
                                }
                                c114855ai.A00(c114895am3);
                                c114855ai2.A00(c114895am3);
                                c114855ai3.A00(c114895am3);
                                c114855ai4.A00(c114895am3);
                            } while (c06e.size() > i2);
                        }
                        if (c06e.size() <= i2) {
                            if (length2 < strA0j.length()) {
                                length = 0;
                                c114895am = new C114895am();
                                c114895am.A04 = strA05;
                                c114895am.A00 = 0L;
                                c114895am.A01 = 0L;
                                c114895am.A02 = 0L;
                            } else {
                                C114895am c114895am5 = (C114895am) c06e.A0S();
                                if (c114895am5 != null) {
                                    c114895am5.A00++;
                                }
                                long length3 = AnonymousClass001.A0j(entryA13).length();
                                Object value = entryA13.getValue();
                                C24750yX.A0C(value);
                                length = (value instanceof String ? ((String) value).length() : 0L) + length3;
                                c114895am = new C114895am();
                                c114895am.A04 = strA05;
                                c114895am.A00 = 1L;
                                c114895am.A01 = length;
                                c114895am.A02 = 1L;
                            }
                            c114895am.A03 = length;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c06e.add(c114895am);
                        }
                        i2++;
                    } while (length2 < strA0j.length());
                }
                do {
                    C114895am c114895am6 = (C114895am) c06e.removeLast();
                    C114895am c114895am7 = (C114895am) c06e.A0S();
                    if (c114895am7 != null) {
                        c114895am7.A02 += c114895am6.A02;
                        c114895am7.A03 += c114895am6.A03;
                    }
                    c114855ai.A00(c114895am6);
                    c114855ai2.A00(c114895am6);
                    c114855ai3.A00(c114895am6);
                    c114855ai4.A00(c114895am6);
                } while (c06e.size() > 0);
                LinkedHashSet linkedHashSetA00 = AbstractC061104s.A00(c114855ai4.A01, AbstractC061104s.A00(c114855ai3.A01, AbstractC061104s.A00(c114855ai2.A01, c114855ai.A01)));
                LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC93764aE.A03(linkedHashSetA00));
                for (Object obj : linkedHashSetA00) {
                    linkedHashMap.put(((C114895am) obj).A04, obj);
                }
                Collection<C114895am> collectionValues = linkedHashMap.values();
                if (C18960nH.A01.BYv(4)) {
                    int i3 = 0;
                    for (Object obj2 : AbstractC12100Xa.A0s(collectionValues, new C187398ri(6))) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            AbstractC16250gj.A1L();
                            throw C0RU.createAndThrow();
                        }
                        String str = ((C114895am) obj2).A04;
                        C24750yX.A0G(str, 0);
                        C1DA.A00(C1DA.A00, str, true);
                        i3 = i4;
                    }
                }
                if (c62112rgA0A.isSampled()) {
                    ArrayList arrayListA1S = AnonymousClass177.A1S(collectionValues);
                    for (C114895am c114895am8 : collectionValues) {
                        C152667Cc c152667Cc = new C152667Cc();
                        String str2 = c114895am8.A04;
                        C24750yX.A0G(str2, 0);
                        c152667Cc.A07("key", C1DA.A00(C1DA.A00, str2, true));
                        c152667Cc.A06("exclusive_count", Long.valueOf(c114895am8.A00));
                        c152667Cc.A06("exclusive_size", Long.valueOf(c114895am8.A01));
                        c152667Cc.A06("inclusive_count", Long.valueOf(c114895am8.A02));
                        c152667Cc.A06("inclusive_size", Long.valueOf(c114895am8.A03));
                        arrayListA1S.add(c152667Cc);
                    }
                    c62112rgA0A.A7u("node_stats", arrayListA1S);
                    c62112rgA0A.Beo();
                }
            } catch (Throwable th) {
                lock.unlock();
                throw th;
            }
        }
    }
}
