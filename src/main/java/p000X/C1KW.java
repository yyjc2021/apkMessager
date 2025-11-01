package p000X;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1KW, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1KW {
    public static volatile boolean A09 = true;
    public static C1KL A0A;
    public static final C1KQ A0B = C1KQ.A01;
    public final int A01;
    public final C1MF A03;
    public final C1L2 A04;
    public final C1KU A05;
    public final C1KR A07;
    public C1L9 A00 = null;
    public final List A08 = Collections.synchronizedList(new ArrayList());
    public final SparseArray A02 = new SparseArray();
    public final AtomicInteger A06 = new AtomicInteger(0);

    public C1KW(C1KR c1kr, C1MF c1mf, C1L2 c1l2, C1KU c1ku, int i) {
        this.A01 = i;
        this.A04 = c1l2;
        this.A05 = c1ku;
        this.A07 = c1kr;
        this.A03 = c1mf;
    }

    public static C48K A00(C1KW c1kw, C1M8 c1m8) {
        int i;
        C4Ki c4Ki;
        C48K c48kA01;
        C48K c48k = c1m8.A00;
        if (c48k != null) {
            return c48k;
        }
        try {
            C1KQ c1kq = A0B;
            i = c1m8.A04;
            synchronized (c1kq) {
                SparseArray sparseArray = c1kq.A00;
                c4Ki = (C4Ki) sparseArray.get(i);
                if (c4Ki == null) {
                    c4Ki = C1MH.A00;
                    sparseArray.put(i, c4Ki);
                }
            }
        } catch (Error | Exception e) {
            C1KU c1ku = c1kw.A05;
            i = c1m8.A04;
            C1KU.A00(c1ku.A00, "BoosterBuilderInitializationWithException", e, i);
            c4Ki = C1MH.A00;
        }
        try {
            int i2 = c1m8.A03;
            C1MI c1mi = c1m8.A05;
            c48kA01 = c4Ki.A01(c1mi, i2);
            if (c48kA01 != null) {
                c48kA01.A01 = c1mi != null ? c1mi.A03 : new C1MJ();
            }
            if (c48kA01 instanceof C1L8) {
                C1L2 c1l2 = c1kw.A04;
                String strA00 = C1M8.A00(i);
                String str = c4Ki.A00;
                C1KS c1ks = c1l2.A00;
                if (c1ks.A00) {
                    C1M9 c1m9 = new C1M9(null, 35, true);
                    c1m9.A02("booster", strA00);
                    c1m9.A02("event", "no_op_booster");
                    if (str != null) {
                        c1m9.A02("reason", str);
                    }
                    c1m9.A00(2);
                    c1ks.Bfi(c1m9);
                }
            }
        } catch (Error | Exception e2) {
            C1KU.A00(c1kw.A05.A00, "BoosterInitializationWithException", e2, i);
            c48kA01 = C1L8.A00;
        }
        synchronized (c1kw) {
            C48K c48k2 = c1m8.A00;
            if (c48k2 == null) {
                C1PY c1py = new C1PY();
                c1kw.A00 = c1py;
                List list = c48kA01.A08;
                synchronized (list) {
                    if (!list.contains(c1py)) {
                        list.add(c1py);
                        c48kA01.A04 = (C1L9[]) list.toArray(new C1L9[list.size()]);
                        c48kA01.A09 = true;
                    }
                }
                c1m8.A01 = c1kw.A00;
                c1m8.A00 = c48kA01;
            } else {
                c48kA01 = c48k2;
            }
        }
        return c48kA01;
    }

    public ArrayList A01() {
        ArrayList arrayList;
        List list = this.A08;
        synchronized (list) {
            arrayList = new ArrayList(list);
        }
        return arrayList;
    }

    public void A02(int i) {
        int iA02;
        int iA03;
        C1M9 c1m9;
        Set set;
        Iterator it = A01().iterator();
        while (it.hasNext()) {
            C1M8 c1m8 = (C1M8) it.next();
            if (i == 0 || (set = c1m8.A02) == null || !set.contains(Integer.valueOf(i))) {
                if (!C1M8.A06.contains(Integer.valueOf(c1m8.A04)) || A09) {
                    C48K c48kA00 = A00(this, c1m8);
                    try {
                        iA03 = c48kA00.A03(Integer.valueOf(i), this.A01);
                        th = null;
                    } catch (Throwable th) {
                        th = th;
                        C1KU c1ku = this.A05;
                        if (c48kA00 != null) {
                            iA02 = c48kA00.A02();
                            if (iA02 != -1) {
                                C1KU.A01(c48kA00, c1ku.A01);
                            }
                        } else {
                            C1L8 c1l8 = C1L8.A00;
                            iA02 = -1;
                        }
                        C1KU.A00(c1ku.A00, "BoosterFailsRequestWithException", th, iA02);
                        iA03 = 3;
                    }
                    this.A05.A02(c48kA00);
                    C1L2 c1l2 = this.A04;
                    int i2 = this.A01;
                    C1KS c1ks = c1l2.A00;
                    if (c1ks.A00 && !(c48kA00 instanceof C1L8) && c48kA00 != null) {
                        String strA00 = C1M8.A00(c48kA00.A02());
                        if ("".equals(strA00)) {
                            strA00 = AnonymousClass001.A0X(c48kA00);
                        }
                        if (iA03 == 1) {
                            Integer numValueOf = Integer.valueOf(i);
                            C1M9 c1m92 = new C1M9(null, 25, false);
                            c1m92.A02("event", "boosting_request");
                            c1m92.A01("trigger_source_id", i2);
                            c1m92.A02("booster", strA00);
                            if (numValueOf != null) {
                                c1m92.A01("trigger_source_key", numValueOf.intValue());
                            }
                            StringBuffer stringBuffer = new StringBuffer();
                            stringBuffer.append(strA00);
                            stringBuffer.append("_");
                            stringBuffer.append(i2);
                            stringBuffer.append("_");
                            stringBuffer.append(numValueOf != null ? numValueOf.intValue() : 0);
                            String string = stringBuffer.toString();
                            Map map = c1ks.A01.A00;
                            if (!map.containsKey(string)) {
                                map.put(string, c1m92);
                            }
                            if (!c1m92.A03) {
                                C1KS.A01(c1m92, C1L3.A01);
                            }
                        } else {
                            if (iA03 == 2) {
                                Integer numValueOf2 = Integer.valueOf(i);
                                c1m9 = new C1M9(null, 25, true);
                                c1m9.A02("event", "boosting_request");
                                c1m9.A02("booster", strA00);
                                c1m9.A01("trigger_source_id", i2);
                                c1m9.A00(3);
                                if (numValueOf2 != null) {
                                    c1m9.A01("trigger_source_key", numValueOf2.intValue());
                                }
                            } else {
                                Integer numValueOf3 = Integer.valueOf(i);
                                c1m9 = new C1M9(numValueOf3, 25, false);
                                c1m9.A02("event", "boosting_request");
                                c1m9.A01("trigger_source_id", i2);
                                c1m9.A02("booster", strA00);
                                c1m9.A00(87);
                                if (numValueOf3 != null) {
                                    c1m9.A01("trigger_source_key", numValueOf3.intValue());
                                }
                                if (th != null && th.getMessage() != null) {
                                    c1m9.A02("error", th.getMessage());
                                }
                            }
                            c1ks.Bfi(c1m9);
                        }
                    }
                }
            }
        }
    }

    public void A03(C1M8 c1m8) {
        C1KL c1kl = A0A;
        if (c1kl != null) {
            C1KO c1ko = c1kl.A0C;
            int i = c1m8.A04;
            if (c1ko.A02(i)) {
                this.A08.add(c1m8);
                this.A02.put(i, c1m8);
            }
        }
    }
}
