package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.sharedalbum.notifications.MessengerSharedAlbumAdditionNotification;
import com.facebook.messaging.sharedalbum.notifications.MessengerSharedAlbumCreationNotification;
import com.facebook.messaging.sharedalbum.notifications.MessengerSharedAlbumDeletionNotification;
import com.facebook.messaging.sharedalbum.notifications.MessengerSharedAlbumNotification;
import com.facebook.messaging.sharedalbum.notifications.MessengerSharedAlbumReactionNotification;
import com.facebook.messaging.sharedalbum.notifications.MessengerSharedAlbumRemovalNotification;

/* loaded from: classes7.dex */
public final class G3S {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;

    public static final void A00(Context context, Intent intent, FbUserSession fbUserSession, MessengerSharedAlbumNotification messengerSharedAlbumNotification, G3S g3s, String str, int i) {
        C24750yX.A0G(fbUserSession, 0);
        FZy fZy = (FZy) C273418w.A0D(g3s.A03);
        C5V0 c5v0A00 = ((C100474md) C273418w.A0D(fZy.A02)).A00(context, fbUserSession, i);
        C1518078k.A04(c5v0A00, fZy.A03);
        boolean z = messengerSharedAlbumNotification instanceof MessengerSharedAlbumRemovalNotification;
        c5v0A00.A0K(z ? ((MessengerSharedAlbumRemovalNotification) messengerSharedAlbumNotification).A03 : messengerSharedAlbumNotification instanceof MessengerSharedAlbumReactionNotification ? ((MessengerSharedAlbumReactionNotification) messengerSharedAlbumNotification).A03 : messengerSharedAlbumNotification instanceof MessengerSharedAlbumDeletionNotification ? ((MessengerSharedAlbumDeletionNotification) messengerSharedAlbumNotification).A03 : messengerSharedAlbumNotification instanceof MessengerSharedAlbumCreationNotification ? ((MessengerSharedAlbumCreationNotification) messengerSharedAlbumNotification).A03 : ((MessengerSharedAlbumAdditionNotification) messengerSharedAlbumNotification).A03);
        c5v0A00.A0J(z ? ((MessengerSharedAlbumRemovalNotification) messengerSharedAlbumNotification).A02 : messengerSharedAlbumNotification instanceof MessengerSharedAlbumReactionNotification ? ((MessengerSharedAlbumReactionNotification) messengerSharedAlbumNotification).A02 : messengerSharedAlbumNotification instanceof MessengerSharedAlbumDeletionNotification ? ((MessengerSharedAlbumDeletionNotification) messengerSharedAlbumNotification).A02 : messengerSharedAlbumNotification instanceof MessengerSharedAlbumCreationNotification ? ((MessengerSharedAlbumCreationNotification) messengerSharedAlbumNotification).A02 : ((MessengerSharedAlbumAdditionNotification) messengerSharedAlbumNotification).A02);
        c5v0A00.A07(2);
        c5v0A00.A08(((C78773lK) C273418w.A0D(fZy.A03)).A01());
        c5v0A00.A0M(true);
        c5v0A00.A09(C273418w.A00(fZy.A01));
        c5v0A00.A0g = true;
        c5v0A00.A0A(((C126775xz) C273418w.A0D(g3s.A01)).A0B(intent, messengerSharedAlbumNotification, str, i));
        ((C1518078k) c5v0A00).A03 = 1;
        ECI.A1D(c5v0A00, ECH.A0P(g3s.A02), messengerSharedAlbumNotification, str, i);
    }
}
