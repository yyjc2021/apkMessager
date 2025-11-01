package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.9Hz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C195029Hz extends C0JW implements InterfaceC21954AdD {
    public ImmutableList A00;

    @Override // p000X.InterfaceC21954AdD
    public int BS6() {
        return this.A00.hashCode();
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C195029Hz) && C24750yX.areEqual(this.A00, ((C195029Hz) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
