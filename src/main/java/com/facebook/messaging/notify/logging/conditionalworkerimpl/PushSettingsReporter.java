package com.facebook.messaging.notify.logging.conditionalworkerimpl;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.util.TriState;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.push.init.PushInitializer;
import java.util.HashMap;
import p000X.AbstractC105314x2;
import p000X.AbstractC38141kx;
import p000X.AbstractC79203mA;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C105294x0;
import p000X.C105544xQ;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C19p;
import p000X.C1CI;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28051Cd;
import p000X.C3lY;
import p000X.C40331pT;
import p000X.C40351pV;
import p000X.C47P;
import p000X.C48c;
import p000X.C4JC;
import p000X.C62112rg;
import p000X.InterfaceC90164Io;

/* loaded from: classes4.dex */
public final class PushSettingsReporter {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06 = C273318u.A00(98465);
    public final C273418w A07;
    public final C273418w A08;
    public final C0M4 A09;

    public PushSettingsReporter() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A08 = C273318u.A01(contextA00, 67053);
        this.A04 = C273518x.A00(68117);
        this.A00 = C273518x.A00(16424);
        this.A09 = C273518x.A00(131091);
        this.A05 = C273518x.A00(98421);
        this.A07 = C273518x.A00(49643);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A01 = C273318u.A01(contextA002, 67148);
        this.A03 = C273518x.A00(16518);
        this.A02 = C273518x.A00(66011);
    }

    public final void A00() {
        boolean zA03;
        String string;
        boolean z;
        String strA00;
        ((C1CI) this.A00.A00.get()).A00();
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) ((C19p) this.A02.A00.get()).A02();
        if (fbUserSessionImpl.A04) {
            C18960nH.A0E("PushSettingsReporter", "Do not report push_settings for logged out user.");
            return;
        }
        String str = fbUserSessionImpl.A00;
        synchronized (this) {
            zA03 = ((C40331pT) C273418w.A0D(this.A08)).A03();
            if (((C40351pV) C273418w.A0D(this.A04)).A03()) {
                C47P c47p = (C47P) C273418w.A0D(this.A05);
                C105294x0 c105294x0 = (C105294x0) C273418w.A0D(this.A01);
                HashMap mapA0w = AnonymousClass001.A0w();
                for (NotificationChannel notificationChannel : ((NotificationManager) C273418w.A0D(c105294x0.A01)).getNotificationChannels()) {
                    String strA01 = C3lY.A01(notificationChannel.getId());
                    if (strA01 != null) {
                        HashMap mapA0w2 = AnonymousClass001.A0w();
                        String strA0T = null;
                        if (notificationChannel.getSound() != null) {
                            Context context = c105294x0.A00;
                            C24750yX.A0B(context);
                            Uri sound = notificationChannel.getSound();
                            C24750yX.A0C(sound);
                            strA00 = AbstractC105314x2.A00(context, sound);
                        } else {
                            strA00 = null;
                        }
                        mapA0w2.put("sound", strA00);
                        mapA0w2.put("importance", String.valueOf(notificationChannel.getImportance()));
                        mapA0w2.put("mask", String.valueOf(C3lY.A00(notificationChannel)));
                        mapA0w2.put("lock_screen", String.valueOf(notificationChannel.getLockscreenVisibility()));
                        try {
                            C0M4 c0m4 = c105294x0.A02.A00;
                            strA0T = ((C47P) c0m4.get()).A0T(((C47P) c0m4.get()).A0Q(AbstractC38141kx.class, mapA0w2));
                        } catch (AbstractC79203mA e) {
                            C18960nH.A0J("ChannelsLoggingInfoProvider", "Errors when transforming channel jsonNode to string", e);
                        }
                        mapA0w.put(strA01, strA0T);
                    }
                }
                string = ((AbstractC38141kx) c47p.A0Q(AbstractC38141kx.class, mapA0w)).toString();
            } else {
                string = null;
            }
            C105544xQ c105544xQ = (C105544xQ) C273418w.A0D(this.A06);
            long jA0B = C18N.A0B((InterfaceC90164Io) this.A09.get(), 36592292434674428L);
            z = false;
            C28051Cd c28051CdA0K = C18O.A0K(C105544xQ.A08, str);
            C28051Cd c28051CdA0K2 = C18O.A0K(C105544xQ.A06, str);
            C28051Cd c28051CdA0K3 = C18O.A0K(C105544xQ.A0A, str);
            C0M4 c0m42 = c105544xQ.A05.A00;
            c105544xQ.A02 = C18N.A0R(c0m42).AcA(c28051CdA0K);
            c105544xQ.A03 = C18N.A0R(c0m42).BGH(c28051CdA0K2);
            c105544xQ.A01 = C18O.A06(C18N.A0R(c0m42), c28051CdA0K3);
            long jA00 = C273418w.A00(c105544xQ.A04);
            TriState triState = c105544xQ.A02;
            if (triState == TriState.UNSET || triState != TriState.valueOf(zA03) || !C24750yX.areEqual(c105544xQ.A03, string) || jA00 - c105544xQ.A01 >= jA0B * 60000) {
                c105544xQ.A02 = TriState.valueOf(zA03);
                c105544xQ.A03 = string;
                c105544xQ.A01 = jA00;
                C48c c48cPutBoolean = C18P.A0U(c0m42).putBoolean(c28051CdA0K, zA03);
                c48cPutBoolean.CkB(c28051CdA0K3, jA00);
                if (string == null) {
                    c48cPutBoolean.Co4(c28051CdA0K2);
                } else {
                    c48cPutBoolean.CkF(c28051CdA0K2, string);
                }
                c48cPutBoolean.commit();
                z = true;
            }
        }
        if (z) {
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A03), C18M.A00(936));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A5N("is_notif_enabled", Boolean.valueOf(zA03));
                c62112rgA0A.A7f("channels_setting", string);
                c62112rgA0A.Beo();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x00d9 A[Catch: all -> 0x00f6, TryCatch #0 {, blocks: (B:58:0x002c, B:60:0x0044, B:62:0x004c, B:63:0x0054, B:65:0x005a, B:67:0x006a, B:69:0x0073, B:70:0x0077, B:72:0x00bb, B:78:0x00c7, B:80:0x00d9, B:81:0x00dc, B:82:0x00e0), top: B:91:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e0 A[Catch: all -> 0x00f6, TryCatch #0 {, blocks: (B:58:0x002c, B:60:0x0044, B:62:0x004c, B:63:0x0054, B:65:0x005a, B:67:0x006a, B:69:0x0073, B:70:0x0077, B:72:0x00bb, B:78:0x00c7, B:80:0x00d9, B:81:0x00dc, B:82:0x00e0), top: B:91:0x002c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01() {
        int iA00;
        boolean z;
        TriState triState;
        ((C1CI) this.A00.A00.get()).A00();
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) ((C19p) this.A02.A00.get()).A02();
        if (fbUserSessionImpl.A04) {
            C18960nH.A0E("PushSettingsReporter", "Do not register token when notification change for logged out user.");
            return;
        }
        String str = fbUserSessionImpl.A00;
        synchronized (this) {
            C0M4 c0m4 = this.A08.A00;
            boolean zA03 = ((C40331pT) c0m4.get()).A03();
            C40331pT c40331pT = (C40331pT) c0m4.get();
            NotificationManager notificationManager = c40331pT.A00;
            if (notificationManager == null || !c40331pT.A03.A03()) {
                iA00 = -1;
                C105544xQ c105544xQ = (C105544xQ) this.A06.A00.get();
                z = false;
                C4JC c4jcA06 = C105544xQ.A09.A06(str);
                C24750yX.A0C(c4jcA06);
                C28051Cd c28051Cd = (C28051Cd) c4jcA06;
                C4JC c4jcA062 = C105544xQ.A07.A06(str);
                C24750yX.A0C(c4jcA062);
                C28051Cd c28051Cd2 = (C28051Cd) c4jcA062;
                C0M4 c0m42 = c105544xQ.A05.A00;
                c105544xQ.A02 = ((FbSharedPreferences) c0m42.get()).AcA(c28051Cd);
                int iAtr = ((FbSharedPreferences) c0m42.get()).Atr(c28051Cd2, -1);
                c105544xQ.A00 = iAtr;
                triState = c105544xQ.A02;
                if (triState != TriState.UNSET || triState != TriState.valueOf(zA03) || iAtr != iA00) {
                    c105544xQ.A02 = TriState.valueOf(zA03);
                    c105544xQ.A00 = iA00;
                    C48c c48cPutBoolean = C18P.A0U(c0m42).putBoolean(c28051Cd, zA03);
                    if (iA00 == -1) {
                        c48cPutBoolean.Ck8(c28051Cd2, iA00);
                    } else {
                        c48cPutBoolean.Co4(c28051Cd2);
                    }
                    c48cPutBoolean.commit();
                    z = true;
                }
            } else {
                for (NotificationChannel notificationChannel : notificationManager.getNotificationChannels()) {
                    String strA01 = C3lY.A01(notificationChannel.getId());
                    if (strA01 != null && strA01.equals("messenger_orca_050_messaging")) {
                        iA00 = C3lY.A00(notificationChannel);
                        break;
                    }
                }
                iA00 = -1;
                C105544xQ c105544xQ2 = (C105544xQ) this.A06.A00.get();
                z = false;
                C4JC c4jcA063 = C105544xQ.A09.A06(str);
                C24750yX.A0C(c4jcA063);
                C28051Cd c28051Cd3 = (C28051Cd) c4jcA063;
                C4JC c4jcA0622 = C105544xQ.A07.A06(str);
                C24750yX.A0C(c4jcA0622);
                C28051Cd c28051Cd22 = (C28051Cd) c4jcA0622;
                C0M4 c0m422 = c105544xQ2.A05.A00;
                c105544xQ2.A02 = ((FbSharedPreferences) c0m422.get()).AcA(c28051Cd3);
                int iAtr2 = ((FbSharedPreferences) c0m422.get()).Atr(c28051Cd22, -1);
                c105544xQ2.A00 = iAtr2;
                triState = c105544xQ2.A02;
                if (triState != TriState.UNSET) {
                }
                c105544xQ2.A02 = TriState.valueOf(zA03);
                c105544xQ2.A00 = iA00;
                C48c c48cPutBoolean2 = C18P.A0U(c0m422).putBoolean(c28051Cd3, zA03);
                if (iA00 == -1) {
                }
                c48cPutBoolean2.commit();
                z = true;
            }
        }
        if (z) {
            ((PushInitializer) C273418w.A0D(this.A07)).A03("PushInitializer.settingChangeRegister");
        }
    }
}
