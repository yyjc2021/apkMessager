package p000X;

import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.transition.Fade;
import android.transition.Transition;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.dsp.core.ColorData;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsOpenScreenConfig$BottomSheetMargins;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.JsH */
/* loaded from: classes8.dex */
public abstract class AbstractC41947JsH {
    public static C39646Isa A00;
    public static C39570IrK A01;

    public static final void A00(Context context, AnonymousClass473 anonymousClass473, ImagineCanvasParams imagineCanvasParams, InterfaceC44183KsR interfaceC44183KsR, Function0 function0, Function0 function02, Function1 function1, Function1 function12) {
        ColorData colorDataA00 = AbstractC40517JHk.A00(context, EnumC40033Iyx.A1i);
        LES les = new LES(null, false, false);
        LFq lFq = LFq.A05;
        CdsOpenScreenConfig$BottomSheetMargins cdsOpenScreenConfig$BottomSheetMargins = new CdsOpenScreenConfig$BottomSheetMargins(0, 0, 0, 0);
        LEA lea = LEA.A04;
        EnumC39955Ixc enumC39955Ixc = EnumC39955Ixc.A02;
        Integer num = C0RG.A00;
        AbstractC47449MiJ.A00(context, AbstractC44828L7k.A02(colorDataA00, CdsBottomSheetDimmingBehaviour.Default.A00, LG4.A0Y, cdsOpenScreenConfig$BottomSheetMargins, lea, LG4.A0a, lFq, les, enumC39955Ixc, num, true), imagineCanvasParams, anonymousClass473, new C22552AnX(23, function02, function0, function12, function1, imagineCanvasParams, interfaceC44183KsR));
    }

    public static final void A01(Context context, AnonymousClass473 anonymousClass473, ImagineCanvasParams imagineCanvasParams, InterfaceC44183KsR interfaceC44183KsR, Function0 function0, Function1 function1, Function1 function12) {
        ColorData colorDataA00 = AbstractC40517JHk.A00(context, EnumC40033Iyx.A1i);
        LE0 le0 = LE0.A00;
        CdsOpenScreenConfig$BottomSheetMargins cdsOpenScreenConfig$BottomSheetMargins = new CdsOpenScreenConfig$BottomSheetMargins(0, 0, 0, 0);
        LEA lea = LEA.A04;
        Integer num = C0RG.A00;
        Transition transition = C48627NDb.A05;
        Fade fade = new Fade();
        Fade fade2 = new Fade();
        Transition transition2 = C48627NDb.A05;
        C48627NDb c48627NDb = new C48627NDb(fade, fade2, transition2, transition2);
        EnumC39955Ixc enumC39955Ixc = EnumC39955Ixc.A02;
        LFq lFq = LG4.A0b;
        AbstractC47449MiJ.A00(context, AbstractC44828L7k.A00(null, colorDataA00, null, CdsBottomSheetDimmingBehaviour.Default.A00, null, LG4.A0Y, cdsOpenScreenConfig$BottomSheetMargins, lea, LG4.A0a, lFq, le0, null, enumC39955Ixc, null, c48627NDb, null, null, null, num, true, true, true), imagineCanvasParams, anonymousClass473, new C22534AnD(38, imagineCanvasParams, interfaceC44183KsR, function12, function1, function0));
    }

    public static final void A02(Context context, AnonymousClass473 anonymousClass473, ImagineCanvasParams imagineCanvasParams, InterfaceC44183KsR interfaceC44183KsR, Function0 function0, Function1 function1, Function1 function12) {
        ColorData colorDataA00 = AbstractC40517JHk.A00(context, EnumC40033Iyx.A1i);
        LES les = new LES(null, false, false);
        LFq lFq = LFq.A05;
        CdsOpenScreenConfig$BottomSheetMargins cdsOpenScreenConfig$BottomSheetMargins = new CdsOpenScreenConfig$BottomSheetMargins(0, 0, 0, 0);
        LEA lea = LEA.A04;
        Integer num = C0RG.A00;
        EnumC39955Ixc enumC39955Ixc = EnumC39955Ixc.A02;
        AbstractC47449MiJ.A00(context, AbstractC44828L7k.A02(colorDataA00, CdsBottomSheetDimmingBehaviour.Default.A00, LG4.A0Y, cdsOpenScreenConfig$BottomSheetMargins, lea, LG4.A0a, lFq, les, enumC39955Ixc, num, false), imagineCanvasParams, anonymousClass473, new C22534AnD(39, imagineCanvasParams, interfaceC44183KsR, function12, function1, function0));
    }

    public static final void A03(Context context, AnonymousClass473 anonymousClass473, ImagineCanvasParams imagineCanvasParams, Function0 function0) {
        LifecycleOwner lifecycleOwner;
        ComponentCallbacks2 componentCallbacks2A00 = AbstractC460220k.A00(context);
        if (!(componentCallbacks2A00 instanceof LifecycleOwner) || (lifecycleOwner = (LifecycleOwner) componentCallbacks2A00) == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        C24750yX.A0K(applicationContext, AnonymousClass000.A00(2));
        AbstractC41149Jcy.A00((Application) applicationContext, lifecycleOwner, anonymousClass473, EnumC39908Iwr.A05, new C22428AlS(39, imagineCanvasParams, context, anonymousClass473, function0));
    }
}
