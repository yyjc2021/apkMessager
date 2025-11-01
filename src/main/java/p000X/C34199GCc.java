package p000X;

import com.facebook.fbtrace.FbTraceNode;
import java.util.Arrays;

/* renamed from: X.GCc, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34199GCc {
    public final long A00;
    public final FbTraceNode A01;
    public final Object A02;

    public C34199GCc(FbTraceNode fbTraceNode, Object obj, long j) {
        this.A02 = obj;
        this.A00 = j;
        this.A01 = fbTraceNode;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C34199GCc)) {
            return false;
        }
        C34199GCc c34199GCc = (C34199GCc) obj;
        return this.A02.equals(c34199GCc.A02) && this.A00 == c34199GCc.A00 && this.A01.equals(c34199GCc.A01);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A02, Long.valueOf(this.A00), this.A01});
    }
}
