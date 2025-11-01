package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import redex.C$StoreFenceHelper;

/* renamed from: X.Iac, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38822Iac extends AbstractC25831CFz implements C4AH {
    public static final String __redex_internal_original_name = "SavePhotosAndVideosFragment";
    public long A00;
    public FbUserSession A01;
    public InterfaceC875145m A02;
    public InterfaceC165107nL A03;
    public boolean A04;
    public final PrivacyContext A07;
    public final C273418w A06 = C273318u.A00(49243);
    public final C273418w A05 = C273318u.A00(115628);

    public C38822Iac() {
        PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "AdvancedCrypto", "3304219303233456");
        C24750yX.A0C(privacyContextNewPrivacyContextNative);
        this.A07 = privacyContextNewPrivacyContextNative;
        this.A00 = -1L;
    }

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A03 = ((C51p) C273418w.A0D(this.A06)).A01(this);
    }

    @Override // p000X.AbstractC25831CFz
    public void A1d() {
        LithoView lithoView = ((AbstractC25831CFz) this).A01;
        if (lithoView == null || getContext() == null) {
            return;
        }
        A1c();
        ComponentTree componentTree = lithoView.A00;
        if (componentTree != null) {
            C41681s6 c41681s6 = lithoView.A0A;
            C27605CyS c27605CyS = new C27605CyS();
            c27605CyS.A01 = 2132034463;
            c27605CyS.A01(new KEF(this, 1));
            C27357CtL c27357CtLA00 = c27605CyS.A00();
            FbUserSession fbUserSession = this.A01;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            MigColorScheme migColorSchemeA1a = A1a();
            C24750yX.A0C(migColorSchemeA1a);
            boolean z = this.A04;
            KE8 ke8 = new KE8(this, 1);
            IMF imf = new IMF();
            imf.A00 = fbUserSession;
            imf.A02 = migColorSchemeA1a;
            imf.A03 = z;
            imf.A01 = ke8;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            componentTree.A0L(A1Z(imf, c41681s6, c27357CtLA00));
        }
    }

    public final void A1e(boolean z) {
        FbUserSession fbUserSession = this.A01;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A05(fbUserSession, 65700);
        long j = this.A00;
        C49635Nrv c49635Nrv = new C49635Nrv(0, this, z);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
        int iA00 = AbstractC1070851f.A00("runTamClientThreadSetEnableDeviceBackup", C18M.A00(11));
        c1070751e.A00 = iA00;
        c1070751e.D4A(c49635Nrv);
        boolean zCtE = interfaceExecutorC879147rARm.CtE(new GxC(iA00, 0, j, c1070751e, mailboxFeature, z));
        if (!zCtE) {
            c1070751e.cancel(false);
        }
        AbstractC1070851f.A07(Boolean.valueOf(zCtE), iA00);
    }

    @Override // p000X.AbstractC25831CFz, p000X.InterfaceC876245z
    public boolean Bqr() {
        ((JVK) C273418w.A0D(this.A05)).A00(AbstractC40415JDk.A00(this.A04 ? C0RG.A01 : C0RG.A0C));
        return false;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        this.A01 = C18P.A0L(this);
        A1d();
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1239367573);
        C24750yX.A0G(layoutInflater, 0);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        this.A00 = requireArguments().getLong("thread_pk");
        LithoView lithoViewA1Y = A1Y(layoutInflater, viewGroup);
        C24750yX.A0C(lithoViewA1Y);
        AbstractC165627oS.A1J(new AnonymousClass209(lithoViewA1Y.A0A), lithoViewA1Y, false);
        C0DX.A08(-1129638804, iA02);
        return lithoViewA1Y;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        String str;
        int iA02 = C0DX.A02(1170021694);
        super.onResume();
        InterfaceC165107nL interfaceC165107nL = this.A03;
        if (interfaceC165107nL != null) {
            if (interfaceC165107nL.BRi(AbstractC105624xc.A00)) {
                FbUserSession fbUserSession = this.A01;
                if (fbUserSession == null) {
                    str = "fbUserSession";
                } else {
                    C37781kC c37781kC = (C37781kC) C1C7.A05(fbUserSession, 65700);
                    long j = this.A00;
                    KEH keh = new KEH(this, 1);
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = c37781kC.mMailboxApiHandleMetaProvider.ARm(0);
                    C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
                    int iA00 = AbstractC1070851f.A00("runTamQueryThreadFetchEnableDeviceBackup", C18M.A00(11));
                    c1070751e.A00 = iA00;
                    c1070751e.D4A(keh);
                    boolean zCtE = interfaceExecutorC879147rARm.CtE(new C59119TiW(c1070751e, c37781kC, iA00, 14, j));
                    if (!zCtE) {
                        c1070751e.cancel(false);
                    }
                    AbstractC1070851f.A07(Boolean.valueOf(zCtE), iA00);
                }
            } else {
                this.A04 = false;
                A1d();
            }
            C0DX.A08(503715310, iA02);
            return;
        }
        str = "runtimePermissionsManager";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.LT4, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) throws NoSuchMethodException, SecurityException {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putLong("thread_pk", this.A00);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A02 = AbstractC44921yC.A00(view);
    }
}
