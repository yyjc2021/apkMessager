package p000X;

import com.facebook.inject.FbInjector;

/* renamed from: X.2sK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62502sK implements InterfaceC75853dk {

    /* renamed from: $t */
    public final int f170$t;

    public C62502sK(int i) {
        this.f170$t = i;
    }

    @Override // p000X.InterfaceC75853dk
    public String BMS() {
        switch (this.f170$t) {
            case 0:
                return (String) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 66278);
            case 1:
                String str = (String) AbstractC272018e.A05(66266);
                return (str == null || str.isEmpty()) ? "" : AbstractC10760Rg.A0Z(str, "_aid");
            default:
                return null;
        }
    }
}
