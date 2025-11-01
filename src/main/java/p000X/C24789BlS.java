package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.BlS, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24789BlS extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public InterfaceC147926v3 A02;
    public C1727985d A03;
    public AbstractC188088tg A04;
    public InterfaceC22192AhL A05;
    public Long A06;
    public List A07;
    public Function1 A08;
    public boolean A09;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        C24750yX.A0G(c479229a, 0);
        List<MediaMessageItem> list = this.A07;
        InterfaceC44277Kty interfaceC44277Kty = (InterfaceC44277Kty) C29680DwZ.A00(c479229a, this, new Object[]{list, this.A08}, 16);
        C41681s6 c41681s6 = c479229a.A06;
        Context context = c41681s6.A0C;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190043);
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        for (MediaMessageItem mediaMessageItem : list) {
            String strA03 = C24750yX.A03(mediaMessageItem.AsZ());
            int iB3h = mediaMessageItem.B3h();
            int iB3e = mediaMessageItem.B3e();
            Uri uriBJV = mediaMessageItem.BJV();
            if (uriBJV == null) {
                uriBJV = mediaMessageItem.AsZ();
            }
            Integer num = C0RG.A00;
            C24750yX.A0G(num, 5);
            BQP bqp = new BQP();
            bqp.A05 = strA03;
            bqp.A03 = uriBJV;
            bqp.A01 = iB3h;
            bqp.A00 = iB3e;
            bqp.A04 = num;
            bqp.A07 = false;
            bqp.A02 = 0L;
            bqp.A06 = AbstractC22357AkI.A1W(iB3h, iB3e);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA1R.add(bqp);
        }
        Resources resourcesA0F = C18N.A0F(context);
        int iA00 = (int) AbstractC22360AkL.A00(resourcesA0F, C01882._name_removed__res_0x7f19001b);
        int iA002 = (int) AbstractC22360AkL.A00(resourcesA0F, C01882._name_removed__res_0x7f190008);
        int iA003 = (int) AbstractC22360AkL.A00(resourcesA0F, 2132344837);
        int iA004 = (int) AbstractC22360AkL.A00(resourcesA0F, C01882._name_removed__res_0x7f19000a);
        BQO bqo = new BQO();
        bqo.A01 = iA00;
        bqo.A02 = iA002;
        bqo.A03 = iA003;
        bqo.A05 = iA004;
        bqo.A04 = 162;
        bqo.A06 = 18;
        bqo.A07 = 2;
        bqo.A00 = 0.75f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        BTS bts = new BTS(21, 42, arrayListA1R, bqo);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A1O, 0, AbstractC165617oR.A07(dimensionPixelSize));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A01;
        boolean z = this.A09;
        InterfaceC147926v3 interfaceC147926v3 = this.A02;
        AbstractC188088tg abstractC188088tg = this.A04;
        C1727985d c1727985d = this.A03;
        InterfaceC22192AhL interfaceC22192AhL = this.A05;
        Long l = this.A06;
        C18O.A1M(fbUserSession, 1, migColorScheme);
        C24844BmL c24844BmL = new C24844BmL();
        c24844BmL.A01 = fbUserSession;
        c24844BmL.A02 = bts;
        c24844BmL.A0B = list;
        c24844BmL.A05 = migColorScheme;
        c24844BmL.A0D = false;
        c24844BmL.A04 = interfaceC44277Kty;
        c24844BmL.A03 = null;
        c24844BmL.A00 = null;
        c24844BmL.A0C = z;
        c24844BmL.A06 = interfaceC147926v3;
        c24844BmL.A08 = abstractC188088tg;
        c24844BmL.A07 = c1727985d;
        c24844BmL.A09 = interfaceC22192AhL;
        c24844BmL.A0A = l;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165617oR.A0J(c24844BmL, c41681s6, c2h4A0V, c29xA00);
    }
}
