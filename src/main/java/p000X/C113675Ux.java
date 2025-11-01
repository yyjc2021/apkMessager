package p000X;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.chatheads.service.ChatHeadService;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.google.common.base.Preconditions;

/* renamed from: X.5Ux */
/* loaded from: classes4.dex */
public final class C113675Ux {
    public int A00;
    public boolean A01;
    public final Service A02;
    public final Context A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C0M4 A07;

    public C113675Ux(Context context) {
        this.A03 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A07 = new C271918d(98463);
        this.A06 = new C271918d(163896);
        Context contextA00 = AnonymousClass039.A00(context, Service.class);
        if (contextA00 == null) {
            Preconditions.checkNotNull(contextA00);
            throw C0RU.createAndThrow();
        }
        this.A02 = (Service) contextA00;
        this.A05 = new C271918d(context, 67056);
        this.A04 = new C271918d(context, 98777);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A00(Notification notification, Service service) {
        int i;
        Context context = this.A03;
        if (AbstractC08530Ft.A00(context, "android.permission.FOREGROUND_SERVICE_MICROPHONE") == 0) {
            i = AbstractC08530Ft.A00(context, "android.permission.RECORD_AUDIO") != 0 ? Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING : 1073741952;
        }
        if (AbstractC08530Ft.A00(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
            i |= 8;
        }
        try {
            service.startForeground(20001, notification, i);
        } catch (SecurityException e) {
            if (!C18N.A1X(C1CO.A09(this.A04), 36322469703076754L)) {
                throw e;
            }
            C18960nH.A0H("ChatHeadTrayNotificationManager", "while in use FGS type requested but failed to start service. Falling back to safe FGS type.", e);
            service.startForeground(20001, notification, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
        }
    }

    public void A01() {
        Service service = this.A02;
        if (service != null) {
            AbstractC07770Ce.A05(service);
        }
        this.A00 = -1;
    }

    public void A02(FbUserSession fbUserSession, int i) {
        String quantityString;
        String str;
        Service service = this.A02;
        Context context = this.A03;
        String string = context.getResources().getString(2132029662);
        C0M4 c0m4 = this.A04;
        c0m4.get();
        C24750yX.A0G(fbUserSession, 0);
        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343243722991375L);
        if (i == 0) {
            quantityString = zAc4 ? null : context.getResources().getString(2132029663);
            str = "com.facebook.orca.chatheads.ACTION_OPEN_DIVE_HEAD";
        } else {
            quantityString = zAc4 ? null : context.getResources().getQuantityString(R.plurals._name_removed__res_0x7f12001d, i, Integer.valueOf(i));
            str = "com.facebook.orca.chatheads.ACTION_OPEN_TOP_CHAT_HEAD";
        }
        Intent intent = new Intent(str, null, service, ChatHeadService.class);
        C072409y c072409y = new C072409y();
        c072409y.A0D(intent, service.getClassLoader());
        PendingIntent pendingIntentA03 = c072409y.A03(service, 0, 0);
        this.A00 = 20001;
        Context context2 = service;
        c0m4.get();
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342165478917163924L)) {
            context2 = context;
        }
        this.A07.get();
        C5V0 c5v0A00 = ((C100474md) this.A05.get()).A00(context2, fbUserSession, this.A00);
        c5v0A00.A08(C01892.orca_notification_icon_chathead);
        c5v0A00.A0K(string);
        ((C1518078k) c5v0A00).A03 = -2;
        c5v0A00.A0A(pendingIntentA03);
        c5v0A00.A0R = "service";
        c5v0A00.A0e = true;
        c5v0A00.A09(0L);
        c0m4.get();
        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343243722860301L)) {
            c5v0A00.A0h = true;
            c5v0A00.A0N(true);
        }
        if (!zAc4) {
            c5v0A00.A0J(quantityString);
        }
        Notification notificationA06 = c5v0A00.A06();
        ((C5VG) this.A06.get()).A00(notificationA06, "chat_head");
        if (Build.VERSION.SDK_INT < 34) {
            AbstractC07770Ce.A04(notificationA06, service, 20001);
            return;
        }
        if (this.A01) {
            if (C18N.A1X(C1CO.A09(c0m4), 2342165478916508559L) || C18N.A1X(C1CO.A09(c0m4), 36322469702880144L)) {
                A00(notificationA06, service);
                return;
            }
            C18960nH.A0F("ChatHeadTrayNotificationManager", "while in use FGS type requested but not added");
        }
        try {
            service.startForeground(20001, notificationA06, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
        } catch (ForegroundServiceStartNotAllowedException e) {
            if (!C18N.A1X(C1CO.A09(c0m4), 2342165478916967315L)) {
                throw e;
            }
            C18960nH.A0H("ChatHeadTrayNotificationManager", "Cannot start foreground service due to ", e);
        }
    }

    public void A03(boolean z) {
        this.A01 = z;
    }
}
