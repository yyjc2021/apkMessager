package p000X;

import com.facebook.messaging.reactions.plugins.reactions.reactionsreactorsv1datahandler.ReactionsReactorsV1DataHandlerImplementation;
import com.facebook.messaging.reactions.plugins.reactions.reactionsreactorsv2datahandler.ReactionsReactorsV2DataHandlerImplementation;
import com.facebook.systrace.Systrace;
import com.google.common.collect.AbstractMapBasedMultimap;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.LinkedListMultimap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.SlV */
/* loaded from: classes11.dex */
public final class C57331SlV {
    public TA7 A00;

    public C58397TCz A00() {
        C58397TCz c58397TCz;
        long j;
        TLQ tlq = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = tlq.A06;
        c1ye.A05("messaging.reactions.datahandlers.ReactionsReactorsDataHandlerInterfaceSpec", "getReactionsReactorsData");
        try {
            try {
                try {
                    if (TLQ.A01(tlq)) {
                        AbstractC56224RyX.A1B(c1ye, "getReactionsReactorsData", atomicIntegerA15);
                        c58397TCz = tlq.A0A.A02;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        if (!TLQ.A00(tlq)) {
                            return null;
                        }
                        AbstractC56224RyX.A0z(c1ye, "getReactionsReactorsData", atomicIntegerA15);
                        ReactionsReactorsV1DataHandlerImplementation reactionsReactorsV1DataHandlerImplementation = tlq.A09;
                        c58397TCz = reactionsReactorsV1DataHandlerImplementation.A04;
                        C4LH c4lh = reactionsReactorsV1DataHandlerImplementation.A06;
                        C24750yX.A0G(c4lh, 0);
                        c58397TCz.A01 = c4lh;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    return c58397TCz;
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A18(c1ye);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }

    public ImmutableList A01() {
        ImmutableList immutableList;
        long j;
        TLQ tlq = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = tlq.A06;
        c1ye.A05("messaging.reactions.datahandlers.ReactionsReactorsDataHandlerInterfaceSpec", "getSortedReactionTypesList");
        try {
            try {
                try {
                    if (TLQ.A01(tlq)) {
                        AbstractC56224RyX.A1B(c1ye, "getSortedReactionTypesList", atomicIntegerA15);
                        immutableList = tlq.A0A.A03;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        if (!TLQ.A00(tlq)) {
                            return null;
                        }
                        AbstractC56224RyX.A0z(c1ye, "getSortedReactionTypesList", atomicIntegerA15);
                        immutableList = tlq.A09.A05;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    return immutableList;
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A18(c1ye);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }

    public void A02(C57335SlZ c57335SlZ, String str) {
        TLQ tlq = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = tlq.A06;
        c1ye.A05("messaging.reactions.datahandlers.ReactionsReactorsDataHandlerInterfaceSpec", "addReactor");
        try {
            if (!TLQ.A01(tlq)) {
                if (TLQ.A00(tlq)) {
                    AbstractC56224RyX.A0z(c1ye, "addReactor", atomicIntegerA15);
                }
            }
            AbstractC56224RyX.A1B(c1ye, "addReactor", atomicIntegerA15);
            try {
                try {
                    ReactionsReactorsV2DataHandlerImplementation reactionsReactorsV2DataHandlerImplementation = tlq.A0A;
                    C24750yX.A0I(c57335SlZ, str);
                    C58397TCz c58397TCz = reactionsReactorsV2DataHandlerImplementation.A02;
                    ArrayListMultimap arrayListMultimap = new ArrayListMultimap(c58397TCz.A02);
                    ArrayListMultimap arrayListMultimap2 = new ArrayListMultimap(c58397TCz.A01);
                    if (c58397TCz.A00 != null && !arrayListMultimap.AI5(str, c57335SlZ.A00())) {
                        if (C24750yX.areEqual(c57335SlZ.A01(), reactionsReactorsV2DataHandlerImplementation.A04)) {
                            LinkedListMultimap linkedListMultimap = new LinkedListMultimap(arrayListMultimap2);
                            arrayListMultimap2.clear();
                            arrayListMultimap2.Cjv(str, c57335SlZ);
                            arrayListMultimap2.Cjy(linkedListMultimap);
                        } else {
                            arrayListMultimap2.Cjv(str, c57335SlZ);
                        }
                        c58397TCz.A01 = arrayListMultimap2;
                        arrayListMultimap.Cjv(str, c57335SlZ.A00());
                        c58397TCz.A02 = arrayListMultimap;
                    }
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    public void A03(C57335SlZ c57335SlZ, String str) {
        TLQ tlq = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = tlq.A06;
        c1ye.A05("messaging.reactions.datahandlers.ReactionsReactorsDataHandlerInterfaceSpec", "removeReactor");
        try {
            if (!TLQ.A01(tlq)) {
                if (TLQ.A00(tlq)) {
                    AbstractC56224RyX.A0z(c1ye, "removeReactor", atomicIntegerA15);
                }
            }
            AbstractC56224RyX.A1B(c1ye, "removeReactor", atomicIntegerA15);
            try {
                try {
                    ReactionsReactorsV2DataHandlerImplementation reactionsReactorsV2DataHandlerImplementation = tlq.A0A;
                    C24750yX.A0G(str, 1);
                    C58397TCz c58397TCz = reactionsReactorsV2DataHandlerImplementation.A02;
                    ArrayListMultimap arrayListMultimap = new ArrayListMultimap(c58397TCz.A02);
                    ArrayListMultimap arrayListMultimap2 = new ArrayListMultimap(c58397TCz.A01);
                    List listAWR = arrayListMultimap2.AWR(str);
                    Iterator it = listAWR.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        C57335SlZ c57335SlZ2 = (C57335SlZ) it.next();
                        if (C24750yX.areEqual(c57335SlZ2.A01(), c57335SlZ.A01())) {
                            listAWR.remove(c57335SlZ2);
                            break;
                        }
                    }
                    c58397TCz.A01 = arrayListMultimap2;
                    arrayListMultimap.remove(str, c57335SlZ.A00());
                    c58397TCz.A02 = arrayListMultimap;
                    if (!((AbstractMapBasedMultimap) arrayListMultimap2).A01.containsKey(str)) {
                        ImmutableList immutableList = reactionsReactorsV2DataHandlerImplementation.A03;
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        Iterator<E> it2 = immutableList.iterator();
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            if (((String) next).equals(str)) {
                                arrayListA0t.add(next);
                            }
                        }
                        reactionsReactorsV2DataHandlerImplementation.A03 = ImmutableList.copyOf((Collection) arrayListA0t);
                    }
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }
}
