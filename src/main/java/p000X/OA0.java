package p000X;

import com.google.common.base.Preconditions;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class OA0 implements Runnable {
    public static final String __redex_internal_original_name = "AutofillDataProvider$fetchAutofillDataForLoggedInUser$1";
    public final /* synthetic */ C48086MtO A00;
    public final /* synthetic */ OT1 A01;

    public OA0(C48086MtO c48086MtO, OT1 ot1) {
        this.A00 = c48086MtO;
        this.A01 = ot1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OT1 ot1 = this.A01;
        Preconditions.checkNotNull(ot1);
        ot1.BqY(Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList());
    }
}
