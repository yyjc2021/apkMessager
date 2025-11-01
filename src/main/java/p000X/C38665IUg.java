package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.modelutil.BaseModelWithTree;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.IUg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38665IUg extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C56521SCc A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L6Q A02;

    public C38665IUg() {
        super("SottoPaywallPluginComponent");
    }

    public static IJ1 A05(C41681s6 c41681s6) {
        C38665IUg c38665IUg = new C38665IUg();
        IJ1 ij1 = new IJ1(c38665IUg, c41681s6, 0, 0);
        ij1.A03 = new String[]{"fbUserSession", "playbackController", "sottoVideoContent"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        ij1.A02 = bitSetA1D;
        ij1.A01 = c38665IUg;
        ij1.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ij1;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        AbstractC36437HSs.A1R(c45111yWA00, 900907473652242L);
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        BaseModelWithTree baseModelWithTreeA0K;
        IWB iwb = (IWB) AbstractC165617oR.A0K(c41681s6);
        C56521SCc c56521SCc = this.A01;
        L6Q l6q = this.A02;
        boolean z = iwb.A00;
        C24750yX.A0G(c56521SCc, 2);
        if (l6q != null) {
            l6q.D0L(EnumC105054wK.A2A, z);
        }
        if (!z || (baseModelWithTreeA0K = c56521SCc.A0K(1307399345)) == null) {
            return null;
        }
        C124755u4 c124755u4 = (C124755u4) JD5.A00(baseModelWithTreeA0K, C124755u4.class, 369377121);
        C38393IJq c38393IJqA05 = C38677IUs.A05(c41681s6);
        c38393IJqA05.A2P(c124755u4);
        c38393IJqA05.A01.A06 = true;
        c38393IJqA05.A29("sotto_paywall");
        return c38393IJqA05.A2N();
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IWB();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        IWB iwb = (IWB) abstractC64162vT;
        FbUserSession fbUserSession = this.A00;
        C56521SCc c56521SCc = this.A01;
        AbstractC93764aE.A0j(0, c41681s6, fbUserSession, c56521SCc);
        Context context = c41681s6.A0C;
        C95214d3 c95214d3 = (C95214d3) AbstractC165607oQ.A13(context, 49561);
        Executor executorA1F = AbstractC93734aB.A1F(16421);
        c95214d3.A0D(fbUserSession, KJX.A01(c41681s6, 32), c56521SCc.A0W(), C18P.A0i(), executorA1F, false);
        C4IX c4ix = (C4IX) AnonymousClass039.A00(context, C4IX.class);
        if (c4ix != null) {
            c4ix.A5G(new C37809Hxr(c4ix, c95214d3));
        }
        iwb.A00 = true;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A02, this.A01};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
