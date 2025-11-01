package p000X;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.events.notifications.EventReminderNotification;
import com.facebook.messaging.events.plugins.reminder.notificationhandler.EventReminderNotificationHandler;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.NotesNotification;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.messaging.notify.util.intent.NoteNotificationMuteBroadcastReceiver;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.presence.note.plugins.notesnotif.notificationhandler.NotesNotificationHandlerImplementation;
import java.io.IOException;
import java.util.Random;

/* loaded from: classes7.dex */
public final class GoK implements InterfaceC44449Kwr {

    /* renamed from: $t */
    public final int f1890$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public GoK(int i, Object obj, Object obj2, Object obj3) {
        this.f1890$t = i;
        this.A01 = obj;
        this.A02 = obj3;
        this.A00 = obj2;
    }

    private final void A00(Bitmap bitmap) {
        if (bitmap != null) {
            ((C1518078k) this.A01).A0D(bitmap);
        }
        AnonymousClass531 anonymousClass531A0P = ECH.A0P(((EventReminderNotificationHandler) this.A02).A06);
        Notification notificationA04 = ECG.A04((C1518078k) this.A01);
        EventReminderNotification eventReminderNotification = (EventReminderNotification) this.A00;
        anonymousClass531A0P.A08(notificationA04, eventReminderNotification, null, 10034);
        eventReminderNotification.A06 = true;
        ((MessagingNotification) eventReminderNotification).A00 = true;
    }

    private final void A01(Bitmap bitmap) throws IOException {
        PendingIntent pendingIntentA02;
        NotesNotification notesNotification = (NotesNotification) this.A00;
        String str = notesNotification.A01;
        ThreadKey threadKey = notesNotification.A00;
        String str2 = notesNotification.A02;
        String str3 = notesNotification.A03;
        int iHashCode = str2.hashCode();
        NotesNotificationHandlerImplementation notesNotificationHandlerImplementation = (NotesNotificationHandlerImplementation) this.A02;
        String string = threadKey.toString();
        Intent intentA07 = ((C122035or) C273418w.A0D(notesNotificationHandlerImplementation.A03)).A07(str2);
        intentA07.setFlags(67108864);
        intentA07.putExtra("from_notification", true);
        intentA07.putExtra("trigger", "notification");
        intentA07.putExtra("note_id", str3);
        PendingIntent pendingIntentA0B = ((C126775xz) C273318u.A05(notesNotificationHandlerImplementation.A00, 100516)).A0B(intentA07, notesNotification, string, 10152);
        Context context = notesNotificationHandlerImplementation.A00;
        C1284963o c1284963o = (C1284963o) C273318u.A05(context, 82161);
        C24750yX.A0G(context, 0);
        C126765xy c126765xy = (C126765xy) C273418w.A0D(c1284963o.A01);
        Intent intentA0E = C18N.A0E(context, NoteNotificationMuteBroadcastReceiver.class);
        intentA0E.setAction("com.facebook.messaging.notify.util.intent.MESSENGER_NOTIFICATION_NOTE_MUTE");
        intentA0E.putExtra("notification_id", iHashCode);
        intentA0E.putExtra("thread_key", threadKey);
        intentA0E.putExtra("notification_type", EnumC83273tb.A1o);
        try {
            pendingIntentA02 = ECI.A0d(context, intentA0E).A02(context, ((Random) C273418w.A0D(c126765xy.A05)).nextInt(), 268435456);
        } catch (SecurityException e) {
            C18960nH.A0Q(AbstractC93724aA.A00(789), e, "buildPendingIntentForNoteMuteAction fail");
            pendingIntentA02 = null;
        }
        C125735vu c125735vuA01 = new C125725vt(pendingIntentA02, context.getString(2132028953), C01892.orca_ic_mute_action).A01();
        C100474md c100474md = (C100474md) C273318u.A05(context, 67056);
        FbUserSession fbUserSession = notesNotificationHandlerImplementation.A01;
        C5V0 c5v0A02 = c100474md.A02(context, fbUserSession, notesNotification, 10152);
        ((C1518078k) c5v0A02).A01 = ECI.A00(context, R.attr._name_removed__res_0x7f040a24);
        c5v0A02.A09(C273418w.A00(notesNotificationHandlerImplementation.A02));
        c5v0A02.A0g = true;
        c5v0A02.A0K(notesNotification.A04);
        c5v0A02.A0J(str);
        c5v0A02.A0A(pendingIntentA0B);
        c5v0A02.A0G(c125735vuA01);
        c5v0A02.A0L(str);
        c5v0A02.A0M(true);
        if (bitmap != null) {
            c5v0A02.A0D(bitmap);
        }
        ((C126535xZ) C273418w.A0D(notesNotificationHandlerImplementation.A04)).A00(c5v0A02, fbUserSession, threadKey, new C4MI(), null);
        ((AnonymousClass531) C273318u.A05(context, 67054)).A08(ECG.A04(c5v0A02), (MessagingNotification) this.A01, "NOTE_UPDATE", iHashCode);
        C5JQ.A00(fbUserSession, notesNotificationHandlerImplementation.A06, notesNotification);
    }

    @Override // p000X.InterfaceC44449Kwr
    public void Bru() throws IOException {
        if (this.f1890$t != 0) {
            A01(null);
        } else {
            A00(null);
        }
    }

    @Override // p000X.InterfaceC44449Kwr
    public void Bw2(C2D2 c2d2) {
        try {
            if (this.f1890$t != 0) {
                C24750yX.A0G(c2d2, 0);
                A01(c2d2.A09() instanceof C2D5 ? ECJ.A05(c2d2) : null);
            } else {
                C24750yX.A0G(c2d2, 0);
                C4LQ c4lq = (C4LQ) c2d2.A09();
                A00(c4lq instanceof C2D5 ? ((C2D5) c4lq).A04 : null);
            }
        } finally {
            c2d2.close();
        }
    }
}
