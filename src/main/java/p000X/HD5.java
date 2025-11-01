package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class HD5 implements Runnable {
    public static final String __redex_internal_original_name = "BroadcastFlowMessagingEnvironmentImpl$1";
    public final /* synthetic */ ThreadKey A00;
    public final /* synthetic */ C35470Gsr A01;

    public HD5(ThreadKey threadKey, C35470Gsr c35470Gsr) {
        this.A01 = c35470Gsr;
        this.A00 = threadKey;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator it = this.A01.A05.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }
}
