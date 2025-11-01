package com.facebook.payments.p2p.model.verification;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class UserInputDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public UserInputDeserializer() {
        this.A00 = UserInput.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:58:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (UserInputDeserializer.class) {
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
                    case -1289134018:
                        if (str.equals("ssn_last_four")) {
                            fbJsonFieldA0B = C18Q.A0A(UserInput.class, "mSsnLastFour");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -573504136:
                        if (str.equals("dob_month")) {
                            fbJsonFieldA0B = C18Q.A0A(UserInput.class, "mDobMonth");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -160985414:
                        if (str.equals("first_name")) {
                            fbJsonFieldA0B = C18Q.A0A(UserInput.class, "mFirstName");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -32520092:
                        if (str.equals("card_first_six")) {
                            fbJsonFieldA0B = C18Q.A0A(UserInput.class, "mCardFirstSix");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 813131333:
                        if (str.equals("dob_year")) {
                            fbJsonFieldA0B = C18Q.A0A(UserInput.class, "mDobYear");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1827325076:
                        if (str.equals("dob_day")) {
                            fbJsonFieldA0B = C18Q.A0A(UserInput.class, "mDobDay");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2013122196:
                        if (str.equals("last_name")) {
                            fbJsonFieldA0B = C18Q.A0A(UserInput.class, "mLastName");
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
