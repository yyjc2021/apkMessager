package com.facebook.profilo.module;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.DeadObjectException;
import android.os.Process;
import androidx.core.app.NotificationCompat$BigTextStyle;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.profilo.ipc.TraceContext;
import p000X.AbstractC104914vy;
import p000X.AbstractC10760Rg;
import p000X.AbstractC18840mw;
import p000X.AbstractC22351AkC;
import p000X.AbstractC44809L6o;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.AnonymousClass006;
import p000X.C03Z;
import p000X.C055401p;
import p000X.C072409y;
import p000X.C0JU;
import p000X.C0M4;
import p000X.C0OP;
import p000X.C0RU;
import p000X.C0SJ;
import p000X.C0ym;
import p000X.C125735vu;
import p000X.C125755vw;
import p000X.C1518078k;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C24790yb;
import p000X.C271818c;
import p000X.C27801Bb;
import p000X.C28051Cd;
import p000X.C4GU;
import p000X.C62222rs;
import p000X.C63012tB;
import p000X.InterfaceC09450Kv;

/* loaded from: classes2.dex */
public final class NotificationControls implements C0JU, C4GU {
    public Notification A00;
    public NotificationCompat$BigTextStyle A01;
    public C1518078k A02;
    public C63012tB A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public final C0M4 A08;
    public final C0M4 A09;
    public final C0M4 A0A;
    public static final String A0D = AbstractC10760Rg.A0V("com.facebook.profilo.CONTROL_TOGGLE.", Process.myPid());
    public static final String A0C = AbstractC10760Rg.A0V("com.facebook.profilo.DISMISS.", Process.myPid());
    public static final String A0B = AbstractC10760Rg.A0V("com.facebook.profilo.COPY.", Process.myPid());
    public static final String A0E = AbstractC10760Rg.A0V("com.facebook.profilo.STOP.", Process.myPid());

    public NotificationControls() {
        this.A0A = new C27801Bb(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 131210);
        this.A09 = new C271818c(65663);
        this.A08 = new C271818c(16709);
        this.A06 = false;
        this.A05 = false;
        this.A07 = true;
    }

