package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.7wn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169947wn implements InterfaceC22220Ahx {
    public final Context A00;
    public final C273418w A01 = C273318u.A00(67683);
    public final C273418w A02 = C273518x.A00(3);
    public final InterfaceC875945w A03;
    public final FbUserSession A04;

    public C169947wn(Context context, FbUserSession fbUserSession, InterfaceC875945w interfaceC875945w) {
        this.A04 = fbUserSession;
        this.A00 = context;
        this.A03 = interfaceC875945w;
    }

    @Override // p000X.InterfaceC22220Ahx
    public C29X Azk(InterfaceC164647mX interfaceC164647mX, boolean z) {
        C24750yX.A0G(interfaceC164647mX, 2);
        C29Y c29y = C29X.A02;
        return AbstractC165627oS.A0Y(C61692qy.A01(AbstractC165637oT.A0S(C61682qx.A00(null, C0RG.A0A, 0, AbstractC165617oR.A03()), C0RG.A00, z ? C28u.FLEX_END : C28u.FLEX_START), C0RG.A1G, C187128rE.A00(this, interfaceC164647mX, 44), 2), C0RG.A0Y, C187128rE.A00(this, interfaceC164647mX, 45));
    }

    @Override // p000X.InterfaceC22220Ahx
    public String Azl(InterfaceC21908AcS interfaceC21908AcS) {
        return C18N.A0t(this.A00, 2132023233);
    }

    @Override // p000X.InterfaceC22220Ahx
    public C29V Azm() {
        return C29V.A07;
    }

    @Override // p000X.InterfaceC22220Ahx
    public C29T Azn() {
        return C29T.A05;
    }

    @Override // p000X.InterfaceC22220Ahx
    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
        C186258ph c186258ph;
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        if (!((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A0A, 36321438910989927L) || !(interfaceC164647mX instanceof C113955Wf) || !AbstractC141906kR.A00(((C113955Wf) interfaceC164647mX).A04.toString()) || (c186258ph = (C186258ph) interfaceC164647mX.B09(C131106Et.A00)) == null || !c186258ph.A00) {
            return false;
        }
        PackageManager packageManager = this.A00.getPackageManager();
        C273418w.A0G(this.A01);
        return !C111455Kn.A05(packageManager, "com.instagram.barcelona");
    }
}
