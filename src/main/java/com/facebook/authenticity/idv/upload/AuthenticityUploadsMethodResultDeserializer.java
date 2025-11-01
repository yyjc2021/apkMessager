package com.facebook.authenticity.idv.upload;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class AuthenticityUploadsMethodResultDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public AuthenticityUploadsMethodResultDeserializer() {
        this.A00 = AuthenticityUploadsMethodResult.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001a. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (AuthenticityUploadsMethodResultDeserializer.class) {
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
                    case -1867169789:
                        if (str.equals("success")) {
                            fbJsonFieldA0B = C18Q.A0A(AuthenticityUploadsMethodResult.class, "success");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 877156658:
                        if (str.equals("ap_submission_ent_id")) {
                            fbJsonFieldA0B = C18Q.A0A(AuthenticityUploadsMethodResult.class, "apSubmissionEntId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1302438463:
                        if (str.equals("ap_submission_ent_creation_error")) {
                            fbJsonFieldA0B = C18Q.A0A(AuthenticityUploadsMethodResult.class, "apSubmissionEntCreationError");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1718335302:
                        if (str.equals("file_handle1")) {
                            fbJsonFieldA0B = C18Q.A0A(AuthenticityUploadsMethodResult.class, "entId1");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1718335303:
                        if (str.equals("file_handle2")) {
                            fbJsonFieldA0B = C18Q.A0A(AuthenticityUploadsMethodResult.class, "entId2");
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
