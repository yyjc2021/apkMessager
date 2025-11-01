package p000X;

import android.security.keystore.KeyGenParameterSpec;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class OQ0 extends C0RQ implements Function1 {
    public static final OQ0 A00 = new OQ0();

    public OQ0() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        KeyGenParameterSpec.Builder builder = (KeyGenParameterSpec.Builder) obj;
        C24750yX.A0G(builder, 0);
        builder.setDigests("SHA-256", "SHA-1");
        builder.setEncryptionPaddings("OAEPPadding");
        return C0Es.A00;
    }
}
