package p000X;

import com.facebook.messaging.extensions.common.ExtensionParams;

/* loaded from: classes5.dex */
public final class ASX implements Runnable {
    public static final String __redex_internal_original_name = "ThreadViewXmaHandlerHelper$setupEventRsvpXmaActionHandler$1$performActionFromXMA$1";
    public final /* synthetic */ ExtensionParams A00;
    public final /* synthetic */ C6ZJ A01;

    public ASX(ExtensionParams extensionParams, C6ZJ c6zj) {
        this.A01 = c6zj;
        this.A00 = extensionParams;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C135466Wr c135466Wr = this.A01.A00;
        if (c135466Wr != null) {
            c135466Wr.A01(this.A00);
        }
    }
}
