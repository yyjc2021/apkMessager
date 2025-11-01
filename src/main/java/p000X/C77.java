package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class C77 extends AbstractC25831CFz implements InterfaceC36323HNy {
    public static final String __redex_internal_original_name = "MessagePermissionsFragment";
    public FbUserSession A01;
    public ThreadKey A02;
    public InterfaceC30151EAl A03;
    public C25744CBi A04;
    public String A05;
    public boolean A06;
    public boolean A07;
    public C4AO A09;
    public Function1 A0A;
    public final C273418w A0B;
    public final PrivacyContext A0C;
    public long A00 = -1;
    public boolean A08 = true;

    public C77() {
        PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "AdvancedCrypto", ECE.A00(237));
        C24750yX.A0C(privacyContextNewPrivacyContextNative);
        this.A0C = privacyContextNewPrivacyContextNative;
        this.A0B = C273318u.A00(69325);
        this.A05 = "";
    }

    public static final void A01(C77 c77, C4GJ c4gj) {
        C46267LvJ c46267LvJ = new C46267LvJ(c4gj);
        int i = c77.A07 ? 4096 : 0;
        c46267LvJ.A00(C22388Ako.A00(c77, 89), c77.A0C, i, c77.A00);
    }

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A01 = C18P.A0L(this);
    }

    @Override // p000X.InterfaceC36323HNy
    public void Cvx(InterfaceC30151EAl interfaceC30151EAl) {
        this.A03 = interfaceC30151EAl;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        A1d();
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1046943464);
        C24750yX.A0G(layoutInflater, 0);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        Parcelable parcelableA0B = AbstractC22359AkK.A0B(this);
        if (parcelableA0B == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(-1619458913, iA02);
            throw illegalStateExceptionA0O;
        }
        ThreadKey threadKey = (ThreadKey) parcelableA0B;
        this.A02 = threadKey;
        this.A07 = threadKey.A15();
        this.A00 = threadKey.A0x();
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        AbstractC165627oS.A1J(AbstractC22354AkF.A0a(lithoViewA08), lithoViewA08, false);
        FbUserSession fbUserSession = this.A01;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C4GJ c4gj = (C4GJ) C1C7.A05(fbUserSession, 16585);
        this.A0A = C22383Akj.A0B(c4gj, this, 47);
        C113215Ss c113215Ss = new C113215Ss(c4gj);
        long j = this.A00;
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c113215Ss, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new DT2(6, j, new C25744CBi(c113215Ss, interfaceExecutorC879147rA0P), c113215Ss, mailboxFutureImplA04), false);
        this.A09 = mailboxFutureImplA04;
        C0DX.A08(-1569074301, iA02);
        return lithoViewA08;
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1295998969);
        super.onDestroyView();
        C25744CBi c25744CBi = this.A04;
        if (c25744CBi != null) {
            c25744CBi.DGk();
        }
        this.A04 = null;
        C0DX.A08(-1759847639, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(87344274);
        super.onResume();
        C4AO c4ao = this.A09;
        if (c4ao != null) {
            Executor executorA1F = AbstractC93734aB.A1F(16398);
            Function1 function1 = this.A0A;
            c4ao.addResultCallback(executorA1F, function1 != null ? new C22388Ako(function1, 90) : null);
        }
        FbUserSession fbUserSession = this.A01;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        A01(this, (C4GJ) C1C7.A02(null, fbUserSession, 16585));
        C0DX.A08(-620736833, iA02);
    }

    @Override // p000X.LT4, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) throws NoSuchMethodException, SecurityException {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("thread_key", this.A02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(2076314680);
        super.onStart();
        InterfaceC30151EAl interfaceC30151EAl = this.A03;
        if (interfaceC30151EAl != null) {
            interfaceC30151EAl.Cr9(2132034423);
        }
        C0DX.A08(1710912235, iA02);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onStop() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iA02 = C0DX.A02(-599353382);
        super.onStop();
        C4AO c4ao = this.A09;
        if (c4ao != null) {
            c4ao.removeAllResultCallbacks();
        }
        C0DX.A08(255679158, iA02);
    }
}
