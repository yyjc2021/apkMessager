package com.facebook.messaging.avatar.avatardetail.usecases;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.google.common.util.concurrent.ListenableFuture;
import p000X.AbstractC22352AkD;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0AW;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18960nH;
import p000X.C22451Alr;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C29006Dkw;
import p000X.C30333EIp;
import p000X.C5L7;
import p000X.C5QF;
import p000X.C5VS;
import p000X.HRG;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class SendAvatarDetailMessage {
    public final C273418w A00 = C273318u.A00(82625);

    /* JADX WARN: Removed duplicated region for block: B:41:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(Uri uri, FbUserSession fbUserSession, SendAvatarDetailMessage sendAvatarDetailMessage, Message message, InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451AlrA00;
        Object objA01;
        if (C22451Alr.A01(1, interfaceC09350Kg)) {
            c22451AlrA00 = (C22451Alr) interfaceC09350Kg;
            int i = c22451AlrA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451AlrA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451AlrA00 = C22451Alr.A00(sendAvatarDetailMessage, interfaceC09350Kg, 1);
            }
        }
        Object obj = c22451AlrA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451AlrA00.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            c22451AlrA00.A01 = message;
            c22451AlrA00.A00 = 1;
            objA01 = A01(uri, fbUserSession, sendAvatarDetailMessage, c22451AlrA00);
            if (objA01 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            message = (Message) c22451AlrA00.A01;
            C0AX.A01(obj);
            objA01 = ((C0AW) obj).value;
        }
        Throwable thA00 = C0AW.A00(objA01);
        if (thA00 != null) {
            C18960nH.A0H("SendAvatarDetailMessage", "Error uploading asset", thA00);
            return null;
        }
        C0AX.A01(objA01);
        String str = ((C30333EIp) objA01).A05;
        C5QF c5qf = new C5QF(message);
        c5qf.A1Y = str;
        return AbstractC93734aB.A0g(c5qf);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(Uri uri, FbUserSession fbUserSession, SendAvatarDetailMessage sendAvatarDetailMessage, InterfaceC09350Kg interfaceC09350Kg) {
        C29006Dkw c29006DkwA00;
        if (C29006Dkw.A02(11, interfaceC09350Kg)) {
            c29006DkwA00 = (C29006Dkw) interfaceC09350Kg;
            int i = c29006DkwA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006DkwA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006DkwA00 = C29006Dkw.A00(sendAvatarDetailMessage, interfaceC09350Kg, 11);
            }
        }
        Object objA00 = c29006DkwA00.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006DkwA00.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 132652);
                C5VS c5vs = new C5VS();
                c5vs.A03(uri);
                c5vs.A02();
                ListenableFuture listenableFutureDCr = ((HRG) C273418w.A0D(c273418wA02)).DCr(AbstractC93734aB.A0p(c5vs));
                C24750yX.A0C(listenableFutureDCr);
                c29006DkwA00.A00 = 1;
                objA00 = C5L7.A00(listenableFutureDCr, c29006DkwA00);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
            }
            return (C30333EIp) objA00;
        } catch (Throwable th) {
            return AbstractC22352AkD.A0u(th);
        }
    }
}
