package p000X;

import android.view.View;
import com.facebook.rendercore.text.RCTextView;

/* renamed from: X.KWv */
/* loaded from: classes8.dex */
public final class RunnableC43073KWv implements Runnable {
    public static final String __redex_internal_original_name = "RCTextView$LongClickRunnable";
    public C66H A00;
    public View A01;
    public final /* synthetic */ RCTextView A02;

    public RunnableC43073KWv(View view, C66H c66h, RCTextView rCTextView) {
        this.A02 = rCTextView;
        this.A00 = c66h;
        this.A01 = view;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x000f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        boolean z;
        RCTextView rCTextView = this.A02;
        InterfaceC44461Kx3 interfaceC44461Kx3 = rCTextView.A0C;
        if (interfaceC44461Kx3 != null) {
            z = interfaceC44461Kx3.CDS(this.A00);
        }
        rCTextView.A0I = z;
        rCTextView.sendAccessibilityEvent(2);
    }
}
