package p000X;

import java.security.KeyStore;
import java.security.KeyStoreException;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public final class OOP extends C0RQ implements Function0 {
    public static final OOP A00 = new OOP();

    public OOP() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() throws KeyStoreException {
        KeyStore keyStore = AbstractC48603NBv.A01;
        if (keyStore == null) {
            C24750yX.A0O("keyStore");
            throw C0RU.createAndThrow();
        }
        keyStore.deleteEntry("ecp-40bbaf72-50a8-11ec-bf63-0242ac130002");
        return C0Es.A00;
    }
}
