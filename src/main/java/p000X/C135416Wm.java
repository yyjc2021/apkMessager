package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.6Wm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C135416Wm extends C0JW implements InterfaceC21954AdD {
    public static final C135416Wm A01 = new C135416Wm(ImmutableList.m410of());
    public final ImmutableList A00;

    public C135416Wm(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 1);
        this.A00 = immutableList;
    }

    @Override // p000X.InterfaceC21954AdD
    public int BS6() {
        return this.A00.hashCode();
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C135416Wm) && C24750yX.areEqual(this.A00, ((C135416Wm) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public C135416Wm() {
        this(ImmutableList.m410of());
    }
}
