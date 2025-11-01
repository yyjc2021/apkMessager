package p000X;

import android.content.Context;
import android.os.Build;

/* renamed from: X.4cd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C95044cd extends AbstractC23570vN {
    public static final boolean A03;
    public final Context A00;
    public final C0N1 A01;
    public final boolean A02;

    static {
        A03 = Build.VERSION.SDK_INT < 29;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C95044cd(C0LY c0ly) {
        boolean z;
        super(c0ly);
        this.A01 = new C50886OgN(this, 4);
        this.A00 = ((C0K2) c0ly).A01;
        if (AbstractC93734aB.A0T(this) != null) {
            AbstractC93764aE.A0g();
            z = C18N.A1X(C1CO.A08(), 2342159796675817072L);
        }
        this.A02 = z;
    }

    @Override // p000X.InterfaceC09380Kk
    public String getName() {
        return "ContentProviderFixer";
    }

    @Override // p000X.InterfaceC09380Kk
    public void init() {
        if (this.A02) {
            AbstractC057302p.A01(this.A01);
            AbstractC057302p.A00(this.A00, "activity");
        }
    }
}
