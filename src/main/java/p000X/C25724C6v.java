package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* renamed from: X.C6v, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25724C6v extends AbstractC25831CFz implements C4AH {
    public static final String __redex_internal_original_name = "ThreadTypingIndicatorControlFragment";
    public long A00;
    public FbUserSession A01;
    public InterfaceC875145m A02;
    public C25746CBk A03;
    public C4AO A04;
    public Function1 A05;
    public boolean A06;
    public boolean A07;
    public final C273418w A08 = AbstractC165607oQ.A0J();
    public final C273418w A09;
    public final PrivacyContext A0A;

    public C25724C6v() {
        PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "AdvancedCrypto", "938823634302439");
        C24750yX.A0C(privacyContextNewPrivacyContextNative);
        this.A0A = privacyContextNewPrivacyContextNative;
        this.A09 = AbstractC22354AkF.A0B();
        this.A00 = -1L;
    }

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A01 = C18P.A0L(this);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        A1d();
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -2004438441);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        this.A00 = requireArguments().getLong("thread_key");
        this.A06 = requireArguments().getBoolean("is_advanced_crypto");
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        AbstractC22354AkF.A1L(AbstractC22354AkF.A0a(lithoViewA08), lithoViewA08);
        FbUserSession fbUserSession = this.A01;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C46267LvJ c46267LvJ = new C46267LvJ(AbstractC22359AkK.A0l(fbUserSession));
        int i = this.A06 ? 4096 : 0;
        c46267LvJ.A00(C22388Ako.A00(this, 135), this.A0A, i, this.A00);
        C0DX.A08(1334526560, iA05);
        return lithoViewA08;
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1427733977);
        super.onDestroyView();
        C25746CBk c25746CBk = this.A03;
        if (c25746CBk != null) {
            c25746CBk.DGk();
        }
        this.A03 = null;
        C0DX.A08(767450196, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(676076046);
        super.onResume();
        C4AO c4ao = this.A04;
        if (c4ao != null) {
            Executor executorA0E = C273418w.A0E(this.A08);
            Function1 function1 = this.A05;
            c4ao.addResultCallback(executorA0E, function1 != null ? new C22388Ako(function1, 136) : null);
        }
        C0DX.A08(-1243554553, iA02);
    }

    @Override // p000X.LT4, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) throws NoSuchMethodException, SecurityException {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putLong("thread_key", this.A00);
        bundle.putBoolean("is_advanced_crypto", this.A06);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onStop() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iA02 = C0DX.A02(114604867);
        super.onStop();
        C4AO c4ao = this.A04;
        if (c4ao != null) {
            c4ao.removeAllResultCallbacks();
        }
        C0DX.A08(-8040150, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A02 = AbstractC44921yC.A00(view);
        FbUserSession fbUserSession = this.A01;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C113215Ss c113215Ss = new C113215Ss(AbstractC22359AkK.A0l(fbUserSession));
        long j = this.A00;
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c113215Ss, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new DT2(5, j, new C25746CBk(c113215Ss, interfaceExecutorC879147rA0P), c113215Ss, mailboxFutureImplA04), false);
        this.A04 = mailboxFutureImplA04;
        this.A05 = new C22439Ald(this, 45);
    }
}
