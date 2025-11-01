package p000X;

import com.facebook.messaging.contactstab.loader.C0137x397ae66c;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* loaded from: classes7.dex */
public final class EEJ implements Runnable {
    public static final String __redex_internal_original_name = "ContactsTabActiveNowLoaderCoordinator$maybeFetchNotes$runnable$1";
    public final /* synthetic */ C30222EDt A00;

    public EEJ(C30222EDt c30222EDt) {
        this.A00 = c30222EDt;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C30222EDt c30222EDt = this.A00;
        AbstractC42681u7.A02(null, new C0137x397ae66c(CoroutineExceptionHandler.Key, c30222EDt), new C22429AlT(c30222EDt, null, 49), AbstractC93754aD.A10(), 2);
    }
}
