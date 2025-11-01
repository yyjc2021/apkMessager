package com.facebook.account.login.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class DeviceEmailSoftMatchDataDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public DeviceEmailSoftMatchDataDeserializer() {
        this.A00 = DeviceEmailSoftMatchData.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001a. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (DeviceEmailSoftMatchDataDeserializer.class) {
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
                    case -1833554286:
                        if (str.equals("account_profile_pic_url")) {
                            fbJsonFieldA0B = C18Q.A0A(DeviceEmailSoftMatchData.class, "profilePicUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1091239261:
                        if (str.equals("account_name")) {
                            fbJsonFieldA0B = C18Q.A0A(DeviceEmailSoftMatchData.class, "accountName");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1223830540:
                        if (str.equals("account_first_name")) {
                            fbJsonFieldA0B = C18Q.A0A(DeviceEmailSoftMatchData.class, "accountFirstName");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1870308712:
                        if (str.equals("matched_cp")) {
                            fbJsonFieldA0B = C18Q.A0A(DeviceEmailSoftMatchData.class, "matchedDeviceEmail");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2059298962:
                        if (str.equals("test_group")) {
                            fbJsonFieldA0B = C18Q.A0A(DeviceEmailSoftMatchData.class, "designTestGroup");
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
