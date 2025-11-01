package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedalbum.notifications.MessengerSharedAlbumAdditionNotification;
import com.facebook.messaging.sharedalbum.notifications.MessengerSharedAlbumCreationNotification;
import com.facebook.messaging.sharedalbum.notifications.MessengerSharedAlbumDeletionNotification;
import com.facebook.messaging.sharedalbum.notifications.MessengerSharedAlbumNotification;
import com.facebook.messaging.sharedalbum.notifications.MessengerSharedAlbumReactionNotification;
import com.facebook.messaging.sharedalbum.notifications.MessengerSharedAlbumRemovalNotification;
import com.facebook.push.constants.PushProperty;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gox */
/* loaded from: classes7.dex */
public final class C35264Gox implements InterfaceC162447ik {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC162447ik
    public void CjK(FbUserSession fbUserSession, PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        String str;
        MessengerSharedAlbumCreationNotification messengerSharedAlbumCreationNotification;
        C24750yX.A0G(abstractC38141kx, 0);
        C24750yX.A0G(pushProperty, 1);
        C24750yX.A0G(fbUserSession, 2);
        AbstractC38141kx abstractC38141kxA0h = ECI.A0h(this.A01, abstractC38141kx);
        C273418w.A0G(this.A01);
        String strA0r = AbstractC93754aD.A0r(abstractC38141kx, "title");
        String strA0w = ECH.A0w(this.A01, abstractC38141kx);
        String str2 = pushProperty.A0D;
        ThreadKey threadKeyA0N = abstractC38141kxA0h != null ? ECI.A0N(fbUserSession, this.A01.A00, abstractC38141kxA0h) : null;
        if (C273418w.A0D(this.A02) == C02P.A0Q && strA0r != null && strA0r.length() != 0 && strA0w != null && strA0w.length() != 0 && threadKeyA0N != null && str2 != null && str2.length() != 0) {
            Locale locale = Locale.US;
            C24750yX.A0D(locale);
            String upperCase = str2.toUpperCase(locale);
            C24750yX.A0C(upperCase);
            int iOrdinal = EnumC83273tb.A00(upperCase).ordinal();
            if (iOrdinal == 224) {
                MessengerSharedAlbumCreationNotification messengerSharedAlbumCreationNotification2 = new MessengerSharedAlbumCreationNotification(EnumC83273tb.A2w, pushProperty);
                MessengerSharedAlbumNotification.A01(threadKeyA0N, messengerSharedAlbumCreationNotification2, pushProperty);
                messengerSharedAlbumCreationNotification2.A03 = strA0r;
                messengerSharedAlbumCreationNotification2.A02 = strA0w;
                messengerSharedAlbumCreationNotification2.A00 = threadKeyA0N;
                messengerSharedAlbumCreationNotification2.A01 = pushProperty;
                messengerSharedAlbumCreationNotification2.A04 = false;
                messengerSharedAlbumCreationNotification = messengerSharedAlbumCreationNotification2;
            } else if (iOrdinal == 225) {
                MessengerSharedAlbumAdditionNotification messengerSharedAlbumAdditionNotification = new MessengerSharedAlbumAdditionNotification(EnumC83273tb.A2v, pushProperty);
                MessengerSharedAlbumNotification.A01(threadKeyA0N, messengerSharedAlbumAdditionNotification, pushProperty);
                messengerSharedAlbumAdditionNotification.A03 = strA0r;
                messengerSharedAlbumAdditionNotification.A02 = strA0w;
                messengerSharedAlbumAdditionNotification.A00 = threadKeyA0N;
                messengerSharedAlbumAdditionNotification.A01 = pushProperty;
                messengerSharedAlbumAdditionNotification.A04 = false;
                messengerSharedAlbumCreationNotification = messengerSharedAlbumAdditionNotification;
            } else if (iOrdinal == 226) {
                MessengerSharedAlbumDeletionNotification messengerSharedAlbumDeletionNotification = new MessengerSharedAlbumDeletionNotification(EnumC83273tb.A2x, pushProperty);
                MessengerSharedAlbumNotification.A01(threadKeyA0N, messengerSharedAlbumDeletionNotification, pushProperty);
                messengerSharedAlbumDeletionNotification.A03 = strA0r;
                messengerSharedAlbumDeletionNotification.A02 = strA0w;
                messengerSharedAlbumDeletionNotification.A00 = threadKeyA0N;
                messengerSharedAlbumDeletionNotification.A01 = pushProperty;
                messengerSharedAlbumDeletionNotification.A04 = false;
                messengerSharedAlbumCreationNotification = messengerSharedAlbumDeletionNotification;
            } else if (iOrdinal == 227) {
                MessengerSharedAlbumRemovalNotification messengerSharedAlbumRemovalNotification = new MessengerSharedAlbumRemovalNotification(EnumC83273tb.A2z, pushProperty);
                MessengerSharedAlbumNotification.A01(threadKeyA0N, messengerSharedAlbumRemovalNotification, pushProperty);
                messengerSharedAlbumRemovalNotification.A03 = strA0r;
                messengerSharedAlbumRemovalNotification.A02 = strA0w;
                messengerSharedAlbumRemovalNotification.A00 = threadKeyA0N;
                messengerSharedAlbumRemovalNotification.A01 = pushProperty;
                messengerSharedAlbumRemovalNotification.A04 = false;
                messengerSharedAlbumCreationNotification = messengerSharedAlbumRemovalNotification;
            } else if (iOrdinal != 228) {
                str = "processNotificationData received invalid notification type";
            } else {
                MessengerSharedAlbumReactionNotification messengerSharedAlbumReactionNotification = new MessengerSharedAlbumReactionNotification(EnumC83273tb.A2y, pushProperty);
                MessengerSharedAlbumNotification.A01(threadKeyA0N, messengerSharedAlbumReactionNotification, pushProperty);
                messengerSharedAlbumReactionNotification.A03 = strA0r;
                messengerSharedAlbumReactionNotification.A02 = strA0w;
                messengerSharedAlbumReactionNotification.A00 = threadKeyA0N;
                messengerSharedAlbumReactionNotification.A01 = pushProperty;
                messengerSharedAlbumReactionNotification.A04 = false;
                messengerSharedAlbumCreationNotification = messengerSharedAlbumReactionNotification;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ECJ.A15(this.A00, messengerSharedAlbumCreationNotification);
            return;
        }
        str = "processNotificationData received invalid payload";
        C18960nH.A0E("MessengerSharedAlbumNotificationDataProcessor", str);
    }
}
