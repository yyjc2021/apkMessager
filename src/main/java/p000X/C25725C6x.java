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
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* renamed from: X.C6x, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25725C6x extends AbstractC25831CFz implements C4AH {
    public static final String __redex_internal_original_name = "ReadReceiptFragment";
    public FbUserSession A01;
    public InterfaceC875145m A02;
    public C25745CBj A03;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public C4AO A08;
    public Function1 A09;
    public final PrivacyContext A0A;
    public long A00 = -1;
    public String A04 = "";

    public C25725C6x() {
        PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "AdvancedCrypto", "295179662100447");
        C24750yX.A0C(privacyContextNewPrivacyContextNative);
        this.A0A = privacyContextNewPrivacyContextNative;
    }

    @NeverInline
    public static final void A01(C25725C6x c25725C6x, C4GJ c4gj) {
        C46267LvJ c46267LvJ = new C46267LvJ(c4gj);
        int i = c25725C6x.A06 ? 4096 : 0;
        c46267LvJ.A00(C22388Ako.A00(c25725C6x, 114), c25725C6x.A0A, i, c25725C6x.A00);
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
        int iA02 = C0DX.A02(1241770091);
        C24750yX.A0G(layoutInflater, 0);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        this.A00 = requireArguments().getLong("thread_key");
        this.A06 = requireArguments().getBoolean("is_advanced_crypto");
        this.A04 = String.valueOf(requireArguments().getString("first_name"));
        this.A05 = requireArguments().getBoolean("disappearing_message_exception_enabled");
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        AbstractC165627oS.A1J(AbstractC22354AkF.A0a(lithoViewA08), lithoViewA08, false);
        FbUserSession fbUserSession = this.A01;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C4GJ c4gj = (C4GJ) C1C7.A05(fbUserSession, 16585);
        this.A09 = new C29707Dx0(9, c4gj, this);
        C113215Ss c113215Ss = new C113215Ss(c4gj);
        long j = this.A00;
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c113215Ss, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new DT2(7, j, new C25745CBj(c113215Ss, interfaceExecutorC879147rA0P), c113215Ss, mailboxFutureImplA04), false);
        this.A08 = mailboxFutureImplA04;
        C0DX.A08(-335381411, iA02);
        return lithoViewA08;
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1266218317);
        super.onDestroyView();
        C25745CBj c25745CBj = this.A03;
        if (c25745CBj != null) {
            c25745CBj.DGk();
        }
        this.A03 = null;
        C0DX.A08(-1157549028, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(1394951977);
        super.onResume();
        C4AO c4ao = this.A08;
        if (c4ao != null) {
            Executor executorA1F = AbstractC93734aB.A1F(16398);
            Function1 function1 = this.A09;
            c4ao.addResultCallback(executorA1F, function1 != null ? new C22388Ako(function1, 115) : null);
        }
        FbUserSession fbUserSession = this.A01;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        A01(this, (C4GJ) C1C7.A02(null, fbUserSession, 16585));
        C0DX.A08(612375840, iA02);
    }

    @Override // p000X.LT4, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) throws NoSuchMethodException, SecurityException {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putLong("thread_key", this.A00);
        bundle.putBoolean("is_advanced_crypto", this.A06);
        bundle.putString("first_name", this.A04);
        bundle.putBoolean("disappearing_message_exception_enabled", this.A05);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onStop() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iA02 = C0DX.A02(868530353);
        super.onStop();
        C4AO c4ao = this.A08;
        if (c4ao != null) {
            c4ao.removeAllResultCallbacks();
        }
        C0DX.A08(-1099204072, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A02 = AbstractC44921yC.A00(view);
    }
}
