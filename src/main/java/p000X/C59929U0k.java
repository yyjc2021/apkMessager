package p000X;

import android.os.Build;
import android.view.View;
import android.view.contentcapture.ContentCaptureSession;
import kotlin.jvm.functions.Function0;

/* renamed from: X.U0k, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final /* synthetic */ class C59929U0k extends C0L1 implements Function0 {
    public C59929U0k(Object obj) {
        super(0, obj, AbstractC53814Qbp.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;", 1);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        ContentCaptureSession contentCaptureSessionA00;
        View view = (View) this.receiver;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            AbstractC57416Smu.A00(view);
        }
        if (i < 29 || (contentCaptureSessionA00 = AbstractC57415Smt.A00(view)) == null) {
            return null;
        }
        return THI.A00(view, contentCaptureSessionA00);
    }
}
