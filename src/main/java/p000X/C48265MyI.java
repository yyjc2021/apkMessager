package p000X;

import android.content.Context;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messenger.bugreporter.bottomsheet.MessengerBugReporterMenuBottomSheetDialogFragment;

/* renamed from: X.MyI, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48265MyI {
    public final /* synthetic */ Context A00;

    public C48265MyI(Context context) {
        this.A00 = context;
    }

    public void A00(C47986Mrb c47986Mrb) {
        Context context = this.A00;
        String strA0x = AbstractC10760Rg.A0x("UIQR upload error: ", c47986Mrb.A01, " - ", c47986Mrb.A00);
        CallerContext callerContext = MessengerBugReporterMenuBottomSheetDialogFragment.A0K;
        AbstractC165607oQ.A1G(context, strA0x, 1);
    }
}
