package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbavatar.CdsEditorParams;
import com.facebook.orca.R$layout.C01932;

/* loaded from: classes9.dex */
public final class LTS extends C62082rd implements InterfaceC50452OTi {
    public static final String __redex_internal_original_name = "FbAvatarEditorBloksBackgroundFragment";
    public String A01;
    public String A02;
    public String A03;
    public boolean A04;
    public int A05;
    public String A07;
    public final C0K4 A0D = AnonymousClass016.A00(C0RG.A0C, new C50366OOc(this, 7));
    public final C273418w A0B = C27791Ba.A01(this, 132825);
    public final C273418w A0C = C273518x.A00(67689);
    public final C273418w A08 = C273318u.A00(66474);
    public final C273418w A0A = C27791Ba.A01(this, 100591);
    public final C273418w A09 = C27791Ba.A01(this, 115562);
    public String A06 = "unspecified";
    public final C45208LZs A0E = new C45208LZs(this, 1);
    public MGE A00 = MGE.A04;

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A18() {
        super.A18();
        ((AbstractC36448HTg) C273418w.A0D(this.A0C)).A08(this.A0E);
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1L(Bundle bundle) {
        C02M.A00(1148587928);
        AnonymousClass001.A09().post(new RunnableC49997O7r(this));
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        CdsEditorParams cdsEditorParams;
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null || (cdsEditorParams = (CdsEditorParams) bundle2.getParcelable("params")) == null) {
            throw AnonymousClass001.A0O();
        }
        this.A06 = cdsEditorParams.A00();
        this.A05 = cdsEditorParams.A00;
        this.A01 = cdsEditorParams.A05;
        this.A07 = cdsEditorParams.A04;
        this.A03 = cdsEditorParams.A06;
        this.A04 = cdsEditorParams.A08;
        this.A02 = cdsEditorParams.A02;
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x00f7, code lost:
    
        if (r0.A0a("editor_from_home") != null) goto L107;
     */
    @Override // p000X.InterfaceC50452OTi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bvm(FbUserSession fbUserSession) {
        C48674NGj c48674NGj;
        C24750yX.A0G(fbUserSession, 0);
        Context context = getContext();
        if (context != null) {
            ((C46953MXv) C28231Dh.A01(context, 132828)).A00(fbUserSession, this.A00);
            if (this.A00 != MGE.A04) {
                C273418w.A0G(this.A0A);
            }
            MGE mge = this.A00;
            if (mge == MGE.A02) {
                ((C208359us) C273418w.A0D(this.A08)).A00(fbUserSession, true);
                boolean zAreEqual = C24750yX.areEqual(this.A06, "close_all");
                C48674NGj c48674NGj2 = (C48674NGj) C273418w.A0D(this.A0B);
                if (zAreEqual) {
                    C48674NGj.A00(c48674NGj2).A01();
                } else {
                    c48674NGj2.A02(this.A06);
                }
                String str = this.A07;
                if (str != null) {
                    try {
                        String strDecode = Uri.decode(str);
                        if (strDecode != null) {
                            AbstractC22359AkK.A16(context, AbstractC44812L6r.A09(strDecode));
                            return;
                        }
                        return;
                    } catch (NullPointerException | SecurityException e) {
                        C18960nH.A0H(__redex_internal_original_name, "Exception parsing redirect url", e);
                        return;
                    }
                }
                return;
            }
            if (mge != MGE.A03) {
                int i = this.A05;
                if (i == 0) {
                    C48674NGj.A00((C48674NGj) C273418w.A0D(this.A0B)).A03(null);
                    return;
                }
                if (i == 6) {
                    c48674NGj = (C48674NGj) C273418w.A0D(this.A0B);
                } else {
                    if (i != 8) {
                        c48674NGj = (C48674NGj) C273418w.A0D(this.A0B);
                        String str2 = "editor_from_share_to_feed";
                        C0X0 c0x0A00 = C48392N2j.A00(C48674NGj.A00(c48674NGj));
                        if (c0x0A00 == null || c0x0A00.A0a("editor_from_share_to_feed") == null) {
                            str2 = "editor_from_profile_picture";
                            C0X0 c0x0A002 = C48392N2j.A00(C48674NGj.A00(c48674NGj));
                            if (c0x0A002 == null || c0x0A002.A0a("editor_from_profile_picture") == null) {
                                str2 = "editor_from_home";
                                C0X0 c0x0A003 = C48392N2j.A00(C48674NGj.A00(c48674NGj));
                                if (c0x0A003 != null) {
                                }
                            }
                        }
                        C48674NGj.A00(c48674NGj).A03(str2);
                        return;
                    }
                    if (!C24750yX.areEqual(this.A06, "close_all")) {
                        ((C48674NGj) C273418w.A0D(this.A0B)).A02(this.A06);
                        return;
                    }
                }
                C48674NGj.A01(fbUserSession, c48674NGj, false);
                return;
            }
            C48674NGj.A00((C48674NGj) C273418w.A0D(this.A0B)).A01();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(2035632364);
        C24750yX.A0G(layoutInflater, 0);
        ((AbstractC36448HTg) C273418w.A0D(this.A0C)).A09(this.A0E);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e01f8, viewGroup, false);
        C0DX.A08(-1114249651, iA02);
        return viewInflate;
    }
}
