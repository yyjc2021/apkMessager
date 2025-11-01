package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AN2 implements InterfaceC22152Agc {
    public final C273418w A00;
    public final AnonymousClass709 A01;
    public final FbUserSession A02;
    public final C167837tF A03;
    public final InterfaceC22189AhI A04;
    public final InterfaceC147926v3 A05;
    public final boolean A06;

    @NeverInline
    public AN2(FbUserSession fbUserSession, InterfaceC22189AhI interfaceC22189AhI, InterfaceC147926v3 interfaceC147926v3, boolean z) {
        C18O.A1N(fbUserSession, 1, interfaceC147926v3);
        this.A02 = fbUserSession;
        this.A04 = interfaceC22189AhI;
        this.A06 = z;
        this.A05 = interfaceC147926v3;
        this.A01 = AnonymousClass709.A0D;
        this.A00 = C273318u.A00(69203);
        this.A03 = new C167837tF();
    }

    @Override // p000X.InterfaceC22152Agc
    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
        return this.A01;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C18P.A1I(c6ba, interfaceC21908AcS);
        if (!this.A03.BZY(interfaceC21908AcS, i)) {
            return null;
        }
        C5WZ c5wz = (C5WZ) ((C131016Ek) interfaceC21908AcS).A00;
        Photo photo = (Photo) AbstractC12100Xa.A0U(c5wz.A01);
        String str = photo.A0G;
        C24750yX.A0C(str);
        FbUserSession fbUserSession = this.A02;
        String str2 = photo.A0H;
        C24750yX.A0C(str2);
        C188738uz c188738uz = (C188738uz) C273418w.A0D(this.A00);
        int i2 = photo.A02;
        int i3 = photo.A01;
        C273418w.A0G(c188738uz.A00);
        C188158tn c188158tn = new C188158tn(i2, i3);
        InterfaceC22189AhI interfaceC22189AhI = this.A04;
        Map mapAyZ = this.A05.AyZ(fbUserSession, c5wz, photo);
        boolean z = this.A06;
        C196349Nd c196349Nd = new C196349Nd();
        c196349Nd.A00 = fbUserSession;
        c196349Nd.A05 = str;
        c196349Nd.A04 = str2;
        c196349Nd.A01 = c6ba;
        c196349Nd.A02 = c188158tn;
        c196349Nd.A03 = interfaceC22189AhI;
        c196349Nd.A06 = mapAyZ;
        c196349Nd.A07 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c196349Nd;
    }
}
