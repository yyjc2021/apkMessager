package com.oculus.auth.libraries.accountauth;

import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C28996Dkm;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public abstract class AccountAuthProviderImpl {
    /* JADX WARN: Removed duplicated region for block: B:35:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(InterfaceC09350Kg interfaceC09350Kg) {
        C28996Dkm c28996Dkm;
        if (C28996Dkm.A00(4, interfaceC09350Kg)) {
            c28996Dkm = (C28996Dkm) interfaceC09350Kg;
            int i = c28996Dkm.A01;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28996Dkm.A01 = i - Integer.MIN_VALUE;
            } else {
                c28996Dkm = new C28996Dkm(null, interfaceC09350Kg, 4);
            }
        }
        Object obj = c28996Dkm.A03;
        int i2 = c28996Dkm.A01;
        if (i2 == 0) {
            C0AX.A01(obj);
            throw AnonymousClass001.A0R("fbAccount");
        }
        if (i2 != 1 && i2 != 2) {
            throw AnonymousClass001.A0N();
        }
        try {
            C0AX.A01(obj);
            return obj;
        } catch (Exception unused) {
            throw AnonymousClass001.A0R("logger");
        }
    }
}
