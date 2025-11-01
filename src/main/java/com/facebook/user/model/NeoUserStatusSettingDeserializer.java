package com.facebook.user.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;

/* loaded from: classes5.dex */
public class NeoUserStatusSettingDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public NeoUserStatusSettingDeserializer() {
        this.A00 = NeoUserStatusSetting.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0A;
        synchronized (NeoUserStatusSettingDeserializer.class) {
            Map map = A00;
            try {
                if (map != null) {
                    fbJsonFieldA0A = (FbJsonField) map.get(str);
                    if (fbJsonFieldA0A == null) {
                    }
                    return fbJsonFieldA0A;
                }
                A00 = AnonymousClass001.A0w();
                int iHashCode = str.hashCode();
                if (iHashCode == -668327396) {
                    if (str.equals("expirationTime")) {
                        fbJsonFieldA0A = C18Q.A0A(NeoUserStatusSetting.class, "expirationTime");
                        A00.put(str, fbJsonFieldA0A);
                    }
                    return null;
                }
                if (iHashCode == -295931082) {
                    if (str.equals("updateTime")) {
                        fbJsonFieldA0A = C18Q.A0A(NeoUserStatusSetting.class, "updateTime");
                        A00.put(str, fbJsonFieldA0A);
                    }
                    return null;
                }
                if (iHashCode == 2025013253 && str.equals("neoUserStatusTag")) {
                    fbJsonFieldA0A = C18Q.A0A(NeoUserStatusSetting.class, "neoUserStatusTag");
                    A00.put(str, fbJsonFieldA0A);
                }
                return null;
                return fbJsonFieldA0A;
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
    }
}
