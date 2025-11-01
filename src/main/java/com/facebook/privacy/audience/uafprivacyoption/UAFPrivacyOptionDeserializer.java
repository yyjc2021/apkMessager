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
import p000X.MGU;

/* loaded from: classes11.dex */
public class UAFPrivacyOptionDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public UAFPrivacyOptionDeserializer() {
        this.A00 = UAFPrivacyOption.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (UAFPrivacyOptionDeserializer.class) {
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
                    case -1948576579:
                        if (str.equals("includedMembers")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0E(UAFPrivacyOption.class.getDeclaredField("includedMembers"), UAFPrivacyAudienceMember.class);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1526145895:
                        if (str.equals("tagExpansionOptions")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0E(UAFPrivacyOption.class.getDeclaredField("tagExpansionOptions"), MGU.class);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1410965406:
                        if (str.equals("iconImage")) {
                            fbJsonFieldA0B = C18Q.A0A(UAFPrivacyOption.class, "iconImage");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1105867239:
                        if (str.equals("explanation")) {
                            fbJsonFieldA0B = C18Q.A0A(UAFPrivacyOption.class, "explanation");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -894544520:
                        if (str.equals("isPrimary")) {
                            fbJsonFieldA0B = C18Q.A0A(UAFPrivacyOption.class, "isPrimary");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -149468177:
                        if (str.equals("excludedMembers")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0E(UAFPrivacyOption.class.getDeclaredField("excludedMembers"), UAFPrivacyAudienceMember.class);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3355:
                        if (str.equals("id")) {
                            fbJsonFieldA0B = C18Q.A0A(UAFPrivacyOption.class, "id");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3373707:
                        if (str.equals("name")) {
                            fbJsonFieldA0B = C18Q.A0A(UAFPrivacyOption.class, "name");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3575610:
                        if (str.equals("type")) {
                            fbJsonFieldA0B = C18Q.A0A(UAFPrivacyOption.class, "type");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 42040456:
                        if (str.equals("isMostRecent")) {
                            fbJsonFieldA0B = C18Q.A0A(UAFPrivacyOption.class, "isMostRecent");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 90685022:
                        if (str.equals("currentTagExpansion")) {
                            fbJsonFieldA0B = C18Q.A0A(UAFPrivacyOption.class, "currentTagExpansion");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 102727412:
                        if (str.equals("label")) {
                            fbJsonFieldA0B = C18Q.A0A(UAFPrivacyOption.class, "label");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 177955080:
                        if (str.equals("infoType")) {
                            fbJsonFieldA0B = C18Q.A0A(UAFPrivacyOption.class, "infoType");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 398301669:
                        if (str.equals("isSelected")) {
                            fbJsonFieldA0B = C18Q.A0A(UAFPrivacyOption.class, "isSelected");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 726886693:
                        if (str.equals("privacyPostParam")) {
                            fbJsonFieldA0B = C18Q.A0A(UAFPrivacyOption.class, "privacyPostParam");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 985849673:
                        if (str.equals("descriptionText")) {
                            fbJsonFieldA0B = C18Q.A0A(UAFPrivacyOption.class, "descriptionText");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1048456938:
                        if (str.equals("savedCustomPrivacyType")) {
                            fbJsonFieldA0B = C18Q.A0A(UAFPrivacyOption.class, "savedCustomPrivacyType");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1090930104:
                        if (str.equals("privacyRowInput")) {
                            fbJsonFieldA0B = C18Q.A0A(UAFPrivacyOption.class, "privacyRowInput");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1246604411:
                        if (str.equals("legacyGraphApiPrivacyJson")) {
                            fbJsonFieldA0B = C18Q.A0A(UAFPrivacyOption.class, "legacyGraphApiPrivacyJson");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2052503004:
                        if (str.equals("isEarlyAccessOn")) {
                            fbJsonFieldA0B = C18Q.A0A(UAFPrivacyOption.class, "isEarlyAccessOn");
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
