package p000X;

import android.app.ActivityManager;
import android.content.Context;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nl5 */
/* loaded from: classes9.dex */
public final class C49274Nl5 implements C4EC {
    public C5GU A00;
    public C48041Msb A01;
    public MV8 A02;
    public List A03;

    public final synchronized C46107LqW A00() {
        C46107LqW c46107LqWA0H;
        C46107LqW c46107LqWA0H2;
        Object obj;
        Map mapA0s;
        MV8 mv8 = this.A02;
        Nt6 nt6 = mv8.A04;
        if (nt6.Ba9()) {
            C5GU c5gu = new C5GU(mv8.A05, 652083202);
            c5gu.A00();
            c5gu.A01("memory_check_start");
            Context context = mv8.A00;
            C24750yX.A0G(context, 0);
            ActivityManager activityManagerA0C = AbstractC165637oT.A0C(context);
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManagerA0C.getMemoryInfo(memoryInfo);
            long j = memoryInfo.availMem / 1048576;
            c5gu.A02("available_memory", j);
            c5gu.A02("total_memory", memoryInfo.totalMem / 1048576);
            c5gu.A01("memory_check_end");
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) nt6.A00;
            if (j < mobileConfigUnsafeContext.AxI(72622953469641948L)) {
                c5gu.A04(false, "not_enough_memory");
                c46107LqWA0H2 = AbstractC44810L6p.A0P(null, "not_enough_memory", false);
            } else if (this.A01 != null) {
                c5gu.A04(true, "predictor_already_initialized");
                c46107LqWA0H2 = AbstractC44810L6p.A0P(null, "predictor_already_initialized", true);
            } else {
                C46107LqW c46107LqWA00 = Mf4.A00(mv8.A01, new C29978E3t(5, c5gu, mv8));
                if (!c46107LqWA00.A02 || (obj = c46107LqWA00.A00) == null) {
                    c46107LqWA0H = AbstractC44811L6q.A0H(c46107LqWA00, null, false);
                } else {
                    C46948MXp c46948MXp = (C46948MXp) obj;
                    Nt6 nt62 = mv8.A04;
                    C18P.A1I(c46948MXp, nt62);
                    C48041Msb c48041Msb = new C48041Msb();
                    c48041Msb.A00 = c46948MXp;
                    c48041Msb.A01 = nt62;
                    MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) nt62.A00;
                    if (AbstractC44810L6p.A01(mobileConfigUnsafeContext2.BGD(72904428446810488L)) == 0) {
                        mapA0s = C05A.A0E();
                    } else {
                        String strBGD = mobileConfigUnsafeContext2.BGD(72904428446810488L);
                        C24750yX.A0C(strBGD);
                        List listA0N = AbstractC18130li.A0N(strBGD, new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0);
                        ArrayList arrayListA1S = AnonymousClass177.A1S(listA0N);
                        Iterator it = listA0N.iterator();
                        while (it.hasNext()) {
                            arrayListA1S.add(AbstractC18130li.A0N(AnonymousClass001.A0h(it), new String[]{":"}, 0));
                        }
                        int iA00 = C03S.A00(AnonymousClass177.A1Q(arrayListA1S, 10));
                        if (iA00 < 16) {
                            iA00 = 16;
                        }
                        mapA0s = AbstractC22352AkD.A0s(iA00);
                        Iterator it2 = arrayListA1S.iterator();
                        while (it2.hasNext()) {
                            List list = (List) it2.next();
                            mapA0s.put(ECG.A0n(C18N.A0w(list, 0)), Double.valueOf(Double.parseDouble(C18N.A0w(list, 1))));
                        }
                    }
                    c48041Msb.A02 = mapA0s;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c46107LqWA0H = AbstractC44811L6q.A0I(c48041Msb, null);
                }
                boolean z = c46107LqWA0H.A02;
                if (z) {
                    Object obj2 = c46107LqWA0H.A00;
                    if (obj2 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    this.A01 = (C48041Msb) obj2;
                }
                if (nt6.Ba9() && nt6.BYX()) {
                    mv8.A03.A01();
                }
                CYC cyc = (CYC) C273418w.A0D(mv8.A02);
                String strBGD2 = mobileConfigUnsafeContext.BGD(72904428447007097L);
                C24750yX.A0C(strBGD2);
                Set setA00 = AbstractC47258Mf7.A00(strBGD2);
                C18P.A1I(cyc, setA00);
                C46931MWv c46931MWv = new C46931MWv();
                c46931MWv.A00 = cyc;
                c46931MWv.A01 = setA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A03 = C24750yX.A07(c46931MWv);
                c5gu.A04(z, c46107LqWA0H.A01);
                c46107LqWA0H2 = AbstractC44811L6q.A0H(c46107LqWA0H, null, c46107LqWA0H.A02);
            }
        } else {
            c46107LqWA0H2 = AbstractC44810L6p.A0P(null, "Prediction is not enabled", false);
        }
        return c46107LqWA0H2;
    }

    /* JADX WARN: Removed duplicated region for block: B:311:0x0273 A[PHI: r17
      0x0273: PHI (r17v1 boolean) = (r17v0 boolean), (r17v3 boolean), (r17v3 boolean) binds: [B:306:0x0269, B:308:0x026d, B:310:0x0271] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C46107LqW A01(String str, String str2, List list, List list2) {
        C17700kr c17700kr;
        String message;
        C46107LqW c46107LqWA0H;
        C5GU c5gu;
        Object obj;
        C46112Lqb c46112Lqb;
        boolean z;
        C24750yX.A0G(str, 0);
        MV8 mv8 = this.A02;
        Nt6 nt6 = mv8.A04;
        if (nt6.Ba9()) {
            C5GU c5gu2 = new C5GU(mv8.A05, 652083201);
            this.A00 = c5gu2;
            c5gu2.A00();
            try {
                C5GU c5gu3 = this.A00;
                if (c5gu3 != null) {
                    c5gu3.A01("predictor_initialize_start");
                }
                C46107LqW c46107LqWA00 = A00();
                C5GU c5gu4 = this.A00;
                if (c5gu4 != null) {
                    c5gu4.A01("predictor_initialize_end");
                }
                if (!c46107LqWA00.A02) {
                    C5GU c5gu5 = this.A00;
                    if (c5gu5 != null) {
                        c5gu5.A04(false, c46107LqWA00.A01);
                    }
                    return AbstractC44811L6q.A0H(c46107LqWA00, C17700kr.A00, false);
                }
                int length = str.length();
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) nt6.A00;
                if (length <= C18N.A03(mobileConfigUnsafeContext, 72622953469510874L)) {
                    C5GU c5gu6 = this.A00;
                    if (c5gu6 != null) {
                        c5gu6.A04(false, "text_length_too_short");
                    }
                    return AbstractC44810L6p.A0P(C17700kr.A00, "text_length_too_short", false);
                }
                if (nt6.BYX()) {
                    C46107LqW c46107LqWA002 = mv8.A03.A00(str);
                    C5GU c5gu7 = this.A00;
                    if (c5gu7 != null) {
                        c5gu7.A01("integrity_check_blocklist_end");
                    }
                    if (!c46107LqWA002.A02 || !AnonymousClass001.A1U(c46107LqWA002.A00)) {
                        C5GU c5gu8 = this.A00;
                        if (c5gu8 != null) {
                            c5gu8.A04(false, "blocklist_failure");
                        }
                        return AbstractC44811L6q.A0H(c46107LqWA002, C17700kr.A00, false);
                    }
                }
                if (this.A01 == null) {
                    C5GU c5gu9 = this.A00;
                    if (c5gu9 != null) {
                        c5gu9.A04(false, "predictor_already_initialized");
                    }
                    return AbstractC44810L6p.A0P(C17700kr.A00, "predictor_already_initialized", false);
                }
                List list3 = this.A03;
                if (list3 != null) {
                    Iterator it = list3.iterator();
                    while (it.hasNext()) {
                        C46107LqW c46107LqWA003 = ((C46931MWv) it.next()).A00(str);
                        if (!c46107LqWA003.A02) {
                            C5GU c5gu10 = this.A00;
                            if (c5gu10 != null) {
                                c5gu10.A04(false, c46107LqWA003.A01);
                            }
                            return AbstractC44811L6q.A0H(c46107LqWA003, C17700kr.A00, false);
                        }
                    }
                }
                C5GU c5gu11 = this.A00;
                if (c5gu11 != null) {
                    c5gu11.A01("message_validation_end");
                }
                C48041Msb c48041Msb = this.A01;
                if (c48041Msb == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C5GU c5gu12 = this.A00;
                if (c5gu12 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c5gu12.A01("preprocessing_start");
                Nt6 nt62 = c48041Msb.A01;
                int iA08 = C18N.A08(nt62.A00, 72622953469445337L);
                char[] cArr = new char[iA08];
                int i = iA08 - 1;
                for (int i2 = length - 1; i2 >= 0 && i >= 0; i2--) {
                    cArr[i] = str.charAt(i2);
                    i--;
                }
                int length2 = str2.length();
                if (length2 > 0) {
                    if (i >= 0) {
                        cArr[i] = ',';
                        i--;
                    }
                    for (int i3 = length2 - 1; i3 >= 0 && i >= 0; i3--) {
                        cArr[i] = str2.charAt(i3);
                        i--;
                    }
                }
                int size = list2.size();
                while (true) {
                    size--;
                    if (size < 0 || i < 0) {
                        break;
                    }
                    String strA0w = C18N.A0w(list2, size);
                    if (!C24750yX.areEqual(strA0w, str2)) {
                        int i4 = i - 1;
                        cArr[i] = ',';
                        for (int length3 = strA0w.length() - 1; length3 >= 0 && i4 >= 0; length3--) {
                            cArr[i4] = strA0w.charAt(length3);
                            i4--;
                        }
                        i = i4;
                    }
                }
                int i5 = i + 1;
                String str3 = new String(cArr, i5, iA08 - i5);
                c5gu12.A01("preprocessing_end");
                int iMin = Math.min(length, iA08);
                if (nt62.Bbo()) {
                    LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = c5gu12.A01;
                    int i6 = c5gu12.A00;
                    lightweightQuickPerformanceLogger.markerAnnotate(i6, "message_length", length);
                    lightweightQuickPerformanceLogger.markerAnnotate(i6, "reply_to_length", length2);
                    lightweightQuickPerformanceLogger.markerAnnotate(i6, "context_length", AbstractC44810L6p.A03(str3, iMin));
                }
                C46107LqW c46107LqWA004 = c48041Msb.A00.A00(c5gu12, str3);
                if (!c46107LqWA004.A02 || (obj = c46107LqWA004.A00) == null) {
                    c46107LqWA0H = AbstractC44811L6q.A0H(c46107LqWA004, C17700kr.A00, false);
                } else {
                    c5gu12.A01("post_processing_start");
                    List list4 = (List) obj;
                    int length4 = str3.length();
                    ArrayList arrayListA0v = AbstractC22355AkG.A0v(list4, 0);
                    int i7 = length4 - iMin;
                    int i8 = (length - iMin) - i7;
                    for (int size2 = list4.size() - 2; size2 > 0; size2--) {
                        C46085Lpm c46085Lpm = (C46085Lpm) list4.get(size2);
                        if (c46085Lpm.A03 < i7) {
                            break;
                        }
                        String str4 = c46085Lpm.A04;
                        int i9 = c46085Lpm.A02;
                        double d = c46085Lpm.A00;
                        int i10 = c46085Lpm.A03 + i8;
                        int i11 = c46085Lpm.A01 + i8;
                        C24750yX.A0G(str4, 1);
                        C46085Lpm c46085Lpm2 = new C46085Lpm();
                        c46085Lpm2.A04 = str4;
                        c46085Lpm2.A02 = i9;
                        c46085Lpm2.A00 = d;
                        c46085Lpm2.A03 = i10;
                        c46085Lpm2.A01 = i11;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0v.add(c46085Lpm2);
                    }
                    C0XM.A0D(arrayListA0v);
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        AbstractC11850Vz.A05(AbstractC18130li.A0N(C24750yX.A04(AnonymousClass001.A0h(it2)), new String[]{" "}, 0), arrayListA0t);
                    }
                    Set setA0x = AbstractC12100Xa.A0x(arrayListA0t);
                    ArrayList arrayListA0v2 = AbstractC22355AkG.A0v(setA0x, 2);
                    C46112Lqb c46112Lqb2 = C46112Lqb.A05;
                    C46112Lqb c46112Lqb3 = c46112Lqb2;
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    Iterator it3 = arrayListA0v.iterator();
                    loop7: while (true) {
                        c46112Lqb = c46112Lqb3;
                        while (it3.hasNext()) {
                            C46085Lpm c46085Lpm3 = (C46085Lpm) it3.next();
                            int i12 = c46085Lpm3.A02;
                            int i13 = i12 % 2;
                            boolean z2 = true;
                            if (i13 != 1) {
                                z2 = false;
                                if (i13 == 0) {
                                    z = i12 != 0;
                                }
                            }
                            String str5 = c46085Lpm3.A04;
                            boolean z3 = false;
                            if (str5.length() == 1 && AbstractC48529N8w.A00(str5.charAt(0))) {
                                z3 = true;
                            }
                            if (C24750yX.areEqual(c46112Lqb, c46112Lqb2)) {
                                c46112Lqb3 = new C46112Lqb(str5, 0.0d, i12, c46085Lpm3.A03, c46085Lpm3.A01);
                                arrayListA0t2.add(Double.valueOf(c46085Lpm3.A00));
                            } else {
                                int i14 = c46112Lqb.A01;
                                int i15 = c46085Lpm3.A03;
                                if ((i14 != i15 || (z3 && !z2 && !z)) && (c46112Lqb.A02 == 0 || !z)) {
                                    C48041Msb.A00(c46112Lqb3, c48041Msb, str, arrayListA0t2, arrayListA0v2, setA0x);
                                    arrayListA0t2 = AnonymousClass001.A0t();
                                    c46112Lqb3 = new C46112Lqb(str5, 0.0d, i12, i15, c46085Lpm3.A01);
                                }
                                c46112Lqb3 = new C46112Lqb(AbstractC10760Rg.A0Z(c46112Lqb.A04, str5), 0.0d, Math.min(c46112Lqb.A02, i12), c46112Lqb.A03, c46085Lpm3.A01);
                                arrayListA0t2.add(Double.valueOf(c46085Lpm3.A00));
                            }
                        }
                        break loop7;
                    }
                    C48041Msb.A00(c46112Lqb, c48041Msb, str, arrayListA0t2, arrayListA0v2, setA0x);
                    c5gu12.A01("post_processing_end");
                    c46107LqWA0H = AbstractC44810L6p.A0P(arrayListA0v2, null, true);
                }
                if (mobileConfigUnsafeContext.Ac4(72341478493264855L) && (c5gu = this.A00) != null) {
                    c5gu.A01.markerAnnotate(c5gu.A00, "entity_count", ((List) c46107LqWA0H.A00).size());
                }
                C5GU c5gu13 = this.A00;
                if (c5gu13 == null) {
                    return c46107LqWA0H;
                }
                c5gu13.A04(c46107LqWA0H.A02, c46107LqWA0H.A01);
                return c46107LqWA0H;
            } catch (Exception e) {
                C5GU c5gu14 = this.A00;
                if (c5gu14 != null) {
                    c5gu14.A04(false, e.getMessage());
                }
                c17700kr = C17700kr.A00;
                message = e.getMessage();
            }
        } else {
            c17700kr = C17700kr.A00;
            message = "Prediction is not enabled";
        }
        return AbstractC44810L6p.A0P(c17700kr, message, false);
    }

    @Override // p000X.C4EC
    public void DG0(C4K0 c4k0) {
        if (c4k0 != null) {
            int iOrdinal = c4k0.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 5) {
                C5GU c5gu = this.A00;
                if (c5gu != null) {
                    c5gu.A01("low_memory_event");
                }
                Context context = this.A02.A00;
                C24750yX.A0G(context, 0);
                ActivityManager activityManagerA0C = AbstractC165637oT.A0C(context);
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManagerA0C.getMemoryInfo(memoryInfo);
                C5GU c5gu2 = this.A00;
                if (c5gu2 != null) {
                    c5gu2.A02("available_memory_low", memoryInfo.availMem / 1048576);
                }
                C5GU c5gu3 = this.A00;
                if (c5gu3 != null) {
                    c5gu3.A02("total_memory", memoryInfo.totalMem / 1048576);
                }
                this.A01 = null;
                this.A03 = null;
                this.A02.A03.A01 = null;
            }
        }
    }
}
