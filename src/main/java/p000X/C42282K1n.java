package p000X;

import android.content.Intent;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.Fragment;
import com.facebook.bugreporter.imagepicker.BugReporterImagePickerFragment;
import com.meta.metaai.imagine.video.model.ImagineVideoResponse;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.K1n */
/* loaded from: classes8.dex */
public final class C42282K1n implements C0NP {

    /* renamed from: $t */
    public final int f2340$t;
    public final Object A00;

    @NeverInline
    public C42282K1n(Object obj, int i) {
        this.f2340$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C0NP
    public final void Bnz(Object obj) {
        ImagineVideoResponse.Success success;
        ImagineVideoResponse.Success success2;
        switch (this.f2340$t) {
            case 0:
                ((BugReporterImagePickerFragment) this.A00).A1X((ActivityResult) obj);
                break;
            case 1:
                ActivityResult activityResult = (ActivityResult) obj;
                C24750yX.A0G(activityResult, 0);
                AbstractC165607oQ.A1G(((Fragment) this.A00).requireContext(), activityResult.A00 == -1 ? "success callback triggered" : "failure callback triggered", 0);
                break;
            case 2:
                Intent intent = ((ActivityResult) obj).A01;
                if (intent != null) {
                    Object objA00 = AbstractC27652CzN.A00(intent, ImagineVideoResponse.class, "ImagineVideoResponse");
                    if ((objA00 instanceof ImagineVideoResponse.Success) && (success = (ImagineVideoResponse.Success) objA00) != null) {
                        C39646Isa c39646Isa = (C39646Isa) this.A00;
                        C39646Isa.A02(c39646Isa, success, null, null, c39646Isa.A06);
                        break;
                    }
                }
                break;
            default:
                Intent intent2 = ((ActivityResult) obj).A01;
                if (intent2 != null) {
                    Object objA002 = AbstractC27652CzN.A00(intent2, ImagineVideoResponse.class, "ImagineVideoResponse");
                    if ((objA002 instanceof ImagineVideoResponse.Success) && (success2 = (ImagineVideoResponse.Success) objA002) != null) {
                        C39645IsZ c39645IsZ = (C39645IsZ) this.A00;
                        C39645IsZ.A02(c39645IsZ, success2, null, null, c39645IsZ.A05);
                        break;
                    }
                }
                break;
        }
    }
}
