package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class OQ2 extends C0RQ implements Function1 {
    public static final OQ2 A00 = new OQ2();

    public OQ2() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String str = (String) obj;
        try {
            C24750yX.A0F(str);
            return C18O.A0c(AbstractC93734aB.A18(str, 27));
        } catch (NumberFormatException unused) {
            C18960nH.A0F("com.fbpay.w3c.security.SecurityProviderEphemeral", AbstractC10760Rg.A0Z("Broken alias for the ephemeral key:", str));
            return null;
        }
    }
}
