package p000X;

import com.facebook.common.util.TriState;
import com.google.common.base.Objects;
import java.util.Arrays;

/* renamed from: X.43S, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C43S {
    public final TriState A00;
    public final InterfaceC93664a3 A01;
    public final Object A02;
    public final String A03;
    public final String A04;

    public C43S(TriState triState, InterfaceC93664a3 interfaceC93664a3, Object obj, String str, String str2) {
        this.A01 = interfaceC93664a3;
        this.A02 = obj;
        this.A04 = str2;
        this.A03 = str;
        this.A00 = triState;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C43S)) {
            return false;
        }
        C43S c43s = (C43S) obj;
        return Objects.equal(this.A04, c43s.A04) && Objects.equal(this.A01, c43s.A01) && Objects.equal(this.A02, c43s.A02) && Objects.equal(this.A03, c43s.A03) && this.A00 == c43s.A00;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A04, this.A01, this.A02, this.A03, null, null, this.A00});
    }
}
