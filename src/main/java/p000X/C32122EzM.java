package p000X;

import android.text.Layout;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharing.broadcastflow.model.ContactShareModel;
import com.facebook.messaging.sharing.broadcastflow.model.LoadMoreState;
import com.facebook.messaging.sharing.broadcastflow.model.SendButtonStates;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.EzM */
/* loaded from: classes7.dex */
public final class C32122EzM extends AbstractC874845h {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ThreadKey A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C33916Fy5 A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C33923FyC A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC36310HNl A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public GQT A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public LoadMoreState A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C33932FyL A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC32454FKw A0A;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public SendButtonStates A0B;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C35465Gsm A0C;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public HPR A0D;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C32942Ffc A0E;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C34429GRe A0F;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A0G;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC36356HPh A0H;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0I;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0J;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0K;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0L;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0M;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0N;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A0O;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0P;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0Q;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0R;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0S;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0T;
    public static final int A0U = AbstractC22353AkE.A01();
    public static final InterfaceC163557ke A0W = new C52P(48, 56);
    public static final C273418w A0V = C273518x.A00(99835);
    public static final LoadMoreState A0X = LoadMoreState.LOADED;

    public C32122EzM() {
        super("BroadcastFlowSectionComponent");
        this.A08 = A0X;
        this.A0R = false;
    }

