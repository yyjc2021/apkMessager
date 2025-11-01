package com.facebook.payments.shipping.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AbstractC44810L6p;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class SimpleMailingAddressDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public SimpleMailingAddressDeserializer() {
        this.A00 = SimpleMailingAddress.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:67:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (SimpleMailingAddressDeserializer.class) {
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
                    case -2053263135:
                        if (str.equals("postal_code")) {
                            fbJsonFieldA0B = C18Q.A0A(SimpleMailingAddress.class, "mPostalCode");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1565768458:
                        if (str.equals("region_name")) {
                            fbJsonFieldA0B = C18Q.A0A(SimpleMailingAddress.class, "mRegionName");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1430646092:
                        if (str.equals("building")) {
                            fbJsonFieldA0B = C18Q.A0A(SimpleMailingAddress.class, "mBuilding");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1249853396:
                        if (str.equals("is_default")) {
                            fbJsonFieldA0B = C18Q.A0A(SimpleMailingAddress.class, "mIsDefault");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1106393889:
                        if (str.equals("city_name")) {
                            fbJsonFieldA0B = C18Q.A0A(SimpleMailingAddress.class, "mCityName");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -891990013:
                        if (str.equals("street")) {
                            fbJsonFieldA0B = C18Q.A0A(SimpleMailingAddress.class, "mStreet");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3355:
                        if (AbstractC44810L6p.A1V(str)) {
                            fbJsonFieldA0B = C18Q.A0A(SimpleMailingAddress.class, "mId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3053931:
                        if (str.equals(ServerW3CShippingAddressConstants.CITY)) {
                            fbJsonFieldA0B = C18Q.A0A(SimpleMailingAddress.class, "mCity");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 102727412:
                        if (str.equals("label")) {
                            fbJsonFieldA0B = C18Q.A0A(SimpleMailingAddress.class, "mLabel");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 874544020:
                        if (str.equals("addressee")) {
                            fbJsonFieldA0B = C18Q.A0A(SimpleMailingAddress.class, "mAddressee");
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
