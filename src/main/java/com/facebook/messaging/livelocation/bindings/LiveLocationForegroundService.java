package com.facebook.messaging.livelocation.bindings;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.locationsharing.core.models.Location;
import p000X.AbstractC07770Ce;
import p000X.AbstractC08530Ft;
import p000X.AbstractC165617oR;
import p000X.AbstractC22352AkD;
import p000X.AbstractC272018e;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC47205MeE;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C072409y;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C100474md;
import p000X.C117245fE;
import p000X.C119465kB;
import p000X.C119525kH;
import p000X.C1518078k;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C19p;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C29931Lm;
import p000X.C41699Jm1;
import p000X.C42327K3g;
import p000X.C42328K3h;
import p000X.C42331K3k;
import p000X.C42338K3r;
import p000X.C44818L6z;
import p000X.C4KB;
import p000X.C4M7;
import p000X.C4MP;
import p000X.C5V0;
import p000X.C5VG;
import p000X.ECG;
import p000X.InterfaceC12750aj;
import p000X.InterfaceC44514Kxw;
import p000X.InterfaceC44515Kxx;
import p000X.InterfaceC44552KyY;
import p000X.JUZ;
import p000X.JW7;
import p000X.KAR;
import p000X.KRV;
import p000X.KRW;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class LiveLocationForegroundService extends C4KB {
    public C0M4 A00;
    public C0M4 A01;
    public C41699Jm1 A02;
    public InterfaceC12750aj A03;
    public final C0M4 A05 = C271818c.A00(132721);
    public final C0M4 A04 = AbstractC36436HSr.A0Y();

    /* JADX WARN: Removed duplicated region for block: B:20:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Boolean A00(Context context) {
        boolean z;
        boolean z2 = false;
        if (Build.VERSION.SDK_INT >= 34) {
            z = AbstractC08530Ft.A00(context, "android.permission.FOREGROUND_SERVICE_LOCATION") == 0;
        }
        boolean zA1O = AnonymousClass001.A1O(AbstractC08530Ft.A00(context, "android.permission.ACCESS_COARSE_LOCATION"));
        boolean zA1O2 = AnonymousClass001.A1O(AbstractC08530Ft.A00(context, "android.permission.ACCESS_FINE_LOCATION"));
        if (z && zA1O && zA1O2) {
            z2 = true;
        }
        return Boolean.valueOf(z2);
    }

    private Boolean A01(FbUserSession fbUserSession) {
        String strA00 = AbstractC93724aA.A00(615);
        boolean z = false;
        if (!A00(this).booleanValue()) {
            return false;
        }
        try {
            JUZ juz = (JUZ) ECG.A0t(this.A01);
            Intent intentA0E = C18N.A0E(this, LiveLocationForegroundService.class);
            intentA0E.putExtra("ACTION_EXTRA_KEY", "ACTION_STOP_ALL_SHARING");
            C072409y c072409y = new C072409y();
            c072409y.A0C(intentA0E);
            PendingIntent pendingIntentA03 = c072409y.A03(this, 0, 0);
            C24750yX.A0G(fbUserSession, 0);
            C100474md c100474md = (C100474md) C273418w.A0D(juz.A06);
            Context context = juz.A00;
            C5V0 c5v0A00 = c100474md.A00(context, fbUserSession, 20009);
            c5v0A00.A0K(context.getResources().getString(2132024743));
            c5v0A00.A0C(pendingIntentA03, context.getResources().getString(2132024744), AbstractC165617oR.A0D(juz.A07).A00());
            ((C1518078k) c5v0A00).A03 = 2;
            c5v0A00.A09(0L);
            Notification notificationA06 = c5v0A00.A06();
            C24750yX.A0C(notificationA06);
            ((C5VG) C273418w.A0D(juz.A08)).A00(notificationA06, "live_location");
            A02(notificationA06, this);
            z = true;
            return true;
        } catch (IllegalStateException e) {
            if (Build.VERSION.SDK_INT < 31 || !(e instanceof ForegroundServiceStartNotAllowedException) || !C18N.A1X(C1CO.A03(), 72341611635416365L)) {
                throw e;
            }
            C18960nH.A0H("LiveLocationForegroundService", strA00, e);
            return z;
        } catch (SecurityException e2) {
            C18960nH.A0H("LiveLocationForegroundService", strA00, e2);
            return z;
        }
    }

    public static void A02(Notification notification, LiveLocationForegroundService liveLocationForegroundService) {
        if (Build.VERSION.SDK_INT >= 34) {
            liveLocationForegroundService.startForeground(20009, notification, 8);
        } else {
            AbstractC07770Ce.A04(notification, liveLocationForegroundService, 20009);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0045  */
    @Override // p000X.C4KB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A11(Intent intent, int i, int i2) {
        int iA02;
        int i3;
        C0M4 c0m4;
        C41699Jm1 c41699Jm1;
        C41699Jm1 c41699Jm12;
        C41699Jm1 c41699Jm13;
        int iA04 = C0DX.A04(197226365);
        FbUserSession fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
        boolean zA1X = C18N.A1X(C1CO.A03(), 72341611635350828L);
        if (intent == null) {
            iA02 = zA1X ? 2 : 0;
            i3 = 753315326;
        } else {
            String stringExtra = intent.getStringExtra("ACTION_EXTRA_KEY");
            String stringExtra2 = intent.getStringExtra("SOURCE_EXTRA_KEY");
            if (stringExtra != null) {
                switch (stringExtra.hashCode()) {
                    case -2062601021:
                        if (stringExtra.equals("ACTION_WARM_UP_INITIAL_LOCATION") && (c0m4 = this.A00) != null) {
                            C117245fE c117245fE = (C117245fE) c0m4.get();
                            AbstractC272018e.A09(c117245fE.A01, 82532);
                            C117245fE.A00(c117245fE, C0RG.A0N);
                        }
                        iA02 = zA1X ? 2 : 0;
                        i3 = -95171272;
                        break;
                    case -1428756318:
                        if (stringExtra.equals("ACTION_ON_DEMAND_LOCATION_REQUEST")) {
                            String stringExtra3 = intent.getStringExtra("SILENT_PUSH_ID_EXTRA_KEY");
                            C41699Jm1 c41699Jm14 = this.A02;
                            if (c41699Jm14 != null && stringExtra3 != null) {
                                new C119525kH(new KAR(), c41699Jm14.A03.A01(fbUserSessionA02).A00).A00(new C42331K3k(fbUserSessionA02, c41699Jm14, 5));
                            }
                        }
                        if (zA1X) {
                        }
                        i3 = -95171272;
                        break;
                    case -1295598730:
                        if (stringExtra.equals(AbstractC93724aA.A00(231)) && A01(fbUserSessionA02).booleanValue() && (c41699Jm1 = this.A02) != null) {
                            Integer num = C0RG.A01;
                            if (AbstractC47205MeE.A00(num).equalsIgnoreCase(stringExtra2) || AbstractC47205MeE.A00(C0RG.A0C).equalsIgnoreCase(stringExtra2)) {
                                if (c41699Jm1.A06.equals(C0RG.A00)) {
                                    num = C0RG.A0C;
                                    c41699Jm1.A06 = num;
                                }
                                Handler handler = c41699Jm1.A01;
                                Runnable runnable = c41699Jm1.A07;
                                handler.removeCallbacks(runnable);
                                handler.post(runnable);
                            } else {
                                Integer num2 = C0RG.A00;
                                if (!AbstractC47205MeE.A00(num2).equalsIgnoreCase(stringExtra2)) {
                                    if (c41699Jm1.A06.equals(num2)) {
                                        c41699Jm1.A06 = num;
                                    }
                                    Handler handler2 = c41699Jm1.A01;
                                    Runnable runnable2 = c41699Jm1.A07;
                                    handler2.removeCallbacks(runnable2);
                                    handler2.post(runnable2);
                                }
                            }
                        }
                        if (zA1X) {
                        }
                        i3 = -95171272;
                        break;
                    case -980132310:
                        if (stringExtra.equals("ACTION_STOP_ALL_SHARING") && (c41699Jm12 = this.A02) != null) {
                            c41699Jm12.A01(fbUserSessionA02);
                        }
                        if (zA1X) {
                        }
                        i3 = -95171272;
                        break;
                    case -953499416:
                        if (stringExtra.equals("ACTION_STOP_SHARING") && (c41699Jm1 = this.A02) != null) {
                            Handler handler22 = c41699Jm1.A01;
                            Runnable runnable22 = c41699Jm1.A07;
                            handler22.removeCallbacks(runnable22);
                            handler22.post(runnable22);
                        }
                        if (zA1X) {
                        }
                        i3 = -95171272;
                        break;
                    case -53114665:
                        if (!stringExtra.equals("ACTION_SEND_UPDATE")) {
                            if (zA1X) {
                            }
                            i3 = -95171272;
                            break;
                        } else {
                            Location location = (Location) intent.getParcelableExtra("LOCATION_DATA_EXTRA_KEY");
                            if (location != null && (c41699Jm13 = this.A02) != null) {
                                C119465kB c119465kBA01 = c41699Jm13.A03.A01(fbUserSessionA02);
                                C42328K3h c42328K3h = new C42328K3h(c41699Jm13, 5);
                                C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSessionA02, 115529);
                                InterfaceC44515Kxx interfaceC44515Kxx = (InterfaceC44515Kxx) C1C7.A04(fbUserSessionA02, 115530);
                                InterfaceC44515Kxx interfaceC44515Kxx2 = (InterfaceC44515Kxx) C1C7.A04(fbUserSessionA02, 100930);
                                InterfaceC44552KyY interfaceC44552KyY = c119465kBA01.A00;
                                C42338K3r c42338K3r = new C42338K3r();
                                c42338K3r.A01 = interfaceC44515Kxx;
                                c42338K3r.A02 = interfaceC44552KyY;
                                c42338K3r.A00 = interfaceC44515Kxx2;
                                c42338K3r.A03 = location;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                interfaceC44552KyY.AXT(new C42331K3k(new C42327K3g(c42328K3h, fbUserSessionA02, c29931LmA0L, location, c119465kBA01), c42338K3r, 3));
                            }
                            iA02 = AbstractC36437HSs.A02(zA1X ? 1 : 0);
                            i3 = 1196770666;
                            break;
                        }
                        break;
                }
            }
        }
        C0DX.A0A(i3, iA04);
        return iA02;
    }

    /* JADX WARN: Finally extract failed */
    @Override // p000X.C4KB
    public void A12() {
        int i;
        int iA04 = C0DX.A04(-2072756648);
        super.A12();
        FbUserSession fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
        this.A01 = AbstractC22352AkD.A0J(this, 163876);
        this.A00 = AbstractC22352AkD.A0J(this, 49296);
        this.A03 = new C44818L6z((Object) this, 18);
        if (A01(fbUserSessionA02).booleanValue()) {
            C4MP c4mp = (C4MP) AbstractC272018e.A05(461);
            JW7 jw7 = new JW7(fbUserSessionA02, this);
            AbstractC272018e.A0F(c4mp);
            try {
                C41699Jm1 c41699Jm1 = new C41699Jm1();
                TextUtils.isEmpty(null);
                Integer num = C0RG.A00;
                c41699Jm1.A06 = num;
                c41699Jm1.A08 = new KRV(c41699Jm1);
                c41699Jm1.A07 = new KRW(c41699Jm1);
                c41699Jm1.A01 = new Handler();
                c41699Jm1.A04 = AbstractC93744aC.A0H();
                c41699Jm1.A02 = fbUserSessionA02;
                c41699Jm1.A00 = this;
                c41699Jm1.A03 = (C4M7) AbstractC272018e.A05(32959);
                c41699Jm1.A05 = jw7;
                c41699Jm1.A06 = num;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                this.A02 = c41699Jm1;
                i = -329881439;
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
        } else {
            i = -38906023;
        }
        C0DX.A0A(i, iA04);
    }

    @Override // p000X.C4KB
    public void A13() {
        int iA04 = C0DX.A04(-1599200683);
        ((C19p) C272118f.A01(66011)).A02();
        C117245fE c117245fE = (C117245fE) ECG.A0t(this.A00);
        if (c117245fE.A00 != null) {
            ((InterfaceC44514Kxw) c117245fE.A04.get()).DDH(c117245fE.A00);
            c117245fE.A00 = null;
        }
        C41699Jm1 c41699Jm1 = this.A02;
        if (c41699Jm1 != null) {
            Handler handler = c41699Jm1.A01;
            handler.removeCallbacks(c41699Jm1.A07);
            handler.removeCallbacks(c41699Jm1.A08);
            c41699Jm1.A06 = C0RG.A00;
            this.A02 = null;
        }
        AbstractC36438HSt.A1S(this);
        super.A13();
        C0DX.A0A(1783698022, iA04);
    }
}
