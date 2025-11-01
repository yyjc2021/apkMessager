package p000X;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Map;

/* renamed from: X.6rP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C145876rP implements InterfaceC76023eN {
    public final Map A00;

    public C145876rP(Map map) {
        this.A00 = map;
    }

    @Override // p000X.InterfaceC76023eN
    public ListenableFuture ATr(String str) {
        return C1E6.A09(this.A00.get(str));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.A00.equals(((C145876rP) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
