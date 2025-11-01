package p000X;

import com.facebook.browser.lite.extensions.autofill.base.AutofillOptOutCallbackHandler;

/* loaded from: classes9.dex */
public final class OAL implements Runnable {
    public static final String __redex_internal_original_name = "AutofillOptOutCallbackHandler$1";
    public final /* synthetic */ AutofillOptOutCallbackHandler A00;
    public final /* synthetic */ boolean A01;

    public OAL(AutofillOptOutCallbackHandler autofillOptOutCallbackHandler, boolean z) {
        this.A00 = autofillOptOutCallbackHandler;
        this.A01 = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractC165607oQ.A1G(this.A00.A00, AbstractC10760Rg.A1D("Autofill Opt Out: ", this.A01), 0);
    }
}
