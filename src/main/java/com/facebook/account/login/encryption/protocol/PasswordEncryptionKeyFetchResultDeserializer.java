package com.facebook.account.login.encryption.protocol;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class PasswordEncryptionKeyFetchResultDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public PasswordEncryptionKeyFetchResultDeserializer() {
        this.A00 = PasswordEncryptionKeyFetchResult.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (PasswordEncryptionKeyFetchResultDeserializer.class) {
            Map map = A00;
            try {
                if (map == null) {
                    A00 = AnonymousClass001.A0w();
                } else {
                    fbJsonFieldA0B = ECJ.A0B(str, map);
                    if (fbJsonFieldA0B == null) {
                    }
                }
                int iHashCode = str.hashCode();
                if (iHashCode == -1134673157) {
                    if (str.equals("key_id")) {
                        fbJsonFieldA0B = C18Q.A0A(PasswordEncryptionKeyFetchResult.class, "mKeyId");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else if (iHashCode != 1445999216) {
                    if (iHashCode == 1904812937 && str.equals(DevicePkeKeypairStoreImplKt.PUBLIC_KEY_JSON_KEY)) {
                        fbJsonFieldA0B = C18Q.A0A(PasswordEncryptionKeyFetchResult.class, "mPublicKey");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("seconds_to_live")) {
                        fbJsonFieldA0B = C18Q.A0A(PasswordEncryptionKeyFetchResult.class, "mSecondsToLive");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                }
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
        return fbJsonFieldA0B;
    }
}
