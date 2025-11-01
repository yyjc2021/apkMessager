package p000X;

import android.content.Context;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import redex.C$StoreFenceHelper;

/* renamed from: X.4eJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C95874eJ {
    public final Context A00;
    public final InterfaceC88444Ad A01;
    public final C1MS A02;
    public final InterfaceC89474Fi A03;
    public final C94954cU A04;
    public final C94964cV A05;
    public final AnonymousClass067 A06;
    public final int A07;
    public final int A08;
    public final InterfaceC881148p A09;
    public final InterfaceC90324Jj A0A;
    public final Class A0B;
    public final String A0C;
    public final boolean A0D;
    public final boolean A0E;

    @NeverInline
    public C95874eJ(Context context, InterfaceC88444Ad interfaceC88444Ad, C1MS c1ms, InterfaceC881148p interfaceC881148p, InterfaceC89474Fi interfaceC89474Fi, C94954cU c94954cU, C94964cV c94964cV, InterfaceC90324Jj interfaceC90324Jj, AnonymousClass067 anonymousClass067, Class cls, String str, int i, int i2, boolean z, boolean z2) {
        this.A00 = context;
        this.A03 = interfaceC89474Fi;
        this.A04 = c94954cU;
        this.A06 = anonymousClass067;
        this.A09 = interfaceC881148p;
        this.A0B = cls;
        this.A05 = c94964cV;
        this.A07 = i;
        this.A0C = str;
        this.A0A = interfaceC90324Jj;
        this.A0E = z;
        this.A08 = i2;
        this.A02 = c1ms;
        this.A01 = interfaceC88444Ad;
        this.A0D = z2;
    }

    public C96064ef A00() {
        Context context = this.A00;
        C40X c40xA00 = C40X.A00(!C95094ck.A00(context).A01());
        File file = new File(AbstractC14970eT.A00(context, 1543572765), this.A0C);
        file.mkdirs();
        InterfaceC89474Fi interfaceC89474Fi = this.A03;
        int iBEj = interfaceC89474Fi.BEj();
        int iAqy = interfaceC89474Fi.Aqy();
        int iAca = interfaceC89474Fi.Aca();
        C94954cU c94954cU = this.A04;
        AnonymousClass067 anonymousClass067 = this.A06;
        String strA00 = AbstractC056202d.A00();
        if (strA00 == null) {
            strA00 = XplatRemoteAsset.UNKNOWN;
        }
        C95354dM c95354dM = new C95354dM(this.A02, c94954cU, c40xA00, anonymousClass067, AnonymousClass001.A0F(file, strA00), iBEj, iAqy, iAca, this.A08);
        int i = this.A07;
        AnonymousClass405 anonymousClass405 = new AnonymousClass405(this.A05, file, 20000);
        InterfaceC881148p interfaceC881148p = this.A09;
        Class cls = this.A0B;
        InterfaceC90324Jj interfaceC90324Jj = this.A0A;
        C1MW c1mwApS = interfaceC90324Jj.ApS();
        C1MW c1mwAaw = interfaceC90324Jj.Aaw();
        boolean z = this.A0E;
        InterfaceC88444Ad interfaceC88444Ad = this.A01;
        boolean z2 = this.A0D;
        C96034ec c96034ec = new C96034ec();
        c96034ec.A0G = false;
        c96034ec.A02 = context;
        c96034ec.A00 = i;
        c96034ec.A05 = anonymousClass405;
        c96034ec.A04 = interfaceC881148p;
        c96034ec.A0B = cls;
        c96034ec.A07 = c1mwApS;
        c96034ec.A06 = c1mwAaw;
        C96034ec.A01(c96034ec);
        c96034ec.A0H = z;
        c96034ec.A03 = interfaceC88444Ad;
        c96034ec.A0D = z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C96064ef c96064ef = new C96064ef();
        c96064ef.A00 = c95354dM;
        c96064ef.A01 = c96034ec;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c96064ef;
    }
}
