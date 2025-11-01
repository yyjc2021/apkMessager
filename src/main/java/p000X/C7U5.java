package p000X;

import com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.InstantGameInfoProperties;
import com.facebook.messaging.model.messages.Message;

/* renamed from: X.7U5, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7U5 {
    public static final boolean A00(Message message) {
        GenericAdminMessageInfo genericAdminMessageInfo = message.A0D;
        InstantGameInfoProperties instantGameInfoProperties = null;
        if (genericAdminMessageInfo != null) {
            GenericAdminMessageExtensibleData genericAdminMessageExtensibleData = genericAdminMessageInfo.A03;
            if (genericAdminMessageExtensibleData == null) {
                genericAdminMessageExtensibleData = null;
            }
            InstantGameInfoProperties instantGameInfoProperties2 = (InstantGameInfoProperties) genericAdminMessageExtensibleData;
            if (instantGameInfoProperties2 != null) {
                instantGameInfoProperties = instantGameInfoProperties2;
            }
        }
        return instantGameInfoProperties != null && C0RG.A0C == C7U6.A00(instantGameInfoProperties.A0B);
    }
}
