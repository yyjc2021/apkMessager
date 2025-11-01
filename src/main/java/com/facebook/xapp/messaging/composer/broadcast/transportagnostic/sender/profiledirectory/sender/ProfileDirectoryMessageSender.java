package com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.profiledirectory.sender;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.init.MobileConfigSessionlessInit;
import com.facebook.xapp.messaging.profiledirectory.model.ProfileDirectorySummary;
import p000X.AbstractC18180ln;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22364AkP;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.BTP;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0C4;
import p000X.C0Es;
import p000X.C1070751e;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C29001Dkr;
import p000X.C2C2;
import p000X.C2CD;
import p000X.C37781kC;
import p000X.C41739Jmk;
import p000X.C5W2;
import p000X.C6EQ;
import p000X.GM2;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class ProfileDirectoryMessageSender {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;

    /* JADX WARN: Removed duplicated region for block: B:57:0x0184  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(ThreadKey threadKey, ProfileDirectorySummary profileDirectorySummary, C5W2 c5w2, String str, String str2, InterfaceC09350Kg interfaceC09350Kg) {
        C29001Dkr c29001Dkr;
        ProfileDirectoryMessageSender profileDirectoryMessageSender;
        String str3;
        Bitmap bitmap;
        Bitmap bitmap2;
        ThreadKey threadKey2 = threadKey;
        C5W2 c5w22 = c5w2;
        ProfileDirectorySummary profileDirectorySummary2 = profileDirectorySummary;
        String str4 = str;
        String str5 = str2;
        if (C29001Dkr.A00(6, interfaceC09350Kg)) {
            c29001Dkr = (C29001Dkr) interfaceC09350Kg;
            int i = c29001Dkr.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29001Dkr.A00 = i - Integer.MIN_VALUE;
            } else {
                c29001Dkr = new C29001Dkr(this, interfaceC09350Kg, 6);
            }
        }
        Object objA01 = c29001Dkr.A07;
        C0AY c0ay = C0AY.A02;
        int i2 = c29001Dkr.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            String str6 = profileDirectorySummary2.A04;
            c29001Dkr.A01 = this;
            c29001Dkr.A02 = threadKey2;
            c29001Dkr.A03 = c5w22;
            c29001Dkr.A04 = profileDirectorySummary2;
            c29001Dkr.A05 = str4;
            c29001Dkr.A06 = str5;
            c29001Dkr.A00 = 1;
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(str6);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            if (uriA04 == null) {
                objA01 = null;
            } else {
                C2CD c2cdA0J = AbstractC22364AkP.A0J(uriA04);
                C41739Jmk c41739Jmk = (C41739Jmk) C273418w.A0D(this.A02);
                C24750yX.A0F(c2cdA0J);
                objA01 = c41739Jmk.A01(c2cdA0J, c29001Dkr);
            }
            if (objA01 == c0ay) {
                return c0ay;
            }
            profileDirectoryMessageSender = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
                return C0Es.A00;
            }
            str5 = (String) c29001Dkr.A06;
            str4 = (String) c29001Dkr.A05;
            profileDirectorySummary2 = (ProfileDirectorySummary) c29001Dkr.A04;
            c5w22 = (C5W2) c29001Dkr.A03;
            threadKey2 = (ThreadKey) c29001Dkr.A02;
            profileDirectoryMessageSender = (ProfileDirectoryMessageSender) c29001Dkr.A01;
            C0AX.A01(objA01);
        }
        BTP btp = (BTP) objA01;
        C37781kC c37781kC = (C37781kC) C273418w.A0D(profileDirectoryMessageSender.A04);
        long j = threadKey2.A01;
        C273418w.A0G(profileDirectoryMessageSender.A05);
        boolean zA1X = C18N.A1X(AbstractC93734aB.A0o(profileDirectoryMessageSender.A01, 0), 72342711147439148L);
        int i3 = MobileConfigSessionlessInit.SYNC_UPDATE_WAIT_TIME_MS;
        if (zA1X) {
            i3 = 2014;
        }
        String str7 = profileDirectorySummary2.A00;
        String str8 = c5w22.A03;
        String str9 = profileDirectorySummary2.A07;
        String str10 = profileDirectorySummary2.A06;
        Integer numA0k = AbstractC22352AkD.A0k(1);
        Integer numA0k2 = AbstractC22352AkD.A0k(3);
        String strA00 = GM2.A00(Bitmap.CompressFormat.JPEG, btp != null ? (Bitmap) btp.A00 : null, (C37781kC) C273418w.A0D(profileDirectoryMessageSender.A04), 100);
        if (strA00 == null) {
            strA00 = "";
        }
        if (btp == null || (str3 = btp.A02) == null) {
            str3 = "image/jpeg";
        }
        Integer numA0k3 = (btp == null || (bitmap2 = (Bitmap) btp.A00) == null) ? null : AbstractC22352AkD.A0k(bitmap2.getHeight());
        Integer numA0k4 = (btp == null || (bitmap = (Bitmap) btp.A00) == null) ? null : AbstractC22352AkD.A0k(bitmap.getWidth());
        String strA01 = C6EQ.A01(c5w22);
        Long lA0g = strA01 != null ? AbstractC18180ln.A0g(strA01) : null;
        String str11 = c5w22.A0A;
        C1070751e c1070751eA03 = c37781kC.A03(null, null, null, null, numA0k, numA0k2, numA0k3, numA0k4, null, null, lA0g, str11 != null ? AbstractC18180ln.A0g(str11) : null, null, null, str7, null, null, null, null, null, null, null, null, null, str8, null, null, str9, str10, null, strA00, str3, null, null, null, str4, str5, null, null, 0, i3, 0, j);
        c29001Dkr.A01 = null;
        c29001Dkr.A02 = null;
        c29001Dkr.A03 = null;
        c29001Dkr.A04 = null;
        c29001Dkr.A05 = null;
        c29001Dkr.A06 = null;
        c29001Dkr.A00 = 2;
        if (C2C2.A00(c1070751eA03, c29001Dkr) == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }
}
