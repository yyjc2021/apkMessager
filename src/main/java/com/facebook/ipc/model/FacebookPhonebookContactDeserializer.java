package com.facebook.ipc.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class FacebookPhonebookContactDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public FacebookPhonebookContactDeserializer() {
        this.A00 = FacebookPhonebookContact.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (FacebookPhonebookContactDeserializer.class) {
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
                    case -1206994319:
                        if (str.equals("ordinal")) {
                            fbJsonFieldA0B = C18Q.A0A(FacebookPhonebookContact.class, "ordinal");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -802244781:
                        if (str.equals("is_friend")) {
                            fbJsonFieldA0B = C18Q.A0A(FacebookPhonebookContact.class, "isFriend");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 115792:
                        if (str.equals("uid")) {
                            fbJsonFieldA0B = C18Q.A0A(FacebookPhonebookContact.class, "userId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3049826:
                        if (str.equals("cell")) {
                            fbJsonFieldA0B = C18Q.A0A(FacebookPhonebookContact.class, "phone");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3373707:
                        if (str.equals("name")) {
                            fbJsonFieldA0B = C18Q.A0A(FacebookPhonebookContact.class, "name");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 96619420:
                        if (str.equals("email")) {
                            fbJsonFieldA0B = C18Q.A0A(FacebookPhonebookContact.class, "email");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 993548233:
                        if (str.equals("record_id")) {
                            fbJsonFieldA0B = C18Q.A0A(FacebookPhonebookContact.class, "recordId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1750948275:
                        if (str.equals("native_name")) {
                            fbJsonFieldA0B = C18Q.A0A(FacebookPhonebookContact.class, "nativeName");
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