    public static PendingIntent A00(String str) {
        C072409y c072409y = new C072409y();
        c072409y.A08();
        c072409y.A0A();
        c072409y.A0C(AnonymousClass001.A08(str));
        return c072409y.A02(FbInjector.A00(), 0, 134217728);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r15v0 com.facebook.profilo.module.NotificationControls) */
    /* JADX WARN: Removed duplicated region for block: B:129:0x00c5 A[Catch: all -> 0x01f2, TRY_ENTER, TryCatch #1 {, blocks: (B:110:0x0042, B:112:0x0046, B:114:0x0092, B:115:0x0097, B:117:0x009f, B:150:0x01f1, B:121:0x00ab, B:123:0x00b3, B:129:0x00c5, B:131:0x00c9, B:137:0x00ff, B:139:0x0142, B:140:0x0147, B:142:0x0186, B:144:0x018d, B:146:0x0194, B:148:0x01ea, B:132:0x00d0, B:136:0x00f0, B:127:0x00bd, B:134:0x00e8, B:147:0x01b0), top: B:166:0x0042, outer: #4, inners: #2, #7, #8, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00f0 A[Catch: all -> 0x01f2, TryCatch #1 {, blocks: (B:110:0x0042, B:112:0x0046, B:114:0x0092, B:115:0x0097, B:117:0x009f, B:150:0x01f1, B:121:0x00ab, B:123:0x00b3, B:129:0x00c5, B:131:0x00c9, B:137:0x00ff, B:139:0x0142, B:140:0x0147, B:142:0x0186, B:144:0x018d, B:146:0x0194, B:148:0x01ea, B:132:0x00d0, B:136:0x00f0, B:127:0x00bd, B:134:0x00e8, B:147:0x01b0), top: B:166:0x0042, outer: #4, inners: #2, #7, #8, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0142 A[Catch: all -> 0x01f2, TryCatch #1 {, blocks: (B:110:0x0042, B:112:0x0046, B:114:0x0092, B:115:0x0097, B:117:0x009f, B:150:0x01f1, B:121:0x00ab, B:123:0x00b3, B:129:0x00c5, B:131:0x00c9, B:137:0x00ff, B:139:0x0142, B:140:0x0147, B:142:0x0186, B:144:0x018d, B:146:0x0194, B:148:0x01ea, B:132:0x00d0, B:136:0x00f0, B:127:0x00bd, B:134:0x00e8, B:147:0x01b0), top: B:166:0x0042, outer: #4, inners: #2, #7, #8, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0186 A[Catch: all -> 0x01f2, TryCatch #1 {, blocks: (B:110:0x0042, B:112:0x0046, B:114:0x0092, B:115:0x0097, B:117:0x009f, B:150:0x01f1, B:121:0x00ab, B:123:0x00b3, B:129:0x00c5, B:131:0x00c9, B:137:0x00ff, B:139:0x0142, B:140:0x0147, B:142:0x0186, B:144:0x018d, B:146:0x0194, B:148:0x01ea, B:132:0x00d0, B:136:0x00f0, B:127:0x00bd, B:134:0x00e8, B:147:0x01b0), top: B:166:0x0042, outer: #4, inners: #2, #7, #8, #7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void A01(NotificationControls notificationControls, boolean z) {
        C055401p c055401p;
        Drawable applicationIcon;
        Bitmap bitmapDecodeResource;
        C0SJ c0sj;
        int i;
        int i2;
        synchronized (notificationControls) {
            if (!notificationControls.A04 || notificationControls.A06 != z) {
                if (notificationControls.A06) {
                    if (notificationControls.A03 != null) {
                        FbInjector.A00().unregisterReceiver(notificationControls.A03);
                    }
                    notificationControls.A00 = null;
                    try {
                        ((NotificationManager) notificationControls.A0A.get()).cancel(200);
                    } catch (NullPointerException unused) {
                    }
                    if (notificationControls.A05 && (c055401p = C055401p.A0C) != null) {
                        C055401p.A07(c055401p, null, AnonymousClass006.A00, 0, 2, 0L);
                    }
                }
                if (z) {
                    if (!notificationControls.A04) {
                        String str = A0D;
                        PendingIntent pendingIntentA00 = A00(str);
                        String str2 = A0C;
                        PendingIntent pendingIntentA002 = A00(str2);
                        String str3 = A0B;
                        PendingIntent pendingIntentA003 = A00(str3);
                        String str4 = A0E;
                        PendingIntent pendingIntentA004 = A00(str4);
                        C1518078k c1518078k = new C1518078k(FbInjector.A00(), (String) null);
                        c1518078k.A0L("Performance tracing ready");
                        final int i3 = 1;
                        c1518078k.A03 = 1;
                        c1518078k.A0T = "profilo";
                        c1518078k.A0e = true;
                        AbstractC18840mw abstractC18840mw = (AbstractC18840mw) notificationControls.A08.get();
                        String packageName = FbInjector.A00().getPackageName();
                        if (!packageName.startsWith(AnonymousClass000.A00(27))) {
                            applicationIcon = null;
                            try {
                                applicationIcon = abstractC18840mw.A01.getApplicationIcon(packageName);
                            } catch (PackageManager.NameNotFoundException unused2) {
                            } catch (RuntimeException e) {
                                if (!(e.getCause() instanceof DeadObjectException)) {
                                    throw e;
                                }
                            }
                            if (applicationIcon == null) {
                            }
                            c1518078k.A0D(bitmapDecodeResource);
                            c1518078k.A08(R.drawable.ic_menu_zoom);
                            c1518078k.A0A(pendingIntentA00);
                            C1518078k.A03(c1518078k, 2, true);
                            c1518078k.A0S = "profilo_channel";
                            final int i4 = 0;
                            c1518078k.A0G(new C125755vw(pendingIntentA00, notificationControls));
                            c1518078k.A0G(new C125735vu(pendingIntentA002, AbstractC22351AkC.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1), R.drawable.ic_menu_close_clear_cancel));
                            c1518078k.A0G(new C125735vu(pendingIntentA003, "Copy", R.drawable.ic_menu_save));
                            notificationControls.A02 = c1518078k;
                            if (Build.VERSION.SDK_INT >= 34) {
                            }
                            NotificationCompat$BigTextStyle notificationCompat$BigTextStyle = new NotificationCompat$BigTextStyle();
                            notificationCompat$BigTextStyle.A09(c1518078k);
                            notificationControls.A01 = notificationCompat$BigTextStyle;
                            C62222rs c62222rs = new C62222rs(notificationControls, 21);
                            InterfaceC09450Kv interfaceC09450Kv = new InterfaceC09450Kv(i4) { // from class: X.3Th

                                /* renamed from: $t */
                                public final int f321$t;

