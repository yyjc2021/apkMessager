package p000X;

import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class KX7 implements Runnable {
    public static final String __redex_internal_original_name = "GenericXmaYoutubePlayerWebviewJSBridge$onlyDoWhenTokenValidated$1";
    public final /* synthetic */ C41787JnY A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ Function0 A02;

    public KX7(C41787JnY c41787JnY, String str, Function0 function0) {
        this.A00 = c41787JnY;
        this.A01 = str;
        this.A02 = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C41787JnY c41787JnY = this.A00;
        try {
            if (c41787JnY.A00.A08(this.A01)) {
                this.A02.invoke();
                return;
            }
        } catch (RuntimeException e) {
            C18960nH.A0Q("GenericXmaYoutubePlayerWebviewJSBridge", e, "threw exception while validating JS token");
        }
        C18960nH.A0F("GenericXmaYoutubePlayerWebviewJSBridge", "failed to validate JS token");
    }
}
