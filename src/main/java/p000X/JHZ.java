package p000X;

import android.content.Context;
import com.facebook.dsp.core.ColorData;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsBottomSheetTopSpan;
import com.meta.foa.cds.CdsOpenScreenConfig$BottomSheetMargins;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class JHZ {
    public static final void A00(Context context, AnonymousClass473 anonymousClass473, JPD jpd, List list, Function1 function1) {
        C24750yX.A0G(list, 2);
        C41766JnB c41766JnB = new C41766JnB();
        c41766JnB.A01 = false;
        c41766JnB.A02 = false;
        c41766JnB.A04 = true;
        c41766JnB.A03 = true;
        c41766JnB.A05 = true;
        c41766JnB.A00 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C22687Apn c22687Apn = new C22687Apn(49, c41766JnB, list, jpd, function1);
        C42766KKn c42766KKn = new C42766KKn();
        c42766KKn.A00 = c22687Apn;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        new C49952O5p(1.0f, false);
        ColorData colorDataA00 = AbstractC40517JHk.A00(context, EnumC40033Iyx.A38);
        EnumC39955Ixc enumC39955Ixc = EnumC39955Ixc.A02;
        Integer num = C0RG.A0N;
        CdsBottomSheetDimmingBehaviour.Default r12 = CdsBottomSheetDimmingBehaviour.Default.A00;
        C24750yX.A0G(num, 4);
        C49952O5p c49952O5p = new C49952O5p(1.0f, false);
        LFq lFq = LFq.A05;
        LEA lea = LEA.A04;
        CdsBottomSheetTopSpan.C0493Dp c0493Dp = new CdsBottomSheetTopSpan.C0493Dp();
        c0493Dp.A00 = 16;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        CdsOpenScreenConfig$BottomSheetMargins cdsOpenScreenConfig$BottomSheetMargins = new CdsOpenScreenConfig$BottomSheetMargins(0, 0, 0, 0);
        float fDBW = new KPS(context).DBW(EnumC40030Iyu.A1O);
        AbstractC47449MiJ.A00(context, AbstractC44828L7k.A00(null, colorDataA00, null, r12, c0493Dp, LG4.A0Y, cdsOpenScreenConfig$BottomSheetMargins, lea, LG4.A0a, lFq, c49952O5p, null, enumC39955Ixc, null, null, Float.valueOf(16.0f), Float.valueOf(fDBW), 48, num, true, true, false), c42766KKn, anonymousClass473, C43701Kjj.A00);
    }
}
