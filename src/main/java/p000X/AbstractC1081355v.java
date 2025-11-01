package p000X;

import com.google.common.base.Platform;
import java.util.concurrent.TimeUnit;

/* renamed from: X.55v */
/* loaded from: classes4.dex */
public abstract class AbstractC1081355v {
    public static final long A06 = TimeUnit.DAYS.toMillis(7);
    public final int A00;
    public final int A01;
    public final long A02;
    public final long A03;
    public final String A04;
    public final String A05;

    public AbstractC1081355v(String str, String str2, int i, int i2, long j, long j2) {
        str = Platform.stringIsNullOrEmpty(str) ? AbstractC066106z.A00().toString() : str;
        this.A00 = i;
        this.A03 = j;
        this.A05 = str;
        this.A04 = str2;
        this.A01 = i2;
        this.A02 = j2;
    }

    public String A00() {
        return ((C1081455w) this).A01().A0N.A08;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AbstractC1081355v) {
            return this.A05.equals(((AbstractC1081355v) obj).A05);
        }
        return false;
    }

    public int hashCode() {
        return this.A05.hashCode();
    }
}
