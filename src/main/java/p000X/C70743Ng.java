package p000X;

import com.facebook.flexiblesampling.SamplingResult;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;

/* renamed from: X.3Ng, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C70743Ng implements AnonymousClass471 {
    public C3BU A00;

    @Override // p000X.AnonymousClass471
    public void C3g() {
        boolean z;
        C3BU c3bu = this.A00;
        int i = c3bu.A01;
        if (i > 0) {
            C1MV c1mv = c3bu.A02;
            if (c1mv.A0K != null) {
                int i2 = c3bu.A00;
                c3bu.A00 = i2 == Integer.MAX_VALUE ? (Integer.MAX_VALUE % i) + 1 : i2 + 1;
                C30221Mr c30221Mr = c1mv.A0D;
                synchronized (c30221Mr) {
                    C1UG c1ug = c30221Mr.A00;
                    if (c1ug == null) {
                        z = false;
                    } else {
                        C1PK c1pk = c1ug.A01;
                        if (c1pk != null) {
                            String str = c1pk.A00;
                            if (str == null || str.equals(ConstantsKt.CAMERA_ID_FRONT)) {
                                String str2 = c1pk.A02;
                                if (str2 != null) {
                                    if (str2.equals(ConstantsKt.CAMERA_ID_FRONT)) {
                                    }
                                }
                            }
                            z = false;
                        }
                        z = true;
                    }
                }
                if (!z && c3bu.A00 % i == 0 && c3bu.A03) {
                    String strA0i = C18P.A0i();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C1MV c1mv2 = c3bu.A02;
                    SamplingResult samplingResultD86 = c1mv2.A09.D86("falco_data_quality_stream");
                    Integer num = C0RG.A00;
                    C1MV.A03(c1mv2, "event.logged", "falco_data_quality_stream", strA0i);
                    C63082tI c63082tIA00 = C1MV.A00(c1mv2, samplingResultD86, num, null, "falco_data_quality_stream", strA0i, false);
                    c63082tIA00.A0F();
                    C1MV.A04(c63082tIA00, samplingResultD86);
                    if (!(c63082tIA00 instanceof C1MX)) {
                        C63082tI.A04(c63082tIA00);
                        c63082tIA00.A08 = true;
                    }
                    c63082tIA00.A0A(jCurrentTimeMillis);
                    c63082tIA00.A0D("pigeon_reserved_keyword_module", "falco_data_quality_module");
                    c63082tIA00.A0C("test_int", 18014398510716552L);
                    Double dValueOf = Double.valueOf(1.725863284873E9d);
                    c63082tIA00.A0C("test_float", dValueOf);
                    c63082tIA00.A0D("test_string", "Test String to test extra data encoding during transport");
                    c63082tIA00.A0B("test_bool", true);
                    c63082tIA00.A09();
                    SamplingResult samplingResultD862 = c1mv2.A09.D86("falco_data_quality_batch");
                    C1MV.A03(c1mv2, "event.logged", "falco_data_quality_batch", strA0i);
                    C63082tI c63082tIA002 = C1MV.A00(c1mv2, samplingResultD862, num, null, "falco_data_quality_batch", strA0i, false);
                    c63082tIA002.A0F();
                    C1MV.A04(c63082tIA002, samplingResultD862);
                    if (!(c63082tIA002 instanceof C1MX)) {
                        C63082tI.A04(c63082tIA002);
                        c63082tIA002.A08 = true;
                    }
                    c63082tIA002.A0A(jCurrentTimeMillis);
                    c63082tIA002.A0D("pigeon_reserved_keyword_module", "falco_data_quality_module");
                    c63082tIA002.A0C("test_int", 18014398510716552L);
                    c63082tIA002.A0C("test_float", dValueOf);
                    c63082tIA002.A0D("test_string", "Test String to test extra data encoding during transport");
                    c63082tIA002.A0B("test_bool", true);
                    c63082tIA002.A09();
                }
            }
        }
    }

    @Override // p000X.AnonymousClass471
    public void C3j(int i) {
    }
}
