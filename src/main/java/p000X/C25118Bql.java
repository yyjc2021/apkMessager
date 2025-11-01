package p000X;

import android.net.Uri;
import android.view.animation.AccelerateInterpolator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.Arrays;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bql */
/* loaded from: classes6.dex */
public final class C25118Bql extends C1H4 {
    public FbUserSession A00;
    public C22455Alv A01;
    public C22455Alv A02;
    public C26752Ciz A03;
    public MigColorScheme A04;
    public Boolean A05;
    public String A06;
    public List A07;
    public List A08;
    public boolean A09;
    public boolean A0A;
    public static final CallerContext A0B = CallerContext.A0B("AvatarDetailComponent");
    public static final int[] A0D = {2130706432, 0};
    public static final int[] A0C = {0, 2130706432};

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C03R c03rA17;
        C41681s6 c41681s6;
        Integer num;
        EnumC51922Rv enumC51922Rv;
        C2H9 c2h9A2N;
        C24967BoK c24967BoK;
        C24581Bi6 c24581Bi6;
        C26T c26tA0A;
        C24581Bi6 c24581Bi62;
        String str;
        String str2;
        C24750yX.A0G(c479229a, 0);
        C26280Cap c26280Cap = (C26280Cap) AbstractC272018e.A05(82646);
        HTD htd = (HTD) C272118f.A01(67301);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29229DpG.A00);
        boolean z = this.A0A;
        C53F c53f = (C53F) C2J4.A00(c479229a, C29230DpH.A00, AbstractC93744aC.A1a(z));
        int iOrdinal = ((CJI) c2jgA00.A00()).ordinal();
        if (iOrdinal == 0) {
            c03rA17 = C18N.A17("avatar_editor_fade_transition", new String[]{"poses_list_fade_transition", "environment_list_fade_transition"});
        } else if (iOrdinal == 1) {
            c03rA17 = C18N.A17("poses_list_fade_transition", new String[]{"avatar_editor_fade_transition", "environment_list_fade_transition"});
        } else {
            if (iOrdinal != 2) {
                throw C18N.A16();
            }
            c03rA17 = C18N.A17("environment_list_fade_transition", new String[]{"avatar_editor_fade_transition", "poses_list_fade_transition"});
        }
        String str3 = (String) c03rA17.first;
        String[] strArr = (String[]) c03rA17.second;
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        EnumC51922Rv enumC51922Rv2 = AbstractC51872Rq.A04;
        C51932Rw c51932RwA01 = AbstractC51872Rq.A01(enumC51922Rv2, strArr2);
        AnonymousClass488 anonymousClass488 = C2IU.A00;
        c51932RwA01.A03(anonymousClass488);
        c51932RwA01.A02(0.0f);
        AbstractC165607oQ.A1R(c51932RwA01, 500);
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv2, str3);
        c51932RwA00.A03(anonymousClass488);
        c51932RwA00.A01(0.0f);
        AbstractC165607oQ.A1R(c51932RwA00, 500);
        C2S1.A00(c479229a, new C56568SHz(c51932RwA01, c51932RwA00));
        C51932Rw c51932RwA012 = AbstractC51872Rq.A01(enumC51922Rv2, "key_pose_transition", "key_env_transition");
        c51932RwA012.A03(anonymousClass488);
        c51932RwA012.A01(0.0f);
        AbstractC22358AkJ.A14(new AccelerateInterpolator(), c479229a, c51932RwA012, MapboxConstants.ANIMATION_DURATION);
        C51932Rw c51932RwA002 = AbstractC51872Rq.A00(enumC51922Rv2, "key_loading_transition");
        c51932RwA002.A03(anonymousClass488);
        c51932RwA002.A02(0.0f);
        AbstractC22358AkJ.A14(new AccelerateInterpolator(), c479229a, c51932RwA002, 500);
        C51932Rw c51932RwA003 = AbstractC51872Rq.A00(enumC51922Rv2, "key_overlay_transition");
        c51932RwA003.A03(anonymousClass488);
        c51932RwA003.A01(0.3f);
        c51932RwA003.A02(0.0f);
        AbstractC22358AkJ.A14(new AccelerateInterpolator(), c479229a, c51932RwA003, MapboxConstants.ANIMATION_DURATION_SHORT);
        C29Y c29y = C29X.A02;
        C29960E3b c29960E3bA00 = C29960E3b.A00(this, 46);
        Integer num2 = C0RG.A1G;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num2, c29960E3bA00, 2));
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num3 = C0RG.A0Y;
        C29X c29xA01 = C61692qy.A01(null, num3, c2gd, 1);
        long jA07 = AbstractC165617oR.A07(htd.A05());
        Integer num4 = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(c29xA01, num4, 0, jA07);
        long jA04 = AbstractC165617oR.A04();
        Integer num5 = C0RG.A0N;
        C29X c29xA002 = C61682qx.A00(c29xA00, num5, 1, jA04);
        Integer num6 = C0RG.A0u;
        C29X c29xA003 = C61682qx.A00(c29xA002, num6, 1, jA04);
        Integer num7 = C0RG.A15;
        C29X c29xA004 = C61682qx.A00(c29xA003, num7, 1, jA04);
        C41681s6 c41681s63 = c2h4A0V.A00;
        C2GO c2goA00 = C2GL.A00(c41681s63);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
        C22455Alv c22455Alv = this.A01;
        if (c22455Alv == null) {
            C29X c29xA012 = C61692qy.A01(null, num3, c2gd, 1);
            num = C0RG.A01;
            C29X c29xA005 = C61682qx.A00(c29xA012, num, 1, jA04);
            C41681s6 c41681s64 = c2h4A0V2.A00;
            c41681s6 = c41681s64;
            enumC51922Rv = EnumC51922Rv.LOCAL;
            c2h4A0V2.A00(AbstractC22358AkJ.A0U(new C24867Bmi(), AbstractC165627oS.A0X(c41681s64, c29xA005, enumC51922Rv, "key_loading_transition"), C2GL.A00(c41681s6)));
        } else {
            c41681s6 = c2h4A0V2.A00;
            C53E c53eA06 = C53C.A06(c41681s6);
            c53eA06.A2S(C5LL.A00((Uri) c22455Alv.A03, (Uri) c22455Alv.A01));
            c53eA06.A2R(c53f);
            c53eA06.A2T(A0B);
            C29X c29xA013 = C61692qy.A01(null, num3, c2gd, 1);
            num = C0RG.A01;
            C29X c29xA006 = C61682qx.A00(c29xA013, num, 1, jA04);
            String str4 = c22455Alv.A04;
            if (str4 != null) {
                c29xA006 = C61692qy.A01(c29xA006, num5, str4, 0);
            }
            enumC51922Rv = EnumC51922Rv.LOCAL;
            AbstractC49322Fi.A00(c53eA06, AbstractC165627oS.A0X(c41681s6, c29xA006, enumC51922Rv, "key_env_transition"));
            AbstractC22356AkH.A1B(c53eA06, c2h4A0V2);
        }
        C22455Alv c22455Alv2 = this.A02;
        if (c22455Alv2 != null) {
            C53E c53eA062 = C53C.A06(c41681s6);
            c53eA062.A2S(C5LL.A00((Uri) c22455Alv2.A03, (Uri) c22455Alv2.A01));
            c53eA062.A2R(c53f);
            c53eA062.A2T(A0B);
            C29X c29xA007 = C61672qw.A00(AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0t(num3, c2gd, 1), num7, 0.0f, 1), C0RG.A1O, 10.000002f, 1);
            String str5 = c22455Alv2.A04;
            if (str5 != null) {
                c29xA007 = C61692qy.A01(c29xA007, num5, str5, 0);
            }
            AbstractC49322Fi.A00(c53eA062, AbstractC165627oS.A0X(c41681s6, c29xA007, enumC51922Rv, "key_pose_transition"));
            AbstractC22356AkH.A1B(c53eA062, c2h4A0V2);
        }
        c2h4A0V.A00(AbstractC22358AkJ.A0U(C2H5.A03(c41681s63, c2h4A0V2), c29xA004, c2goA00));
        if (z) {
            c26tA0A = C2H5.A0Q(c41681s63, C61682qx.A00(AbstractC165637oT.A0N(AbstractC120875mq.A00(C61692qy.A01(AbstractC165637oT.A0Q(null, C0RG.A00, -16777216, 2), num2, C29791DyY.A00, 2), 0.5f), new C123305rI(c41681s63, enumC51922Rv, "key_overlay_transition"), num3, c2gd, 1), num, 1, jA04));
        } else {
            C29X c29xA008 = C61682qx.A00(C61682qx.A00(C61692qy.A01(null, num3, c2gd, 1), num5, 1, jA04), num6, 1, jA04);
            Integer num8 = C0RG.A00;
            C29X c29xA009 = C61672qw.A00(c29xA008, num8, 100.0f, 0);
            long jA09 = AbstractC22357AkI.A09();
            C29X c29xA0010 = C61682qx.A00(c29xA009, num4, 0, jA09);
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
            C190758yW c190758yWA05 = C190768yX.A05(c2h4A0V3.A00);
            c190758yWA05.A2P(A0D);
            c190758yWA05.A0a(100.0f);
            AbstractC165627oS.A1I(c190758yWA05.A2N(), c41681s63, c2h4A0V3, c2h4A0V, c29xA0010);
            C29X c29xA0011 = C61682qx.A00(AbstractC22361AkM.A0M(AbstractC22362AkN.A0V(null, AbstractC165607oQ.A0t(num3, c2gd, 1), 1, jA04), AbstractC165607oQ.A0s(num6, 1, jA04), num8, 100.0f, 0), num4, 0, jA09);
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
            C190758yW c190758yWA052 = C190768yX.A05(c2h4A0V4.A00);
            c190758yWA052.A2P(A0C);
            c190758yWA052.A0a(100.0f);
            AbstractC165627oS.A1I(c190758yWA052.A2N(), c41681s63, c2h4A0V4, c2h4A0V, c29xA0011);
            C29X c29xA0O = AbstractC22361AkM.A0O(null, num, 1);
            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s63);
            FbUserSession fbUserSession = this.A00;
            int iOrdinal2 = ((CJI) c2jgA00.A00()).ordinal();
            if (iOrdinal2 == 0) {
                if (!this.A09) {
                    C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V5, 0);
                    c2heA0p.A2p(this.A04);
                    c2heA0p.A2q(this.A06);
                    c2heA0p.A2g(3);
                    AbstractC49322Fi.A00(c2heA0p, AbstractC22362AkN.A0K(null, 2.0d, 0));
                    c2heA0p.A2T();
                    c2heA0p.A2Y();
                    c2heA0p.A2Q();
                    c2h9A2N = c2heA0p.A2N();
                } else if (c2jgA00.A00() != CJI.A03) {
                    c2h9A2N = null;
                } else {
                    MigColorScheme migColorScheme = this.A04;
                    C27218Cqn c27218Cqn = new C27218Cqn(c2jgA00, c26280Cap, this);
                    C24750yX.A0G(fbUserSession, 1);
                    C24750yX.A0G(migColorScheme, 2);
                    C24905BnK c24905BnK = new C24905BnK();
                    c24905BnK.A00 = fbUserSession;
                    c24905BnK.A02 = migColorScheme;
                    c24905BnK.A01 = c27218Cqn;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c2h9A2N = c24905BnK;
                }
                long j = C24967BoK.A04;
                MigColorScheme migColorScheme2 = this.A04;
                DKS dks = new DKS(this);
                C24750yX.A0G(fbUserSession, 1);
                C24750yX.A0G(migColorScheme2, 3);
                C24967BoK c24967BoK2 = new C24967BoK();
                c24967BoK2.A00 = fbUserSession;
                c24967BoK2.A01 = c2h9A2N;
                c24967BoK2.A03 = migColorScheme2;
                c24967BoK2.A02 = dks;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c24967BoK = c24967BoK2;
            } else {
                if (iOrdinal2 != 1 && iOrdinal2 != 2) {
                    throw C18N.A16();
                }
                c2jgA00.A00();
                MigColorScheme migColorScheme3 = this.A04;
                C27217Cqm c27217Cqm = new C27217Cqm(c2jgA00, c26280Cap, this);
                C24750yX.A0G(migColorScheme3, 1);
                C24104BaP c24104BaP = new C24104BaP();
                c24104BaP.A01 = migColorScheme3;
                c24104BaP.A00 = c27217Cqm;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c24967BoK = c24104BaP;
            }
            c2h4A0V5.A00(c24967BoK);
            C29X c29xA0G = AbstractC22362AkN.A0G(null, 16.0d, 0);
            C41681s6 c41681s65 = c2h4A0V5.A00;
            C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s65);
            int iOrdinal3 = ((CJI) c2jgA00.A00()).ordinal();
            if (iOrdinal3 == 0) {
                if (this.A09) {
                    boolean zA1Y = C18O.A1Y(this.A05, true);
                    MigColorScheme migColorScheme4 = this.A04;
                    C22396Akw c22396Akw = new C22396Akw(this, 19);
                    C22396Akw c22396Akw2 = new C22396Akw(this, 20);
                    C24750yX.A0G(fbUserSession, 1);
                    C24750yX.A0G(migColorScheme4, 3);
                    C24581Bi6 c24581Bi63 = new C24581Bi6();
                    c24581Bi63.A00 = fbUserSession;
                    c24581Bi63.A05 = zA1Y;
                    c24581Bi63.A01 = migColorScheme4;
                    c24581Bi63.A02 = "avatar_editor_fade_transition";
                    c24581Bi63.A03 = c22396Akw;
                    c24581Bi63.A04 = c22396Akw2;
                    c24581Bi62 = c24581Bi63;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c24581Bi6 = c24581Bi62;
                }
                c24581Bi6 = null;
            } else if (iOrdinal3 == 1) {
                C22455Alv c22455Alv3 = this.A02;
                if (c22455Alv3 != null && (str = c22455Alv3.A05) != null) {
                    List list = this.A08;
                    C29960E3b c29960E3bA002 = C29960E3b.A00(this, 45);
                    C24750yX.A0G(list, 1);
                    C24968BoL c24968BoL = new C24968BoL();
                    c24968BoL.A02 = list;
                    c24968BoL.A00 = str;
                    c24968BoL.A01 = "poses_list_fade_transition";
                    c24968BoL.A03 = c29960E3bA002;
                    c24581Bi62 = c24968BoL;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c24581Bi6 = c24581Bi62;
                }
                c24581Bi6 = null;
            } else {
                if (iOrdinal3 != 2) {
                    throw C18N.A16();
                }
                C22455Alv c22455Alv4 = this.A01;
                if (c22455Alv4 != null && (str2 = c22455Alv4.A05) != null) {
                    List list2 = this.A07;
                    C29960E3b c29960E3bA003 = C29960E3b.A00(this, 44);
                    C24750yX.A0G(list2, 1);
                    C24966BoJ c24966BoJ = new C24966BoJ();
                    c24966BoJ.A02 = list2;
                    c24966BoJ.A00 = str2;
                    c24966BoJ.A01 = "environment_list_fade_transition";
                    c24966BoJ.A03 = c29960E3bA003;
                    c24581Bi62 = c24966BoJ;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c24581Bi6 = c24581Bi62;
                }
                c24581Bi6 = null;
            }
            AbstractC22359AkK.A1J(c24581Bi6, c41681s65, c2h4A0V6, c2h4A0V5, c29xA0G);
            c26tA0A = C2H5.A0A(c41681s63, c2h4A0V5, c29xA0O);
        }
        return AbstractC165607oQ.A0Y(c26tA0A, c41681s62, c2h4A0V, c29xA0d);
    }
}
