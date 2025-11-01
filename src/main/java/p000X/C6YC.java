package p000X;

import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6YC, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6YC extends C0JW implements InterfaceC165447ny, InterfaceC161587hM {
    public final ImmutableList A00;

    @NeverInline
    public C6YC(ImmutableList immutableList) {
        this.A00 = immutableList;
        if (immutableList.size() < 2) {
            throw AbstractC10760Rg.A03("Requires at least 2 banners. Got ", immutableList.size());
        }
    }

    @Override // p000X.InterfaceC165447ny
    public Class Avz() {
        return null;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C6YC) && C24750yX.areEqual(this.A00, ((C6YC) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
