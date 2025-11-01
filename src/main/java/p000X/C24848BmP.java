package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import redex.C$StoreFenceHelper;

/* renamed from: X.BmP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24848BmP extends C1H4 {
    public float A00;
    public float A01;
    public float A02;
    public int A03;
    public FbUserSession A04;
    public InterfaceC44277Kty A05;
    public BQP A06;
    public MediaMessageItem A07;
    public MigColorScheme A08;
    public InterfaceC147926v3 A09;
    public C1727985d A0A;
    public AbstractC188088tg A0B;
    public InterfaceC22192AhL A0C;
    public Long A0D;
    public boolean A0E;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C26T c26tA0L;
        C1727985d c1727985d;
        C24750yX.A0G(c479229a, 0);
        BQP bqp = this.A06;
        boolean z = bqp.A06;
        float f = this.A02;
        float f2 = f;
        float f3 = this.A00;
        if (z) {
            f *= f3;
        } else {
            f2 = f * f3;
        }
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        MediaMessageItem mediaMessageItem = this.A07;
        C1282862g c1282862g = (C1282862g) C29691Dwk.A00(c479229a, this, new Object[]{mediaMessageItem != null ? Integer.valueOf(mediaMessageItem.AuJ()) : null, this.A0B}, 10);
        C29Y c29y = C29X.A02;
        C29X c29xA0J = AbstractC165637oT.A0J(C61682qx.A00(null, C0RG.A00, 0, AbstractC22352AkD.A04(f)), f2, 0);
        int i = this.A03;
        C29X c29xA01 = C61692qy.A01(c29xA0J, C0RG.A08, AbstractC10760Rg.A0V("media_grid_item_component_", i), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A04;
        Integer num = bqp.A04;
        Uri uri = bqp.A03;
        boolean z2 = bqp.A07;
        long j = bqp.A02;
        float f4 = this.A01;
        MigColorScheme migColorScheme = this.A08;
        InterfaceC44277Kty interfaceC44277Kty = this.A05;
        boolean z3 = this.A0E;
        InterfaceC147926v3 interfaceC147926v3 = this.A09;
        AbstractC36457HTv abstractC36457HTv = (c1282862g == null || (c1727985d = this.A0A) == null) ? null : (AbstractC36457HTv) c1727985d.A00.getValue();
        InterfaceC22192AhL interfaceC22192AhL = this.A0C;
        Long l = this.A0D;
        C18O.A1L(fbUserSession, 1, num);
        C24750yX.A0G(migColorScheme, 10);
        C25139Br6 c25139Br6 = new C25139Br6();
        c25139Br6.A06 = fbUserSession;
        c25139Br6.A03 = i;
        c25139Br6.A0C = num;
        c25139Br6.A02 = f;
        c25139Br6.A01 = f2;
        c25139Br6.A05 = uri;
        c25139Br6.A0E = z2;
        c25139Br6.A04 = j;
        c25139Br6.A00 = f4;
        c25139Br6.A09 = migColorScheme;
        c25139Br6.A08 = interfaceC44277Kty;
        c25139Br6.A0F = z3;
        c25139Br6.A0A = interfaceC147926v3;
        c25139Br6.A07 = abstractC36457HTv;
        c25139Br6.A0B = interfaceC22192AhL;
        c25139Br6.A0D = l;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c25139Br6);
        if (mediaMessageItem == null || !mediaMessageItem.BY4()) {
            c26tA0L = null;
        } else {
            C28u c28u = C28u.FLEX_END;
            EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_START;
            C2GD c2gd = C2GD.ABSOLUTE;
            C29X c29xA00 = C61682qx.A00(C61692qy.A01(null, C0RG.A0Y, c2gd, 1), C0RG.A01, 1, AbstractC165617oR.A04());
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C2GG c2ggA0K = AbstractC22353AkE.A0K(c2h4A0V2);
            AbstractC165617oR.A16(c2ggA0K, EnumC34131dQ.A4G, c45761zkA0O);
            c2ggA0K.A2R(C01872._name_removed__res_0x7f1801a0);
            c2ggA0K.A25(c2gd);
            c2ggA0K.A23(AnonymousClass277.END, 2132344837);
            c2ggA0K.A1N(2132344837);
            AbstractC165617oR.A17(c2ggA0K, c2h4A0V2);
            c26tA0L = C2H5.A0L(c41681s62, c2h4A0V2, c29xA00, c28u, enumC49622Gn);
        }
        c2h4A0V.A00(c26tA0L);
        return AbstractC165607oQ.A0a(c1282862g != null ? new C9O6(c45761zkA0O, c1282862g, false, false) : null, c41681s6, c2h4A0V, c29xA01);
    }
}
