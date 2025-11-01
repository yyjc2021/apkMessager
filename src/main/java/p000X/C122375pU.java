package p000X;

import com.google.common.base.Objects;
import java.util.Arrays;

/* renamed from: X.5pU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C122375pU extends MZ9 {
    public String A00;

    @Override // p000X.MZ9
    public InterfaceC90034Hy A00() {
        return new L7M(this.A00);
    }

    @Override // p000X.MZ9
    public boolean equals(Object obj) {
        if (obj instanceof C122375pU) {
            return Objects.equal(this.A00, ((C122375pU) obj).A00);
        }
        return false;
    }

    @Override // p000X.MZ9
    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A00});
    }

    public String toString() {
        return this.A00;
    }
}
