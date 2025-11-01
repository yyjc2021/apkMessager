package p000X;

import android.content.Context;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsOpenScreenConfig$BottomSheetMargins;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import kotlin.jvm.functions.Function1;

/* renamed from: X.KMl */
/* loaded from: classes8.dex */
public final class C42814KMl implements InterfaceC44393Kvw {
    public Context A00;
    public AnonymousClass473 A01;
    public C39644IsY A02;
    public ImagineCreateParams A03;
    public Function1 A04;
    public Function1 A05;
    public Function1 A06;

    @Override // p000X.InterfaceC44393Kvw
    public void Bd9() {
        Context context = this.A00;
        AnonymousClass473 anonymousClass473 = this.A01;
        LES les = new LES(null, false, false);
        CdsOpenScreenConfig$BottomSheetMargins cdsOpenScreenConfig$BottomSheetMargins = new CdsOpenScreenConfig$BottomSheetMargins(0, 0, 0, 0);
        LEA lea = LEA.A04;
        ImagineCreateParams imagineCreateParams = this.A03;
        C24750yX.A0G(imagineCreateParams, 0);
        EnumC39955Ixc enumC39955Ixc = imagineCreateParams.A0S ? EnumC39955Ixc.A03 : EnumC39955Ixc.A02;
        Integer num = C0RG.A00;
        AbstractC47449MiJ.A00(context, AbstractC44828L7k.A01(null, CdsBottomSheetDimmingBehaviour.Default.A00, LG4.A0Y, cdsOpenScreenConfig$BottomSheetMargins, lea, LG4.A0a, LG4.A0b, les, enumC39955Ixc, null, num, true, false), imagineCreateParams, anonymousClass473, new C43747KkV(this, 25));
    }
}
