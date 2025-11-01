package p000X;

import com.fbpay.w3c.security.SecurityProviderEphemeral;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class OQ3 extends C0RQ implements Function1 {
    public static final OQ3 A00 = new OQ3();

    public OQ3() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return Boolean.valueOf(AbstractC93754aD.A1S((AnonymousClass001.A07(obj) > (System.currentTimeMillis() - SecurityProviderEphemeral.A02) ? 1 : (AnonymousClass001.A07(obj) == (System.currentTimeMillis() - SecurityProviderEphemeral.A02) ? 0 : -1))));
    }
}
