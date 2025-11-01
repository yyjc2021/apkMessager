package com.facebook.messaging.quicksnap.repository;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.google.common.util.concurrent.SettableFuture;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC272018e;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C112695Px;
import p000X.C29004Dku;
import p000X.C31481Sx;
import p000X.C5L7;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class MsgrQuicksnapThreadkeyRepositoryImpl {
    public FbUserSession A00;

    /* JADX WARN: Removed duplicated region for block: B:44:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A00(String str, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004DkuA00;
        ThreadKey threadKey;
        if (C29004Dku.A02(49, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i = c29004DkuA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(this, interfaceC09350Kg, 49);
            }
        }
        Object objA00 = c29004DkuA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004DkuA00.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                if (str.length() == 0) {
                    return null;
                }
                AbstractC272018e.A05(68485);
                C112695Px c112695Px = (C112695Px) AbstractC93754aD.A0l(82912);
                User userA0i = AbstractC22355AkG.A0i(AbstractC22352AkD.A0g(), str);
                if (C31481Sx.A00()) {
                    return null;
                }
                SettableFuture settableFutureA04 = c112695Px.A04(this.A00, userA0i, false);
                c29004DkuA00.A01 = str;
                c29004DkuA00.A00 = 1;
                objA00 = C5L7.A00(settableFutureA04, c29004DkuA00);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
            }
            threadKey = (ThreadKey) objA00;
        } catch (Exception unused) {
            threadKey = null;
        }
        if (threadKey == null || !threadKey.A1B()) {
            return null;
        }
        return threadKey;
    }
}
