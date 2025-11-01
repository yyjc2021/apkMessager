package com.facebook.messaging.encryptedbackups.passkey.util;

import com.facebook.common.concurrent.kotlin.CompletableFutureExtensionsKt;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18N;
import p000X.C22I;
import p000X.C22W;
import p000X.C22X;
import p000X.C23227AzL;
import p000X.C24750yX;
import p000X.C28994Dkk;
import p000X.C93844aN;
import p000X.CP8;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public abstract class EbApiResultExtensionsKt {
    /* JADX WARN: Removed duplicated region for block: B:45:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(C22I c22i, InterfaceC09350Kg interfaceC09350Kg) {
        C28994Dkk c28994Dkk;
        if (C28994Dkk.A00(0, interfaceC09350Kg)) {
            c28994Dkk = (C28994Dkk) interfaceC09350Kg;
            int i = c28994Dkk.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28994Dkk.A00 = i - Integer.MIN_VALUE;
            } else {
                c28994Dkk = new C28994Dkk(0, interfaceC09350Kg);
            }
        }
        Object objA01 = c28994Dkk.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c28994Dkk.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            c28994Dkk.A00 = 1;
            objA01 = CompletableFutureExtensionsKt.A01(c22i, c28994Dkk);
            if (objA01 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA01);
        }
        CP8 cp8 = (CP8) objA01;
        C24750yX.A0G(cp8, 0);
        if (cp8 instanceof C93844aN) {
            return new C22X(((C93844aN) cp8).A00);
        }
        if (cp8 instanceof C23227AzL) {
            return new C22W(((C23227AzL) cp8).A00);
        }
        throw C18N.A16();
    }
}
