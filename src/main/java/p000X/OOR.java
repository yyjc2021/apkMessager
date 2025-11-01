package p000X;

import javax.crypto.Cipher;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public final class OOR extends C0RQ implements Function0 {
    public static final OOR A00 = new OOR();

    public OOR() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return Cipher.getInstance("RSA/ECB/PKCS1Padding");
    }
}
