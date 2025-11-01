package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.litho.LithoView;
import com.facebook.litho.sections.p019fb.fragment.LoggingConfiguration;
import com.facebook.messaging.nativepagereply.privatereply.nux.PrivateReplyCommentNuxBottomSheet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import java.util.BitSet;

/* loaded from: classes7.dex */
public final class EW5 extends C62082rd implements InterfaceC90424Jx {
    public static final String __redex_internal_original_name = "PrivateReplyCommentsFragment";
    public FbUserSession A00;
    public C4FL A01;
    public C32148Ezo A02;
    public NQ2 A03;
    public D38 A04;
    public final C273418w A05 = C273518x.A00(67668);
    public final C35223Gni A06 = new C35223Gni(this);

    @NeverInline
    public EW5() {
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
        this.A03 = AbstractC22355AkG.A0H(115493).A1O(requireActivity());
        MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(this);
        LoggingConfiguration loggingConfigurationA00 = LoggingConfiguration.A00(__redex_internal_original_name).A00();
        Context contextRequireContext = requireContext();
        FE2 fe2 = new FE2();
        ECF.A1J(contextRequireContext, fe2);
        String str = "fbUserSession";
        String[] strArr = {"fbUserSession"};
        BitSet bitSetA16 = ECG.A16(1);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession != null) {
            fe2.A00 = fbUserSession;
            bitSetA16.set(0);
            fe2.A01 = migColorSchemeA0V;
            FEP.A01(bitSetA16, strArr, 1);
            NQ2 nq2 = this.A03;
            if (nq2 == null) {
                str = "surfaceHelper";
            } else {
                nq2.A0E(this, loggingConfigurationA00, fe2);
                ((C476427v) C273418w.A0D(this.A05)).A01(this);
                FbUserSession fbUserSession2 = this.A00;
                if (fbUserSession2 != null) {
                    this.A04 = (D38) C1C7.A05(fbUserSession2, 83034);
                    return;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC90424Jx
    public void AVq(C476527w c476527w) {
        C24750yX.A0G(c476527w, 0);
        c476527w.A00(46);
    }

    @Override // p000X.InterfaceC90424Jx
    public void AVr(C4GI c4gi) {
        DID did;
        C24750yX.A0G(c4gi, 0);
        if (c4gi.AVp() != 46 || (did = (DID) c4gi) == null) {
            return;
        }
        MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(this);
        C271918d c271918dA0J = AbstractC22352AkD.A0J(requireContext(), 67082);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 83000);
        boolean z = did.A01;
        C93834aM c93834aM = (C93834aM) c271918dA0J.get();
        if (z) {
            c93834aM.A01(new DFJ(28, c273418wA02, did, this), requireView(), migColorSchemeA0V, null, AbstractC22354AkF.A0x(this, 2132030992), getString(2132030991), 0);
        } else {
            c93834aM.A03(requireView(), migColorSchemeA0V, AbstractC22354AkF.A0x(this, 2132031002));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        int iA02 = C0DX.A02(-1518878570);
        AbstractC272018e.A05(83003);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession != null) {
            C1NF c1nf = (C1NF) AbstractC187008qz.A00();
            C1OD c1od = C1OD.A02;
            C62112rg c62112rgA00 = C1NF.A00(c1nf, c1od, "biim_private_reply_comment_tab_item_click");
            if (c62112rgA00.isSampled()) {
                c62112rgA00.A6X("page_id", AbstractC18180ln.A0g(((FbUserSessionImpl) fbUserSession).A00));
                c62112rgA00.Beo();
            }
            FbUserSession fbUserSession2 = this.A00;
            String str2 = "fbUserSession";
            if (fbUserSession2 != null) {
                C32148Ezo c32148Ezo = (C32148Ezo) C1C7.A05(fbUserSession2, 99617);
                this.A02 = c32148Ezo;
                C35001Git c35001Git = new C35001Git(this, 3);
                this.A01 = c35001Git;
                if (c32148Ezo == null) {
                    str2 = "privateReplyTabBadgeController";
                } else {
                    FbUserSession fbUserSession3 = this.A00;
                    if (fbUserSession3 != null) {
                        c32148Ezo.A04(fbUserSession3, c35001Git);
                        D38 d38 = this.A04;
                        if (d38 == null) {
                            str = "cacheManager";
                        } else {
                            C35223Gni c35223Gni = this.A06;
                            C24750yX.A0G(c35223Gni, 0);
                            d38.A00.add(c35223Gni);
                            C3LW c3lw = (C3LW) AbstractC272018e.A05(67245);
                            FbUserSession fbUserSession4 = this.A00;
                            if (fbUserSession4 != null) {
                                EnumC25969CLp enumC25969CLp = EnumC25969CLp.A05;
                                if (c3lw.A03(fbUserSession4, enumC25969CLp)) {
                                    new PrivateReplyCommentNuxBottomSheet().A0x(this.mFragmentManager, __redex_internal_original_name);
                                    AbstractC272018e.A05(83003);
                                    FbUserSession fbUserSession5 = this.A00;
                                    if (fbUserSession5 != null) {
                                        C62112rg c62112rgA0K = AbstractC93734aB.A0K(c1od, AbstractC187008qz.A00(), "biim_private_reply_bottom_sheet_impression");
                                        if (c62112rgA0K.isSampled()) {
                                            c62112rgA0K.A6X("page_id", AbstractC18180ln.A0g(((FbUserSessionImpl) fbUserSession5).A00));
                                            c62112rgA0K.Beo();
                                        }
                                        FbUserSession fbUserSession6 = this.A00;
                                        if (fbUserSession6 != null) {
                                            c3lw.A01(fbUserSession6, enumC25969CLp);
                                        }
                                    }
                                }
                                NQ2 nq2 = this.A03;
                                if (nq2 != null) {
                                    LithoView lithoViewA0A = nq2.A0A(requireContext());
                                    C0DX.A08(105780806, iA02);
                                    return lithoViewA0A;
                                }
                                str = "surfaceHelper";
                            }
                        }
                    }
                }
            }
            C24750yX.A0O(str2);
            throw C0RU.createAndThrow();
        }
        str = "fbUserSession";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        String str;
        int iA02 = C0DX.A02(685330974);
        super.onDestroyView();
        D38 d38 = this.A04;
        if (d38 == null) {
            str = "cacheManager";
        } else {
            C35223Gni c35223Gni = this.A06;
            C24750yX.A0G(c35223Gni, 0);
            d38.A00.remove(c35223Gni);
            C32148Ezo c32148Ezo = this.A02;
            if (c32148Ezo == null) {
                str = "privateReplyTabBadgeController";
            } else {
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession == null) {
                    str = "fbUserSession";
                } else {
                    C4FL c4fl = this.A01;
                    if (c4fl != null) {
                        c32148Ezo.A03(fbUserSession, c4fl);
                        ((C476427v) C273418w.A0D(this.A05)).A02(this);
                        C0DX.A08(399937853, iA02);
                        return;
                    }
                    str = "badgeCountObserver";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
