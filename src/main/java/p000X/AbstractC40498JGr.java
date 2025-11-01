package p000X;

import android.content.Context;
import android.transition.Fade;
import android.transition.Transition;
import com.facebook.dsp.core.ColorData;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsOpenScreenConfig$BottomSheetMargins;
import com.meta.metaai.imagine.feedback.model.FeedbackBadResultParams;
import kotlin.jvm.functions.Function0;

/* renamed from: X.JGr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40498JGr {
    public static final void A00(Context context, AnonymousClass473 anonymousClass473, FeedbackBadResultParams feedbackBadResultParams, Function0 function0) {
        ColorData colorDataA00 = AbstractC40517JHk.A00(context, EnumC40033Iyx.A1i);
        LE0 le0 = LE0.A00;
        EnumC39955Ixc enumC39955Ixc = feedbackBadResultParams.A03 ? EnumC39955Ixc.A03 : EnumC39955Ixc.A02;
        CdsOpenScreenConfig$BottomSheetMargins cdsOpenScreenConfig$BottomSheetMargins = new CdsOpenScreenConfig$BottomSheetMargins(0, 0, 0, 0);
        LEA lea = LEA.A03;
        Transition transition = C48627NDb.A05;
        Fade fade = new Fade();
        Fade fade2 = new Fade();
        Transition transition2 = C48627NDb.A05;
        C48627NDb c48627NDb = new C48627NDb(fade, fade2, transition2, transition2);
        AbstractC47449MiJ.A00(context, AbstractC44828L7k.A00(null, colorDataA00, null, CdsBottomSheetDimmingBehaviour.Default.A00, null, LG4.A0Y, cdsOpenScreenConfig$BottomSheetMargins, lea, LG4.A0a, LG4.A0b, le0, null, enumC39955Ixc, null, c48627NDb, null, null, null, null, true, true, true), feedbackBadResultParams, anonymousClass473, C43752Kka.A00(feedbackBadResultParams, function0, 8));
    }
}
