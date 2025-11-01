package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F4P extends AbstractC25831CFz implements C4AH {
    public static final String __redex_internal_original_name = "HiddenContactListFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public List A02;
    public final C273418w A04 = C273318u.A00(99256);
    public final C273418w A03 = C273318u.A00(99253);
    public final C273418w A05 = C273318u.A00(147806);
    public final C273418w A07 = C273318u.A02(this, 67046);
    public final C273418w A06 = C27791Ba.A01(this, 83309);
    public final C30227EDy A09 = new C30227EDy(this, 2);
    public final C33760FvF A08 = new C33760FvF(this);

    public static final void A01(F4P f4p) {
        G29 g29 = (G29) C273418w.A0D(f4p.A03);
        FbUserSession fbUserSession = f4p.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C29996E4l c29996E4l = new C29996E4l(f4p, 18);
        ListenableFuture listenableFutureSubmit = ECH.A0p(g29.A01).submit(new HGB(fbUserSession, 2));
        C273418w.A0G(g29.A00);
        C273418w.A0J(g29.A02, EDM.A00(c29996E4l, 20), listenableFutureSubmit);
    }

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = C18P.A0L(this);
    }

    @Override // p000X.AbstractC25831CFz
    public void A1d() {
        String str;
        A1c();
        G5E g5e = (G5E) C273418w.A0D(this.A04);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            MigColorScheme migColorSchemeA0k = AbstractC22354AkF.A0k(this);
            List list = this.A02;
            boolean zA1T = AnonymousClass001.A1T(list);
            S2B s2b = g5e.A03;
            if (s2b == null) {
                str = "addButtonClickListener";
            } else {
                InterfaceC36401HRb interfaceC36401HRb = g5e.A04;
                if (interfaceC36401HRb == null) {
                    str = "migOnUpListener";
                } else {
                    EFW efw = (EFW) C273418w.A0D(g5e.A05);
                    LithoView lithoView = g5e.A01;
                    if (lithoView != null) {
                        Context contextA0B = AbstractC93734aB.A0B(lithoView);
                        View.OnClickListener onClickListener = g5e.A00;
                        if (onClickListener == null) {
                            str = "learnMoreClickListener";
                        } else {
                            AbstractC30254EFd abstractC30254EFdA0h = AbstractC22352AkD.A0h(contextA0B, onClickListener, migColorSchemeA0k, efw);
                            C0M4 c0m4 = g5e.A07.A00;
                            C0DK c0dk = new C0DK((Resources) c0m4.get());
                            C273418w.A0G(g5e.A06);
                            c0dk.A02(C35791gc.A04(fbUserSession) ? 2132023490 : 2132023491);
                            SpannableString spannableStringA0D = AbstractC22359AkK.A0D(c0dk, abstractC30254EFdA0h, "%1$s", AbstractC93744aC.A0k((Resources) c0m4.get(), 2132023492));
                            C33760FvF c33760FvF = g5e.A02;
                            if (c33760FvF == null) {
                                str = "unhideUserListener";
                            } else {
                                C31943Ew9 c31943Ew9 = new C31943Ew9();
                                c31943Ew9.A01 = fbUserSession;
                                c31943Ew9.A04 = migColorSchemeA0k;
                                c31943Ew9.A05 = interfaceC36401HRb;
                                c31943Ew9.A03 = s2b;
                                c31943Ew9.A00 = spannableStringA0D;
                                c31943Ew9.A07 = zA1T;
                                c31943Ew9.A02 = c33760FvF;
                                c31943Ew9.A06 = list;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                LithoView lithoView2 = g5e.A01;
                                if (lithoView2 != null) {
                                    lithoView2.A11(c31943Ew9);
                                    return;
                                }
                                str = "lithoView";
                            }
                        }
                    } else {
                        str = "lithoView";
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC25831CFz, p000X.InterfaceC876245z
    public boolean Bqr() {
        ((C27486Cvv) C273418w.A0D(this.A06)).A01 = null;
        return false;
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1152328554);
        LithoView lithoViewA0J = ECI.A0J(this);
        G5E g5e = (G5E) C273418w.A0D(this.A04);
        GwU gwUA00 = GwU.A00(this, 12);
        Gw3 gw3 = new Gw3(this, 1);
        ViewOnClickListenerC34510Gai viewOnClickListenerC34510GaiA00 = ViewOnClickListenerC34510Gai.A00(this, 43);
        C33760FvF c33760FvF = this.A08;
        C24750yX.A0G(c33760FvF, 4);
        g5e.A01 = lithoViewA0J;
        g5e.A04 = gwUA00;
        g5e.A03 = gw3;
        g5e.A00 = viewOnClickListenerC34510GaiA00;
        g5e.A02 = c33760FvF;
        C0DX.A08(1213819194, iA02);
        return lithoViewA0J;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(680165837);
        super.onPause();
        ((AnonymousClass266) C273418w.A0D(this.A07)).A00();
        C0DX.A08(-648172698, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(5783351);
        super.onResume();
        AnonymousClass266 anonymousClass266 = (AnonymousClass266) C273418w.A0D(this.A07);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        anonymousClass266.A01(fbUserSession, this.A09);
        A01(this);
        C0DX.A08(1696123112, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = AbstractC44921yC.A00(view);
    }
}
