package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.Layout;
import android.util.Pair;
import android.view.animation.Interpolator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IV3 extends AbstractC63432tz {
    public static final InterfaceC89594Fw A06;
    public static final InterfaceC89594Fw A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public PlayerOrigin A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6IX A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6J9 A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6IC A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44617Kzb A05;

    static {
        int iA00 = JCN.A00(C0RG.A0N);
        Interpolator interpolator = EnumC39907Iwq.A06.value;
        EnumC51922Rv enumC51922Rv = AbstractC51872Rq.A04;
        A06 = new C2S0(interpolator, iA00);
        A07 = new C2S0(interpolator, JCN.A00(C0RG.A0Y));
    }

    public IV3() {
        super("PlayerErrorStatePluginComponent");
    }

    @Override // p000X.AbstractC63432tz
    public AbstractC51872Rq A0P(C41681s6 c41681s6) {
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(AbstractC51872Rq.A04, "error_state_animation_transition_key");
        AnonymousClass488 anonymousClass488 = C2IU.A00;
        c51932RwA00.A03(anonymousClass488);
        c51932RwA00.A01(0.0f);
        c51932RwA00.A02 = A06;
        c51932RwA00.A03(anonymousClass488);
        c51932RwA00.A02(0.0f);
        c51932RwA00.A02 = A07;
        return c51932RwA00;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        AbstractC36437HSs.A1R(c45111yWA00, 900907473652242L);
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -2118288641) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            IV3 iv3 = (IV3) c4aq;
            IX6 ix6 = (IX6) AbstractC165617oR.A0K(c41681s6);
            C6J9 c6j9 = iv3.A03;
            C6IC c6ic = iv3.A04;
            PlayerOrigin playerOrigin = iv3.A01;
            C6IX c6ix = iv3.A02;
            C6IJ c6ij = ix6.A02;
            boolean z = ix6.A07;
            C9VO c9vo = ix6.A03;
            C18O.A1M(c6ic, 2, c6ix);
            C24750yX.A0G(c9vo, 9);
            boolean zA1W = C18O.A1W(c6ix, C6IX.A04);
            if (z) {
                zA1W = c6ij != null;
            }
            boolean z2 = c9vo.A02 && (c9vo.A01 == EnumC51000OiK.A0O || c9vo.A00 == EnumC52206Pfv.A0N);
            if (!zA1W && !z2) {
                return null;
            }
            c9vo.A02 = false;
            if (c9vo.A00 == EnumC52206Pfv.A0N) {
                AbstractC116675e3.A0K.set(EnumC116725e8.IGNORE);
            }
            C6IX c6ix2 = C6IX.A03;
            if (c41681s6.A02 != null) {
                c41681s6.A0S(AbstractC165627oS.A0W(c6ix2, 0), "updateState:PlayerErrorStatePluginComponent.updatePlayerState");
            }
            if (c6j9 != null && playerOrigin != null) {
                C167327sI c167327sIA06 = ((C131276Fw) C272118f.A01(66885)).A06(playerOrigin, c6j9.A03());
                AbstractC36448HTg.A03(EnumC105054wK.A0Z, c6ic, c167327sIA06 != null ? c167327sIA06.Ahp() : 0);
                return null;
            }
        } else {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
                return null;
            }
            if (i == -945785181) {
                C1GF c1gf2 = c89744Gn.A00;
                AbstractC93764aE.A13(c1gf2.A00, ((IV3) c1gf2.A01).A02, null);
                throw C0RU.createAndThrow();
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0283  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        boolean zA1V;
        boolean zA1W;
        boolean z;
        String strA0P;
        boolean z2;
        C40170J3j c40170J3j;
        Pair pairA0e;
        int i;
        VideoPlayerParams videoPlayerParams;
        Resources resources;
        int i2;
        EnumC51000OiK enumC51000OiK;
        C26u c26u;
        EnumC51000OiK enumC51000OiK2;
        boolean z3;
        Integer num;
        C89744Gn c89744GnA0E;
        C41608JkO c41608JkO;
        boolean zA1V2;
        int iIntValue;
        C38410IKh c38410IKh;
        IX6 ix6 = (IX6) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C6J9 c6j9 = this.A03;
        C6IX c6ix = this.A02;
        PlayerOrigin playerOrigin = this.A01;
        InterfaceC44617Kzb interfaceC44617Kzb = this.A05;
        C6IX c6ix2 = ix6.A01;
        C6IJ c6ij = ix6.A02;
        C9VO c9vo = ix6.A03;
        boolean z4 = ix6.A07;
        boolean z5 = ix6.A08;
        int i3 = ix6.A00;
        C39139IhB c39139IhB = ix6.A06;
        C39139IhB c39139IhB2 = ix6.A05;
        C24750yX.A0G(fbUserSession, 1);
        C18O.A1P(c6ix, 3, c6ix2);
        AbstractC22360AkL.A1R(c39139IhB, c39139IhB2);
        C115585c8 c115585c8A00 = AbstractC203929mD.A00();
        C24750yX.A0C(c115585c8A00);
        if (c115585c8A00.A3u) {
            zA1V = c115585c8A00.A3t;
        } else {
            zA1V = C18N.A1V(C1DO.A09, c115585c8A00.A4q, 36312995035617645L);
            c115585c8A00.A3t = zA1V;
            c115585c8A00.A3u = true;
        }
        if (zA1V) {
            zA1W = c6ij != null;
        } else {
            C6IX c6ix3 = C6IX.A04;
            zA1W = C18O.A1W(c6ix, c6ix3);
            if (z4 && c6j9 != null && playerOrigin != null) {
                C167327sI c167327sIA06 = ((C131276Fw) C272118f.A01(66885)).A06(playerOrigin, c6j9.A03());
                if (c167327sIA06 != null) {
                    if (c167327sIA06.B6L() == c6ix3) {
                    }
                }
            }
        }
        if (c9vo != null) {
            z = c9vo.A02;
        }
        C1GB c1gbA0T = null;
        Integer num2 = null;
        if ((!zA1W || z5) && !z) {
            if (c41681s6.A02 != null) {
                AbstractC22364AkP.A10(c41681s6, false);
            }
            return null;
        }
        if (c6ij != null && interfaceC44617Kzb != null && interfaceC44617Kzb.AOW() && AbstractC16250gj.A1H(EnumC51000OiK.A12, EnumC51000OiK.A0N, EnumC51000OiK.A1X, EnumC51000OiK.A1W, EnumC51000OiK.A1V).contains(c6ij.A01) && !(!AbstractC36438HSt.A0o().A06("reels_interstitial"))) {
            return null;
        }
        int i4 = i3 + 1;
        if (c41681s6.A02 != null) {
            AbstractC165617oR.A1M(c41681s6, AnonymousClass001.A1Z(i4), -2147483644);
        }
        if (interfaceC44617Kzb == null || !interfaceC44617Kzb.B6M().AQd()) {
            int i5 = 2132030594;
            Pair pairA0e2 = AbstractC36435HSq.A0e(c41681s6.A0P(2132030593), c41681s6.A0P(2132030594));
            if (!((FbNetworkManager) C272118f.A01(65824)).A0R()) {
                Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6);
                pairA0e = AbstractC36435HSq.A0e(resourcesA09.getString(2132029126), resourcesA09.getString(2132029127));
            } else if (c9vo != null) {
                EnumC51000OiK enumC51000OiK3 = c9vo.A01;
                if (!c9vo.A02 || enumC51000OiK3 == null) {
                    if (c6ij != null) {
                        EnumC51000OiK enumC51000OiK4 = c6ij.A01;
                        switch (enumC51000OiK4.ordinal()) {
                            case 17:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                                strA0P = c41681s6.A0P(2132035220);
                                Pair pairA0e3 = AbstractC36435HSq.A0e(strA0P, c41681s6.A0P(i5));
                                z2 = enumC51000OiK4.retryable;
                                c40170J3j = new C40170J3j();
                                c40170J3j.A00 = pairA0e3;
                                break;
                            case 18:
                            case 54:
                                strA0P = c41681s6.A0P(2132035215);
                                i5 = 2132031429;
                                Pair pairA0e32 = AbstractC36435HSq.A0e(strA0P, c41681s6.A0P(i5));
                                z2 = enumC51000OiK4.retryable;
                                c40170J3j = new C40170J3j();
                                c40170J3j.A00 = pairA0e32;
                                break;
                            case 85:
                                strA0P = c41681s6.A0P(2132035220);
                                i5 = 2132035214;
                                Pair pairA0e322 = AbstractC36435HSq.A0e(strA0P, c41681s6.A0P(i5));
                                z2 = enumC51000OiK4.retryable;
                                c40170J3j = new C40170J3j();
                                c40170J3j.A00 = pairA0e322;
                                break;
                            default:
                                z2 = enumC51000OiK4.retryable;
                                c40170J3j = new C40170J3j();
                                c40170J3j.A00 = pairA0e2;
                                break;
                        }
                        c40170J3j.A01 = z2;
                    } else {
                        c40170J3j = new C40170J3j();
                        c40170J3j.A00 = pairA0e2;
                        c40170J3j.A01 = false;
                    }
                    C26u c26uA01 = C26D.A01(c41681s6, null, 0);
                    c26uA01.A2E(true);
                    C28u c28u = C28u.CENTER;
                    c26uA01.A2R(c28u);
                    c26uA01.A2V();
                    c26uA01.A25(C2GD.RELATIVE);
                    Context context = c41681s6.A0C;
                    c26uA01.A15(AbstractC22353AkE.A03(context, EnumC41571rt.A15));
                    I1A i1a = new I1A(c41681s6);
                    i1a.A00 = EnumC39791Iuy.A04;
                    i1a.A0B = C0RG.A01;
                    i1a.A0q(Layout.Alignment.ALIGN_CENTER);
                    Pair pair = c40170J3j.A00;
                    i1a.A09 = (CharSequence) pair.first;
                    C41921Jrm c41921JrmA00 = C41921Jrm.A00();
                    EnumC41571rt enumC41571rt = EnumC41571rt.A1Z;
                    c41921JrmA00.A06(enumC41571rt);
                    c41921JrmA00.A03();
                    C41921Jrm.A01(c41921JrmA00, i1a.A0H);
                    C41921Jrm c41921JrmA002 = C41921Jrm.A00();
                    c41921JrmA002.A06(enumC41571rt);
                    c41921JrmA002.A03();
                    C41921Jrm.A01(c41921JrmA002, i1a.A0G);
                    i1a.A08 = (CharSequence) pair.second;
                    C26u c26u2 = i1a.A0J;
                    c26u2.A2Q(c28u);
                    c26u2.A2R(c28u);
                    i1a.A0e(AnonymousClass277.LEFT, 16.0f);
                    i1a.A0e(AnonymousClass277.RIGHT, 16.0f);
                    CallerContext callerContext = AbstractC37944I1o.A02;
                    AbstractC42040JuP.A0B(callerContext, i1a, c26uA01);
                    if (c40170J3j.A01) {
                        I0O i0o = new I0O(c41681s6);
                        if (c9vo == null || !c9vo.A02 || (enumC51000OiK = c9vo.A01) == null) {
                            resources = context.getResources();
                            i2 = 2132031515;
                            i0o.A0t(resources.getString(i2));
                            ((I1C) i0o).A03 = EnumC39945IxS.A05;
                            ((I1C) i0o).A04 = EnumC39912Iwv.A03;
                            AbstractC42040JuP.A0G(i0o, c41681s6, IV3.class, "PlayerErrorStatePluginComponent", -2118288641);
                            i0o.A0e(AnonymousClass277.VERTICAL, 14.0f);
                            i0o.A89(c28u);
                            c1gbA0T = i0o.A0T(callerContext);
                        } else {
                            int iOrdinal = enumC51000OiK.ordinal();
                            if (iOrdinal == 92) {
                                resources = context.getResources();
                                i2 = 2132020937;
                            } else if (iOrdinal == 96 || iOrdinal == 95) {
                                resources = context.getResources();
                                i2 = 2132020938;
                            }
                            i0o.A0t(resources.getString(i2));
                            ((I1C) i0o).A03 = EnumC39945IxS.A05;
                            ((I1C) i0o).A04 = EnumC39912Iwv.A03;
                            AbstractC42040JuP.A0G(i0o, c41681s6, IV3.class, "PlayerErrorStatePluginComponent", -2118288641);
                            i0o.A0e(AnonymousClass277.VERTICAL, 14.0f);
                            i0o.A89(c28u);
                            c1gbA0T = i0o.A0T(callerContext);
                        }
                    }
                    c26uA01.A2P(c1gbA0T);
                    c26u = c26uA01;
                } else {
                    int iOrdinal2 = enumC51000OiK3.ordinal();
                    if (iOrdinal2 == 92) {
                        pairA0e = AbstractC36435HSq.A0e(c41681s6.A0P(2132035216), "");
                    } else if (iOrdinal2 == 96 || iOrdinal2 == 95) {
                        pairA0e = AbstractC36435HSq.A0e(c41681s6.A0P(iOrdinal2 != 96 ? 2132033204 : 2132033205), "");
                    } else {
                        if (iOrdinal2 == 71) {
                            if (c6j9 == null || (videoPlayerParams = c6j9.A03) == null || !videoPlayerParams.A1Z || videoPlayerParams.A0X != C6J4.RTC_HUDDLE) {
                                i = 2132035219;
                                pairA0e2 = AbstractC36435HSq.A0e(c41681s6.A0P(i), c41681s6.A0P(2132035218));
                            } else {
                                i = 2132024716;
                                if (!c6j9.A04()) {
                                }
                                pairA0e2 = AbstractC36435HSq.A0e(c41681s6.A0P(i), c41681s6.A0P(2132035218));
                            }
                        }
                        c40170J3j = new C40170J3j();
                        c40170J3j.A00 = pairA0e2;
                        c40170J3j.A01 = false;
                        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
                        c26uA012.A2E(true);
                        C28u c28u2 = C28u.CENTER;
                        c26uA012.A2R(c28u2);
                        c26uA012.A2V();
                        c26uA012.A25(C2GD.RELATIVE);
                        Context context2 = c41681s6.A0C;
                        c26uA012.A15(AbstractC22353AkE.A03(context2, EnumC41571rt.A15));
                        I1A i1a2 = new I1A(c41681s6);
                        i1a2.A00 = EnumC39791Iuy.A04;
                        i1a2.A0B = C0RG.A01;
                        i1a2.A0q(Layout.Alignment.ALIGN_CENTER);
                        Pair pair2 = c40170J3j.A00;
                        i1a2.A09 = (CharSequence) pair2.first;
                        C41921Jrm c41921JrmA003 = C41921Jrm.A00();
                        EnumC41571rt enumC41571rt2 = EnumC41571rt.A1Z;
                        c41921JrmA003.A06(enumC41571rt2);
                        c41921JrmA003.A03();
                        C41921Jrm.A01(c41921JrmA003, i1a2.A0H);
                        C41921Jrm c41921JrmA0022 = C41921Jrm.A00();
                        c41921JrmA0022.A06(enumC41571rt2);
                        c41921JrmA0022.A03();
                        C41921Jrm.A01(c41921JrmA0022, i1a2.A0G);
                        i1a2.A08 = (CharSequence) pair2.second;
                        C26u c26u22 = i1a2.A0J;
                        c26u22.A2Q(c28u2);
                        c26u22.A2R(c28u2);
                        i1a2.A0e(AnonymousClass277.LEFT, 16.0f);
                        i1a2.A0e(AnonymousClass277.RIGHT, 16.0f);
                        CallerContext callerContext2 = AbstractC37944I1o.A02;
                        AbstractC42040JuP.A0B(callerContext2, i1a2, c26uA012);
                        if (c40170J3j.A01) {
                        }
                        c26uA012.A2P(c1gbA0T);
                        c26u = c26uA012;
                    }
                }
            }
            c40170J3j = new C40170J3j();
            c40170J3j.A00 = pairA0e;
            c40170J3j.A01 = true;
            C26u c26uA0122 = C26D.A01(c41681s6, null, 0);
            c26uA0122.A2E(true);
            C28u c28u22 = C28u.CENTER;
            c26uA0122.A2R(c28u22);
            c26uA0122.A2V();
            c26uA0122.A25(C2GD.RELATIVE);
            Context context22 = c41681s6.A0C;
            c26uA0122.A15(AbstractC22353AkE.A03(context22, EnumC41571rt.A15));
            I1A i1a22 = new I1A(c41681s6);
            i1a22.A00 = EnumC39791Iuy.A04;
            i1a22.A0B = C0RG.A01;
            i1a22.A0q(Layout.Alignment.ALIGN_CENTER);
            Pair pair22 = c40170J3j.A00;
            i1a22.A09 = (CharSequence) pair22.first;
            C41921Jrm c41921JrmA0032 = C41921Jrm.A00();
            EnumC41571rt enumC41571rt22 = EnumC41571rt.A1Z;
            c41921JrmA0032.A06(enumC41571rt22);
            c41921JrmA0032.A03();
            C41921Jrm.A01(c41921JrmA0032, i1a22.A0H);
            C41921Jrm c41921JrmA00222 = C41921Jrm.A00();
            c41921JrmA00222.A06(enumC41571rt22);
            c41921JrmA00222.A03();
            C41921Jrm.A01(c41921JrmA00222, i1a22.A0G);
            i1a22.A08 = (CharSequence) pair22.second;
            C26u c26u222 = i1a22.A0J;
            c26u222.A2Q(c28u22);
            c26u222.A2R(c28u22);
            i1a22.A0e(AnonymousClass277.LEFT, 16.0f);
            i1a22.A0e(AnonymousClass277.RIGHT, 16.0f);
            CallerContext callerContext22 = AbstractC37944I1o.A02;
            AbstractC42040JuP.A0B(callerContext22, i1a22, c26uA0122);
            if (c40170J3j.A01) {
            }
            c26uA0122.A2P(c1gbA0T);
            c26u = c26uA0122;
        } else if (c9vo != null) {
            z3 = c9vo.A02 && (c9vo.A01 == EnumC51000OiK.A0O || c9vo.A00 == EnumC52206Pfv.A0N);
            num = !((FbNetworkManager) C272118f.A01(65824)).A0R() ? z3 ? C0RG.A01 : C0RG.A00 : C0RG.A0C;
            if (num != C0RG.A00) {
                num2 = 2132022360;
                c89744GnA0E = AbstractC165607oQ.A0b(new C187868si(c6j9, 48));
            } else {
                c89744GnA0E = c41681s6.A0E(IV3.class, "PlayerErrorStatePluginComponent", -2118288641);
            }
            C26u c26uA013 = C26D.A01(c41681s6, null, 0);
            c26uA013.A2E(true);
            c26uA013.A2U();
            c26uA013.A2V();
            c26uA013.A15(AbstractC22353AkE.A03(c41681s6.A0C, EnumC41571rt.A0X));
            c26uA013.A0K();
            c26uA013.A0L();
            C24750yX.A0F(c89744GnA0E);
            C24750yX.A0G(num, 1);
            c41608JkO = (C41608JkO) C272118f.A01(148381);
            if (c41608JkO.A01) {
                zA1V2 = C18N.A1V(C1DO.A09, c41608JkO.A02, 72340464880588007L);
                c41608JkO.A00 = zA1V2;
                c41608JkO.A01 = true;
            } else {
                zA1V2 = c41608JkO.A00;
            }
            iIntValue = num.intValue();
            if (iIntValue != 1) {
                C38410IKh c38410IKh2 = new C38410IKh();
                c38410IKh2.A00 = c89744GnA0E;
                c38410IKh2.A01 = zA1V2;
                c38410IKh = c38410IKh2;
            } else if (iIntValue == 0) {
                C38433ILe c38433ILe = new C38433ILe();
                c38433ILe.A00 = c89744GnA0E;
                c38433ILe.A02 = zA1V2;
                c38433ILe.A01 = num2;
                c38410IKh = c38433ILe;
            } else {
                if (iIntValue != 2) {
                    throw C18N.A16();
                }
                C38409IKg c38409IKg = new C38409IKg();
                c38409IKg.A00 = c89744GnA0E;
                c38409IKg.A01 = zA1V2;
                c38410IKh = c38409IKg;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c26uA013.A2P(c38410IKh);
            c26u = c26uA013;
        } else {
            if (c6ij != null && (enumC51000OiK2 = c6ij.A01) != null) {
                z3 = enumC51000OiK2.retryable;
            }
            if (!((FbNetworkManager) C272118f.A01(65824)).A0R()) {
            }
            if (num != C0RG.A00) {
            }
            C26u c26uA0132 = C26D.A01(c41681s6, null, 0);
            c26uA0132.A2E(true);
            c26uA0132.A2U();
            c26uA0132.A2V();
            c26uA0132.A15(AbstractC22353AkE.A03(c41681s6.A0C, EnumC41571rt.A0X));
            c26uA0132.A0K();
            c26uA0132.A0L();
            C24750yX.A0F(c89744GnA0E);
            C24750yX.A0G(num, 1);
            c41608JkO = (C41608JkO) C272118f.A01(148381);
            if (c41608JkO.A01) {
            }
            iIntValue = num.intValue();
            if (iIntValue != 1) {
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c26uA0132.A2P(c38410IKh);
            c26u = c26uA0132;
        }
        c26u.A2C("error_state_animation_transition_key");
        return c26u.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IX6();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        IX6 ix6 = (IX6) abstractC64162vT;
        HUT hut = null;
        FbUserSession fbUserSession = this.A00;
        C6IC c6ic = this.A04;
        C6IX c6ix = this.A02;
        InterfaceC44617Kzb interfaceC44617Kzb = this.A05;
        C24750yX.A0G(c41681s6, 0);
        AbstractC93764aE.A15(fbUserSession, c6ic, c6ix);
        C9VO c9vo = new C9VO();
        c9vo.A02 = false;
        c9vo.A01 = null;
        c9vo.A00 = null;
        C39139IhB c39139IhB = new C39139IhB(c41681s6, 0);
        c6ic.Cm7(c39139IhB);
        C39139IhB c39139IhB2 = new C39139IhB(c41681s6, 1);
        c6ic.Cm7(c39139IhB2);
        if (interfaceC44617Kzb != null && interfaceC44617Kzb.AQc()) {
            hut = new HUT(c41681s6, interfaceC44617Kzb);
            c6ic.Cm7(hut);
        }
        C115585c8 c115585c8A00 = AbstractC203929mD.A00();
        C24750yX.A0C(c115585c8A00);
        boolean zA0B = c115585c8A00.A0B();
        ix6.A01 = c6ix;
        ix6.A02 = null;
        ix6.A05 = c39139IhB;
        ix6.A06 = c39139IhB2;
        ix6.A04 = hut;
        ix6.A08 = false;
        ix6.A00 = 0;
        ix6.A03 = c9vo;
        ix6.A07 = zA0B;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, null, this.A00, this.A05, this.A01, this.A04, this.A03};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
