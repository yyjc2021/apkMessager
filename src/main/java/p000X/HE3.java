package p000X;

import android.net.Uri;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes7.dex */
public final class HE3 implements Runnable {
    public static final String __redex_internal_original_name = "MessengerSenderParamsLinkHandler$handleReelsClickWithOtid$timeoutRunnable$1";
    public final /* synthetic */ Uri.Builder A00;
    public final /* synthetic */ InterfaceC21956AdF A01;
    public final /* synthetic */ AtomicBoolean A02;

    public HE3(Uri.Builder builder, InterfaceC21956AdF interfaceC21956AdF, AtomicBoolean atomicBoolean) {
        this.A02 = atomicBoolean;
        this.A00 = builder;
        this.A01 = interfaceC21956AdF;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicBoolean atomicBoolean = this.A02;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        Uri uriBuild = this.A00.build();
        InterfaceC21956AdF interfaceC21956AdF = this.A01;
        C24750yX.A0F(uriBuild);
        interfaceC21956AdF.BQP(uriBuild);
    }
}
