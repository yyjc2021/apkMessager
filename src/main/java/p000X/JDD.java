package p000X;

import com.facebook.litho.ComponentsSystrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class JDD {
    public static final BTS A00(C41681s6 c41681s6, InterfaceC44258Ktf interfaceC44258Ktf, JXF jxf, List list, Function2 function2, Function2 function22, Function2 function23, Function2 function24) {
        List list2;
        ArrayList arrayListA0g;
        int i;
        C4Ln c4LnA00;
        Object obj;
        int i2;
        synchronized (jxf.A00) {
            list2 = jxf.A07;
            arrayListA0g = AbstractC12100Xa.A0g(jxf.A08);
        }
        try {
            if (ComponentsSystrace.A00.Bc3()) {
                ComponentsSystrace.A01("diffing");
            }
            C42317K2w c42317K2w = new C42317K2w();
            c42317K2w.A02 = list2;
            c42317K2w.A00 = list;
            c42317K2w.A01 = AnonymousClass001.A0t();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C37483Hrb c37483Hrb = new C37483Hrb();
            c37483Hrb.A01 = list2;
            c37483Hrb.A00 = list;
            c37483Hrb.A03 = function22;
            c37483Hrb.A02 = function2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C2QF.A00(c37483Hrb, true).A01(c42317K2w);
            C18P.A0u();
            if (AbstractC165607oQ.A1b(c42317K2w.A01)) {
                LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
                List list3 = c42317K2w.A01;
                Iterator it = list3.iterator();
                while (true) {
                    i = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    JSX jsx = (JSX) it.next();
                    int iIntValue = jsx.A03.intValue();
                    if (iIntValue == 0) {
                        int i3 = jsx.A00;
                        while (i < i3) {
                            int i4 = jsx.A01 + i;
                            if (i4 <= arrayListA0g.size()) {
                                C38754IXr c38754IXr = new C38754IXr(c41681s6, interfaceC44258Ktf, C2Q6.A02.A00(), function24, 6);
                                arrayListA0g.add(i4, c38754IXr);
                                linkedHashSetA1B.add(Integer.valueOf(((J8E) c38754IXr).A00));
                            }
                            i++;
                        }
                    } else if (iIntValue == 2) {
                        int i5 = jsx.A00;
                        while (i < i5) {
                            int i6 = jsx.A01;
                            if (i6 < arrayListA0g.size()) {
                                arrayListA0g.remove(i6);
                            }
                            i++;
                        }
                    } else if (iIntValue == 3) {
                        int i7 = jsx.A01;
                        if (i7 < arrayListA0g.size() && (i2 = jsx.A02) < arrayListA0g.size()) {
                            arrayListA0g.add(i2, arrayListA0g.remove(i7));
                        }
                    } else if (iIntValue == 1) {
                        int i8 = jsx.A00;
                        while (i < i8) {
                            int i9 = jsx.A01 + i;
                            if (i9 < arrayListA0g.size()) {
                                linkedHashSetA1B.add(Integer.valueOf(((J8E) arrayListA0g.get(i9)).A00));
                            }
                            i++;
                        }
                    }
                }
                List list4 = c42317K2w.A00;
                if (list4 == null || list4.size() == arrayListA0g.size()) {
                    int size = arrayListA0g.size();
                    while (i < size) {
                        J8E j8e = (J8E) arrayListA0g.get(i);
                        if (linkedHashSetA1B.contains(Integer.valueOf(j8e.A00))) {
                            if (list4 == null || (obj = list4.get(i)) == null || (c4LnA00 = (C4Ln) function23.invoke(Integer.valueOf(i), obj)) == null) {
                                c4LnA00 = C2Q6.A02.A00();
                            }
                            j8e.A01 = c4LnA00;
                        }
                        i++;
                    }
                } else {
                    list3.clear();
                    arrayListA0g.clear();
                    list3.add(new JSX(C0RG.A0C, 0, arrayListA0g.size(), -1));
                    int size2 = list4.size();
                    while (i < size2) {
                        arrayListA0g.add(new C38754IXr(c41681s6, interfaceC44258Ktf, (C4Ln) function23.invoke(Integer.valueOf(i), list4.get(i)), function24, 6));
                        i++;
                    }
                    list3.add(new JSX(C0RG.A00, 0, list4.size(), -1));
                }
            } else {
                arrayListA0g = null;
            }
            return new BTS(6, 42, c42317K2w, arrayListA0g);
        } catch (Throwable th) {
            C18P.A0u();
            throw th;
        }
    }
}
