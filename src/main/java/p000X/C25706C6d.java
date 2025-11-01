package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.util.concurrent.SettableFuture;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.C6d */
/* loaded from: classes6.dex */
public final class C25706C6d extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "StorageManagementSettingFragment";
    public FbUserSession A00;
    public C27627Cyt A01;
    public D9E A02;
    public CXp A03;
    public MigColorScheme A04;
    public final C0K4 A05 = AnonymousClass016.A00(C0RG.A0C, new C22386Akm(this, 9));

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        String string;
        Integer num;
        super.A1S(bundle);
        this.A00 = C18P.A0L(this);
        AbstractC272018e.A05(147992);
        requireContext();
        FbUserSession fbUserSession = this.A00;
        String str = "fbUserSession";
        if (fbUserSession != null) {
            CXp cXp = new CXp();
            cXp.A05 = fbUserSession;
            cXp.A0B = AbstractC22354AkF.A09();
            cXp.A0D = C273518x.A00(66081);
            cXp.A07 = AbstractC22354AkF.A0E();
            cXp.A0C = AbstractC29061Hl.A02(fbUserSession, 82312);
            cXp.A0A = AbstractC22354AkF.A0A();
            cXp.A09 = AbstractC29061Hl.A02(fbUserSession, 82318);
            cXp.A0F = AbstractC29061Hl.A02(fbUserSession, 82314);
            cXp.A0G = C273518x.A00(82308);
            cXp.A08 = AbstractC22354AkF.A0F();
            cXp.A0E = C273518x.A00(82305);
            cXp.A06 = AbstractC29061Hl.A02(fbUserSession, 82163);
            C17700kr c17700kr = C17700kr.A00;
            cXp.A01 = AbstractC22352AkD.A0B(c17700kr);
            cXp.A02 = AbstractC22352AkD.A0B(C18O.A0Z());
            cXp.A03 = AbstractC22352AkD.A0B(c17700kr);
            cXp.A04 = AbstractC22352AkD.A0B(CJY.A04);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A03 = cXp;
            FbUserSession fbUserSession2 = this.A00;
            if (fbUserSession2 != null) {
                this.A02 = (D9E) C1C7.A05(fbUserSession2, 82455);
                this.A01 = (C27627Cyt) C272118f.A01(82305);
                Bundle bundle2 = this.mArguments;
                if (bundle2 == null || (string = bundle2.getString("ENTRY_POINT")) == null) {
                    string = "SETTING";
                }
                C27627Cyt c27627Cyt = this.A01;
                str = "storageManagementSettingsLogger";
                if (c27627Cyt != null) {
                    if (string.equals("SETTING")) {
                        num = C0RG.A00;
                    } else if (string.equals("INBOX_BANNER")) {
                        num = C0RG.A01;
                    } else {
                        if (!string.equals("BOTTOMSHEET")) {
                            throw AnonymousClass001.A0L(string);
                        }
                        num = C0RG.A0C;
                    }
                    C24750yX.A0G(num, 0);
                    C0M4 c0m4 = c27627Cyt.A01.A00;
                    long jGenerateNewFlowId = AbstractC22355AkG.A0b(c0m4).generateNewFlowId(589047881);
                    Long lValueOf = Long.valueOf(jGenerateNewFlowId);
                    c27627Cyt.A00 = lValueOf;
                    if (lValueOf != null) {
                        AbstractC22355AkG.A1T(AbstractC22355AkG.A0b(c0m4), AbstractC26516Cep.A00(num), jGenerateNewFlowId, false);
                    }
                    C27627Cyt c27627Cyt2 = this.A01;
                    if (c27627Cyt2 != null) {
                        c27627Cyt2.A00("STORAGE_MANAGEMENT_SETTINGS_IMPRESSION");
                        this.A04 = AbstractC22361AkM.A0V(this);
                        return;
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        int iA02 = C0DX.A02(849811751);
        Context contextRequireContext = requireContext();
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            C27013CnP c27013CnP = (C27013CnP) this.A05.getValue();
            MigColorScheme migColorScheme = this.A04;
            if (migColorScheme == null) {
                str = "colorScheme";
            } else {
                CXp cXp = this.A03;
                if (cXp != null) {
                    C24750yX.A0G(c27013CnP, 2);
                    C24427Bfc c24427Bfc = new C24427Bfc();
                    c24427Bfc.A00 = fbUserSession;
                    c24427Bfc.A01 = c27013CnP;
                    c24427Bfc.A03 = migColorScheme;
                    c24427Bfc.A02 = cXp;
                    LithoView lithoViewA0M = AbstractC22364AkP.A0M(contextRequireContext, this, c24427Bfc);
                    C0DX.A08(-746894671, iA02);
                    return lithoViewA0M;
                }
                str = "viewData";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onDestroy() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        C27627Cyt c27627Cyt;
        String str;
        String str2;
        int iA02 = C0DX.A02(1585117320);
        super.onDestroy();
        CXp cXp = this.A03;
        if (cXp == null) {
            str2 = "viewData";
        } else {
            ((C27627Cyt) C273418w.A0D(cXp.A0E)).A01("ENDING_MESSENGER_MEDIA_SIZE", ((AbstractC26205CYm) C273418w.A0D(((CVj) C273418w.A0D(cXp.A0C)).A05)).A00);
            ((C27627Cyt) C273418w.A0D(cXp.A0E)).A01("ENDING_OTHER_APPS_SIZE", ((AbstractC26205CYm) C273418w.A0D(((CVj) C273418w.A0D(cXp.A0C)).A06)).A00);
            long j = ((AbstractC26205CYm) C273418w.A0D(((CVj) C273418w.A0D(cXp.A0C)).A03)).A00;
            ((C27627Cyt) C273418w.A0D(cXp.A0E)).A01("ENDING_FREE_DISK_SPACE", j);
            double d = j;
            double d2 = d / 1000000.0d;
            if (d2 <= 200.0d) {
                c27627Cyt = (C27627Cyt) C273418w.A0D(cXp.A0E);
                str = "RED";
            } else if (d2 <= 400.0d) {
                c27627Cyt = (C27627Cyt) C273418w.A0D(cXp.A0E);
                str = "YELLOW";
            } else {
                double d3 = d / 1.0E9d;
                if (d3 <= 1.0d) {
                    c27627Cyt = (C27627Cyt) C273418w.A0D(cXp.A0E);
                    str = "OLIVE";
                } else {
                    c27627Cyt = (C27627Cyt) C273418w.A0D(cXp.A0E);
                    str = d3 <= 3.0d ? "TEAL" : "GREEN";
                }
            }
            c27627Cyt.A02("ENDING_DISK_SPACE_ZONE", str);
            ((C27627Cyt) C273418w.A0D(cXp.A0E)).A01("ENDING_TOTAL_MEDIA_COUNT", cXp.A00);
            C27627Cyt c27627Cyt2 = this.A01;
            if (c27627Cyt2 != null) {
                Long l = c27627Cyt2.A00;
                if (l != null) {
                    AbstractC22360AkL.A1A(c27627Cyt2.A01, l.longValue());
                }
                C0DX.A08(-574005528, iA02);
                return;
            }
            str2 = "storageManagementSettingsLogger";
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-685591242);
        super.onResume();
        CXp cXp = this.A03;
        if (cXp != null) {
            CVj cVj = (CVj) C273418w.A0D(cXp.A0C);
            Iterator itA10 = AbstractC22353AkE.A10(cVj.A02.getValue());
            while (itA10.hasNext()) {
                ((AbstractC26205CYm) itA10.next()).A02(cVj.A00, new C22386Akm(cVj, 11));
            }
            CXp cXp2 = this.A03;
            if (cXp2 != null) {
                SettableFuture settableFutureA00 = C27853DAg.A00((C27853DAg) C273418w.A0D(cXp2.A09), null, 0, 4);
                C273418w.A0J(cXp2.A0A, C28534DcO.A00(cXp2, 66), settableFutureA00);
                CXp cXp3 = this.A03;
                if (cXp3 != null) {
                    C27853DAg c27853DAg = (C27853DAg) C273418w.A0D(cXp3.A09);
                    SettableFuture settableFutureA0f = C18N.A0f();
                    C22463Am3 c22463Am3A00 = C22463Am3.A00(settableFutureA0f, c27853DAg, 66);
                    MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c27853DAg.A01);
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(mailboxFeatureA0Z);
                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0I);
                    C18P.A19(mailboxFutureImplA04, interfaceExecutorC879147rA0I, new C22570Anp(4, (Object) mailboxFeatureA0Z, (Object) 0L, (Object) mailboxFutureImplA04));
                    mailboxFutureImplA04.addResultCallback(c22463Am3A00);
                    C273418w.A0J(cXp3.A0A, C28534DcO.A00(cXp3, 67), settableFutureA0f);
                    CXp cXp4 = this.A03;
                    if (cXp4 != null) {
                        C273418w.A0G(cXp4.A0D);
                        cXp4.A00(C18N.A0B(C1CO.A0B(cXp4.A05, 0), 36605327659114068L));
                        C0DX.A08(-602552466, iA02);
                        return;
                    }
                }
            }
        }
        C24750yX.A0O("viewData");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        CXp cXp = this.A03;
        if (cXp == null) {
            str = "viewData";
        } else {
            C22479AmJ c22479AmJ = new C22479AmJ(AbstractC22361AkM.A0v(cXp.A06), 19);
            cXp.A0H = AbstractC07350Aj.A02(new C23961BSy(false, 8), AbstractC22358AkJ.A11(this), c22479AmJ, C07320Ag.A00);
            C22411AlB.A0G(this, null, AbstractC22356AkH.A13(getViewLifecycleOwner()), 35);
            D9E d9e = this.A02;
            if (d9e != null) {
                DGL.A00(getViewLifecycleOwner(), d9e.A02, C29975E3q.A01(this, 39), 113);
                return;
            }
            str = "mediaManagerGalleryViewData";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
