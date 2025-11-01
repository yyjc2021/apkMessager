package p000X;

import android.security.keystore.KeyGenParameterSpec;
import kotlin.jvm.functions.Function1;

/* renamed from: X.OPz, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C50389OPz extends C0RQ implements Function1 {
    public static final C50389OPz A00 = new C50389OPz();

    public C50389OPz() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        KeyGenParameterSpec.Builder builder = (KeyGenParameterSpec.Builder) obj;
        C24750yX.A0G(builder, 0);
        builder.setAttestationChallenge(null);
        builder.setDigests("SHA-256");
        builder.setSignaturePaddings("PKCS1");
        return C0Es.A00;
    }
}