    @Override // p000X.AbstractC90174Ip
    public C45111yW A0P(C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        c45111yWA00.A03(InterfaceC36356HPh.class, this.A0H);
        return c45111yWA00;
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        if (c89744Gn.A01 == -976395704) {
            C44101wk c44101wk = (C44101wk) c89744Gn.A00.A00;
            C24750yX.A0G(c44101wk, 0);
            if (c44101wk.A0V() != null) {
                c44101wk.A0S(new C52122Sr(new Object[0], 0), "updateState:BroadcastFlowSectionComponent.groupCreationImpressionLogged");
            }
        }
        return null;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0U(AbstractC64162vT abstractC64162vT, AbstractC64162vT abstractC64162vT2) {
        ((C32081Eyf) abstractC64162vT2).A00 = ((C32081Eyf) abstractC64162vT).A00;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0a(C44101wk c44101wk) {
        ((C32081Eyf) super.A03).A00 = true;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0c(C44101wk c44101wk) {
        boolean z = this.A0R;
        C24750yX.A0G(c44101wk, 0);
        if (z) {
            AbstractC90174Ip.A0I(c44101wk, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0124  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C45141yZ A0i(C44101wk c44101wk) {
        String str;
        C51502Pv c51502PvA00;
        C1GB c25069Bpy;
        C32081Eyf c32081Eyf = (C32081Eyf) super.A03;
        C35465Gsm c35465Gsm = this.A0C;
        GQT gqt = this.A07;
        List list = this.A0O;
        C33932FyL c33932FyL = this.A09;
        SendButtonStates sendButtonStates = this.A0B;
        boolean z = this.A0P;
        String str2 = this.A0K;
        String str3 = this.A0M;
        View view = this.A01;
        MigColorScheme migColorScheme = this.A0G;
        C34429GRe c34429GRe = this.A0F;
        C32942Ffc c32942Ffc = this.A0E;
        String str4 = this.A0J;
        String str5 = this.A0I;
        InterfaceC36310HNl interfaceC36310HNl = this.A06;
        boolean z2 = this.A0S;
        boolean z3 = this.A0T;
        boolean z4 = this.A0Q;
        int i = this.A00;
        EnumC32454FKw enumC32454FKw = this.A0A;
        String str6 = this.A0L;
        String str7 = this.A0N;
        ThreadKey threadKey = this.A03;
        HPR hpr = this.A0D;
        C33923FyC c33923FyC = this.A05;
        C33916Fy5 c33916Fy5 = this.A04;
        LoadMoreState loadMoreState = this.A08;
        FbUserSession fbUserSession = this.A02;
        boolean z5 = c32081Eyf.A00;
        int i2 = 0;
        C24750yX.A0G(c44101wk, 0);
        AbstractC22363AkO.A1U(c35465Gsm, gqt, list, c33932FyL);
        C24750yX.A0G(sendButtonStates, 5);
        AbstractC22362AkN.A1U(str2, str3, view);
        AbstractC93764aE.A15(migColorScheme, c34429GRe, c32942Ffc);
        C24750yX.A0G(c33923FyC, 25);
        C24750yX.A0G(fbUserSession, 28);
        C271918d c271918dA00 = C271918d.A00(99798);
        C271918d c271918dA002 = C271918d.A00(99842);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        G6C g6cB0k = c35465Gsm.B0k();
        EnumC32463FLf enumC32463FLf = g6cB0k.A0J;
        if (str5 != null && str5.length() != 0) {
            C51502Pv c51502PvA002 = C2Pu.A00(c44101wk);
            ((C4DK) c51502PvA002).A00.A07 = str5;
            EnumC34131dQ enumC34131dQ = EnumC34131dQ.A4n;
            boolean zA1W = C18O.A1W(enumC32463FLf, EnumC32463FLf.A06);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            C31932Evy c31932Evy = new C31932Evy();
            c31932Evy.A01 = fbUserSession;
            c31932Evy.A04 = str5;
            c31932Evy.A03 = migColorScheme;
            c31932Evy.A02 = enumC34131dQ;
            c31932Evy.A00 = alignment;
            c31932Evy.A05 = zA1W;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c51502PvA002.A05(c31932Evy);
            c45131yYA0W.A00(c51502PvA002);
        }
        if (z2 && interfaceC36310HNl != null) {
            ContactShareModel contactShareModel = g6cB0k.A0C;
            C51502Pv c51502PvA003 = C2Pu.A00(c44101wk);
            ((C4DK) c51502PvA003).A00.A07 = interfaceC36310HNl.getId();
            C31859Euc c31859EucA05 = C32046Ey6.A05(c44101wk);
            C32046Ey6 c32046Ey6 = c31859EucA05.A01;
            c32046Ey6.A01 = fbUserSession;
            BitSet bitSet = c31859EucA05.A02;
            bitSet.set(2);
            c32046Ey6.A02 = interfaceC36310HNl;
            bitSet.set(4);
            c32046Ey6.A03 = c35465Gsm;
            bitSet.set(0);
            c32046Ey6.A04 = migColorScheme;
            bitSet.set(1);
            c32046Ey6.A00 = i;
            bitSet.set(3);
            if (contactShareModel != null) {
                boolean z6 = contactShareModel.A07 ? false : true;
                c32046Ey6.A05 = z6;
                bitSet.set(5);
                AbstractC165617oR.A1K(c31859EucA05, bitSet, c31859EucA05.A03);
                c51502PvA003.A05(c31859EucA05.A01);
                c45131yYA0W.A00(c51502PvA003);
                if (z) {
                    C51502Pv c51502PvA004 = C2Pu.A00(c44101wk);
                    C31857Eua c31857EuaA05 = C32052EyC.A05(c44101wk);
                    C32052EyC c32052EyC = c31857EuaA05.A01;
                    c32052EyC.A00 = fbUserSession;
                    BitSet bitSet2 = c31857EuaA05.A02;
                    bitSet2.set(1);
                    c32052EyC.A01 = c35465Gsm;
                    bitSet2.set(0);
                    c32052EyC.A04 = str2;
                    bitSet2.set(2);
                    c32052EyC.A03 = str4;
                    c32052EyC.A02 = migColorScheme;
                    c51502PvA004.A04(c31857EuaA05);
                    c45131yYA0W.A00(c51502PvA004);
                    C51502Pv c51502PvA005 = C2Pu.A00(c44101wk);
                    C22722AqS c22722AqSA05 = C22723AqT.A05(c44101wk);
                    c22722AqSA05.A2P(migColorScheme);
                    c51502PvA005.A04(c22722AqSA05);
                    c45131yYA0W.A00(c51502PvA005);
                }
            }
        }
        if (C34416GQh.A01(c35465Gsm) || C18N.A1X(ECG.A0e(c271918dA002), 2342156605514128816L)) {
            if (z3) {
                C51502Pv c51502PvA006 = C2Pu.A00(c44101wk);
                C480129k c480129kA05 = C29h.A05(c44101wk);
                c480129kA05.A2P(fbUserSession);
                c480129kA05.A2Q(new C35287GpU(c35465Gsm, 7));
                AbstractC22356AkH.A1I(c480129kA05, migColorScheme);
                c51502PvA006.A05(c480129kA05.A2N());
                AbstractC22354AkF.A1P(c45131yYA0W, c51502PvA006);
            }
            if (list.isEmpty() && enumC32454FKw == EnumC32454FKw.SEARCH_LOADED) {
                c51502PvA00 = C2Pu.A00(c44101wk);
                String str8 = g6cB0k.A0d;
                C24750yX.A0B(str8);
                C29Y c29y = C29X.A02;
                c25069Bpy = new C25069Bpy(fbUserSession, C61682qx.A00(null, C0RG.A08, 0, Double.doubleToRawLongBits(30.0d)), null, migColorScheme, str8, 2132032690, false, true);
            } else if (list.isEmpty()) {
                c271918dA00.get();
                c51502PvA00 = C2Pu.A00(c44101wk);
                AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c44101wk);
                anonymousClass273A00.A2V();
                AnonymousClass273 anonymousClass273A002 = AbstractC474926y.A00(c44101wk);
                anonymousClass273A002.A0y(A0U);
                C22876At8 c22876At8A05 = C22877At9.A05(c44101wk);
                c22876At8A05.A2Q(migColorScheme);
                anonymousClass273A002.A2P(c22876At8A05.A2N());
                anonymousClass273A00.A2O(anonymousClass273A002);
                c25069Bpy = anonymousClass273A00.A00;
            } else {
                C4GG c4ggA0e = C18N.A0e(C1C4.A02(AbstractC93734aB.A0x(), list));
                int size = 0;
                while (c4ggA0e.hasNext()) {
                    GIZ giz = (GIZ) c4ggA0e.next();
                    C32121EzL c32121EzL = new C32121EzL();
                    c32121EzL.A0D = c35465Gsm;
                    c32121EzL.A09 = gqt;
                    c32121EzL.A08 = giz;
                    c32121EzL.A0A = c33932FyL;
                    c32121EzL.A0C = sendButtonStates;
                    c32121EzL.A01 = i2;
                    c32121EzL.A0H = migColorScheme;
                    c32121EzL.A00 = size;
                    c32121EzL.A0G = c34429GRe;
                    c32121EzL.A0F = c32942Ffc;
                    c32121EzL.A0K = str3;
                    c32121EzL.A02 = view;
                    c32121EzL.A0B = enumC32454FKw;
                    c32121EzL.A0J = str6;
                    c32121EzL.A0L = str7;
                    c32121EzL.A05 = threadKey;
                    c32121EzL.A0M = z4;
                    c32121EzL.A0I = Boolean.valueOf(z5);
                    c32121EzL.A0E = hpr;
                    c32121EzL.A06 = c33916Fy5;
                    c32121EzL.A03 = fbUserSession;
                    c32121EzL.A07 = c33923FyC;
                    c32121EzL.A04 = AbstractC90174Ip.A0D(c44101wk, C32122EzM.class, "BroadcastFlowSectionComponent", -976395704);
                    c45131yYA0W.A01(c32121EzL);
                    i2++;
                    size += giz.A01.size();
                    C273418w.A0G(A0V);
                    if (C34267GFq.A00(fbUserSession) && loadMoreState == LoadMoreState.LOADING && (str = giz.A02) != null && str.equals("suggested_top")) {
                        C51502Pv c51502PvA007 = C2Pu.A00(c44101wk);
                        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c44101wk, null);
                        C22876At8 c22876At8A052 = C22877At9.A05(c44101wk);
                        c22876At8A052.A2Q(migColorScheme);
                        c22876At8A052.A2P(36.0f);
                        anonymousClass273A01.A2P(c22876At8A052.A2N());
                        anonymousClass273A01.A2V();
                        c51502PvA007.A05(anonymousClass273A01.A00);
                        AbstractC22354AkF.A1P(c45131yYA0W, c51502PvA007);
                    } else if (enumC32454FKw == EnumC32454FKw.SEARCH_LOADING) {
                        C22600AoJ c22600AoJ = new C22600AoJ();
                        c22600AoJ.A00 = fbUserSession;
                        ImmutableList immutableListM411of = ImmutableList.m411of((Object) A0W);
                        if (immutableListM411of != null) {
                            ECJ.A0n(c22600AoJ).add(immutableListM411of);
                        }
                        c22600AoJ.A07 = "loading";
                        c45131yYA0W.A00.A00.add(c22600AoJ);
                    }
                }
            }
            c51502PvA00.A05(c25069Bpy);
            AbstractC22354AkF.A1P(c45131yYA0W, c51502PvA00);
        }
        C45141yZ c45141yZ = c45131yYA0W.A00;
        C24750yX.A0C(c45141yZ);
        return c45141yZ;
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC64162vT A0j() {
        return new C32081Eyf();
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC874845h A0k(boolean z) {
        AbstractC874845h abstractC874845hA0k = super.A0k(z);
        if (!z) {
            abstractC874845hA0k.A03 = new C32081Eyf();
        }
        return abstractC874845hA0k;
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C32122EzM c32122EzM = (C32122EzM) abstractC874845h;
                String str = this.A0I;
                String str2 = c32122EzM.A0I;
                if (str != null) {
                    if (str.equals(str2)) {
                    }
                } else if (str2 != null) {
                    return false;
                }
                if (this.A00 == c32122EzM.A00) {
                    HPR hpr = this.A0D;
                    HPR hpr2 = c32122EzM.A0D;
                    if (hpr != null) {
                        if (!hpr.equals(hpr2)) {
                            return false;
                        }
                    } else if (hpr2 != null) {
                        return false;
                    }
                    C35465Gsm c35465Gsm = this.A0C;
                    C35465Gsm c35465Gsm2 = c32122EzM.A0C;
                    if (c35465Gsm != null) {
                        if (!c35465Gsm.equals(c35465Gsm2)) {
                            return false;
                        }
                    } else if (c35465Gsm2 != null) {
                        return false;
                    }
                    GQT gqt = this.A07;
                    GQT gqt2 = c32122EzM.A07;
                    if (gqt != null) {
                        if (!gqt.equals(gqt2)) {
                            return false;
                        }
                    } else if (gqt2 != null) {
                        return false;
                    }
                    String str3 = this.A0J;
                    String str4 = c32122EzM.A0J;
                    if (str3 != null) {
                        if (!str3.equals(str4)) {
                            return false;
                        }
                    } else if (str4 != null) {
                        return false;
                    }
                    String str5 = this.A0K;
                    String str6 = c32122EzM.A0K;
                    if (str5 != null) {
                        if (!str5.equals(str6)) {
                            return false;
                        }
                    } else if (str6 != null) {
                        return false;
                    }
                    MigColorScheme migColorScheme = this.A0G;
                    MigColorScheme migColorScheme2 = c32122EzM.A0G;
                    if (migColorScheme != null) {
                        if (!migColorScheme.equals(migColorScheme2)) {
                            return false;
                        }
                    } else if (migColorScheme2 != null) {
                        return false;
                    }
                    C32942Ffc c32942Ffc = this.A0E;
                    C32942Ffc c32942Ffc2 = c32122EzM.A0E;
                    if (c32942Ffc != null) {
                        if (!c32942Ffc.equals(c32942Ffc2)) {
                            return false;
                        }
                    } else if (c32942Ffc2 != null) {
                        return false;
                    }
                    FbUserSession fbUserSession = this.A02;
                    FbUserSession fbUserSession2 = c32122EzM.A02;
                    if (fbUserSession != null) {
                        if (!fbUserSession.equals(fbUserSession2)) {
                            return false;
                        }
                    } else if (fbUserSession2 != null) {
                        return false;
                    }
                    C34429GRe c34429GRe = this.A0F;
                    C34429GRe c34429GRe2 = c32122EzM.A0F;
                    if (c34429GRe != null) {
                        if (!c34429GRe.equals(c34429GRe2)) {
                            return false;
                        }
                    } else if (c34429GRe2 != null) {
                        return false;
                    }
                    if (this.A0P == c32122EzM.A0P && this.A0Q == c32122EzM.A0Q) {
                        LoadMoreState loadMoreState = this.A08;
                        LoadMoreState loadMoreState2 = c32122EzM.A08;
                        if (loadMoreState != null) {
                            if (!loadMoreState.equals(loadMoreState2)) {
                                return false;
                            }
                        } else if (loadMoreState2 != null) {
                            return false;
                        }
                        C33916Fy5 c33916Fy5 = this.A04;
                        C33916Fy5 c33916Fy52 = c32122EzM.A04;
                        if (c33916Fy5 != null) {
                            if (!c33916Fy5.equals(c33916Fy52)) {
                                return false;
                            }
                        } else if (c33916Fy52 != null) {
                            return false;
                        }
                        String str7 = this.A0L;
                        String str8 = c32122EzM.A0L;
                        if (str7 != null) {
                            if (!str7.equals(str8)) {
                                return false;
                            }
                        } else if (str8 != null) {
                            return false;
                        }
                        C33932FyL c33932FyL = this.A09;
                        C33932FyL c33932FyL2 = c32122EzM.A09;
                        if (c33932FyL != null) {
                            if (!c33932FyL.equals(c33932FyL2)) {
                                return false;
                            }
                        } else if (c33932FyL2 != null) {
                            return false;
                        }
                        InterfaceC36310HNl interfaceC36310HNl = this.A06;
                        InterfaceC36310HNl interfaceC36310HNl2 = c32122EzM.A06;
                        if (interfaceC36310HNl != null) {
                            if (!interfaceC36310HNl.equals(interfaceC36310HNl2)) {
                                return false;
                            }
                        } else if (interfaceC36310HNl2 != null) {
                            return false;
                        }
                        EnumC32454FKw enumC32454FKw = this.A0A;
                        EnumC32454FKw enumC32454FKw2 = c32122EzM.A0A;
                        if (enumC32454FKw != null) {
                            if (!enumC32454FKw.equals(enumC32454FKw2)) {
                                return false;
                            }
                        } else if (enumC32454FKw2 != null) {
                            return false;
                        }
                        C33923FyC c33923FyC = this.A05;
                        C33923FyC c33923FyC2 = c32122EzM.A05;
                        if (c33923FyC != null) {
                            if (!c33923FyC.equals(c33923FyC2)) {
                                return false;
                            }
                        } else if (c33923FyC2 != null) {
                            return false;
                        }
                        SendButtonStates sendButtonStates = this.A0B;
                        SendButtonStates sendButtonStates2 = c32122EzM.A0B;
                        if (sendButtonStates != null) {
                            if (!sendButtonStates.equals(sendButtonStates2)) {
                                return false;
                            }
                        } else if (sendButtonStates2 != null) {
                            return false;
                        }
                        String str9 = this.A0M;
                        String str10 = c32122EzM.A0M;
                        if (str9 != null) {
                            if (!str9.equals(str10)) {
                                return false;
                            }
                        } else if (str10 != null) {
                            return false;
                        }
                        if (this.A0R == c32122EzM.A0R && this.A0S == c32122EzM.A0S && this.A0T == c32122EzM.A0T) {
                            String str11 = this.A0N;
                            String str12 = c32122EzM.A0N;
                            if (str11 != null) {
                                if (!str11.equals(str12)) {
                                    return false;
                                }
                            } else if (str12 != null) {
                                return false;
                            }
                            ThreadKey threadKey = this.A03;
                            ThreadKey threadKey2 = c32122EzM.A03;
                            if (threadKey != null) {
                                if (!threadKey.equals(threadKey2)) {
                                    return false;
                                }
                            } else if (threadKey2 != null) {
                                return false;
                            }
                            List list = this.A0O;
                            List list2 = c32122EzM.A0O;
                            if (list != null) {
                                if (!list.equals(list2)) {
                                    return false;
                                }
                            } else if (list2 != null) {
                                return false;
                            }
                            View view = this.A01;
                            View view2 = c32122EzM.A01;
                            if (view != null) {
                                if (!view.equals(view2)) {
                                    return false;
                                }
                            } else if (view2 != null) {
                                return false;
                            }
                            InterfaceC36356HPh interfaceC36356HPh = this.A0H;
                            InterfaceC36356HPh interfaceC36356HPh2 = c32122EzM.A0H;
                            if (interfaceC36356HPh != null) {
                                if (!interfaceC36356HPh.equals(interfaceC36356HPh2)) {
                                    return false;
                                }
                            } else if (interfaceC36356HPh2 != null) {
                                return false;
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }
}
