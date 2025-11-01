package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class Gr9 implements HPO {
    public final /* synthetic */ C34291di A00;

    public Gr9(C34291di c34291di) {
        this.A00 = c34291di;
    }

    @Override // p000X.HPO
    public boolean BV1() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0106  */
    @Override // p000X.HPO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Cq2(G65 g65, ImmutableList immutableList, ImmutableList immutableList2) {
        C1GB c1gbA2N;
        LithoView lithoView;
        C34291di c34291di = this.A00;
        String str = c34291di.A08;
        if (str == null || str.length() == 0) {
            LithoView lithoView2 = c34291di.A03;
            if (lithoView2 != null) {
                lithoView2.setVisibility(4);
                LithoView lithoView3 = c34291di.A04;
                if (lithoView3 != null) {
                    lithoView3.setVisibility(0);
                    return;
                }
                C24750yX.A0O("overlayView");
            }
            C24750yX.A0O("contactsListView");
        } else {
            LithoView lithoView4 = c34291di.A03;
            if (lithoView4 != null) {
                C0M4 c0m4 = c34291di.A0D.A00;
                C18P.A11(lithoView4, AbstractC22354AkF.A0i(c0m4));
                LithoView lithoView5 = c34291di.A03;
                if (lithoView5 != null) {
                    C41681s6 c41681s6 = lithoView5.A0A;
                    if (immutableList.isEmpty()) {
                        C2Sd c2SdA05 = C2SV.A05(c41681s6);
                        C24750yX.A0F(c41681s6);
                        C51502Pv c51502PvA00 = C2Pu.A00(new C44101wk(c41681s6));
                        FbUserSession fbUserSession = c34291di.A02;
                        if (fbUserSession != null) {
                            MigColorScheme migColorSchemeA0i = AbstractC22354AkF.A0i(c0m4);
                            String str2 = c34291di.A08;
                            C29Y c29y = C29X.A02;
                            c51502PvA00.A05(new C25069Bpy(fbUserSession, AbstractC22362AkN.A0W(null, AbstractC165607oQ.A0s(C0RG.A06, 0, Double.doubleToRawLongBits(30.0d)), 0, Double.doubleToRawLongBits(AbstractC165607oQ.A02(AbstractC165607oQ.A09(c41681s6).getBoolean(R.bool._name_removed__res_0x7f050002) ? EnumC45451zD.A06 : EnumC45451zD.A04))), null, migColorSchemeA0i, str2, 2132032690, false, true));
                            c2SdA05.A01.A0L = c51502PvA00.A01();
                            c2SdA05.A02.set(0);
                            c2SdA05.A2R(c34291di.A0C);
                            c2SdA05.A2a(true);
                            c1gbA2N = c2SdA05.A2N();
                            C24750yX.A0F(c1gbA2N);
                            lithoView = c34291di.A03;
                            if (lithoView != null) {
                                ComponentTree componentTree = lithoView.A00;
                                if (componentTree == null) {
                                    ECI.A1N(c1gbA2N, c41681s6, lithoView);
                                } else {
                                    componentTree.A0L(c1gbA2N);
                                }
                                LithoView lithoView6 = c34291di.A03;
                                if (lithoView6 != null) {
                                    if (lithoView6.getVisibility() != 4) {
                                        return;
                                    }
                                    LithoView lithoView7 = c34291di.A03;
                                    if (lithoView7 != null) {
                                        lithoView7.setVisibility(0);
                                        LithoView lithoView8 = c34291di.A04;
                                        if (lithoView8 != null) {
                                            lithoView8.setVisibility(4);
                                            return;
                                        }
                                        C24750yX.A0O("overlayView");
                                    }
                                }
                            }
                            C24750yX.A0O("contactsListView");
                        }
                        C24750yX.A0O("fbUserSession");
                    } else {
                        C31881Euy c31881EuyA05 = C32014Exa.A05(c41681s6);
                        FbUserSession fbUserSession2 = c34291di.A02;
                        if (fbUserSession2 != null) {
                            c31881EuyA05.A2R(fbUserSession2);
                            c31881EuyA05.A2S(immutableList);
                            c31881EuyA05.A01.A02 = c34291di.A0C;
                            c31881EuyA05.A0K();
                            c1gbA2N = c31881EuyA05.A2N();
                            C24750yX.A0F(c1gbA2N);
                            lithoView = c34291di.A03;
                            if (lithoView != null) {
                            }
                            C24750yX.A0O("contactsListView");
                        }
                        C24750yX.A0O("fbUserSession");
                    }
                } else {
                    C24750yX.A0O("contactsListView");
                }
            }
        }
        throw C0RU.createAndThrow();
    }
}
