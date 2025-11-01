package p000X;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.gdrive.flow.GoogleAuthController;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.CzA */
/* loaded from: classes6.dex */
public final class C27640CzA {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    private final void A00(FragmentActivity fragmentActivity, Integer num, Function0 function0, Function0 function02, int i, int i2, int i3) {
        C273418w.A0G(this.A02);
        C23061AwO c23061AwOA0U = AbstractC22361AkM.A0U(fragmentActivity, this.A01);
        c23061AwOA0U.A0M(i);
        c23061AwOA0U.A05(i2);
        DDF.A04(c23061AwOA0U, function0, 66, i3);
        if (num != null) {
            DDF.A03(c23061AwOA0U, function02, 65, num.intValue());
        }
        C29054DmG.A04(c23061AwOA0U, null, LifecycleOwnerKt.getLifecycleScope(fragmentActivity), 42);
    }

    public final void A01(FragmentActivity fragmentActivity, FbUserSession fbUserSession, GoogleAuthController googleAuthController, CPO cpo, Function0 function0, Function0 function02, Function0 function03, Function1 function1) {
        int i;
        Integer num;
        Function0 function04;
        int i2;
        int i3;
        int iA0A = AbstractC165627oS.A0A(fbUserSession, cpo, 0);
        if (cpo instanceof C1c) {
            Intent intent = ((C1c) cpo).A00;
            if (intent != null) {
                DGA dga = googleAuthController.A00;
                if (dga == null) {
                    C18960nH.A0F("GoogleAuthController", "observer is null");
                    return;
                } else {
                    AbstractC42681u7.A02(null, null, new C22938AuA(dga, intent, fragmentActivity, (InterfaceC09350Kg) null, 47), LifecycleOwnerKt.getLifecycleScope(fragmentActivity), iA0A);
                    return;
                }
            }
            return;
        }
        if (cpo instanceof C25665C1b) {
            function1.invoke(((C25665C1b) cpo).A00);
            return;
        }
        Function0 function05 = function02;
        if (cpo instanceof C1f) {
            C1f c1f = (C1f) cpo;
            i2 = c1f.A01;
            i3 = c1f.A00;
            i = 2132023081;
            num = 2132023076;
            function04 = function0;
        } else {
            if (!(cpo instanceof C1d)) {
                if (!(cpo instanceof C1e)) {
                    throw C18N.A16();
                }
                C1e c1e = (C1e) cpo;
                A00(fragmentActivity, 2132023087, function05, function03, c1e.A01, c1e.A00, 2132023076);
                return;
            }
            C1d c1d = (C1d) cpo;
            i = 2132023076;
            num = null;
            function04 = function05;
            function05 = null;
            i2 = c1d.A01;
            i3 = c1d.A00;
        }
        A00(fragmentActivity, num, function04, function05, i2, i3, i);
    }

    public final void A02(FragmentActivity fragmentActivity, String str, String str2, Function0 function0) {
        int iA0A = AbstractC165627oS.A0A(str, str2, 2);
        C273418w.A0G(this.A02);
        C23061AwO c23061AwOA0U = AbstractC22361AkM.A0U(fragmentActivity, this.A01);
        c23061AwOA0U.A0M(2132023072);
        c23061AwOA0U.A0J(str);
        DDF.A01(c23061AwOA0U, str2, function0, 64);
        AbstractC42681u7.A02(null, null, new C29054DmG(c23061AwOA0U, null, 41), LifecycleOwnerKt.getLifecycleScope(fragmentActivity), iA0A);
    }

    public final void A03(FragmentActivity fragmentActivity, String str, Function0 function0) {
        C24750yX.A0G(str, 2);
        C273418w.A0G(this.A02);
        C23061AwO c23061AwOA0U = AbstractC22361AkM.A0U(fragmentActivity, this.A01);
        c23061AwOA0U.A0P(C18O.A0f(fragmentActivity, str, 2132023060));
        c23061AwOA0U.A05(2132023059);
        DDF.A04(c23061AwOA0U, function0, 62, 2132023068);
        C29054DmG.A04(c23061AwOA0U, null, AbstractC22355AkG.A0E(fragmentActivity), 39);
    }

    public final void A04(FragmentActivity fragmentActivity, Function0 function0) {
        C273418w.A0G(this.A02);
        C23061AwO c23061AwOA0U = AbstractC22361AkM.A0U(fragmentActivity, this.A01);
        c23061AwOA0U.A0M(2132023095);
        c23061AwOA0U.A05(2132023094);
        DDF.A04(c23061AwOA0U, function0, 63, 2132023093);
        c23061AwOA0U.A0B(DialogInterfaceOnClickListenerC27905DCt.A00, 2132023092);
        C29054DmG.A04(c23061AwOA0U, null, LifecycleOwnerKt.getLifecycleScope(fragmentActivity), 40);
    }
}
