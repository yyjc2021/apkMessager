package com.facebook.quicklog;

import android.util.Log;
import android.util.Pair;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.flexiblesampling.SamplingResult;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC065806v;
import p000X.AbstractC10760Rg;
import p000X.AbstractC28911Gu;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.AnonymousClass064;
import p000X.C063105o;
import p000X.C066006y;
import p000X.C06R;
import p000X.C06S;
import p000X.C06T;
import p000X.C0EF;
import p000X.C0RG;
import p000X.C1MQ;
import p000X.C1MV;
import p000X.C1PK;
import p000X.C1RQ;
import p000X.C1RR;
import p000X.C1RS;
import p000X.C1SA;
import p000X.C1SD;
import p000X.C1SG;
import p000X.C29961Lp;
import p000X.C57682iB;
import p000X.C63082tI;
import p000X.InterfaceC08480Fn;
import p000X.InterfaceC09780Mr;
import p000X.InterfaceC14350dS;
import p000X.InterfaceC89454Ff;

/* loaded from: classes2.dex */
public class QuickEventImpl implements Runnable, InterfaceC09780Mr {
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public long A09;
    public long A0A;
    public InterfaceC14350dS A0C;
    public C06R A0D;
    public C063105o A0E;
    public C1RR A0F;
    public InterfaceC08480Fn A0G;
    public InterfaceC08480Fn A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public short A0L;
    public short A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public C0EF A0U;
    public InterfaceC89454Ff A0V;
    public final C29961Lp A0X;
    public int mMarkerId;
    public int A00 = 0;
    public final ArrayList A0Y = new ArrayList();
    public final AnonymousClass064 A0W = new AnonymousClass064();
    public long A0B = -1;

    public QuickEventImpl(AwakeTimeSinceBootClock awakeTimeSinceBootClock, InterfaceC89454Ff interfaceC89454Ff) {
        this.A0X = new C29961Lp(awakeTimeSinceBootClock);
        this.A0V = interfaceC89454Ff;
    }

    public static QuickEventImpl A00(AwakeTimeSinceBootClock awakeTimeSinceBootClock, TimeUnit timeUnit, int i, int i2, int i3, int i4, long j, boolean z, boolean z2) {
        AbstractC28911Gu.A02("qpl.QuickEvent.allocateInactiveEvent");
        QuickEventImpl quickEventImpl = new QuickEventImpl(awakeTimeSinceBootClock, null);
        quickEventImpl.mMarkerId = i;
        quickEventImpl.A02 = i2;
        quickEventImpl.A08 = timeUnit.toNanos(j);
        quickEventImpl.A0T = z;
        quickEventImpl.A04 = i3;
        quickEventImpl.A01 = i4;
        quickEventImpl.A0Q = z2;
        quickEventImpl.A05 = 0L;
        quickEventImpl.A07 = timeUnit.toNanos(j);
        AbstractC28911Gu.A00();
        return quickEventImpl;
    }

