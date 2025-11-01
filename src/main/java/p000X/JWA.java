package p000X;

import android.content.Context;
import com.facebook.messaging.montage.composer.inspiration.appswitch.MessengerInspirationAppSwitchDialog$showDialog$2;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryCreationLoggerData;

/* loaded from: classes8.dex */
public final class JWA {
    public final C273418w A01 = C273318u.A00(68401);
    public final C273418w A00 = C273318u.A00(115644);

    public final Object A00(Context context, EnumC39768Iub enumC39768Iub, C6HV c6hv, MessengerStoryCreationLoggerData messengerStoryCreationLoggerData, InterfaceC09350Kg interfaceC09350Kg) {
        Integer numA0k;
        EnumC39768Iub enumC39768Iub2 = EnumC39768Iub.A02;
        int i = enumC39768Iub == enumC39768Iub2 ? 2132027573 : 2132027571;
        int iOrdinal = enumC39768Iub.ordinal();
        if (iOrdinal != 1) {
            numA0k = AbstractC22352AkD.A0k(iOrdinal != 2 ? 2132027556 : 2132027555);
        } else {
            numA0k = null;
        }
        return AbstractC42681u7.A00(interfaceC09350Kg, AbstractC43031uk.A00(), new MessengerInspirationAppSwitchDialog$showDialog$2(context, enumC39768Iub, EnumC39798Iv5.A04, this, c6hv, messengerStoryCreationLoggerData, numA0k, null, i, enumC39768Iub == enumC39768Iub2 ? 2132027572 : 2132027557, 2132027570));
    }
}
