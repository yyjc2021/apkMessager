package p000X;

import com.facebook.endtoend.EndToEnd;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3pT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C80983pT {
    public long A00;
    public C80993pU A01;

    @NeverInline
    public C80983pT() {
        String strA01 = EndToEnd.A01("e2e_test_ias_sample_rate", false, false);
        this.A00 = strA01 == null ? 2003L : Long.parseLong(strA01);
        this.A01 = null;
    }
}
