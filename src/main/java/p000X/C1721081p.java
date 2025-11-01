package p000X;

import android.content.Context;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.81p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1721081p implements InterfaceC30531Og {
    public final Context A00;

    @NeverInline
    public C1721081p(Context context) {
        C24750yX.A0G(context, 1);
        this.A00 = context;
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnInvisible")) {
            throw C18P.A0c(str);
        }
        C52Q c52q = (C52Q) C28231Dh.A01(this.A00, 114726);
        EnumC105054wK enumC105054wK = EnumC105054wK.A2Y;
        synchronized (c52q) {
            try {
                C52Q.A06(enumC105054wK, c52q, true, false);
            } finally {
            }
        }
    }
}