                                {
                                    this.f321$t = i4;
                                }

                                @Override // p000X.InterfaceC09450Kv
                                public final void CO9(Context context, Intent intent, C0NL c0nl) {
                                    String[] strArrA0G;
                                    int length;
                                    switch (this.f321$t) {
                                        case 0:
                                            C0OP.A00().A01();
                                            break;
                                        case 1:
                                            C055401p c055401p2 = C055401p.A0C;
                                            if (c055401p2 != null && (strArrA0G = c055401p2.A0G()) != null && (length = strArrA0G.length) >= 1) {
                                                AbstractC18000lS.A02(context, strArrA0G[length - 1], null);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            InterfaceC09450Kv interfaceC09450Kv2 = new InterfaceC09450Kv(i3) { // from class: X.3Th

                                /* renamed from: $t */
                                public final int f321$t;

                                {
                                    this.f321$t = i3;
                                }

                                @Override // p000X.InterfaceC09450Kv
                                public final void CO9(Context context, Intent intent, C0NL c0nl) {
                                    String[] strArrA0G;
                                    int length;
                                    switch (this.f321$t) {
                                        case 0:
                                            C0OP.A00().A01();
                                            break;
                                        case 1:
                                            C055401p c055401p2 = C055401p.A0C;
                                            if (c055401p2 != null && (strArrA0G = c055401p2.A0G()) != null && (length = strArrA0G.length) >= 1) {
                                                AbstractC18000lS.A02(context, strArrA0G[length - 1], null);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            C62222rs c62222rs2 = new C62222rs(notificationControls, 22);
                            C18O.A1L(str, 1, str2);
                            C18O.A1P(str3, 5, str4);
                            C63012tB c63012tB = new C63012tB();
                            C0SJ c0sj2 = new C0SJ(4);
                            ((C0ym) c63012tB).A01 = c0sj2;
                            c0sj2.put(str, c62222rs);
                            c0sj = ((C0ym) c63012tB).A01;
                            if (c0sj != null) {
                            }
                            C24750yX.A0O("actionMap");
                            throw C0RU.createAndThrow();
                        }
                        ApplicationInfo applicationInfoA00 = AbstractC18840mw.A00(abstractC18840mw);
                        applicationIcon = null;
                        try {
                            applicationIcon = abstractC18840mw.A01.getApplicationIcon(packageName);
                        } catch (PackageManager.NameNotFoundException unused3) {
                        } catch (RuntimeException e2) {
                            if (!(e2.getCause() instanceof DeadObjectException)) {
                                throw e2;
                            }
                        }
                        if (applicationInfoA00 != null && applicationIcon != null && ((i = abstractC18840mw.A00.uid) == (i2 = applicationInfoA00.uid) || abstractC18840mw.A01.checkSignatures(i, i2) == 0)) {
                            if (applicationIcon == null) {
                                if (applicationIcon instanceof BitmapDrawable) {
                                    bitmapDecodeResource = ((BitmapDrawable) applicationIcon).getBitmap();
                                } else {
                                    bitmapDecodeResource = Bitmap.createBitmap(applicationIcon.getIntrinsicWidth(), applicationIcon.getIntrinsicHeight(), Bitmap.Config.ARGB_4444);
                                    applicationIcon.draw(new Canvas(bitmapDecodeResource));
                                }
                            }
                            c1518078k.A0D(bitmapDecodeResource);
                            c1518078k.A08(R.drawable.ic_menu_zoom);
                            c1518078k.A0A(pendingIntentA00);
                            C1518078k.A03(c1518078k, 2, true);
                            c1518078k.A0S = "profilo_channel";
                            final int i42 = 0;
                            c1518078k.A0G(new C125755vw(pendingIntentA00, notificationControls));
                            c1518078k.A0G(new C125735vu(pendingIntentA002, AbstractC22351AkC.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1), R.drawable.ic_menu_close_clear_cancel));
                            c1518078k.A0G(new C125735vu(pendingIntentA003, "Copy", R.drawable.ic_menu_save));
                            notificationControls.A02 = c1518078k;
                            if (Build.VERSION.SDK_INT >= 34) {
                            }
                            NotificationCompat$BigTextStyle notificationCompat$BigTextStyle2 = new NotificationCompat$BigTextStyle();
                            notificationCompat$BigTextStyle2.A09(c1518078k);
                            notificationControls.A01 = notificationCompat$BigTextStyle2;
                            C62222rs c62222rs3 = new C62222rs(notificationControls, 21);
                            InterfaceC09450Kv interfaceC09450Kv3 = new InterfaceC09450Kv(i42) { // from class: X.3Th

                                /* renamed from: $t */
                                public final int f321$t;

                                {
                                    this.f321$t = i42;
                                }

                                @Override // p000X.InterfaceC09450Kv
                                public final void CO9(Context context, Intent intent, C0NL c0nl) {
                                    String[] strArrA0G;
                                    int length;
                                    switch (this.f321$t) {
                                        case 0:
                                            C0OP.A00().A01();
                                            break;
                                        case 1:
                                            C055401p c055401p2 = C055401p.A0C;
                                            if (c055401p2 != null && (strArrA0G = c055401p2.A0G()) != null && (length = strArrA0G.length) >= 1) {
                                                AbstractC18000lS.A02(context, strArrA0G[length - 1], null);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            InterfaceC09450Kv interfaceC09450Kv22 = new InterfaceC09450Kv(i3) { // from class: X.3Th

                                /* renamed from: $t */
                                public final int f321$t;

                                {
                                    this.f321$t = i3;
                                }

                                @Override // p000X.InterfaceC09450Kv
                                public final void CO9(Context context, Intent intent, C0NL c0nl) {
                                    String[] strArrA0G;
                                    int length;
                                    switch (this.f321$t) {
                                        case 0:
                                            C0OP.A00().A01();
                                            break;
                                        case 1:
                                            C055401p c055401p2 = C055401p.A0C;
                                            if (c055401p2 != null && (strArrA0G = c055401p2.A0G()) != null && (length = strArrA0G.length) >= 1) {
                                                AbstractC18000lS.A02(context, strArrA0G[length - 1], null);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            C62222rs c62222rs22 = new C62222rs(notificationControls, 22);
                            C18O.A1L(str, 1, str2);
                            C18O.A1P(str3, 5, str4);
                            C63012tB c63012tB2 = new C63012tB();
                            C0SJ c0sj22 = new C0SJ(4);
                            ((C0ym) c63012tB2).A01 = c0sj22;
                            c0sj22.put(str, c62222rs3);
                            c0sj = ((C0ym) c63012tB2).A01;
                            if (c0sj != null) {
                            }
                            C24750yX.A0O("actionMap");
                            throw C0RU.createAndThrow();
                        }
                        bitmapDecodeResource = BitmapFactory.decodeResource(FbInjector.A00().getResources(), R.drawable.ic_menu_zoom);
                        c1518078k.A0D(bitmapDecodeResource);
                        c1518078k.A08(R.drawable.ic_menu_zoom);
                        c1518078k.A0A(pendingIntentA00);
                        C1518078k.A03(c1518078k, 2, true);
                        c1518078k.A0S = "profilo_channel";
                        final int i422 = 0;
                        c1518078k.A0G(new C125755vw(pendingIntentA00, notificationControls));
                        c1518078k.A0G(new C125735vu(pendingIntentA002, AbstractC22351AkC.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1), R.drawable.ic_menu_close_clear_cancel));
                        c1518078k.A0G(new C125735vu(pendingIntentA003, "Copy", R.drawable.ic_menu_save));
                        notificationControls.A02 = c1518078k;
                        if (Build.VERSION.SDK_INT >= 34) {
                            c1518078k.A0B(pendingIntentA004);
                            notificationControls.A02 = c1518078k;
                        }
                        NotificationCompat$BigTextStyle notificationCompat$BigTextStyle22 = new NotificationCompat$BigTextStyle();
                        notificationCompat$BigTextStyle22.A09(c1518078k);
                        notificationControls.A01 = notificationCompat$BigTextStyle22;
                        C62222rs c62222rs32 = new C62222rs(notificationControls, 21);
                        InterfaceC09450Kv interfaceC09450Kv32 = new InterfaceC09450Kv(i422) { // from class: X.3Th

                            /* renamed from: $t */
                            public final int f321$t;

                            {
                                this.f321$t = i422;
                            }

                            @Override // p000X.InterfaceC09450Kv
                            public final void CO9(Context context, Intent intent, C0NL c0nl) {
                                String[] strArrA0G;
                                int length;
                                switch (this.f321$t) {
                                    case 0:
                                        C0OP.A00().A01();
                                        break;
                                    case 1:
                                        C055401p c055401p2 = C055401p.A0C;
                                        if (c055401p2 != null && (strArrA0G = c055401p2.A0G()) != null && (length = strArrA0G.length) >= 1) {
                                            AbstractC18000lS.A02(context, strArrA0G[length - 1], null);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        InterfaceC09450Kv interfaceC09450Kv222 = new InterfaceC09450Kv(i3) { // from class: X.3Th

                            /* renamed from: $t */
                            public final int f321$t;

                            {
                                this.f321$t = i3;
                            }

                            @Override // p000X.InterfaceC09450Kv
                            public final void CO9(Context context, Intent intent, C0NL c0nl) {
                                String[] strArrA0G;
                                int length;
                                switch (this.f321$t) {
                                    case 0:
                                        C0OP.A00().A01();
                                        break;
                                    case 1:
                                        C055401p c055401p2 = C055401p.A0C;
                                        if (c055401p2 != null && (strArrA0G = c055401p2.A0G()) != null && (length = strArrA0G.length) >= 1) {
                                            AbstractC18000lS.A02(context, strArrA0G[length - 1], null);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        C62222rs c62222rs222 = new C62222rs(notificationControls, 22);
                        C18O.A1L(str, 1, str2);
                        C18O.A1P(str3, 5, str4);
                        C63012tB c63012tB22 = new C63012tB();
                        C0SJ c0sj222 = new C0SJ(4);
                        ((C0ym) c63012tB22).A01 = c0sj222;
                        c0sj222.put(str, c62222rs32);
                        c0sj = ((C0ym) c63012tB22).A01;
                        if (c0sj != null) {
                            c0sj.put(str2, interfaceC09450Kv32);
                            C0SJ c0sj3 = ((C0ym) c63012tB22).A01;
                            if (c0sj3 != null) {
                                c0sj3.put(str3, interfaceC09450Kv222);
                                C0SJ c0sj4 = ((C0ym) c63012tB22).A01;
                                if (c0sj4 != null) {
                                    c0sj4.put(str4, c62222rs222);
                                    notificationControls.A03 = c63012tB22;
                                    NotificationManager notificationManager = (NotificationManager) notificationControls.A0A.get();
                                    NotificationChannel notificationChannel = new NotificationChannel("profilo_channel", "Profilo", 2);
                                    notificationChannel.setShowBadge(false);
                                    notificationManager.createNotificationChannel(notificationChannel);
                                    notificationControls.A04 = true;
                                }
                            }
                        }
                        C24750yX.A0O("actionMap");
                        throw C0RU.createAndThrow();
                    }
                    String str5 = A0D;
                    IntentFilter intentFilter = new IntentFilter(str5);
                    intentFilter.addAction(A0C);
                    C03Z.A02(notificationControls.A03, FbInjector.A00(), intentFilter, false);
                    IntentFilter intentFilter2 = new IntentFilter(str5);
                    intentFilter2.addAction(A0B);
                    C03Z.A02(notificationControls.A03, FbInjector.A00(), intentFilter2, false);
                    C03Z.A02(notificationControls.A03, FbInjector.A00(), new IntentFilter(A0E), false);
                    notificationControls.A02(notificationControls.A05);
                }
                notificationControls.A06 = z;
            }
        }
    }

    private void A02(boolean z) {
        String str;
        String str2;
        String str3;
        String str4;
        C055401p c055401p = C055401p.A0C;
        if (c055401p == null) {
            throw AnonymousClass001.A0P("TraceControl is null and we're showing a notification");
        }
        String[] strArrA0G = c055401p.A0G();
        String str5 = strArrA0G != null ? strArrA0G[strArrA0G.length - 1] : "Not tracing";
        if (z) {
            str2 = "Tap to stop and upload trace";
            str3 = String.format("%s\n\nTrace ID: %s\n\n%s", "Tap to stop and upload trace", str5, AnonymousClass001.A0k().toString());
            str = "Performance tracing started";
            str4 = "Profilo is weaving";
        } else {
            str = this.A07 ? "Performance tracing ready" : "Performance tracing stopped";
            str2 = "Tap to start tracing";
            str3 = String.format("%s\n\n%s", "Tap to start tracing", AnonymousClass001.A0k().toString());
            str4 = "Profilo is primed and ready";
        }
        C1518078k c1518078k = this.A02;
        c1518078k.A0L(str);
        c1518078k.A0K(str4);
        c1518078k.A0J(str2);
        NotificationCompat$BigTextStyle notificationCompat$BigTextStyle = this.A01;
        notificationCompat$BigTextStyle.A0A(str3);
        c1518078k.A0I(notificationCompat$BigTextStyle);
        Notification notificationA06 = c1518078k.A06();
        this.A00 = notificationA06;
        this.A07 = false;
        if (notificationA06 == null) {
            throw AnonymousClass001.A0L("notification can't be null");
        }
        ((NotificationManager) this.A0A.get()).notify(200, notificationA06);
    }

    public synchronized void A03(TraceContext traceContext, boolean z) {
        if (traceContext.A01 == AnonymousClass006.A00 && this.A06 && this.A05 != z) {
            this.A05 = z;
            A02(z);
        }
    }

    public synchronized void A04(Integer num, int i) {
        String strA0Z;
        String str;
        if (this.A06) {
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                strA0Z = "Uploading Profilo trace";
                str = "Uploading trace";
            } else if (iIntValue != 1) {
                String strA00 = "Unknown";
                if (i == 1) {
                    strA00 = AbstractC44809L6o.A00(264);
                } else if (i == 2) {
                    strA00 = "No connection";
                } else if (i == 3) {
                    strA00 = "No bytes remaining";
                }
                strA0Z = AbstractC10760Rg.A0Z("Trace upload failed. Reason: ", strA00);
                str = "Upload failed";
            } else {
                strA0Z = "Trace upload was successful";
                str = "Upload successful";
            }
            C1518078k c1518078k = new C1518078k(FbInjector.A00(), (String) null);
            c1518078k.A03 = -1;
            c1518078k.A0T = "profilo";
            c1518078k.A08(R.drawable.ic_menu_upload);
            c1518078k.A0K(strA0Z);
            c1518078k.A0S = "profilo_channel";
            c1518078k.A0L(str);
            Notification notificationA06 = c1518078k.A06();
            if (notificationA06 == null) {
                throw AnonymousClass001.A0L("notification can't be null");
            }
            ((NotificationManager) this.A0A.get()).notify(201, notificationA06);
        }
    }

    @Override // p000X.C0JU
    public synchronized void Bwz(C24790yb c24790yb) {
        C0M4 c0m4 = this.A09;
        FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
        C28051Cd c28051Cd = AbstractC104914vy.A02;
        boolean zAc7 = fbSharedPreferencesA0Q.Ac7(c28051Cd, false);
        boolean z = c24790yb != null;
        if (zAc7 != z) {
            C18N.A1I(C18P.A0V(c0m4), c28051Cd, z);
        }
    }

    @Override // p000X.C4GU
    public synchronized void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        C28051Cd c28051Cd2 = AbstractC104914vy.A02;
        if (c28051Cd.equals(c28051Cd2)) {
            boolean zA1W = C18N.A1W(fbSharedPreferences, c28051Cd2);
            if (zA1W != AnonymousClass001.A1S(C0OP.A00().A00)) {
                if (zA1W) {
                    C0OP.A00().A02(null, null);
                } else {
                    C0OP.A00().A01();
                }
            }
            A01(this, zA1W);
        }
    }
}
