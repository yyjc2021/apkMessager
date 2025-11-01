package p000X;

import android.content.Context;
import com.facebook.messaging.quickpromotion.model.MessengerQuickPromotionViewModel;

/* loaded from: classes6.dex */
public final class DR5 implements E8G {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ MessengerQuickPromotionViewModel A02;
    public final /* synthetic */ String A03;

    public DR5(Context context, C273418w c273418w, MessengerQuickPromotionViewModel messengerQuickPromotionViewModel, String str) {
        this.A02 = messengerQuickPromotionViewModel;
        this.A03 = str;
        this.A00 = context;
        this.A01 = c273418w;
    }

    @Override // p000X.E8G
    public final void onDismiss() {
        C0M4 c0m4 = this.A01.A00;
        if (c0m4.get() != null) {
            ((C23Q) c0m4.get()).A03(this.A00, this.A02.A02, this.A03, null, null);
        }
    }
}
