package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.7z1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C171257z1 {
    public final ImmutableList A00;

    public C171257z1(ImmutableList immutableList) {
        this.A00 = immutableList;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C171257z1) && C24750yX.areEqual(this.A00, ((C171257z1) obj).A00));
    }

    public int hashCode() {
        return C2N6.A03(this.A00) * 31;
    }
}
