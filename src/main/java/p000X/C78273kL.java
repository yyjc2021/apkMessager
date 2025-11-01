package p000X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.util.concurrent.Executor;

/* renamed from: X.3kL */
/* loaded from: classes3.dex */
public final class C78273kL {
    public long A00;
    public C48701NLn A01;
    public boolean A02;
    public final C273418w A05 = C273518x.A00(67647);
    public final C273418w A07 = C273518x.A00(65750);
    public final C273418w A03 = C273318u.A00(98425);
    public final C273418w A06 = C273318u.A00(101069);
    public final C273418w A04 = C273518x.A00(67665);

    /* JADX WARN: Removed duplicated region for block: B:41:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(Context context, AbstractC57294Skh abstractC57294Skh, Fragment fragment, FragmentActivity fragmentActivity, C78273kL c78273kL) {
        C48701NLn c48701NLn;
        boolean z;
        if (fragment == null && fragmentActivity == null) {
            throw AnonymousClass001.A0L("Either activity or fragment must be null, not both");
        }
        Executor mainExecutor = context.getMainExecutor();
        C24750yX.A0C(mainExecutor);
        if (fragmentActivity != null) {
            c48701NLn = new C48701NLn(abstractC57294Skh, fragmentActivity, mainExecutor);
        } else {
            if (fragment == null) {
                throw AnonymousClass001.A0O();
            }
            c48701NLn = new C48701NLn(abstractC57294Skh, fragment, mainExecutor);
        }
        c78273kL.A01 = c48701NLn;
        if (fragment == null || !AbstractC31971Xk.A00(fragment.requireContext())) {
            z = AbstractC40721qH.A00(fragmentActivity);
        }
        c78273kL.A02 = z;
        C0M4 c0m4 = c78273kL.A06.A00;
        c0m4.get();
        String strA0t = C18N.A0t(context, 2132026329);
        c0m4.get();
        String strA0t2 = C18N.A0t(context, 2132026326);
        c0m4.get();
        C46883MUi c46883MUiA00 = AbstractC46994MZq.A00(strA0t2, C18N.A0t(context, 2132026328), null, strA0t, 0, false);
        C48701NLn c48701NLn2 = c78273kL.A01;
        if (c48701NLn2 != null) {
            c48701NLn2.A03(c46883MUiA00);
        }
        c78273kL.A00 = C273418w.A01(c78273kL.A07);
    }

    public final void A01(Context context, FragmentActivity fragmentActivity, InterfaceC36325HOa interfaceC36325HOa) {
        A00(context, new EOY(C1BN.A08(AbstractC76803hP.A0G(context)), interfaceC36325HOa, this), null, fragmentActivity, this);
    }

    public final boolean A02(Activity activity, Context context) {
        C1BN.A0G(AbstractC76803hP.A0G(context));
        int iA04 = C78243kI.A03(context).A04(33023);
        if (11 != iA04 && 12 != iA04) {
            int iA042 = C78243kI.A03(context).A04(33023);
            return 11 == iA042 || 12 == iA042;
        }
        ((C1UO) C273418w.A0D(this.A04)).A00(false);
        C0M4 c0m4 = this.A05.A00;
        ((C461120t) c0m4.get()).A07.set(true);
        if (activity == null) {
            return true;
        }
        ((C461120t) c0m4.get()).A04(activity);
        return true;
    }
}
