package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes6.dex */
public final class B41 extends C62082rd {
    public static final String __redex_internal_original_name = "ThreadManagerFragment";
    public D9E A00;
    public C26197CYd A01;
    public MigColorScheme A02;
    public FbUserSession A03;
    public LithoView A04;
    public final C0K4 A05 = AnonymousClass016.A00(C0RG.A0C, new C22386Akm(this, 13));

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        Context contextRequireContext = requireContext();
        this.A03 = C18P.A0L(this);
        this.A02 = AbstractC93754aD.A0Y(contextRequireContext);
        FbUserSession fbUserSession = this.A03;
        String str = "fbUserSession";
        if (fbUserSession != null) {
            this.A00 = (D9E) C1C7.A05(fbUserSession, 82455);
            FbUserSession fbUserSession2 = this.A03;
            if (fbUserSession2 != null) {
                C26197CYd c26197CYd = (C26197CYd) C1C7.A05(fbUserSession2, 82315);
                this.A01 = c26197CYd;
                str = "viewData";
                if (c26197CYd != null) {
                    c26197CYd.A08 = CLZ.A02;
                    ((C27504CwJ) C273418w.A0D(c26197CYd.A06)).A00(c26197CYd.A08.toString());
                    c26197CYd.A01();
                    C26197CYd c26197CYd2 = this.A01;
                    if (c26197CYd2 != null) {
                        C27171Cq2 c27171Cq2 = (C27171Cq2) C273418w.A0D(c26197CYd2.A07);
                        Long l = c27171Cq2.A00;
                        if (l != null) {
                            AbstractC22360AkL.A1C(c27171Cq2.A01, "THREAD_MANAGER_SCREEN_IMPRESSION", l.longValue());
                            return;
                        }
                        return;
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        requireActivity().B3B().A06(new C37352Hoa(this, 0), this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        int iA02 = C0DX.A02(-512934096);
        Context contextRequireContext = requireContext();
        FbUserSession fbUserSession = this.A03;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            MigColorScheme migColorScheme = this.A02;
            if (migColorScheme == null) {
                str = "colorScheme";
            } else {
                C27014CnQ c27014CnQ = (C27014CnQ) this.A05.getValue();
                C26197CYd c26197CYd = this.A01;
                if (c26197CYd != null) {
                    C24750yX.A0G(c27014CnQ, 3);
                    C24429Bfe c24429Bfe = new C24429Bfe();
                    c24429Bfe.A00 = fbUserSession;
                    c24429Bfe.A03 = migColorScheme;
                    c24429Bfe.A01 = c27014CnQ;
                    c24429Bfe.A02 = c26197CYd;
                    LithoView lithoViewA0M = AbstractC22364AkP.A0M(contextRequireContext, this, c24429Bfe);
                    this.A04 = lithoViewA0M;
                    C0DX.A08(2125598580, iA02);
                    return lithoViewA0M;
                }
                str = "viewData";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-2070216928);
        super.onResume();
        C26197CYd c26197CYd = this.A01;
        if (c26197CYd == null) {
            AbstractC22352AkD.A11();
            throw C0RU.createAndThrow();
        }
        c26197CYd.A01();
        C0DX.A08(-872281442, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        D9E d9e = this.A00;
        if (d9e == null) {
            C24750yX.A0O("mediaManagerGalleryViewData");
            throw C0RU.createAndThrow();
        }
        DGL.A00(getViewLifecycleOwner(), d9e.A02, C29975E3q.A01(this, 40), 114);
    }
}
