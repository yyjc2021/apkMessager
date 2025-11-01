package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.sharing.contentdiscovery.bottomsheet.LifeEventsBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EW2 extends C62082rd implements C4AH {
    public static final String __redex_internal_original_name = "LifeEventsFragment";
    public FbUserSession A00;
    public C31351Sk A01;
    public C32789Fbq A02;
    public C30217EDn A03;
    public ELL A04;
    public MigColorScheme A05;
    public InterfaceC875145m A06;
    public LithoView A07;
    public C32758Faz A08;
    public final C273418w A09 = C273518x.A00(99827);
    public final InterfaceC36401HRb A0C = GwU.A00(this, 28);
    public final InterfaceC36406HRg A0A = new C35499GtO(this);
    public final InterfaceC36321HNw A0B = new C35501GtQ(this);

    /* JADX WARN: Removed duplicated region for block: B:24:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(EW2 ew2, ImmutableList immutableList) {
        String str;
        LithoView lithoView = ew2.A07;
        if (lithoView != null) {
            C41681s6 c41681s6 = lithoView.A0A;
            C24750yX.A0C(c41681s6);
            C26u c26uA01 = C26D.A01(c41681s6, null, 0);
            MigColorScheme migColorScheme = ew2.A05;
            if (migColorScheme != null) {
                AbstractC22353AkE.A1G(c26uA01, migColorScheme);
                MigColorScheme migColorScheme2 = ew2.A05;
                if (migColorScheme2 != null) {
                    EnumC34121dP enumC34121dP = EnumC34121dP.A02;
                    InterfaceC36401HRb interfaceC36401HRb = ew2.A0C;
                    C41731sB c41731sB = c41681s6.A0E;
                    if (ew2.A01 == null) {
                        str = "sharingConfig";
                    } else {
                        c26uA01.A2P(new C25126Bqt(null, migColorScheme2, EnumC93924aW.A02, enumC34121dP, interfaceC36401HRb, null, c41731sB.A0C(C31351Sk.A00() ? 2132022921 : 2132024681), null, 0, true, true, false, true));
                        FbUserSession fbUserSession = ew2.A00;
                        if (fbUserSession == null) {
                            str = "fbUserSession";
                        } else {
                            MigColorScheme migColorScheme3 = ew2.A05;
                            if (migColorScheme3 != null) {
                                InterfaceC36406HRg interfaceC36406HRg = ew2.A0A;
                                C30217EDn c30217EDn = ew2.A03;
                                if (c30217EDn != null) {
                                    EE0 ee0 = c30217EDn.A03;
                                    C32789Fbq c32789Fbq = ew2.A02;
                                    Gz9 gz9 = c32789Fbq != null ? c32789Fbq.A03 : null;
                                    AbstractC22361AkM.A0y(3, immutableList, interfaceC36406HRg, ee0);
                                    C31934Ew0 c31934Ew0 = new C31934Ew0();
                                    c31934Ew0.A00 = fbUserSession;
                                    c31934Ew0.A03 = migColorScheme3;
                                    c31934Ew0.A05 = immutableList;
                                    c31934Ew0.A01 = interfaceC36406HRg;
                                    c31934Ew0.A02 = ee0;
                                    c31934Ew0.A04 = gz9;
                                    lithoView.A10(AbstractC165617oR.A0G(c26uA01, c31934Ew0));
                                    return;
                                }
                                str = "lifeEventsLoader";
                            } else {
                                str = "colorScheme";
                            }
                        }
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1F() {
        super.A1F();
        C30217EDn c30217EDn = this.A03;
        if (c30217EDn == null) {
            C24750yX.A0O("lifeEventsLoader");
            throw C0RU.createAndThrow();
        }
        c30217EDn.A02 = null;
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
        this.A05 = AbstractC22361AkM.A0V(this);
        this.A01 = (C31351Sk) C272118f.A01(68201);
        Context contextA02 = AbstractC22354AkF.A02(this, 98536);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        this.A03 = new C30217EDn(fbUserSession, contextA02);
        this.A08 = (C32758Faz) AbstractC165617oR.A0l(this, 99822);
        this.A04 = ECK.A0b().A00(getContext());
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        InterfaceC875145m interfaceC875145m = this.A06;
        if (interfaceC875145m == null) {
            return true;
        }
        interfaceC875145m.Coh(__redex_internal_original_name);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        LifeEventsBottomSheetDialogFragment lifeEventsBottomSheetDialogFragment;
        String str;
        C35498GtN c35498GtN;
        C24750yX.A0G(fragment, 0);
        if (!(fragment instanceof LifeEventsBottomSheetDialogFragment) || (lifeEventsBottomSheetDialogFragment = (LifeEventsBottomSheetDialogFragment) fragment) == null) {
            return;
        }
        if (this.A01 == null) {
            str = "sharingConfig";
        } else {
            boolean zA00 = C31351Sk.A00();
            str = "fbUserSession";
            Context contextRequireContext = requireContext();
            FbUserSession fbUserSession = this.A00;
            if (zA00) {
                if (fbUserSession != null) {
                    C35497GtM c35497GtM = new C35497GtM();
                    c35497GtM.A00 = contextRequireContext;
                    c35497GtM.A01 = fbUserSession;
                    c35498GtN = c35497GtM;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lifeEventsBottomSheetDialogFragment.A01 = c35498GtN;
                    return;
                }
            } else if (fbUserSession != null) {
                C35498GtN c35498GtN2 = new C35498GtN();
                c35498GtN2.A00 = contextRequireContext;
                c35498GtN2.A01 = fbUserSession;
                c35498GtN = c35498GtN2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lifeEventsBottomSheetDialogFragment.A01 = c35498GtN;
                return;
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-939264860);
        LithoView lithoViewA0G = AbstractC22361AkM.A0G(this);
        AbstractC22359AkK.A19(lithoViewA0G);
        this.A07 = lithoViewA0G;
        C0DX.A08(1677465102, iA02);
        return lithoViewA0G;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A06 = AbstractC44921yC.A00(view);
        C30217EDn c30217EDn = this.A03;
        String str = "lifeEventsLoader";
        if (c30217EDn != null) {
            c30217EDn.A02 = this.A0B;
            str = "sharingConfig";
            if (this.A01 != null) {
                C1BN.A09();
                int iA08 = C18N.A08(C1CO.A08(), 36597407741316932L);
                if (this.A01 != null) {
                    c30217EDn.A04(iA08, C31351Sk.A00());
                    A01(this, C18N.A0c());
                    return;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
