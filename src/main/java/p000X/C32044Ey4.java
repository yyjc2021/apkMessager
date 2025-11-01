package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ey4, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32044Ey4 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C35454GsY A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;
    public static final CallerContext A04 = CallerContext.A0B("LinkPreviewComponentSpec");
    public static final int A03 = AbstractC22353AkE.A02();

    public C32044Ey4() {
        super("LinkPreviewComponent");
    }

    public static C31861Eue A05(C41681s6 c41681s6) {
        C32044Ey4 c32044Ey4 = new C32044Ey4();
        C31861Eue c31861Eue = new C31861Eue(c32044Ey4, c41681s6, 0, 0);
        c31861Eue.A03 = new String[]{"colorScheme", "fbUserSession", "previewModel"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c31861Eue.A02 = bitSetA1D;
        c31861Eue.A01 = c32044Ey4;
        c31861Eue.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31861Eue;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C53C c53c;
        C2H9 c2h9A2N;
        FbUserSession fbUserSession = this.A00;
        C35454GsY c35454GsY = this.A01;
        MigColorScheme migColorScheme = this.A02;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0W(fbUserSession, c35454GsY, migColorScheme);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0J();
        Uri uri = c35454GsY.A00;
        C53E c53eA06 = C53C.A06(c41681s6);
        if (uri == null) {
            c53eA06.A0a(80.0f);
            c53eA06.A0p(0.0f);
            c53eA06.A2T(A04);
            c53eA06.A0D();
            c53c = c53eA06.A00;
            C24750yX.A0C(c53c);
        } else {
            C53G c53gA0E = AbstractC165607oQ.A0E();
            c53gA0E.A02(C01892.external_share_image_placeholder);
            ((HTF) c53gA0E).A05 = C53U.A01(AbstractC81593qX.A02(18.0f), 0.0f, 0.0f, AbstractC81593qX.A02(18.0f));
            AbstractC165617oR.A18(c53eA06, c53gA0E);
            c53eA06.A2S(C53Y.A01(C2F8.A01(uri).A04()));
            c53eA06.A2T(A04);
            c53eA06.A0p(100.0f);
            c53eA06.A0D();
            c53c = c53eA06.A00;
        }
        anonymousClass273A01.A2P(c53c);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.LEFT;
        float f = A03;
        c26uA01.A1t(anonymousClass277, f);
        c26uA01.A1t(AnonymousClass277.RIGHT, f);
        c26uA01.A2V();
        String str = c35454GsY.A04;
        if (str == null) {
            c2h9A2N = null;
        } else {
            C2HE c2heA0i = AbstractC22359AkK.A0i(c41681s6, str, false);
            c2heA0i.A2o(C29T.A0E);
            c2heA0i.A2U();
            c2heA0i.A2p(migColorScheme);
            c2heA0i.A2g(1);
            c2heA0i.A2R();
            c2h9A2N = c2heA0i.A2N();
        }
        c26uA01.A2P(c2h9A2N);
        C2H9 c2h9A2N2 = null;
        String str2 = c35454GsY.A05;
        if (str2 != null && str2.length() != 0) {
            C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
            AbstractC165627oS.A1O(c2heA0o, str2);
            c2heA0o.A2p(migColorScheme);
            c2heA0o.A2g(2);
            c2heA0o.A2R();
            c2h9A2N2 = c2heA0o.A2N();
        }
        anonymousClass273A01.A2P(AbstractC165607oQ.A0X(c26uA01, c2h9A2N2));
        anonymousClass273A01.A1Q(AbstractC203189kL.A00(C41681s6.A00(c41681s6), migColorScheme));
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }
}
