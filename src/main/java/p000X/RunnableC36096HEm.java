package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.HEm, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36096HEm implements Runnable {
    public static final String __redex_internal_original_name = "UserThreadIntentHandler$handleIntent$1$onSuccess$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ Intent A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ C83493uC A03;

    public RunnableC36096HEm(Context context, Intent intent, ThreadKey threadKey, C83493uC c83493uC) {
        this.A03 = c83493uC;
        this.A00 = context;
        this.A01 = intent;
        this.A02 = threadKey;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A03.A0C(this.A00, this.A01, this.A02);
    }
}
