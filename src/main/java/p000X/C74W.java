package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.74W, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C74W {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final InterfaceC22133AgJ A03;

    public C74W(InterfaceC22133AgJ interfaceC22133AgJ) {
        C24750yX.A0G(interfaceC22133AgJ, 1);
        this.A03 = interfaceC22133AgJ;
        this.A00 = C273518x.A00(67365);
        this.A02 = C273518x.A00(115407);
        this.A01 = C273518x.A00(67605);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A00(FbUserSession fbUserSession, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 1);
        if ((((C34331dm) this.A00.A00.get()).A03(fbUserSession, 45) || ((C40851JVd) C273418w.A0D(this.A02)).A00(fbUserSession)) && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342156605514128816L) && !((C4IH) this.A01.A00.get()).A03(C0RG.A0C)) {
            C186248pg c186248pg = (C186248pg) interfaceC164647mX.B09(C6EB.A00);
            if (c186248pg != null) {
                boolean z = c186248pg.A00;
                C143026mR c143026mR = (C143026mR) interfaceC164647mX.B09(C1296468p.A00);
                boolean z2 = (c143026mR != null ? c143026mR.A00 : null) == C0RG.A01;
                if (z && !AbstractC169707wP.A00(interfaceC164647mX) && interfaceC164647mX.B09(C169717wQ.A01) == null && !C6E4.A00(interfaceC164647mX) && !AbstractC169727wR.A00(interfaceC164647mX) && !z2 && !AbstractC169577wC.A00(interfaceC164647mX) && !AbstractC169737wS.A00(interfaceC164647mX) && this.A03.BWl(interfaceC164647mX) && !AbstractC169757wU.A00(interfaceC164647mX)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean A01(FbUserSession fbUserSession, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 1);
        if (A00(fbUserSession, interfaceC164647mX) && (!C6E4.A01(interfaceC164647mX))) {
            if (!C169567wB.A00.A01(((AK6) C1C7.A02(null, fbUserSession, 67626)).A00, interfaceC164647mX) && interfaceC164647mX.B09(C1298369i.A00) == null) {
                return true;
            }
        }
        return false;
    }

    public C74W() {
        this(C147256tw.A00);
    }
}