    public String A01() {
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = this.A0Y;
        int size = arrayList.size();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sb.append(AnonymousClass001.A0h(it));
            if (size > 1) {
                sb.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            }
            size--;
        }
        return sb.toString();
    }

    public void A02(C06S c06s, InterfaceC08480Fn interfaceC08480Fn, String str, TimeUnit timeUnit, int i, long j) {
        C06R c06r = this.A0D;
        if (c06r == null) {
            c06r = new C06R();
            this.A0D = c06r;
        }
        int i2 = c06r.A01;
        int i3 = c06r.A00;
        if (i2 == i3) {
            int i4 = i3 + (i3 >> 1);
            long[] jArr = c06r.A03;
            if (jArr.length < i4) {
                c06r.A03 = Arrays.copyOf(jArr, i4);
            }
            String[] strArr = c06r.A06;
            if (strArr.length < i4) {
                c06r.A06 = (String[]) Arrays.copyOf(strArr, i4);
            }
            C06S[] c06sArr = c06r.A04;
            if (c06sArr.length < i4) {
                c06r.A04 = (C06S[]) Arrays.copyOf(c06sArr, i4);
            }
            int[] iArr = c06r.A02;
            if (iArr.length < i4) {
                c06r.A02 = Arrays.copyOf(iArr, i4);
            }
            InterfaceC08480Fn[] interfaceC08480FnArr = c06r.A05;
            if (interfaceC08480FnArr.length < i4) {
                c06r.A05 = (InterfaceC08480Fn[]) Arrays.copyOf(interfaceC08480FnArr, i4);
            }
            c06r.A00 = i4;
        }
        if (c06s != null && !c06s.A03) {
            throw AnonymousClass001.A0P("PointData should be locked before passing to the storage");
        }
        c06r.A03[c06r.A01] = timeUnit.toNanos(j);
        String[] strArr2 = c06r.A06;
        int i5 = c06r.A01;
        strArr2[i5] = str;
        c06r.A04[i5] = c06s;
        c06r.A02[i5] = i;
        c06r.A05[i5] = interfaceC08480Fn;
        c06r.A01 = i5 + 1;
        this.A07 = j + this.A08;
    }

    public void A03(String str, double d) {
        AnonymousClass064 anonymousClass064 = this.A0W;
        synchronized (anonymousClass064) {
            anonymousClass064.A06 = null;
            anonymousClass064.A05 = null;
            anonymousClass064.A0A.add(str);
            int i = anonymousClass064.A00;
            double[] dArrCopyOf = anonymousClass064.A08;
            int length = dArrCopyOf.length;
            if (i == length) {
                dArrCopyOf = Arrays.copyOf(dArrCopyOf, (int) (length * 1.4d));
                anonymousClass064.A08 = dArrCopyOf;
            }
            int i2 = anonymousClass064.A00;
            anonymousClass064.A00 = i2 + 1;
            dArrCopyOf[i2] = d;
            AnonymousClass064.A00(anonymousClass064, (byte) 6);
        }
    }

    public void A04(String str, int i) {
        AnonymousClass064 anonymousClass064 = this.A0W;
        synchronized (anonymousClass064) {
            anonymousClass064.A06 = null;
            anonymousClass064.A05 = null;
            anonymousClass064.A0A.add(str);
            AnonymousClass064.A01(anonymousClass064, i);
            AnonymousClass064.A00(anonymousClass064, (byte) 2);
        }
    }

    public void A05(String str, boolean z) {
        AnonymousClass064 anonymousClass064 = this.A0W;
        synchronized (anonymousClass064) {
            anonymousClass064.A06 = null;
            anonymousClass064.A05 = null;
            anonymousClass064.A0A.add(str);
            AnonymousClass064.A01(anonymousClass064, z ? 1L : 0L);
            AnonymousClass064.A00(anonymousClass064, (byte) 8);
        }
    }

    public void A06(String str, double[] dArr) {
        AnonymousClass064 anonymousClass064 = this.A0W;
        synchronized (anonymousClass064) {
            anonymousClass064.A06 = null;
            anonymousClass064.A05 = null;
            anonymousClass064.A0A.add(str);
            anonymousClass064.A0B.add(Arrays.copyOf(dArr, dArr.length));
            AnonymousClass064.A00(anonymousClass064, (byte) 7);
        }
    }

    public void A07(String str, int[] iArr) {
        AnonymousClass064 anonymousClass064 = this.A0W;
        synchronized (anonymousClass064) {
            anonymousClass064.A06 = null;
            anonymousClass064.A05 = null;
            anonymousClass064.A0A.add(str);
            anonymousClass064.A0B.add(Arrays.copyOf(iArr, iArr.length));
            AnonymousClass064.A00(anonymousClass064, (byte) 5);
        }
    }

    public void A08(String str, long[] jArr) {
        AnonymousClass064 anonymousClass064 = this.A0W;
        synchronized (anonymousClass064) {
            anonymousClass064.A06 = null;
            anonymousClass064.A05 = null;
            anonymousClass064.A0A.add(str);
            anonymousClass064.A0B.add(Arrays.copyOf(jArr, jArr.length));
            AnonymousClass064.A00(anonymousClass064, (byte) 10);
        }
    }

    public void A09(String str, boolean[] zArr) {
        AnonymousClass064 anonymousClass064 = this.A0W;
        synchronized (anonymousClass064) {
            anonymousClass064.A06 = null;
            anonymousClass064.A05 = null;
            anonymousClass064.A0A.add(str);
            anonymousClass064.A0B.add(Arrays.copyOf(zArr, zArr.length));
            AnonymousClass064.A00(anonymousClass064, (byte) 9);
        }
    }

    @Override // p000X.InterfaceC09780Mr
    public void A8V(String str, long j) {
        AnonymousClass064 anonymousClass064 = this.A0W;
        synchronized (anonymousClass064) {
            anonymousClass064.A06 = null;
            anonymousClass064.A05 = null;
            anonymousClass064.A0A.add(str);
            AnonymousClass064.A01(anonymousClass064, j);
            AnonymousClass064.A00(anonymousClass064, (byte) 3);
        }
    }

    @Override // p000X.InterfaceC09780Mr
    public void A8W(String str, String str2) {
        AnonymousClass064 anonymousClass064 = this.A0W;
        synchronized (anonymousClass064) {
            anonymousClass064.A06 = null;
            anonymousClass064.A05 = null;
            anonymousClass064.A0A.add(str);
            anonymousClass064.A0B.add(str2);
            AnonymousClass064.A00(anonymousClass064, (byte) 1);
        }
    }

    @Override // p000X.InterfaceC09780Mr
    public void A8X(String str, String[] strArr) {
        AnonymousClass064 anonymousClass064 = this.A0W;
        synchronized (anonymousClass064) {
            anonymousClass064.A06 = null;
            anonymousClass064.A05 = null;
            anonymousClass064.A0A.add(str);
            anonymousClass064.A0B.add(Arrays.copyOf(strArr, strArr.length));
            AnonymousClass064.A00(anonymousClass064, (byte) 4);
        }
    }

    @Override // p000X.InterfaceC09780Mr
    public short AXC() {
        return this.A0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x00e4 A[LOOP:0: B:65:0x000f->B:101:0x00e4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00e2 A[SYNTHETIC] */
    @Override // p000X.InterfaceC09780Mr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String AZB(String str) {
        int i;
        int i2;
        AnonymousClass064 anonymousClass064 = this.A0W;
        synchronized (anonymousClass064) {
            if (anonymousClass064.A03 == 0) {
                return null;
            }
            String strA02 = null;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < anonymousClass064.A03; i6++) {
                boolean zEquals = str.equals(anonymousClass064.A0A.get(i6));
                byte[] bArr = anonymousClass064.A07;
                switch (bArr[i6]) {
                    case 1:
                        if (zEquals) {
                            i = i3 + 1;
                            strA02 = (String) anonymousClass064.A0B.get(i3);
                            i3 = i;
                            if (zEquals) {
                                return strA02;
                            }
                        }
                        i3++;
                        if (zEquals) {
                        }
                    case 2:
                        if (zEquals) {
                            i2 = i4 + 1;
                            strA02 = Integer.toString((int) anonymousClass064.A09[i4]);
                            i4 = i2;
                            if (zEquals) {
                            }
                        }
                        i4++;
                        if (zEquals) {
                        }
                        break;
                    case 3:
                        if (zEquals) {
                            i2 = i4 + 1;
                            strA02 = Long.toString(anonymousClass064.A09[i4]);
                            i4 = i2;
                            if (zEquals) {
                            }
                        }
                        i4++;
                        if (zEquals) {
                        }
                        break;
                    case 4:
                        if (zEquals) {
                            i = i3 + 1;
                            strA02 = AbstractC065806v.A03((String[]) anonymousClass064.A0B.get(i3));
                            i3 = i;
                            if (zEquals) {
                            }
                        }
                        i3++;
                        if (zEquals) {
                        }
                        break;
                    case 5:
                        if (zEquals) {
                            i = i3 + 1;
                            strA02 = AbstractC065806v.A01((int[]) anonymousClass064.A0B.get(i3));
                            i3 = i;
                            if (zEquals) {
                            }
                        }
                        i3++;
                        if (zEquals) {
                        }
                        break;
                    case 6:
                        if (zEquals) {
                            strA02 = Double.toString(anonymousClass064.A08[i5]);
                            i5++;
                        } else {
                            i5++;
                        }
                        if (zEquals) {
                        }
                        break;
                    case 7:
                        if (zEquals) {
                            i = i3 + 1;
                            strA02 = AbstractC065806v.A00((double[]) anonymousClass064.A0B.get(i3));
                            i3 = i;
                            if (zEquals) {
                            }
                        }
                        i3++;
                        if (zEquals) {
                        }
                        break;
                    case 8:
                        if (zEquals) {
                            i2 = i4 + 1;
                            strA02 = Boolean.toString(AnonymousClass001.A1N((anonymousClass064.A09[i4] > 0L ? 1 : (anonymousClass064.A09[i4] == 0L ? 0 : -1))));
                            i4 = i2;
                            if (zEquals) {
                            }
                        }
                        i4++;
                        if (zEquals) {
                        }
                        break;
                    case 9:
                        if (zEquals) {
                            i = i3 + 1;
                            strA02 = AbstractC065806v.A04((boolean[]) anonymousClass064.A0B.get(i3));
                            i3 = i;
                            if (zEquals) {
                            }
                        }
                        i3++;
                        if (zEquals) {
                        }
                        break;
                    case 10:
                        if (zEquals) {
                            i = i3 + 1;
                            strA02 = AbstractC065806v.A02((long[]) anonymousClass064.A0B.get(i3));
                            i3 = i;
                            if (zEquals) {
                            }
                        }
                        i3++;
                        if (zEquals) {
                        }
                        break;
                    default:
                        throw AnonymousClass001.A0q(AbstractC10760Rg.A0V(AnonymousClass000.A00(55), bArr[i6]));
                }
            }
            return null;
        }
    }

    @Override // p000X.InterfaceC09780Mr
    public AnonymousClass064 AZC() {
        return this.A0W;
    }

    @Override // p000X.InterfaceC09780Mr
    public int Akm() {
        return (int) TimeUnit.NANOSECONDS.toMillis(this.A05);
    }

    @Override // p000X.InterfaceC09780Mr
    public long Akn() {
        return this.A05;
    }

    @Override // p000X.InterfaceC09780Mr
    public long Alz() {
        return this.A06;
    }

    @Override // p000X.InterfaceC09780Mr
    public int Amt() {
        return this.A00;
    }

    @Override // p000X.InterfaceC09780Mr
    public List AnV() {
        return this.A0W.A02();
    }

    @Override // p000X.InterfaceC09780Mr
    public int Atq() {
        return this.A02;
    }

    @Override // p000X.InterfaceC09780Mr
    public short AvJ() {
        return this.A0M;
    }

    @Override // p000X.InterfaceC09780Mr
    public String AvM() {
        String str;
        AnonymousClass064 anonymousClass064 = this.A0W;
        synchronized (anonymousClass064) {
            str = (String) anonymousClass064.A0A.get(r1.size() - 1);
        }
        return str;
    }

    @Override // p000X.InterfaceC09780Mr
    public String AvN() {
        String strA02;
        AnonymousClass064 anonymousClass064 = this.A0W;
        synchronized (anonymousClass064) {
            int i = anonymousClass064.A03;
            int i2 = i - 1;
            if (i2 < 0) {
                throw new IndexOutOfBoundsException("Attempting to get last annotation value from empty list");
            }
            if (i2 != anonymousClass064.A01 || (strA02 = anonymousClass064.A04) == null) {
                anonymousClass064.A01 = i2;
                try {
                    byte b = anonymousClass064.A07[i - 1];
                    switch (b) {
                        case 1:
                            ArrayList arrayList = anonymousClass064.A0B;
                            strA02 = (String) arrayList.get(arrayList.size() - 1);
                            break;
                        case 2:
                            strA02 = Integer.toString((int) anonymousClass064.A09[anonymousClass064.A02 - 1]);
                            break;
                        case 3:
                            strA02 = Long.toString(anonymousClass064.A09[anonymousClass064.A02 - 1]);
                            break;
                        case 4:
                            ArrayList arrayList2 = anonymousClass064.A0B;
                            strA02 = AbstractC065806v.A03((String[]) arrayList2.get(arrayList2.size() - 1));
                            break;
                        case 5:
                            ArrayList arrayList3 = anonymousClass064.A0B;
                            strA02 = AbstractC065806v.A01((int[]) arrayList3.get(arrayList3.size() - 1));
                            break;
                        case 6:
                            strA02 = Double.toString(anonymousClass064.A08[anonymousClass064.A00 - 1]);
                            break;
                        case 7:
                            ArrayList arrayList4 = anonymousClass064.A0B;
                            strA02 = AbstractC065806v.A00((double[]) arrayList4.get(arrayList4.size() - 1));
                            break;
                        case 8:
                            strA02 = Boolean.toString(anonymousClass064.A09[anonymousClass064.A02 - 1] != 0);
                            break;
                        case 9:
                            ArrayList arrayList5 = anonymousClass064.A0B;
                            strA02 = AbstractC065806v.A04((boolean[]) arrayList5.get(arrayList5.size() - 1));
                            break;
                        case 10:
                            ArrayList arrayList6 = anonymousClass064.A0B;
                            strA02 = AbstractC065806v.A02((long[]) arrayList6.get(arrayList6.size() - 1));
                            break;
                        default:
                            throw AnonymousClass001.A0q(AbstractC10760Rg.A0i("Type ", " is not supported yet", b));
                    }
                    anonymousClass064.A04 = strA02;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return strA02;
    }

    @Override // p000X.InterfaceC09780Mr
    public long AvW() {
        return TimeUnit.NANOSECONDS.toMillis(this.A07);
    }

    @Override // p000X.InterfaceC09780Mr
    public long AvX() {
        return this.A07;
    }

    @Override // p000X.InterfaceC09780Mr
    public C0EF B04() {
        C0EF c0ef = this.A0U;
        if (c0ef != null) {
            return c0ef;
        }
        C0EF c0ef2 = new C0EF();
        this.A0U = c0ef2;
        return c0ef2;
    }

    @Override // p000X.InterfaceC09780Mr
    public long B10() {
        return TimeUnit.NANOSECONDS.toMillis(this.A08);
    }

    @Override // p000X.InterfaceC09780Mr
    public long B11() {
        return this.A08;
    }

    @Override // p000X.InterfaceC09780Mr
    public InterfaceC14350dS B5C() {
        return this.A0C;
    }

    @Override // p000X.InterfaceC09780Mr
    public C063105o B5l() {
        return this.A0E;
    }

    @Override // p000X.InterfaceC09780Mr
    public C06R B6V() {
        return this.A0D;
    }

    @Override // p000X.InterfaceC09780Mr
    public String BGr() {
        return this.A0K;
    }

    @Override // p000X.InterfaceC09780Mr
    public List BHq() {
        return this.A0Y;
    }

    @Override // p000X.InterfaceC09780Mr
    public int BLs() {
        return this.A04;
    }

    @Override // p000X.InterfaceC09780Mr
    public String BLt() {
        return null;
    }

    @Override // p000X.InterfaceC09780Mr
    public boolean BRB() {
        return this.A06 != 0;
    }

    @Override // p000X.InterfaceC09780Mr
    public boolean BZG(long j) {
        return (j & this.A06) != 0;
    }

    @Override // p000X.InterfaceC09780Mr
    public boolean BcL() {
        return (this.A01 & 2) > 0;
    }

    @Override // p000X.InterfaceC09780Mr
    public boolean BcP() {
        return this.A0T;
    }

    @Override // p000X.InterfaceC09780Mr
    public int getFlags() {
        return this.A01;
    }

    @Override // p000X.InterfaceC09780Mr
    public int getMarkerId() {
        return this.mMarkerId;
    }

    @Override // p000X.InterfaceC09780Mr
    public long getTimestamp() {
        return this.A0A;
    }

    @Override // java.lang.Runnable
    public void run() throws Exception {
        Pair pair;
        StringBuilder sb;
        Object obj;
        int iValueOf;
        C06T c06t;
        Object objValueOf;
        if (this.A0F != null) {
            InterfaceC89454Ff interfaceC89454Ff = this.A0V;
            if (interfaceC89454Ff != null) {
                interfaceC89454Ff.BT2(getMarkerId());
            }
            C1RR c1rr = this.A0F;
            C1RS c1rs = c1rr.A01;
            C1RQ c1rq = c1rr.A02;
            try {
                C1MV c1mvA01 = c1rs.A01;
                if (c1mvA01 == null) {
                    C1MQ c1mq = c1rs.A02;
                    if (c1mq == null) {
                        throw AnonymousClass001.A0J("if mLogger is null, the factory must be nonnull");
                    }
                    C1PK c1pk = c1rs.A00;
                    if (c1pk == null) {
                        throw AnonymousClass001.A0J("if the mLogger is null, the pigeon identity must be nonnull");
                    }
                    c1mvA01 = c1mq.A01(c1pk);
                    c1rs.A01 = c1mvA01;
                }
                C63082tI c63082tIA01 = C1MV.A01(c1mvA01, SamplingResult.A00(), C0RG.A00, "perf", false);
                c63082tIA01.A03 = C1SA.A00(C0RG.A02) | c63082tIA01.A03;
                c63082tIA01.A0A(this.A0A);
                C06T c06tA07 = c63082tIA01.A07();
                C06T.A00(c06tA07, Integer.valueOf(getMarkerId()), "marker_id");
                C06T.A00(c06tA07, Integer.valueOf(this.A04), "instance_id");
                long j = this.A09;
                C06T.A00(c06tA07, Integer.valueOf((int) j), "sample_rate");
                C06T.A00(c06tA07, Integer.valueOf((int) ((j >> 48) & 255)), "sample_source");
                C06T.A00(c06tA07, Long.valueOf(B10()), "time_since_boot_ms");
                C06T.A00(c06tA07, Long.valueOf(this.A05), "duration_ns");
                C06T.A00(c06tA07, Integer.valueOf(this.A0L), "action_id");
                C06T.A00(c06tA07, Integer.valueOf(BcL() ? 2 : 1), "marker_type");
                C06T.A00(c06tA07, C1SD.A00((int) ((this.A09 >> 32) & 255), this.A0P, this.A0O), "method");
                int i = this.A00;
                if (i != 0) {
                    C06T.A00(c06tA07, Integer.valueOf(i), "da_level");
                }
                String str = this.A0K;
                if (str != null) {
                    C06T.A00(c06tA07, str, "da_type");
                }
                AnonymousClass064 anonymousClass064 = this.A0W;
                synchronized (anonymousClass064) {
                    List listA02 = anonymousClass064.A02();
                    List list = anonymousClass064.A05;
                    List listEmptyList = list;
                    if (list == null) {
                        int i2 = anonymousClass064.A03;
                        if (i2 == 0) {
                            listEmptyList = Collections.emptyList();
                        } else {
                            ArrayList arrayList = new ArrayList(i2);
                            for (int i3 = 0; i3 < i2; i3++) {
                                arrayList.add(Integer.valueOf(anonymousClass064.A07[i3]));
                            }
                            anonymousClass064.A05 = arrayList;
                            listEmptyList = arrayList;
                        }
                    }
                    pair = new Pair(listA02, listEmptyList);
                }
                List list2 = (List) pair.first;
                List list3 = (List) pair.second;
                int size = list2.size() - 1;
                C06T c06tA0D = null;
                C06T c06tA0D2 = null;
                C06T c06tA0D3 = null;
                C06T c06tA0D4 = null;
                C06T c06tA0D5 = null;
                C06T c06tA0D6 = null;
                C06T c06tA0D7 = null;
                C06T c06tA0D8 = null;
                for (int i4 = 0; i4 < size; i4 += 2) {
                    String str2 = (String) list2.get(i4);
                    String str3 = (String) list2.get(i4 + 1);
                    switch (((Integer) list3.get(i4 / 2)).intValue()) {
                        case 1:
                            if (c06tA0D == null) {
                                c06tA0D = c06tA07.A0D("annotations");
                            }
                            C06T.A00(c06tA0D, str3, str2);
                            continue;
                        case 2:
                        case 3:
                            if (c06tA0D2 == null) {
                                c06tA0D2 = c06tA07.A0D("annotations_int");
                            }
                            c06t = c06tA0D2;
                            objValueOf = Long.valueOf(Long.parseLong(str3));
                            break;
                        case 4:
                            if (c06tA0D3 == null) {
                                c06tA0D3 = c06tA07.A0D("annotations_string_array");
                            }
                            String[] strArrA00 = C1SG.A00(str3);
                            C066006y c066006yA0C = c06tA0D3.A0C(str2);
                            for (String str4 : strArrA00) {
                                C066006y.A00(c066006yA0C, str4);
                            }
                            continue;
                        case 5:
                        case 10:
                            if (c06tA0D4 == null) {
                                c06tA0D4 = c06tA07.A0D("annotations_int_array");
                            }
                            c1rs.A02(c06tA0D4, str2, C1SG.A00(str3));
                            continue;
                        case 6:
                            if (c06tA0D5 == null) {
                                c06tA0D5 = c06tA07.A0D("annotations_double");
                            }
                            c06t = c06tA0D5;
                            objValueOf = Double.valueOf(Double.parseDouble(str3));
                            break;
                        case 7:
                            if (c06tA0D6 == null) {
                                c06tA0D6 = c06tA07.A0D("annotations_double_array");
                            }
                            c1rs.A01(c06tA0D6, str2, C1SG.A00(str3));
                            continue;
                        case 8:
                            if (c06tA0D7 == null) {
                                c06tA0D7 = c06tA07.A0D("annotations_bool");
                            }
                            c06t = c06tA0D7;
                            objValueOf = Boolean.valueOf(Boolean.parseBoolean(str3));
                            break;
                        case 9:
                            if (c06tA0D8 == null) {
                                c06tA0D8 = c06tA07.A0D("annotations_bool_array");
                            }
                            c1rs.A00(c06tA0D8, str2, C1SG.A00(str3));
                            continue;
                        default:
                            continue;
                    }
                    C06T.A00(c06t, objValueOf, str2);
                }
                String strA01 = A01();
                if (!strA01.isEmpty()) {
                    C06T.A00(c06tA07, strA01, "trace_tags");
                }
                short s = this.A0L;
                C06T.A00(c06tA07, s == 3 ? "client_fail" : s == 4 ? "client_cancel" : "client_tti", "marker");
                long j2 = this.A0B;
                if (j2 != -1) {
                    C06T.A00(c06tA07, Long.valueOf(j2), "ttl_ms");
                }
                String str5 = C1SG.A00;
                if (str5 != null) {
                    C06T.A00(c06tA07, str5, "scenario");
                }
                if (this.A0S) {
                    C06T.A00(c06tA07, true, "tracked_for_loss");
                }
                if (this.A03 != 0) {
                    sb = new StringBuilder();
                    sb.append("markerStart called multiple times without end or cancel");
                } else {
                    sb = null;
                }
                C06R c06r = this.A0D;
                if (c06r != null) {
                    C066006y c066006yA0C2 = c06tA07.A0C("points");
                    C57682iB c57682iB = null;
                    HashMap map = new HashMap();
                    for (int i5 = 0; i5 < c06r.A01; i5++) {
                        long millis = TimeUnit.NANOSECONDS.toMillis(c06r.A03[i5]);
                        int i6 = c06r.A02[i5];
                        String str6 = c06r.A06[i5];
                        C06S c06s = c06r.A04[i5];
                        if (i6 <= 7) {
                            Integer num = (Integer) map.get(str6);
                            int iIntValue = 1;
                            if (num == null) {
                                iValueOf = 1;
                            } else {
                                iIntValue = num.intValue() + 1;
                                iValueOf = Integer.valueOf(iIntValue);
                            }
                            map.put(str6, iValueOf);
                            if (iIntValue <= 1000) {
                                C06T c06tA0D9 = c066006yA0C2.A0D();
                                C06T.A00(c06tA0D9, Long.valueOf(millis), "timeSinceStart");
                                C06T.A00(c06tA0D9, str6, "name");
                                if (c06s != null) {
                                    C06T c06tA0D10 = c06tA0D9.A0D("data");
                                    if (c57682iB == null) {
                                        c57682iB = new C57682iB(c1rs);
                                    }
                                    c57682iB.A00 = c06tA0D10;
                                    int i7 = 0;
                                    int i8 = 0;
                                    while (i7 < c06s.A00) {
                                        String[] strArr = c06s.A02;
                                        String str7 = strArr[i8];
                                        String str8 = strArr[i8 + 1];
                                        int i9 = c06s.A01[i7];
                                        if (str8 != null) {
                                            switch (i9) {
                                                case 1:
                                                    C06T.A00((C06T) C57682iB.A00(c57682iB, i9), str8, str7);
                                                    break;
                                                case 2:
                                                    C06T.A00((C06T) C57682iB.A00(c57682iB, i9), Integer.valueOf(Integer.parseInt(str8)), str7);
                                                    break;
                                                case 3:
                                                    C06T.A00((C06T) C57682iB.A00(c57682iB, i9), Long.valueOf(Long.parseLong(str8)), str7);
                                                    break;
                                                case 4:
                                                    String[] strArrSplit = str8.split(",,,");
                                                    C066006y c066006yA0C3 = ((C06T) C57682iB.A00(c57682iB, i9)).A0C(str7);
                                                    for (String str9 : strArrSplit) {
                                                        C066006y.A00(c066006yA0C3, str9);
                                                    }
                                                    break;
                                                case 5:
                                                case 10:
                                                    c57682iB.A02.A02(C57682iB.A00(c57682iB, i9), str7, str8.split(",,,"));
                                                    break;
                                                case 6:
                                                    C06T.A00((C06T) C57682iB.A00(c57682iB, i9), Double.valueOf(Double.parseDouble(str8)), str7);
                                                    break;
                                                case 7:
                                                    c57682iB.A02.A01(C57682iB.A00(c57682iB, i9), str7, str8.split(",,,"));
                                                    break;
                                                case 8:
                                                    try {
                                                        C06T.A00((C06T) C57682iB.A00(c57682iB, i9), Boolean.valueOf(Boolean.parseBoolean(str8)), str7);
                                                        break;
                                                    } catch (NumberFormatException e) {
                                                        Log.w("QPL", "Failed to parse int annotation", e);
                                                        break;
                                                    }
                                                case 9:
                                                    c57682iB.A02.A00(C57682iB.A00(c57682iB, i9), str7, str8.split(",,,"));
                                                    break;
                                                default:
                                                    throw AbstractC10760Rg.A03("Unsupported type: ", i9);
                                                    break;
                                            }
                                        }
                                        i7++;
                                        i8 += 2;
                                    }
                                    c57682iB.A00 = null;
                                    c57682iB.A01.clear();
                                } else {
                                    continue;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                if (sb != null) {
                    C06T.A00(c06tA07, sb.toString(), "error");
                }
                if (BRB()) {
                    C0EF c0efB04 = B04();
                    ArrayList arrayList2 = c0efB04.A00;
                    if (!arrayList2.isEmpty()) {
                        C06T c06tA0D11 = c06tA07.A0D("metadata");
                        C06T c06tA0D12 = null;
                        C0EF.A00(c0efB04);
                        ArrayList arrayList3 = c0efB04.A01;
                        int size2 = arrayList3.size();
                        int i10 = 0;
                        for (int i11 = 0; i11 < size2; i11++) {
                            String str10 = (String) arrayList3.get(i11);
                            if (str10 != null) {
                                c06tA0D12 = c06tA0D11.A0D(str10);
                            } else {
                                int i12 = i10 + 1;
                                String str11 = (String) arrayList2.get(i10);
                                i10 = i12 + 1;
                                Object obj2 = arrayList2.get(i12);
                                if (obj2 instanceof String) {
                                    obj = (String) obj2;
                                } else if (obj2 instanceof Integer) {
                                    C06T.A00(c06tA0D12, Integer.valueOf(((Integer) obj2).intValue()), str11);
                                } else if (obj2 instanceof Long) {
                                    obj = (Long) obj2;
                                } else if (obj2 instanceof Double) {
                                    obj = (Double) obj2;
                                } else if (obj2 instanceof Boolean) {
                                    obj = (Boolean) obj2;
                                } else if (obj2 instanceof String[]) {
                                    C066006y c066006yA0C4 = c06tA0D12.A0C(str11);
                                    for (String str12 : (String[]) obj2) {
                                        C066006y.A00(c066006yA0C4, str12);
                                    }
                                } else if (obj2 instanceof int[]) {
                                    C066006y c066006yA0C5 = c06tA0D12.A0C(str11);
                                    for (int i13 : (int[]) obj2) {
                                        C066006y.A00(c066006yA0C5, Integer.valueOf(i13));
                                    }
                                } else if (obj2 instanceof long[]) {
                                    C066006y c066006yA0C6 = c06tA0D12.A0C(str11);
                                    for (long j3 : (long[]) obj2) {
                                        C066006y.A00(c066006yA0C6, Long.valueOf(j3));
                                    }
                                }
                                C06T.A00(c06tA0D12, obj, str11);
                            }
                        }
                    }
                }
                if (getMarkerId() != 196678) {
                    c63082tIA01.A09();
                }
            } catch (Exception e2) {
                if (c1rq == null) {
                    throw e2;
                }
                c1rq.A00(e2);
            }
        }
    }
}
