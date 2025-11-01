package p000X;

import android.content.Context;
import android.transition.Fade;
import android.transition.Transition;
import com.facebook.dsp.core.ColorData;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsOpenScreenConfig$BottomSheetMargins;
import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public abstract class JJR {
    public static C39571IrL A00;

    public static final void A00(Context context, InterfaceC44163Ks7 interfaceC44163Ks7, AnonymousClass473 anonymousClass473, ImagineEditCanvasParams imagineEditCanvasParams, InterfaceC44183KsR interfaceC44183KsR, Function0 function0, Function1 function1, Function1 function12) {
        int iAGo = AbstractC40516JHj.A00(context).AGo(EnumC40033Iyx.A1i, true);
        LE0 le0 = LE0.A00;
        CdsOpenScreenConfig$BottomSheetMargins cdsOpenScreenConfig$BottomSheetMargins = new CdsOpenScreenConfig$BottomSheetMargins(0, 0, 0, 0);
        LEA lea = LEA.A04;
        Integer num = C0RG.A00;
        ColorData colorData = new ColorData(iAGo, iAGo);
        Transition transition = C48627NDb.A05;
        Fade fade = new Fade();
        Fade fade2 = new Fade();
        Transition transition2 = C48627NDb.A05;
        C48627NDb c48627NDb = new C48627NDb(fade, fade2, transition2, transition2);
        EnumC39955Ixc enumC39955Ixc = EnumC39955Ixc.A02;
        LFq lFq = LG4.A0b;
        AbstractC47449MiJ.A00(context, AbstractC44828L7k.A00(null, colorData, null, CdsBottomSheetDimmingBehaviour.Default.A00, null, LG4.A0Y, cdsOpenScreenConfig$BottomSheetMargins, lea, LG4.A0a, lFq, le0, null, enumC39955Ixc, interfaceC44163Ks7, c48627NDb, null, null, null, num, true, true, true), imagineEditCanvasParams, anonymousClass473, new C22534AnD(41, imagineEditCanvasParams, interfaceC44183KsR, function12, function1, function0));
    }
}
