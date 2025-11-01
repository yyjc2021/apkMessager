package p000X;

import android.content.DialogInterface;
import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;

/* renamed from: X.NQw, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class DialogInterfaceOnDismissListenerC48750NQw implements DialogInterface.OnDismissListener {
    public final /* synthetic */ QuicksilverWebviewService A00;
    public final /* synthetic */ String A01;

    public DialogInterfaceOnDismissListenerC48750NQw(QuicksilverWebviewService quicksilverWebviewService, String str) {
        this.A00 = quicksilverWebviewService;
        this.A01 = str;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        QuicksilverWebviewService quicksilverWebviewService = this.A00;
        String str = this.A01;
        NQ6 nq6 = quicksilverWebviewService.A0F;
        quicksilverWebviewService.CsM(str, nq6 != null ? nq6.A0E() : null);
    }
}
