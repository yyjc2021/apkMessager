package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B67 extends C62082rd implements InterfaceC36323HNy {
    public static final String __redex_internal_original_name = "KeyVerificationFragment";
    public FbUserSession A00;
    public LithoView A01;
    public C27554CxP A02;
    public C27591CyC A03;
    public InterfaceC30151EAl A04;
    public InterfaceC30127E9n A05;
    public MigColorScheme A06;
    public C33151bO A07;
    public boolean A08;
    public C1CI A09;
    public final C273418w A0B = C18N.A0L();
    public final C273418w A0A = AbstractC93734aB.A0d();
    public final C273418w A0D = C273318u.A00(147869);
    public final C273418w A0C = C273518x.A00(16427);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Integer A01(String str) {
        String str2;
        if (str != null) {
            switch (str.hashCode()) {
                case -1149187101:
                    if (str.equals("SUCCESS")) {
                        return C0RG.A0C;
                    }
                    break;
                case -368591510:
                    str2 = "FAILURE";
                    if (str.equals(str2)) {
                        return C0RG.A0N;
                    }
                    break;
                case 35394935:
                    if (str.equals("PENDING")) {
                        return C0RG.A0Y;
                    }
                    break;
                case 1980572282:
                    str2 = "CANCEL";
                    if (str.equals(str2)) {
                    }
                    break;
            }
        }
        return C0RG.A00;
    }

    public static final void A02(B67 b67, Integer num, Long l, String str, List list) {
        C1CI c1ci = b67.A09;
        if (c1ci == null) {
            C24750yX.A0O("threadUtil");
            throw C0RU.createAndThrow();
        }
        c1ci.A06(new RunnableC28880DiH(b67, num, l, str, list));
    }

    public static final void A03(B67 b67, String str, String str2, List list) {
        b67.A08 = false;
        Integer numA01 = A01(str);
        long jA00 = C273418w.A00(b67.A0A);
        C48c c48cA0A = C273418w.A0A(b67.A0B);
        C28081Cg c28081Cg = C28061Ce.A01;
        C28061Ce c28061Ce = AbstractC28041Cc.A0B;
        C28061Ce c28061CeA06 = c28061Ce.A06("key_transparency_persisted_verification_result");
        FbUserSession fbUserSession = b67.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        c48cA0A.CkF(c28081Cg.A03(c28061CeA06, AbstractC10760Rg.A0b(((FbUserSessionImpl) fbUserSession).A00, str2, '/')), str);
        C28061Ce c28061CeA062 = c28061Ce.A06("key_transparency_last_verification_timestamp_ms");
        FbUserSession fbUserSession2 = b67.A00;
        if (fbUserSession2 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        c48cA0A.CkB(c28081Cg.A03(c28061CeA062, AbstractC10760Rg.A0b(((FbUserSessionImpl) fbUserSession2).A00, str2, '/')), jA00);
        c48cA0A.commit();
        A02(b67, numA01, Long.valueOf(jA00), str2, list);
    }

    public static final void A04(B67 b67, String str, List list) {
        Object next;
        Parcelable parcelableA0B = AbstractC22359AkK.A0B(b67);
        if (parcelableA0B == null) {
            throw AnonymousClass001.A0O();
        }
        if (!((ThreadKey) parcelableA0B).A15()) {
            throw AnonymousClass001.A0P("Trying to load IdentityKeysProvider for an invalid thread type!");
        }
        Integer num = C0RG.A00;
        C24750yX.A0C(num);
        Iterator it = C273318u.A08(b67.requireContext(), 339).iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (((EAK) next).AsB() != num);
        EAK eak = (EAK) next;
        if (eak == null) {
            A03(b67, "FAILURE", str, list);
            return;
        }
        D4A d4a = D4A.A01;
        Parcelable parcelableA0B2 = AbstractC22359AkK.A0B(b67);
        if (parcelableA0B2 == null) {
            throw AnonymousClass001.A0O();
        }
        ThreadKey threadKey = (ThreadKey) parcelableA0B2;
        FbUserSession fbUserSession = b67.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        ArrayList arrayListA00 = d4a.A00(fbUserSession, threadKey, eak, list);
        C273418w.A0J(b67.A0C, new C28532DcM(list, b67, str, 2), C1E6.A01(arrayListA00));
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A00 = fbUserSessionA0L;
        if (fbUserSessionA0L != null) {
            C27591CyC c27591CyC = (C27591CyC) C1C7.A05(fbUserSessionA0L, 83011);
            this.A03 = c27591CyC;
            if (c27591CyC != null) {
                c27591CyC.A00 = AbstractC93744aC.A0O(c27591CyC.A02).generateNewFlowId(976888897);
                C18O.A1I(AbstractC93744aC.A0O(c27591CyC.A02), "thread_details", c27591CyC.A00, false);
                this.A09 = AbstractC165627oS.A0N();
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession != null) {
                    this.A07 = (C33151bO) C1C7.A05(fbUserSession, 68393);
                    this.A06 = AbstractC22361AkM.A0V(this);
                    C273418w.A0G(this.A0D);
                    FbUserSession fbUserSession2 = this.A00;
                    if (fbUserSession2 != null) {
                        Context contextRequireContext = requireContext();
                        C27591CyC c27591CyC2 = this.A03;
                        if (c27591CyC2 != null) {
                            C27554CxP c27554CxP = new C27554CxP();
                            c27554CxP.A01 = fbUserSession2;
                            c27554CxP.A00 = contextRequireContext;
                            c27554CxP.A07 = c27591CyC2;
                            C4GJ c4gjA0l = AbstractC22359AkK.A0l(fbUserSession2);
                            c27554CxP.A08 = c4gjA0l;
                            c27554CxP.A02 = new C25730CAu(c4gjA0l);
                            c27554CxP.A05 = AbstractC29061Hl.A02(fbUserSession2, 81934);
                            c27554CxP.A04 = C273318u.A00(83010);
                            c27554CxP.A03 = C273518x.A00(131140);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A02 = c27554CxP;
                            return;
                        }
                    }
                }
                C24750yX.A0O("fbUserSession");
            }
            C24750yX.A0O("keyVerificationLogger");
        } else {
            C24750yX.A0O("fbUserSession");
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC36323HNy
    public void Cvx(InterfaceC30151EAl interfaceC30151EAl) {
        this.A04 = interfaceC30151EAl;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1617567626);
        this.A01 = AbstractC22361AkM.A0G(this);
        Context contextA02 = AbstractC22354AkF.A02(this, 83008);
        Parcelable parcelableA0B = AbstractC22359AkK.A0B(this);
        if (parcelableA0B == null) {
            throw AnonymousClass001.A0O();
        }
        ThreadKey threadKey = (ThreadKey) parcelableA0B;
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        DGL.A00(this, D0M.A00(contextA02, fbUserSession, threadKey).A01, new C29959E3a(this, 37), 92);
        LithoView lithoView = this.A01;
        C0DX.A08(-389967275, iA02);
        return lithoView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        String str;
        int iA02 = C0DX.A02(1666582217);
        super.onDestroyView();
        this.A01 = null;
        C27554CxP c27554CxP = this.A02;
        if (c27554CxP == null) {
            str = "requestsController";
        } else {
            C27554CxP.A00(c27554CxP, "leave_screen");
            InterfaceC44248KtU interfaceC44248KtU = ((C26944Cm7) C273418w.A0D(c27554CxP.A04)).A00;
            if (interfaceC44248KtU != null) {
                interfaceC44248KtU.cancel();
            }
            c27554CxP.A07.A00("leave_screen");
            C27591CyC c27591CyC = this.A03;
            if (c27591CyC != null) {
                AbstractC93744aC.A0O(c27591CyC.A02).flowMarkPoint(c27591CyC.A00, "verify_e2ee_close");
                AbstractC93744aC.A0O(c27591CyC.A02).flowEndSuccess(c27591CyC.A00);
                c27591CyC.A00 = 0L;
                C0DX.A08(-1560526566, iA02);
                return;
            }
            str = "keyVerificationLogger";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(1539222006);
        super.onStart();
        InterfaceC30151EAl interfaceC30151EAl = this.A04;
        if (interfaceC30151EAl != null) {
            interfaceC30151EAl.Cr9(2132024559);
        }
        C0DX.A08(-1545983957, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(-1274042708);
        super.onStop();
        C0DX.A08(737313598, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C27591CyC c27591CyC = this.A03;
        if (c27591CyC == null) {
            C24750yX.A0O("keyVerificationLogger");
            throw C0RU.createAndThrow();
        }
        AbstractC93744aC.A0O(c27591CyC.A02).flowMarkPoint(c27591CyC.A00, "verify_e2ee_impression");
    }
}
