package p000X;

import android.content.Context;
import android.os.Build;

/* renamed from: X.4dJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C95324dJ extends AbstractC23570vN {
    public final boolean A00;
    public final Context A01;
    public final C0N1 A02;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C95324dJ(C0LY c0ly) {
        boolean z;
        super(c0ly);
        this.A02 = new C50886OgN(this, 6);
        this.A01 = ((C0K2) c0ly).A01;
        C0LY c0lyA0T = AbstractC93734aB.A0T(this);
        String str = Build.BRAND;
        if (("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) && Build.VERSION.SDK_INT == 28 && c0lyA0T != null) {
            AbstractC93764aE.A0g();
            z = C18N.A1X(C1CO.A08(), 36316787461402219L);
        }
        this.A00 = z;
    }

    @Override // p000X.InterfaceC09380Kk
    public String getName() {
        return "HuaweiStackTraceFixer";
    }

    @Override // p000X.InterfaceC09380Kk
    public void init() {
        if (this.A00) {
            AbstractC057302p.A01(this.A02);
            AbstractC057302p.A00(this.A01, "activity");
        }
    }
}
