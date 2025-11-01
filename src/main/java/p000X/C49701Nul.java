package p000X;

import com.facebook.payments.confirmation.ConfirmationData;
import com.facebook.payments.confirmation.ConfirmationMessageParams;
import com.facebook.payments.confirmation.ConfirmationViewParams;
import com.facebook.payments.confirmation.PostPurchaseAction;
import com.facebook.payments.confirmation.SimpleConfirmationData;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Nul */
/* loaded from: classes9.dex */
public final class C49701Nul implements OUC {
    public final C49702Num A00 = (C49702Num) AbstractC272018e.A05(132279);

    @Override // p000X.OUC
    public /* bridge */ /* synthetic */ ImmutableList Aft(ConfirmationData confirmationData) {
        SimpleConfirmationData simpleConfirmationData = (SimpleConfirmationData) confirmationData;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        ConfirmationViewParams confirmationViewParams = simpleConfirmationData.A00.A02.A02;
        if (confirmationViewParams != null) {
            ConfirmationMessageParams confirmationMessageParams = confirmationViewParams.A01;
            if (confirmationMessageParams != null) {
                this.A00.A04(confirmationMessageParams, builderA0x);
            }
            PostPurchaseAction postPurchaseAction = confirmationViewParams.A04;
            if (postPurchaseAction != null) {
                this.A00.A05(postPurchaseAction, builderA0x);
            }
            ImmutableList immutableList = confirmationViewParams.A05;
            if (immutableList != null) {
                this.A00.A06(simpleConfirmationData, builderA0x, immutableList);
            }
            builderA0x.add((Object) new C49699Nuj());
        }
        return builderA0x.build();
    }
}
