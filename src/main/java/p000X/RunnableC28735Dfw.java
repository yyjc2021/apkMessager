package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.messages.Message;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Dfw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28735Dfw implements Runnable {
    public static final String __redex_internal_original_name = "MediaGridViewFragment$Companion$getMediaGridViewFragment$2$1";
    public final /* synthetic */ Bundle A00;
    public final /* synthetic */ Message A01;

    @NeverInline
    public RunnableC28735Dfw(Bundle bundle, Message message) {
        this.A00 = bundle;
        this.A01 = message;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.putParcelable("message_key", AbstractC08260Ek.A00(this.A01));
    }
}
