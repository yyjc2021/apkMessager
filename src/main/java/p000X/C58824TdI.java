package p000X;

import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.io.IOException;
import redex.C$StoreFenceHelper;

/* renamed from: X.TdI */
/* loaded from: classes11.dex */
public final class C58824TdI implements C48Y {

    /* renamed from: $t */
    public final int f3359$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C58824TdI(int i, int i2, Object obj, Object obj2, Object obj3) {
        this.f3359$t = i2;
        this.A03 = obj2;
        this.A02 = obj3;
        this.A00 = i;
        this.A01 = obj;
    }

    @Override // p000X.C48Y
    public /* bridge */ /* synthetic */ void Ct4(Object obj) throws IOException {
        Number number;
        short s;
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger;
        int i;
        int i2;
        String str;
        THA tha;
        Number number2;
        switch (this.f3359$t) {
            case 0:
                TFr tFr = (TFr) obj;
                if (tFr == null) {
                    TUy.A06((TUy) this.A03, EnumC56750SUk.A0M, (C22I) this.A02, this.A00);
                    ((THN) this.A01).A04("MISSING_RESULT");
                    return;
                }
                C22I c22i = (C22I) this.A02;
                TUy tUy = (TUy) this.A03;
                c22i.A05(TUy.A01(tFr));
                EnumC56750SUk enumC56750SUk = tFr.A00;
                if (enumC56750SUk != EnumC56750SUk.A0G) {
                    C58416TEh c58416TEh = tUy.A01;
                    int i3 = this.A00;
                    if (enumC56750SUk == null || (number = enumC56750SUk.value) == null) {
                        number = EnumC56750SUk.A08.value;
                    }
                    Integer numA0r = ECH.A0r(number);
                    Number number3 = tFr.A03;
                    Integer numA0r2 = number3 != null ? ECH.A0r(number3) : null;
                    Number number4 = tFr.A02;
                    c58416TEh.A01(numA0r, numA0r2, number4 != null ? AbstractC93744aC.A0Y(number4) : null, i3);
                    if (enumC56750SUk == EnumC56750SUk.A08) {
                        THN thn = (THN) this.A01;
                        thn.A02.markerPoint(thn.A00, thn.A01, "network_probe_started");
                        thn.A02.markerPoint(thn.A00, thn.A01, AbstractC26224CZg.A00() ? "network_probe_succeeded" : "network_probe_failed");
                        thn.A02.markerPoint(thn.A00, thn.A01, "network_probe_ended");
                    }
                    ((THN) this.A01).A03(enumC56750SUk);
                    return;
                }
                s = 2;
                tUy.A01.A00.markerEnd(178991798, this.A00, (short) 2);
                THN thn2 = (THN) this.A01;
                lightweightQuickPerformanceLogger = thn2.A02;
                i = thn2.A00;
                i2 = thn2.A01;
                break;
            case 1:
                SkN skN = (SkN) obj;
                C22I c22i2 = (C22I) this.A02;
                if (skN == null) {
                    Boolean boolA0g = C18N.A0g();
                    EnumC56750SUk enumC56750SUk2 = EnumC56750SUk.A0M;
                    SkN skN2 = new SkN();
                    skN2.A00 = enumC56750SUk2;
                    skN2.A01 = boolA0g;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c22i2.A05(TUy.A02(skN2));
                    tha = (THA) this.A01;
                    str = "MISSING_RESULT";
                } else {
                    TUy tUy2 = (TUy) this.A03;
                    c22i2.A05(TUy.A02(skN));
                    EnumC56750SUk enumC56750SUk3 = skN.A00;
                    EnumC56750SUk enumC56750SUk4 = EnumC56750SUk.A0G;
                    C58416TEh c58416TEh2 = tUy2.A01;
                    if (enumC56750SUk3 == enumC56750SUk4) {
                        int i4 = this.A00;
                        QuickPerformanceLogger quickPerformanceLogger = c58416TEh2.A00;
                        s = 2;
                        quickPerformanceLogger.markerEnd(178986062, i4, (short) 2);
                        THA tha2 = (THA) this.A01;
                        lightweightQuickPerformanceLogger = tha2.A02;
                        i = tha2.A00;
                        i2 = tha2.A01;
                        break;
                    } else {
                        int i5 = this.A00;
                        str = null;
                        Integer numA0r3 = (enumC56750SUk3 == null || (number2 = enumC56750SUk3.value) == null) ? null : ECH.A0r(number2);
                        QuickPerformanceLogger quickPerformanceLogger2 = c58416TEh2.A00;
                        quickPerformanceLogger2.markerAnnotate(178986062, i5, "errorCode", numA0r3 != null ? numA0r3.intValue() : -1);
                        quickPerformanceLogger2.markerEnd(178986062, i5, (short) 3);
                        if (enumC56750SUk3 == EnumC56750SUk.A08) {
                            THA tha3 = (THA) this.A01;
                            tha3.A02.markerPoint(tha3.A00, tha3.A01, "network_probe_started");
                            boolean zA00 = AbstractC26224CZg.A00();
                            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = tha3.A02;
                            int i6 = tha3.A00;
                            int i7 = tha3.A01;
                            if (zA00) {
                                lightweightQuickPerformanceLogger2.markerPoint(i6, i7, "network_probe_succeeded");
                            } else {
                                lightweightQuickPerformanceLogger2.markerPoint(i6, i7, "network_probe_failed");
                            }
                            tha3.A02.markerPoint(tha3.A00, tha3.A01, "network_probe_ended");
                        }
                        tha = (THA) this.A01;
                        if (enumC56750SUk3 != null) {
                            str = enumC56750SUk3.loggingName;
                        }
                    }
                }
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger3 = tha.A02;
                int i8 = tha.A00;
                int i9 = tha.A01;
                lightweightQuickPerformanceLogger3.markerAnnotate(i8, i9, TraceFieldType.ErrorCode, str);
                lightweightQuickPerformanceLogger3.markerEnd(i8, i9, (short) 3);
                return;
            default:
                return;
        }
        lightweightQuickPerformanceLogger.markerEnd(i, i2, s);
    }
}
