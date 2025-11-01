package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.payments.p2p.phases.PaymentPhaseWrapper;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: X.Nvn */
/* loaded from: classes9.dex */
public final class C49729Nvn implements OY8 {
    public String A00;
    public String A01;
    public String A02;
    public List A03;
    public final C48052Msm A04 = (C48052Msm) AbstractC272018e.A05(132120);
    public final C0M4 A05 = ECK.A0N();
    public static final ImmutableList A07 = ImmutableList.m420of((Object) "NUX_INTRO", (Object) "IDV", (Object) "CREATE_PIN", (Object) "SETUP_COMPLETE", (Object) "ENTER_AMOUNT", (Object) "ADD_PAYMENT_METHOD", (Object) "FORM", (Object) "DECISION", (Object) "IDV_PENDING", (Object) "PSD_AGREEMENT");
    public static final ImmutableList A06 = ImmutableList.m413of((Object) "IDV", (Object) "CREATE_PIN", (Object) "SETUP_COMPLETE");

    @Override // p000X.OY8
    public void Be3(Bundle bundle, Bundle bundle2) {
        if (bundle2 != null) {
            this.A03 = NQ3.A04(bundle2, "onboarding_fetched_phases_key");
        }
        String string = bundle.getString("origin_key");
        Preconditions.checkNotNull(string);
        this.A01 = string;
        this.A02 = bundle.getString("transfer_id_key");
        this.A00 = (String) bundle.getSerializable("decision_type_key");
    }

    @Override // p000X.OY8
    public ListenableFuture CJm(ImmutableList immutableList) {
        List list = this.A03;
        if (list != null) {
            ImmutableList.Builder builder = ImmutableList.builder();
            builder.addAll(list.subList(1, list.size()));
            immutableList = C1C4.A02(builder, immutableList);
        }
        return C1E6.A09(immutableList);
    }

    @Override // p000X.OY8
    public ListenableFuture Ci6(PaymentPhaseWrapper paymentPhaseWrapper) {
        if (paymentPhaseWrapper != null) {
            return new C1FJ(paymentPhaseWrapper);
        }
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(FbInjector.A00());
        C49187Niu c49187Niu = (C49187Niu) C1C7.A04(fbUserSessionA0N, 132115);
        C48052Msm c48052Msm = this.A04;
        String str = this.A01;
        String str2 = this.A02;
        String str3 = this.A00;
        if (!AbstractC85763z2.A02(c49187Niu.A02)) {
            C64352vo c64352voA00 = C64352vo.A00(97);
            c64352voA00.A08("origin", str);
            c64352voA00.A08("transfer_id", str2);
            if (str3 == null) {
                str3 = "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
            }
            c64352voA00.A08("decision_type", str3);
            C84793wt c84793wtA0e = AbstractC36438HSt.A0e(c64352voA00);
            c84793wtA0e.A0F(false);
            c49187Niu.A02 = ECG.A0A(c49187Niu.A01, c84793wtA0e);
        }
        return ECI.A0o(this.A05, new O46(this, fbUserSessionA0N, 3), ECI.A0n(c48052Msm.A02, new O4R(c48052Msm, TimeUnit.SECONDS.toMillis(C1Vd.A00(AbstractC47511MjX.A00, C1CO.A08(), 2)), C18P.A0D(c48052Msm.A01)), L7T.A00(c49187Niu.A02, c49187Niu, 31)));
    }

    @Override // p000X.OY8
    public void Cth(Bundle bundle) {
        NQ3.A08(bundle, "onboarding_fetched_phases_key", this.A03);
    }
}
