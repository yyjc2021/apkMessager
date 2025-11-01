package p000X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.meta.mfa.platform.MfaPlatformCredentialManager;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import kotlin.jvm.functions.Function3;

/* loaded from: classes9.dex */
public final class OMU extends C0L1 implements Function3 {

    /* renamed from: $t */
    public final int f3048$t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OMU(Object obj, int i) {
        super(3, obj, i != 0 ? C45173LUq.class : C45181LUz.class, "onJavaScriptMessageReceived", "onJavaScriptMessageReceived(Ljava/lang/String;Ljava/lang/String;Landroidx/webkit/JavaScriptReplyProxy;)V", 0);
        this.f3048$t = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws NoSuchAlgorithmException {
        FragmentActivity activity;
        MfaPlatformCredentialManager mfaPlatformCredentialManager;
        boolean zA05;
        String str = (String) obj;
        String str2 = (String) obj2;
        if (this.f3048$t != 0) {
            boolean zA0V = C24750yX.A0V(str, str2);
            C24750yX.A0G(obj3, 2);
            C45173LUq c45173LUq = (C45173LUq) this.receiver;
            InterfaceC880948m interfaceC880948m = c45173LUq.A05;
            if (interfaceC880948m == null || interfaceC880948m.BV1() != zA0V) {
                FragmentActivity fragmentActivity = c45173LUq.A01;
                c45173LUq.A05 = fragmentActivity != null ? AbstractC42681u7.A02(null, AbstractC43031uk.A00(), new C43321KdO(c45173LUq, obj3, str, str2, null, 2), LifecycleOwnerKt.getLifecycleScope(fragmentActivity), 2) : null;
            }
        } else {
            boolean zA0Q = C24750yX.A0Q(0, str, str2);
            C24750yX.A0G(obj3, 2);
            C45181LUz c45181LUz = (C45181LUz) this.receiver;
            InterfaceC880948m interfaceC880948m2 = c45181LUz.A09;
            if (interfaceC880948m2 == null || interfaceC880948m2.BV1() != zA0Q) {
                Context context = c45181LUz.mContext;
                if (context != null && (mfaPlatformCredentialManager = (MfaPlatformCredentialManager) c45181LUz.A08.invoke(context)) != null) {
                    NM7 nm7A04 = mfaPlatformCredentialManager.A04();
                    boolean z = nm7A04 instanceof C46537MEj;
                    if (z) {
                        C46537MEj c46537MEj = (C46537MEj) nm7A04;
                        zA05 = AbstractC99654l4.A05(c46537MEj.A00, c46537MEj.A01);
                    } else {
                        C46538MEk c46538MEk = (C46538MEk) nm7A04;
                        zA05 = c46538MEk.A01.getBoolean(c46538MEk.A02, false);
                    }
                    if (!zA05) {
                        if (z) {
                            C46537MEj c46537MEj2 = (C46537MEj) nm7A04;
                            AbstractC99654l4.A03(c46537MEj2.A00, c46537MEj2.A01, true);
                        } else {
                            C46538MEk c46538MEk2 = (C46538MEk) nm7A04;
                            C06F c06fAQD = c46538MEk2.A01.AQD();
                            c06fAQD.A0C(c46538MEk2.A02, true);
                            c06fAQD.A0D();
                        }
                    }
                    boolean zIsEmpty = nm7A04.A05().isEmpty();
                    if (!zA05 && zIsEmpty) {
                        C48366N0i c48366N0i = (C48366N0i) mfaPlatformCredentialManager.A06().invoke();
                        List list = c48366N0i.A01;
                        C58472je c58472jeA0H = AbstractC22352AkD.A0H(173);
                        c58472jeA0H.A0A("action_type", AbstractC47454MiO.A00(C0RG.A0C));
                        c58472jeA0H.A0B("certificates", C17700kr.A00);
                        list.add(c58472jeA0H);
                        c48366N0i.A00(C49371Nmv.A00, C49381Nn5.A00);
                    }
                }
                InterfaceC50561OYr interfaceC50561OYr = c45181LUz.mFragmentController;
                c45181LUz.A09 = (interfaceC50561OYr == null || (activity = interfaceC50561OYr.getActivity()) == null) ? null : AbstractC42681u7.A02(null, AbstractC43031uk.A05(false), new C43321KdO(c45181LUz, obj3, str, str2, null, 0), LifecycleOwnerKt.getLifecycleScope(activity), 2);
            }
        }
        return C0Es.A00;
    }
}
