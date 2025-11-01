package p000X;

import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.IOf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38512IOf extends C1H4 {
    public static final InterfaceC89594Fw A02;
    public static final CallerContext A03 = CallerContext.A0B("InstantGameArcadeFbIconAnimatedComponent");
    public Handler A00;
    public FbUserSession A01;

    static {
        EnumC51922Rv enumC51922Rv = AbstractC51872Rq.A04;
        A02 = new C2S0(MapboxConstants.ANIMATION_DURATION);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C1CI c1ciA0N = AbstractC165627oS.A0N();
        C41681s6 c41681s6 = c479229a.A06;
        MigColorScheme migColorSchemeA0Z = AbstractC93754aD.A0Z(c41681s6.A0C, 66204);
        C273418w c273418wA00 = C273518x.A00(100027);
        C8IE c8ie = (C8IE) AbstractC29061Hl.A06(this.A01, 67894);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43470Kfz.A00);
        boolean zA1W = C18O.A1W(c2jgA00.A00(), EnumC39742IuB.A03);
        float[] fArr = new float[8];
        int i = 0;
        do {
            fArr[i] = AbstractC165637oT.A05(c479229a, 16.0d);
            i++;
        } while (i < 8);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
        shapeDrawable.getPaint().setColor(migColorSchemeA0Z.BOc());
        shapeDrawable.getPaint().setAlpha(178);
        long j = c8ie.A05 * 1000;
        long j2 = 1000 * c8ie.A04;
        long j3 = c8ie.A03 * 1000;
        c1ciA0N.A06(new KV6(c479229a, this));
        C2JI.A00(c479229a, new C29110DnJ(7, j, this, c2jgA00), AbstractC22352AkD.A1a());
        C2JI.A00(c479229a, new C43380KeS(1, j3, j2, this, c2jgA00), new Object[]{c2jgA00.A00()});
        C29Y c29y = C29X.A02;
        C29X c29xA0H = AbstractC22362AkN.A0H(AbstractC165637oT.A0J(C61692qy.A01(null, C0RG.A1G, new C22394Aku(6, c273418wA00, this, c479229a), 2), 32.0d, 0), 8.0d, 0);
        C28u c28u = C28u.CENTER;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (zA1W) {
            Integer num = C0RG.A00;
            C29X c29xA0Q = AbstractC22363AkO.A0Q(AbstractC22362AkN.A0R(null, AbstractC165607oQ.A0t(num, shapeDrawable, 2)), num, 100.0f, 0);
            C41681s6 c41681s62 = c2h4A0V.A00;
            AbstractC22355AkG.A1K(c41681s62, c2h4A0V, AbstractC165627oS.A0X(c41681s62, c29xA0Q, EnumC51922Rv.GLOBAL, "transtion_key_arcade_fb_icon_background"));
        }
        C41681s6 c41681s63 = c2h4A0V.A00;
        I1T i1tA01 = AbstractC41831JpM.A01(c41681s63);
        i1tA01.A0s(SY2.A0f);
        i1tA01.A0r();
        ((I13) i1tA01).A02 = zA1W ? EnumC40079Izt.SIZE_28 : EnumC40079Izt.SIZE_24;
        ((I13) i1tA01).A04 = zA1W ? EnumC41571rt.A1U : EnumC41571rt.A07;
        AnonymousClass277 anonymousClass277 = AnonymousClass277.START;
        i1tA01.A0e(anonymousClass277, zA1W ? 2.0f : 0.0f);
        AbstractC42040JuP.A0C(A03, i1tA01, c2h4A0V);
        if (zA1W) {
            C2HE c2heA05 = C2H9.A05(c41681s63, 0);
            c2heA05.A1s(anonymousClass277, 8.0f);
            c2heA05.A0t(14.0f);
            c2heA05.A1o(c28u);
            c2heA05.A2p(migColorSchemeA0Z);
            c2heA05.A2q(AbstractC480329m.A01(c2h4A0V).A0B(2132031318));
            c2heA05.A2n(C29V.A04);
            c2heA05.A2b();
            c2heA05.A2C("transition_key_arcade_fb_icon_text");
            c2heA05.A0S();
            c2h4A0V.A00(c2heA05.A2N());
        }
        return C2H5.A0W(c41681s6, c2h4A0V, c29xA0H);
    }
}
