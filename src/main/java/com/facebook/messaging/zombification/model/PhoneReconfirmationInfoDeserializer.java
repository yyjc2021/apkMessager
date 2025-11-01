package com.facebook.messaging.zombification.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes7.dex */
public class PhoneReconfirmationInfoDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public PhoneReconfirmationInfoDeserializer() {
        this.A00 = PhoneReconfirmationInfo.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001a. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (PhoneReconfirmationInfoDeserializer.class) {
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
                    case -117198548:
                        if (str.equals("is_messenger_only_deactivated_user")) {
                            fbJsonFieldA0B = C18Q.A0A(PhoneReconfirmationInfo.class, "isDeactivatedUser");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -50036744:
                        if (str.equals("matching_facebook_user_pic_square_json_string")) {
                            fbJsonFieldA0B = C18Q.A0A(PhoneReconfirmationInfo.class, "matchingFacebookUserPicSquare");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 446403810:
                        if (str.equals("viewer_user_id")) {
                            fbJsonFieldA0B = C18Q.A0A(PhoneReconfirmationInfo.class, "viewerUserId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 904829336:
                        if (str.equals("matching_facebook_user_id")) {
                            fbJsonFieldA0B = C18Q.A0A(PhoneReconfirmationInfo.class, "matchingFacebookUserId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1243551781:
                        if (str.equals("matching_facebook_user_display_name")) {
                            fbJsonFieldA0B = C18Q.A0A(PhoneReconfirmationInfo.class, "matchingFacebookUserDisplayName");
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
