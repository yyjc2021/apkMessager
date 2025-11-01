package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.util.ArrayList;
import java.util.Collection;
import redex.C$StoreFenceHelper;

/* renamed from: X.B5x, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23376B5x extends C62082rd implements C4EI, C4IY {
    public static final String __redex_internal_original_name = "MemoriesListFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public CKX A02;
    public C4CP A03;
    public MigColorScheme A04;
    public LithoView A05;
    public final C0K4 A06;
    public final C26924Cln A07;

    public C23376B5x() {
        C29680DwZ c29680DwZ = new C29680DwZ(this, 25);
        C0K4 c0k4A01 = C29680DwZ.A01(C0RG.A0C, new C29680DwZ(this, 26), 27);
        this.A06 = AbstractC22352AkD.A0C(new C29680DwZ(c0k4A01, 28), c29680DwZ, C29691Dwk.A01(c0k4A01, null, 16), AbstractC93734aB.A1G(C23125Axc.class));
        this.A07 = new C26924Cln(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(Context context, C23376B5x c23376B5x) {
        String str;
        LithoView lithoView = c23376B5x.A05;
        if (lithoView != null) {
            AbstractC165627oS.A1J(new AnonymousClass209(AbstractC22352AkD.A0L(context)), lithoView, false);
        }
        LithoView lithoView2 = c23376B5x.A05;
        if (lithoView2 != null) {
            FbUserSession fbUserSession = c23376B5x.A00;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                MigColorScheme migColorScheme = c23376B5x.A04;
                if (migColorScheme == null) {
                    str = "colorScheme";
                } else {
                    C0K4 c0k4 = c23376B5x.A06;
                    ArrayList arrayListA0e = AbstractC12100Xa.A0e((Iterable) ((C23125Axc) c0k4.getValue()).A06.getValue(), (Collection) ((C23125Axc) c0k4.getValue()).A05.getValue());
                    C26924Cln c26924Cln = c23376B5x.A07;
                    C45421zA c45421zA = (C45421zA) C272118f.A01(82676);
                    Context contextRequireContext = c23376B5x.requireContext();
                    if (c23376B5x.A00 != null) {
                        C42261tN c42261tNA00 = c45421zA.A00(contextRequireContext);
                        CKX ckx = c23376B5x.A02;
                        if (ckx != null) {
                            C24750yX.A0G(c26924Cln, 4);
                            C24612Bib c24612Bib = new C24612Bib();
                            c24612Bib.A00 = fbUserSession;
                            c24612Bib.A04 = migColorScheme;
                            c24612Bib.A05 = arrayListA0e;
                            c24612Bib.A02 = c26924Cln;
                            c24612Bib.A03 = c42261tNA00;
                            c24612Bib.A01 = ckx;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            lithoView2.A11(c24612Bib);
                            return;
                        }
                        str = "folderEntryPointSource";
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A04 = AbstractC22361AkM.A0V(this);
        this.A00 = C18P.A0L(this);
        C22494AmY.A02(this, AbstractC22355AkG.A0E(this), 36);
    }

    @Override // p000X.C4IY
    public DrawerFolderKey Akf() {
        return new FolderNameDrawerFolderKey(EnumC28011By.A0P);
    }

    @Override // p000X.C4EI
    public void Czm(C4CP c4cp) {
        this.A03 = c4cp;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1467884422);
        C24750yX.A0G(layoutInflater, 0);
        View viewA0F = AbstractC22353AkE.A0F(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e03fd, false);
        C0DX.A08(1011346460, iA02);
        return viewA0F;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1676703608);
        super.onDestroyView();
        this.A05 = null;
        C0DX.A08(1606804823, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = AbstractC44921yC.A00(view);
        ((C40461pg) C272118f.A01(65982)).A01(this, new DSS(this, 5));
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession != null) {
            MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(fbUserSession, 82000);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, C22463Am3.A00(mailboxFeatureA0Z, mailboxFutureImplA04, 23), false);
            C0K4 c0k4 = this.A06;
            C23125Axc c23125Axc = (C23125Axc) c0k4.getValue();
            Context contextA0B = AbstractC93734aB.A0B(view);
            C27354CtI c27354CtI = c23125Axc.A02;
            FbUserSession fbUserSession2 = c23125Axc.A00;
            C26925Clo c26925Clo = c23125Axc.A01;
            C24750yX.A0H(fbUserSession2, 1, c26925Clo);
            if (!c27354CtI.A03) {
                c27354CtI.A03 = true;
                C26152CUh c26152CUh = (C26152CUh) C1C7.A05(fbUserSession2, 82669);
                C27519Cwb c27519Cwb = new C27519Cwb(fbUserSession2, c26925Clo, c27354CtI);
                FbUserSession fbUserSession3 = c26152CUh.A00;
                C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession3, 82000);
                C273418w c273418wA022 = AbstractC29061Hl.A02(fbUserSession3, 65705);
                AbstractC165617oR.A19(c26152CUh.A01, fbUserSession3, 0);
                if (!C18N.A1X(C1CO.A08(), 2342165534752263212L)) {
                    c27519Cwb.A00();
                } else if (!c26152CUh.A04) {
                    C25743CBh c25743CBh = c26152CUh.A03;
                    if (c25743CBh != null) {
                        c25743CBh.DGk();
                    }
                    c26152CUh.A04 = false;
                    C119675ka c119675ka = (C119675ka) C273418w.A0D(c273418wA02);
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(c119675ka, 0);
                    MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rA0P2);
                    C18P.A1A(mailboxFutureImplA042, interfaceExecutorC879147rA0P2, new C22570Anp(new C25743CBh(c119675ka, interfaceExecutorC879147rA0P2), c119675ka, mailboxFutureImplA042, 21), false);
                    mailboxFutureImplA042.addResultCallback(new C22570Anp(39, c27519Cwb, c26152CUh, c273418wA022));
                }
            }
            AbstractC272018e.A05(67997);
            if (this.A00 != null) {
                if (C18N.A1X(C1CO.A08(), 36323985826403411L)) {
                    C23125Axc c23125Axc2 = (C23125Axc) c0k4.getValue();
                    C27354CtI c27354CtI2 = c23125Axc2.A02;
                    FbUserSession fbUserSession4 = c23125Axc2.A00;
                    C26925Clo c26925Clo2 = c23125Axc2.A01;
                    C24750yX.A0G(fbUserSession4, 0);
                    C24750yX.A0G(c26925Clo2, 1);
                    if (!c27354CtI2.A02) {
                        c27354CtI2.A02 = true;
                        C119675ka c119675ka2 = (C119675ka) C1C7.A05(fbUserSession4, 82000);
                        InterfaceExecutorC879147r interfaceExecutorC879147rA0P3 = C18N.A0P(c119675ka2, 0);
                        MailboxFutureImpl mailboxFutureImplA043 = AbstractC62092re.A04(interfaceExecutorC879147rA0P3);
                        C18P.A1A(mailboxFutureImplA043, interfaceExecutorC879147rA0P3, new C22570Anp(new C25741CBf(c119675ka2, interfaceExecutorC879147rA0P3), c119675ka2, mailboxFutureImplA043, 23), false);
                        mailboxFutureImplA043.addResultCallback(new C22570Anp(38, fbUserSession4, c27354CtI2, c26925Clo2));
                    }
                }
                A01(contextA0B, this);
                this.A05 = AbstractC22357AkI.A0J(this, R.id._name_removed__res_0x7f0b0dc2);
                return;
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void setArguments(Bundle bundle) {
        String string;
        super.setArguments(bundle);
        if (bundle == null || (string = bundle.getString(AbstractC93724aA.A00(1319))) == null) {
            throw AnonymousClass001.A0O();
        }
        this.A02 = CKX.valueOf(string);
    }
}
