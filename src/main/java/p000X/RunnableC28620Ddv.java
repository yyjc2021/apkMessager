package p000X;

import android.content.Context;
import com.facebook.fbservice.service.ServiceException;

/* renamed from: X.Ddv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28620Ddv implements Runnable {
    public static final String __redex_internal_original_name = "AcceptMessageRequestHandlerPluginSpecKt$acceptMessageRequest$1$1";
    public final /* synthetic */ C137236bs A00;

    public RunnableC28620Ddv(C137236bs c137236bs) {
        this.A00 = c137236bs;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.A00.A00;
        C125865w9 c125865w9 = (C125865w9) AbstractC165627oS.A12(context, 49309);
        c125865w9.A01(context, c125865w9.A04(ServiceException.A00(new Throwable("Failed to accept message request."))));
    }
}
