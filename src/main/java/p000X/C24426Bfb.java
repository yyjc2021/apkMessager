package p000X;

import android.content.res.Resources;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.storagemanagement.mediamanager.model.MediaItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bfb */
/* loaded from: classes6.dex */
public final class C24426Bfb extends C1H4 {
    public FbUserSession A00;
    public C27012CnO A01;
    public MediaItem A02;
    public MigColorScheme A03;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C53C c53c;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        MigColorScheme migColorScheme = this.A03;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iBHB), 2));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C27012CnO c27012CnO = this.A01;
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        int i = AbstractC93944aY.A00;
        C141436jZ c141436jZA0W = AbstractC22363AkO.A0W(c2h4A0V, 2132025380);
        c141436jZA0W.A06 = migColorScheme;
        AbstractC22353AkE.A1E(EnumC34131dQ.A2q, c45761zkA0O, c141436jZA0W);
        C114015Wm c114015WmA00 = DSI.A00(c141436jZA0W, c27012CnO, 91);
        C141436jZ c141436jZ = new C141436jZ("");
        c141436jZ.A06 = migColorScheme;
        c141436jZ.A00 = c45761zkA0O.A01();
        C114015Wm c114015WmA002 = DSI.A00(c141436jZ, c27012CnO, 90);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s62);
        c93934aXA05.A2c(true);
        AbstractC22357AkI.A1L(migColorScheme, c93934aXA05, zA1b);
        c93934aXA05.A2Y(AbstractC16250gj.A1H(c114015WmA00, c114015WmA002));
        AbstractC22358AkJ.A1I(c2h4A0V, c93934aXA05, C28260DSg.A00(c27012CnO, 46));
        FbUserSession fbUserSession = this.A00;
        MediaItem mediaItem = this.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        int iA05 = AbstractC165637oT.A05(c2h4A0V, AbstractC22352AkD.A00(enumC45451zD)) * 2;
        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s62);
        int iA02 = (resourcesA09.getDisplayMetrics().heightPixels - iA05) - AbstractC165617oR.A02(c2h4A0V, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190039));
        int i2 = resourcesA09.getDisplayMetrics().widthPixels - iA05;
        MediaItem mediaItem2 = this.A02;
        float f = mediaItem2.A01 / mediaItem2.A00;
        int i3 = (int) (i2 / f);
        int iMin = Math.min(i3, iA02);
        if (iMin < i3) {
            i2 = (int) (iMin * f);
        }
        IFC ifc = new IFC(i2, iMin, 6);
        C29X c29xA0P = AbstractC22362AkN.A0P(AbstractC165647oU.A0Q(AbstractC165637oT.A0Q(null, num, migColorScheme.BHB(), 2), C0RG.A01, num, 100.0f, zA1b ? 1 : 0), AbstractC22352AkD.A00(enumC45451zD), zA1b ? 1 : 0);
        C28u c28u = C28u.CENTER;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C29X c29xA0Q = AbstractC165637oT.A0Q(null, num, migColorScheme.BHB(), 2);
        int i4 = ifc.A00;
        C29X c29xA00 = C61682qx.A00(c29xA0Q, C0RG.A0C, zA1b ? 1 : 0, i4 | 9221401712017801216L);
        int i5 = ifc.A01;
        C29X c29xA0N = AbstractC165637oT.A0N(c29xA00, AbstractC165607oQ.A0s(num, zA1b ? 1 : 0, i5 | 9221401712017801216L), num, c28u, 1);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C24750yX.A0G(mediaItem, zA1b ? 1 : 0);
        if (C24750yX.areEqual(mediaItem.A0F, "video/mp4")) {
            C24750yX.A0G(fbUserSession, 1);
            ILY ily = new ILY();
            ily.A00 = fbUserSession;
            ily.A02 = mediaItem;
            ily.A01 = ifc;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c53c = ily;
        } else {
            C53E c53eA0L = AbstractC22353AkE.A0L(c2h4A0V3);
            c53eA0L.A0V(i5 / i4);
            c53eA0L.A19(i4);
            c53eA0L.A1J(i5);
            String str = mediaItem.A0E;
            C24750yX.A0C(str);
            c53eA0L.A2P(Uri.parse(str));
            C53G c53gA0Q = AbstractC165627oS.A0Q();
            ((HTF) c53gA0Q).A0D = zA1b;
            AbstractC22358AkJ.A19(c53eA0L, c53gA0Q, C53U.A00(AbstractC22358AkJ.A01(c2h4A0V3, AbstractC480029j.A05(c2h4A0V3, C01882._name_removed__res_0x7f19000a))));
            C53C c53cA0F = AbstractC22352AkD.A0F(c53eA0L);
            C24750yX.A0F(c53cA0F);
            c53c = c53cA0F;
        }
        c2h4A0V3.A00(c53c);
        MediaItem mediaItem3 = this.A02;
        C24750yX.A0G(mediaItem3, zA1b ? 1 : 0);
        C29X c29xA0V = AbstractC22362AkN.A0V(null, AbstractC22357AkI.A0c(), 1, C24750yX.areEqual(mediaItem3.A0F, "video/mp4") ? AbstractC480029j.A05(c2h4A0V3, C01882._name_removed__res_0x7f190043) : C18O.A05(EnumC45451zD.A07));
        C41681s6 c41681s64 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
        MigColorScheme migColorScheme2 = this.A03;
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(migColorScheme2, 2);
        C24283BdI c24283BdI = new C24283BdI();
        c24283BdI.A00 = fbUserSession;
        c24283BdI.A02 = migColorScheme2;
        c24283BdI.A01 = mediaItem3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165627oS.A1I(c24283BdI, c41681s64, c2h4A0V4, c2h4A0V3, c29xA0V);
        c2h4A0V2.A00(C2H5.A08(c41681s63, c2h4A0V3, c29xA0N));
        return AbstractC165607oQ.A0Y(C2H5.A07(c41681s62, c2h4A0V2, c29xA0P), c41681s6, c2h4A0V, c29xA0d);
    }
}
