package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import dalvik.annotation.optimization.NeverInline;
import java.util.Set;

/* renamed from: X.7uO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C168537uO {
    public static volatile Capabilities A04;
    public long A00;
    public ThreadKey A01;
    public Capabilities A02;
    public Set A03;

    @NeverInline
    public Capabilities A00() {
        if (this.A03.contains("capabilities")) {
            return this.A02;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    A04 = Capabilities.A02;
                }
            }
        }
        return A04;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C168537uO) {
                C168537uO c168537uO = (C168537uO) obj;
                if (!C24750yX.areEqual(A00(), c168537uO.A00()) || this.A00 != c168537uO.A00 || !C24750yX.areEqual(this.A01, c168537uO.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A01(C2N6.A03(A00()), this.A00));
    }
}
