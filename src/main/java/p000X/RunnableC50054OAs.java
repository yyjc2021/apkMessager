package p000X;

import androidx.lifecycle.Observer;

/* renamed from: X.OAs, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50054OAs implements Runnable {
    public static final String __redex_internal_original_name = "DefaultARFLMConsentManager$notifyObserversIfStateChanges$1";
    public final /* synthetic */ Observer A00;
    public final /* synthetic */ EnumC40006IyV A01;

    public RunnableC50054OAs(Observer observer, EnumC40006IyV enumC40006IyV) {
        this.A00 = observer;
        this.A01 = enumC40006IyV;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.onChanged(this.A01);
    }
}
