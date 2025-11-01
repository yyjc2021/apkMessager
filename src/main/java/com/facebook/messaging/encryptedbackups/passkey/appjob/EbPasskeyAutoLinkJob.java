package com.facebook.messaging.encryptedbackups.passkey.appjob;

import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC27653CzO;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C104924w1;
import p000X.C18N;
import p000X.C18P;
import p000X.C21n;
import p000X.C22561Ang;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C29006Dkw;
import p000X.C462121l;
import p000X.EnumC104934w2;
import p000X.InterfaceC09350Kg;

/* loaded from: classes4.dex */
public final class EbPasskeyAutoLinkJob {
    /* JADX WARN: Removed duplicated region for block: B:57:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Enum A00(InterfaceC09350Kg interfaceC09350Kg) {
        C29006Dkw c29006Dkw;
        if (C29006Dkw.A02(24, interfaceC09350Kg)) {
            c29006Dkw = (C29006Dkw) interfaceC09350Kg;
            int i = c29006Dkw.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006Dkw.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006Dkw = new C29006Dkw(this, interfaceC09350Kg, 24);
            }
        }
        Object obj = c29006Dkw.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006Dkw.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            FbUserSession fbUserSessionA0K = C18P.A0K();
            C104924w1 c104924w1 = (C104924w1) AbstractC29061Hl.A06(fbUserSessionA0K, 82234);
            C273418w c273418wA00 = C273518x.A00(65687);
            if (!C18N.A1V(c104924w1.A01, c104924w1.A02, 36315726625515638L)) {
                return EnumC104934w2.A04;
            }
            if (((C462121l) C272118f.A01(67915)).A01() != C21n.A04) {
                return EnumC104934w2.A03;
            }
            C22561Ang c22561Ang = new C22561Ang(c273418wA00, C273318u.A00(132731), fbUserSessionA0K, null, 38);
            c29006Dkw.A00 = 1;
            if (AbstractC27653CzO.A01(c29006Dkw, c22561Ang) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return EnumC104934w2.A02;
    }
}
