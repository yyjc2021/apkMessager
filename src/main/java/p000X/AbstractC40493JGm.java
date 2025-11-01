package p000X;

import android.content.Context;
import android.os.Build;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsOpenScreenConfig$BottomSheetMargins;
import com.meta.metaai.imagine.model.ImagineEditParams;
import kotlin.jvm.functions.Function1;

/* renamed from: X.JGm */
/* loaded from: classes8.dex */
public abstract class AbstractC40493JGm {
    public static final void A00(Context context, AnonymousClass473 anonymousClass473, ImagineEditParams imagineEditParams, Function1 function1, Function1 function12, Function1 function13) {
        int i = Build.VERSION.SDK_INT <= 29 ? 16 : 48;
        LES les = new LES(null, false, false);
        CdsOpenScreenConfig$BottomSheetMargins cdsOpenScreenConfig$BottomSheetMargins = new CdsOpenScreenConfig$BottomSheetMargins(0, 0, 0, 0);
        LEA lea = LEA.A04;
        EnumC39955Ixc enumC39955Ixc = imagineEditParams.A0F ? EnumC39955Ixc.A03 : EnumC39955Ixc.A02;
        AbstractC47449MiJ.A00(context, AbstractC44828L7k.A01(null, CdsBottomSheetDimmingBehaviour.Default.A00, LG4.A0Y, cdsOpenScreenConfig$BottomSheetMargins, lea, LG4.A0a, LG4.A0b, les, enumC39955Ixc, Integer.valueOf(i), null, true, false), imagineEditParams, anonymousClass473, new C22687Apn(43, function13, function1, imagineEditParams, function12));
    }
}
