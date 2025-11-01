package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;

/* renamed from: X.L7q, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44833L7q implements InterfaceC50466OUd {

    /* renamed from: $t */
    public final int f2646$t;
    public final Object A00;

    public C44833L7q(Object obj, int i) {
        this.f2646$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC50466OUd
    public void CMK(FbUserSession fbUserSession, int i) {
        int i2;
        C61612qq c61612qq;
        Context contextA00;
        EnumC32161Yh enumC32161Yh;
        C4G1 c4g1A00;
        C32171Yi c32171Yi;
        C5JB c5jb;
        switch (this.f2646$t) {
            case 0:
                i2 = 1;
                if (i == 1) {
                    C5JB c5jb2 = (C5JB) this.A00;
                    c61612qq = c5jb2.A00;
                    contextA00 = FbInjector.A00();
                    enumC32161Yh = EnumC32161Yh.FBNS;
                    c4g1A00 = ((C32151Yg) c5jb2.A02.get()).A00(enumC32161Yh);
                    c32171Yi = c5jb2.A04;
                    c5jb = c5jb2;
                    break;
                } else {
                    return;
                }
            case 1:
                i2 = 1;
                if (i == 1) {
                    C5J8 c5j8 = (C5J8) this.A00;
                    c61612qq = c5j8.A01;
                    contextA00 = c5j8.A00;
                    enumC32161Yh = EnumC32161Yh.FBNS_LITE;
                    c4g1A00 = ((C32151Yg) c5j8.A02.get()).A00(enumC32161Yh);
                    c32171Yi = c5j8.A04;
                    c5jb = c5j8;
                    break;
                } else {
                    return;
                }
            default:
                if (C5JD.A0G.contains(Integer.valueOf(i))) {
                    FbUserSession fbUserSession2 = C19p.A07;
                    C5JD c5jd = (C5JD) this.A00;
                    AbstractC93754aD.A1E(c5jd.A06);
                    c5jd.A09.A08("INVALID_TOKEN", String.valueOf(i));
                    c5jd.A03(i);
                    return;
                }
                return;
        }
        C5JF c5jfA05 = c61612qq.A05(contextA00, c4g1A00, enumC32161Yh, c32171Yi);
        c5jfA05.A08("INVALID_TOKEN", String.valueOf(i2));
        c5jfA05.A02.A07();
        c5jb.Cm4(fbUserSession);
    }
}
