package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.messaging.media.viewer.theme.MediaViewerTheme;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bqf */
/* loaded from: classes6.dex */
public final class C25112Bqf extends C1H4 {
    public C0X0 A00;
    public LifecycleOwner A01;
    public FbUserSession A02;
    public MediaViewerTheme A03;
    public ThreadKey A04;
    public MediaMessageItem A05;
    public MigColorScheme A06;
    public Function1 A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    public static final void A05(Context context, FbUserSession fbUserSession, BSV bsv, C25112Bqf c25112Bqf) {
        CKZ ckz = c25112Bqf.A09 ? CKZ.A0H : CKZ.A0I;
        if (!c25112Bqf.A0A) {
            C22367AkT c22367AkTA0G = C18O.A0G();
            if (c22367AkTA0G != null) {
                c22367AkTA0G.A0A(context, c25112Bqf.A00, bsv, c25112Bqf.A04, ckz, null, C18O.A0e(), C29962E3d.A00(c25112Bqf, 32), true, true);
                return;
            }
            return;
        }
        C126565xc c126565xc = (C126565xc) AbstractC272018e.A05(100098);
        C22367AkT c22367AkTA0G2 = C18O.A0G();
        if (c22367AkTA0G2 != null) {
            C0X0 c0x0 = c25112Bqf.A00;
            String strA0e = C18O.A0e();
            ThreadKey threadKey = c25112Bqf.A04;
            boolean z = !c126565xc.A01(fbUserSession, threadKey);
            String strA00 = AnonymousClass000.A00(7);
            C28543DcX c28543DcX = new C28543DcX();
            c28543DcX.A02 = strA00;
            c28543DcX.A00 = threadKey;
            c28543DcX.A01 = XplatRemoteAsset.UNKNOWN;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c22367AkTA0G2.A07(context, c0x0, c25112Bqf.A01, bsv, threadKey, ckz, c28543DcX, strA0e, C18O.A0e(), C22602AoL.A01(c25112Bqf, 25), false, z, false);
        }
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c479229a, 0);
        Object objA00 = C2J4.A00(c479229a, C29214Doz.A00, new Object[0]);
        Object objA002 = C2J4.A00(c479229a, C22782ArZ.A01(this, 19), new Object[0]);
        MigColorScheme migColorScheme = this.A06;
        int iB7S = migColorScheme.B7S();
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, objA002, 2));
        boolean z = this.A08;
        C29X c29xA0K = z ? AbstractC22362AkN.A0K(c29xA0d, 8.0d, 0) : AbstractC22362AkN.A0G(c29xA0d, 16.0d, 0);
        Integer num2 = C0RG.A0N;
        C29X c29xA01 = C61692qy.A01(AbstractC165637oT.A0R(c29xA0K, num2, 2, true), num2, AbstractC480029j.A08(c479229a, 2132021947), 0);
        C28u c28u = C28u.CENTER;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long jA0B = AbstractC165627oS.A0B();
        long jA0G = AbstractC165627oS.A0G();
        C29X c29xA00 = C61682qx.A00(null, C0RG.A07, 0, jA0B);
        Integer num3 = C0RG.A1G;
        C29X c29xA012 = C61692qy.A01(AbstractC165627oS.A0Y(AbstractC22362AkN.A0U(c29xA00, AbstractC165607oQ.A0s(num3, 0, jA0B), 0, jA0G), C0RG.A0Y, C22403Al3.A02(this, objA00, 44)), num3, new C29972E3n(47, c2h4A0V, objA00, this), 2);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2GG c2ggA05 = C2GF.A05(c41681s63);
        AbstractC49322Fi.A00(c2ggA05, AbstractC165647oU.A0P(null, num, 0, AbstractC165627oS.A0E()));
        if (!z) {
            iB7S = migColorScheme.AYk();
        }
        c2ggA05.A2P(iB7S);
        AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A7v, c45761zkA0K);
        AbstractC165617oR.A17(c2ggA05, c2h4A0V2);
        C2HE c2heA05 = C2H9.A05(c41681s63, 0);
        AbstractC22352AkD.A1O(c2heA05);
        c2heA05.A1o(c28u);
        c2heA05.A2p(migColorScheme);
        AbstractC165607oQ.A1S(c2heA05, c2h4A0V2, 2132021948);
        c2heA05.A2n(z ? C29V.A09 : C29V.A0G);
        c2heA05.A1t(AnonymousClass277.START, 2.0f);
        AbstractC165627oS.A1H(c2heA05.A2N(), c41681s62, c2h4A0V2, c2h4A0V, c29xA012);
        return C2H5.A0Z(c41681s6, c2h4A0V, c29xA01);
    }
}
