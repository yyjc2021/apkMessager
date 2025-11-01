package com.facebook.payments.p2p.service.model.cards;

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
public class AddPaymentCardResultDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public AddPaymentCardResultDeserializer() {
        this.A00 = AddPaymentCardResult.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (AddPaymentCardResultDeserializer.class) {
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
                    case -1485040125:
                        if (str.equals("credential_id")) {
                            fbJsonFieldA0B = C18Q.A0A(AddPaymentCardResult.class, "credentialId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -586134719:
                        if (str.equals("is_money_transfer_enabled")) {
                            fbJsonFieldA0B = C18Q.A0A(AddPaymentCardResult.class, "isMoneyTransferEnabled");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -537177092:
                        if (str.equals("follow_up_action_url")) {
                            fbJsonFieldA0B = C18Q.A0A(AddPaymentCardResult.class, "followUpActionUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 224278439:
                        if (str.equals("follow_up_action_button_text")) {
                            fbJsonFieldA0B = C18Q.A0A(AddPaymentCardResult.class, "followUpActionButtonText");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 527337536:
                        if (str.equals("follow_up_action_text")) {
                            fbJsonFieldA0B = C18Q.A0A(AddPaymentCardResult.class, "followUpActionText");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 527356493:
                        if (str.equals("follow_up_action_type")) {
                            fbJsonFieldA0B = C18Q.A0A(AddPaymentCardResult.class, "followUpActionType");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1104821785:
                        if (str.equals("authentication_tickets_ids")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0E(AddPaymentCardResult.class.getDeclaredField("authTicketsWithPttKidFilteringIds"), String.class);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1466858642:
                        if (str.equals("encoded_credential_id")) {
                            fbJsonFieldA0B = C18Q.A0A(AddPaymentCardResult.class, "encodedCredentialId");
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
