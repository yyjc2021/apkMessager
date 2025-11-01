package com.facebook.messaging.publicchats.prompts;

import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$style.C01942;
import com.facebook.xapp.messaging.publicchats.prompt.model.PromptArgs;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import java.util.List;
import p000X.AbstractC165627oS;
import p000X.AbstractC1732086v;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22363AkO;
import p000X.AbstractC26479CeE;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93744aC;
import p000X.BQR;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C118315hS;
import p000X.C166507qN;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1C7;
import p000X.C24750yX;
import p000X.C24771BlA;
import p000X.C273318u;
import p000X.C273418w;
import p000X.CHG;
import p000X.CO7;
import p000X.CWI;
import p000X.CYZ;
import p000X.EAH;
import p000X.InterfaceC22346Ak7;
import p000X.InterfaceC30142EAc;
import p000X.InterfaceC875145m;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class PromptResponseEntryReactionOverlayFragment extends AbstractC48312Ay implements InterfaceC30142EAc, EAH {
    public InterfaceC875145m A00;
    public BQR A01;
    public FbUserSession A02;
    public LithoView A03;
    public CWI A04;
    public CYZ A05;
    public InterfaceC22346Ak7 A06;
    public final C273418w A09 = AbstractC22354AkF.A0V(this);
    public final C273418w A08 = AbstractC22354AkF.A0I();
    public final C273418w A07 = C273318u.A00(68577);

    @Override // p000X.InterfaceC30142EAc
    public void AOp() {
        A10();
    }

    @Override // p000X.EAH
    public void CPP(BQR bqr) {
        C24750yX.A0G(bqr, 0);
        InterfaceC875145m interfaceC875145m = this.A00;
        if (interfaceC875145m != null) {
            if (this.A02 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            AbstractC26479CeE.A00(interfaceC875145m, bqr);
        }
        A0z();
    }

    @Override // p000X.EAH
    public void CPT(String str) {
        C24750yX.A0G(str, 0);
        CYZ cyz = this.A05;
        String str2 = "presenter";
        if (cyz == null) {
            C24750yX.A0O(str2);
        } else {
            ThreadKey threadKeyA00 = cyz.A00();
            if (threadKeyA00 == null) {
                return;
            }
            C118315hS c118315hS = (C118315hS) C273418w.A0D(this.A08);
            FbUserSession fbUserSession = this.A02;
            String str3 = "fbUserSession";
            if (fbUserSession != null) {
                long jA0w = threadKeyA00.A0w();
                CYZ cyz2 = this.A05;
                if (cyz2 != null) {
                    PromptArgs promptArgs = cyz2.A06;
                    if (promptArgs == null) {
                        str3 = "promptArgs";
                    } else {
                        c118315hS.A0G(fbUserSession, promptArgs.A03, str, jA0w);
                        CWI cwi = this.A04;
                        if (cwi == null) {
                            str2 = "navigator";
                        } else {
                            C0X0 parentFragmentManager = getParentFragmentManager();
                            FbUserSession fbUserSession2 = this.A02;
                            if (fbUserSession2 != null) {
                                cwi.A00(parentFragmentManager, fbUserSession2, threadKeyA00, str);
                                A0z();
                                return;
                            }
                        }
                    }
                }
                C24750yX.A0O(str2);
            }
            C24750yX.A0O(str3);
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.EAH
    public void CcB() {
        CHG chg = MigBottomSheetDialogFragment.A00;
        C0X0 parentFragmentManager = getParentFragmentManager();
        BQR bqr = this.A01;
        if (bqr == null) {
            C24750yX.A0O("promptResponseEntry");
            throw C0RU.createAndThrow();
        }
        String str = bqr.A04;
        C24750yX.A0G(str, 1);
        PromptUnsendResponseBottomSheetFragment.A06(parentFragmentManager, new PromptUnsendResponseBottomSheetFragment(), str);
        A0z();
    }

    @Override // p000X.InterfaceC30142EAc
    public void CpU(String str, String str2) {
        String str3;
        CYZ cyz = this.A05;
        if (cyz == null) {
            str3 = "presenter";
        } else {
            BQR bqr = this.A01;
            if (bqr == null) {
                str3 = "promptResponseEntry";
            } else {
                String str4 = bqr.A04;
                FbUserSession fbUserSession = this.A02;
                if (fbUserSession != null) {
                    cyz.A01(fbUserSession, str4, null);
                    A10();
                    return;
                }
                str3 = "fbUserSession";
            }
        }
        C24750yX.A0O(str3);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC30142EAc
    public void CvT(Reaction reaction, String str) {
        CYZ cyz = this.A05;
        String str2 = "presenter";
        if (cyz != null) {
            BQR bqr = this.A01;
            if (bqr == null) {
                str2 = "promptResponseEntry";
            } else {
                String str3 = bqr.A04;
                String str4 = reaction.A01;
                FbUserSession fbUserSession = this.A02;
                if (fbUserSession == null) {
                    str2 = "fbUserSession";
                } else {
                    cyz.A01(fbUserSession, str3, str4);
                    CYZ cyz2 = this.A05;
                    if (cyz2 != null) {
                        ThreadKey threadKeyA00 = cyz2.A00();
                        if (threadKeyA00 != null) {
                            long jA0w = threadKeyA00.A0w();
                            C273418w.A0G(this.A08);
                            AbstractC22354AkF.A18(CO7.A0B, Long.valueOf(jA0w), C18O.A0x("prompt_submission_id", str), 313, 162);
                        }
                        A10();
                        return;
                    }
                }
            }
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC30142EAc
    public void DC1() {
        A10();
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-255233946);
        super.onCreate(bundle);
        A0q(2, C01942._name_removed__res_0x7f1f021e);
        C0DX.A08(-583489491, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-169778715);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        this.A03 = lithoViewA0Q;
        C0DX.A08(628601773, iA02);
        return lithoViewA0Q;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1011663169);
        super.onDestroyView();
        this.A03 = null;
        C0DX.A08(1094426353, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        Bundle bundle2 = this.mArguments;
        int i = bundle2 != null ? bundle2.getInt("reaction_bar_vertical_offset") : 0;
        this.A05 = (CYZ) AbstractC22356AkH.A0l(this, 82388);
        this.A04 = (CWI) AbstractC22356AkH.A0l(this, 82390);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A02 = fbUserSessionA0L;
        String str = "fbUserSession";
        if (fbUserSessionA0L != null) {
            this.A06 = (InterfaceC22346Ak7) C1C7.A05(fbUserSessionA0L, 66588);
            Rect rectA07 = AbstractC22363AkO.A07(this);
            LithoView lithoView = this.A03;
            if (lithoView == null) {
                return;
            }
            FbUserSession fbUserSession = this.A02;
            if (fbUserSession != null) {
                BQR bqr = this.A01;
                if (bqr == null) {
                    str = "promptResponseEntry";
                } else {
                    MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A09);
                    InterfaceC22346Ak7 interfaceC22346Ak7 = this.A06;
                    if (interfaceC22346Ak7 == null) {
                        str = "reactionsManager";
                    } else {
                        List listAjH = interfaceC22346Ak7.AjH();
                        int iA00 = AbstractC1732086v.A00(requireContext());
                        int i2 = iA00 - i;
                        if (i2 < 0) {
                            i2 = 0;
                        }
                        Rect rectA072 = AbstractC22363AkO.A07(this);
                        int i3 = rectA072.top;
                        Resources resourcesA05 = AbstractC93744aC.A05(this);
                        int dimensionPixelSize = i2 + (i3 != 0 ? resourcesA05.getDimensionPixelSize(C01882._name_removed__res_0x7f190079) + rectA072.top : resourcesA05.getDimensionPixelSize(C01882._name_removed__res_0x7f19001a));
                        if (dimensionPixelSize > iA00) {
                            dimensionPixelSize = iA00;
                        }
                        if (dimensionPixelSize < 0) {
                            dimensionPixelSize = 0;
                        }
                        int i4 = rectA07.right;
                        C166507qN c166507qN = (C166507qN) C273418w.A0D(this.A07);
                        FbUserSession fbUserSession2 = this.A02;
                        if (fbUserSession2 != null) {
                            boolean zA02 = c166507qN.A02(fbUserSession2);
                            CYZ cyz = this.A05;
                            if (cyz == null) {
                                str = "presenter";
                            } else {
                                PromptArgs promptArgs = cyz.A06;
                                if (promptArgs != null) {
                                    boolean z = promptArgs.A05;
                                    AbstractC22360AkL.A1O(migColorSchemeA0o, listAjH);
                                    C24771BlA c24771BlA = new C24771BlA();
                                    c24771BlA.A02 = fbUserSession;
                                    c24771BlA.A05 = bqr;
                                    c24771BlA.A04 = migColorSchemeA0o;
                                    c24771BlA.A06 = listAjH;
                                    c24771BlA.A03 = this;
                                    c24771BlA.A01 = dimensionPixelSize;
                                    c24771BlA.A00 = i4;
                                    c24771BlA.A07 = zA02;
                                    c24771BlA.A08 = z;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    lithoView.A11(c24771BlA);
                                    return;
                                }
                                str = "promptArgs";
                            }
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
