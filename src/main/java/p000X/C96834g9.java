package p000X;

import android.content.Context;
import com.facebook.common.dextricks.LargeHeapOverrideFlags;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.4g9 */
/* loaded from: classes4.dex */
public final class C96834g9 implements C45X, C46a {
    public final C02P A00 = (C02P) C272118f.A01(131141);
    public final Context A01;
    public final C1Ae A02;

    public C96834g9(C1Ae c1Ae) {
        this.A02 = c1Ae;
        this.A01 = (Context) AbstractC272018e.A09(c1Ae.A00.A00, 66026);
    }

    private final void A00() {
        boolean z;
        long j;
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (this.A00 == C02P.A0Q) {
            z = true;
            j = 36310456679334246L;
        } else {
            z = false;
            j = 2342153422943486252L;
        }
        C1DO c1do = C1DO.A07;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        this.A01.getSharedPreferences(LargeHeapOverrideFlags.LARGE_HEAP_OVERRIDE_FLAG_STORE, 0).edit().putBoolean(LargeHeapOverrideFlags.LARGE_HEAP_OVERRIDE_ENABLED, mobileConfigUnsafeContext.AcD(c1do, j)).putInt(LargeHeapOverrideFlags.LARGE_HEAP_OVERRIDE_MAX_MEMORY_CLASS, (int) mobileConfigUnsafeContext.AxU(c1do, z ? 36591931656110348L : 36591888706568382L)).commit();
    }

    @Override // p000X.C46a
    public int Afn() {
        return this.A00 == C02P.A0Q ? 969 : 848;
    }

    @Override // p000X.C45X
    public String BEC() {
        return "LargeHeapOverrideConfig";
    }

    @Override // p000X.C46a
    public void Bwy(int i) {
        C1BN.A0A();
        A00();
    }

    @Override // p000X.C45X
    public void init() {
        int iA03 = C0DX.A03(-465395911);
        C1BN.A0A();
        A00();
        C0DX.A09(-1140066711, iA03);
    }
}
