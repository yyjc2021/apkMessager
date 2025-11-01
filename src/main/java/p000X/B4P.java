package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R$layout.C01932;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B4P extends C62082rd {
    public static final String __redex_internal_original_name = "MemoriesConsentFragment";
    public Context A00;
    public FbUserSession A01;
    public InterfaceC875145m A02;
    public final C0K4 A06 = C29680DwZ.A01(C0RG.A0C, this, 24);
    public final C273418w A04 = C273318u.A00(101363);
    public final C273418w A03 = C273318u.A00(82365);
    public final EFW A05 = AbstractC165627oS.A0p();

    public static final void A01(B4P b4p) {
        InterfaceC875145m interfaceC875145m = b4p.A02;
        if (interfaceC875145m != null) {
            if (!interfaceC875145m.Baj()) {
                return;
            }
            InterfaceC875145m interfaceC875145m2 = b4p.A02;
            if (interfaceC875145m2 != null) {
                interfaceC875145m2.Coh(__redex_internal_original_name);
                return;
            }
        }
        C24750yX.A0O("contentViewManager");
        throw C0RU.createAndThrow();
    }

    public static final void A02(B4P b4p, boolean z) {
        FbUserSession fbUserSession = b4p.A01;
        if (fbUserSession != null) {
            ((C119675ka) C1C7.A05(fbUserSession, 82000)).A01("consent_sheet", z);
            C27407CuU c27407CuU = (C27407CuU) C273418w.A0D(b4p.A04);
            FbUserSession fbUserSession2 = b4p.A01;
            if (fbUserSession2 != null) {
                c27407CuU.A00(fbUserSession2, z);
                C27141CpX c27141CpX = (C27141CpX) C273418w.A0D(b4p.A03);
                if (b4p.A01 != null) {
                    C18N.A1I(C273418w.A0A(c27141CpX.A01), C1DM.A3G, z);
                    return;
                }
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A01 = C18P.A0L(this);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        boolean booleanExtra = intent != null ? intent.getBooleanExtra("IntentMemorySettingsEnabledResultsKey", false) : false;
        if (i == 1001 && booleanExtra) {
            A01(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1968682659);
        C24750yX.A0G(layoutInflater, 0);
        View viewA0F = AbstractC22353AkE.A0F(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e03fc, false);
        C0DX.A08(428579796, iA02);
        return viewA0F;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006f  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        Context context;
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Context context2 = view.getContext();
        this.A00 = context2;
        this.A02 = AbstractC44921yC.A00(view);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            long j = bundle2.getLong("consent_entrypoint");
            if (j == 10) {
                AbstractC272018e.A05(82670);
                FbUserSession fbUserSession = this.A01;
                if (fbUserSession != null) {
                    MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(fbUserSession, 82000);
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, C22463Am3.A00(mailboxFeatureA0Z, mailboxFutureImplA04, 25), false);
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
            }
            C120065lK.A01(AbstractC22358AkJ.A0h(), 48L, j, 8L);
            LithoView lithoView = (LithoView) this.A06.getValue();
            context = this.A00;
            if (context != null) {
                str = "context";
                C24750yX.A0O(str);
            } else {
                MigColorScheme migColorSchemeA0h = AbstractC22354AkF.A0h(context, 66203);
                C24750yX.A0C(context2);
                String strA0x = AbstractC22354AkF.A0x(this, 2132025515);
                BT7 bt7 = new BT7(DFI.A01(context2, this, 38), DFI.A01(context2, this, 39), strA0x, getString(2132025512));
                Context context3 = this.A00;
                if (context3 != null) {
                    MigColorScheme migColorSchemeA0h2 = AbstractC22354AkF.A0h(context3, 66203);
                    EnumC34131dQ enumC34131dQ = EnumC34131dQ.A5e;
                    String string = getString(2132025506);
                    String string2 = getString(2132025505);
                    C29V c29v = C29V.A09;
                    C29T c29t = C29T.A0D;
                    BSR bsr = new BSR(enumC34131dQ, c29v, c29t, string, string2, null);
                    BSR bsr2 = new BSR(EnumC34131dQ.A3d, c29v, c29t, getString(2132025511), getString(2132025510), null);
                    EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A6h;
                    String string3 = getString(2132025509);
                    Context context4 = this.A00;
                    if (context4 != null) {
                        AbstractC30254EFd abstractC30254EFdA0h = AbstractC22352AkD.A0h(context4, DFH.A01(this, 30), migColorSchemeA0h2, this.A05);
                        String strA0t = C18N.A0t(context4, 2132025508);
                        List listA10 = AbstractC22356AkH.A10(bsr, bsr2, new BSR(enumC34131dQ2, c29v, c29t, string3, AbstractC22364AkP.A09(AbstractC22361AkM.A0D(context4, AbstractC165627oS.A14(context4, strA0t, 2132025507)), abstractC30254EFdA0h, strA0t), null));
                        C28261DSh c28261DShA00 = C28261DSh.A00(this, 164);
                        FbUserSession fbUserSession2 = this.A01;
                        if (fbUserSession2 != null) {
                            C24750yX.A0G(migColorSchemeA0h, 2);
                            C24611Bia c24611Bia = new C24611Bia();
                            c24611Bia.A01 = fbUserSession2;
                            c24611Bia.A03 = migColorSchemeA0h;
                            c24611Bia.A00 = 2132025514;
                            c24611Bia.A05 = listA10;
                            c24611Bia.A02 = bt7;
                            c24611Bia.A04 = c28261DShA00;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            lithoView.A10(c24611Bia);
                            return;
                        }
                        str = "fbUserSession";
                        C24750yX.A0O(str);
                    }
                }
                C24750yX.A0O("context");
            }
        } else {
            LithoView lithoView2 = (LithoView) this.A06.getValue();
            context = this.A00;
            if (context != null) {
            }
        }
        throw C0RU.createAndThrow();
    }
}
