package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.6Wp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C135446Wp extends C0JW implements InterfaceC21954AdD {
    public static final C135446Wp A01 = new C135446Wp(ImmutableList.m410of());
    public final ImmutableList A00;

    public C135446Wp(ImmutableList immutableList) {
        this.A00 = immutableList;
    }

    @Override // p000X.InterfaceC21954AdD
    public int BS6() {
        return this.A00.hashCode();
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C135446Wp) && C24750yX.areEqual(this.A00, ((C135446Wp) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public C135446Wp() {
        this(ImmutableList.m410of());
    }
}
