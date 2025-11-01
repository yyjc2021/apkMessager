package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;

/* loaded from: classes9.dex */
public final class L8U implements InterfaceC50466OUd {

    /* renamed from: $t */
    public final int f2657$t;
    public final Object A00;

    public L8U(Object obj, int i) {
        this.f2657$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC50466OUd
    public void CMK(FbUserSession fbUserSession, int i) {
        C61612qq c61612qq;
        Context contextA00;
        EnumC32161Yh enumC32161Yh;
        C4G1 c4g1;
        C32171Yi c32171Yi;
        L8W l8w;
        if (this.f2657$t != 0) {
            if (i != 1) {
                return;
            }
            NyK nyK = (NyK) this.A00;
            c61612qq = nyK.A01;
            contextA00 = FbInjector.A00();
            enumC32161Yh = EnumC32161Yh.NNA;
            c4g1 = nyK.A02;
            c32171Yi = nyK.A04;
            l8w = nyK;
        } else {
            if (i != 1) {
                return;
            }
            L8W l8w2 = (L8W) this.A00;
            c61612qq = l8w2.A02;
            contextA00 = FbInjector.A00();
            enumC32161Yh = EnumC32161Yh.ADM;
            c4g1 = l8w2.A04;
            c32171Yi = l8w2.A06;
            l8w = l8w2;
        }
        C5JF c5jfA05 = c61612qq.A05(contextA00, c4g1, enumC32161Yh, c32171Yi);
        c5jfA05.A08("INVALID_TOKEN", String.valueOf(1));
        c5jfA05.A02.A07();
        l8w.Cm4(fbUserSession);
    }
}
