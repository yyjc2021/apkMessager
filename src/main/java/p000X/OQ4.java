package p000X;

import android.security.keystore.KeyGenParameterSpec;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class OQ4 extends C0RQ implements Function1 {
    public static final OQ4 A00 = new OQ4();

    public OQ4() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        KeyGenParameterSpec.Builder builder = (KeyGenParameterSpec.Builder) obj;
        C24750yX.A0G(builder, 0);
        builder.setDigests("SHA-256");
        builder.setSignaturePaddings("PKCS1");
        return C0Es.A00;
    }
}
