package com.facebook.privacy.audience.uafprivacyoption;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class UAFPrivacyRowInputDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public UAFPrivacyRowInputDeserializer() {
        this.A00 = UAFPrivacyRowInput.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001a. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (UAFPrivacyRowInputDeserializer.class) {
            Map map = A00;
            try {
                if (map == null) {
                    A00 = AnonymousClass001.A0w();
                } else {
                    fbJsonFieldA0B = ECJ.A0B(str, map);
                    if (fbJsonFieldA0B == null) {
                    }
                }
                switch (str.hashCode()) {
                    case -2129633972:
                        if (str.equals("tagExpansionState")) {
                            fbJsonFieldA0B = C18Q.A0A(UAFPrivacyRowInput.class, "tagExpansionState");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -2077235703:
                        if (str.equals("privacyTargeting")) {
                            fbJsonFieldA0B = C18Q.A0A(UAFPrivacyRowInput.class, "privacyTargeting");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1827510208:
                        if (str.equals("baseState")) {
                            fbJsonFieldA0B = C18Q.A0A(UAFPrivacyRowInput.class, "baseState");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3079692:
                        if (str.equals("deny")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0E(UAFPrivacyRowInput.class.getDeclaredField("deny"), String.class);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 92906313:
                        if (str.equals("allow")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0E(UAFPrivacyRowInput.class.getDeclaredField("allow"), String.class);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    default:
                        fbJsonFieldA0B = null;
                        break;
                }
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
        return fbJsonFieldA0B;
    }
}
