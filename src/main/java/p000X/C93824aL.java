package p000X;

import android.content.Context;
import android.view.WindowManager;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.4aL */
/* loaded from: classes4.dex */
public final class C93824aL {
    public InterfaceC76673fl A00;
    public boolean A01;
    public final WindowManager A02;
    public final Context A03;

    public C93824aL(C45U c45u) {
        Context context = (Context) AbstractC272018e.A09(null, 66026);
        this.A03 = context;
        this.A02 = (WindowManager) C28231Dh.A01(context, 131208);
        this.A00 = c45u.BBz();
        this.A01 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314609912783448L);
    }

    public int A00() {
        boolean z = this.A01;
        int rotation = this.A02.getDefaultDisplay().getRotation();
        return z ? (rotation + 5) % 4 : rotation;
    }
}
