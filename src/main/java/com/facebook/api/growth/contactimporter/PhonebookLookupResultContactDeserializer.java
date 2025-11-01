package com.facebook.api.growth.contactimporter;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class PhonebookLookupResultContactDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public PhonebookLookupResultContactDeserializer() {
        this.A00 = PhonebookLookupResultContact.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (PhonebookLookupResultContactDeserializer.class) {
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
                            fbJsonFieldA0B = C18Q.A0A(PhonebookLookupResultContact.class, "ordinal");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -802244781:
                        if (str.equals("is_friend")) {
                            fbJsonFieldA0B = C18Q.A0A(PhonebookLookupResultContact.class, "isFriend");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 115792:
                        if (str.equals("uid")) {
                            fbJsonFieldA0B = C18Q.A0A(PhonebookLookupResultContact.class, "userId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3049826:
                        if (str.equals("cell")) {
                            fbJsonFieldA0B = C18Q.A0A(PhonebookLookupResultContact.class, "phone");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3373707:
                        if (str.equals("name")) {
                            fbJsonFieldA0B = C18Q.A0A(PhonebookLookupResultContact.class, "name");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 96619420:
                        if (str.equals("email")) {
                            fbJsonFieldA0B = C18Q.A0A(PhonebookLookupResultContact.class, "email");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 993548233:
                        if (str.equals("record_id")) {
                            fbJsonFieldA0B = C18Q.A0A(PhonebookLookupResultContact.class, "recordId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1003689066:
                        if (str.equals("mutual_friends")) {
                            fbJsonFieldA0B = C18Q.A0A(PhonebookLookupResultContact.class, "mutualFriends");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1182884599:
                        if (str.equals("pic_square_with_logo")) {
                            fbJsonFieldA0B = C18Q.A0A(PhonebookLookupResultContact.class, "profilePic");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1750948275:
                        if (str.equals("native_name")) {
                            fbJsonFieldA0B = C18Q.A0A(PhonebookLookupResultContact.class, "nativeName");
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
