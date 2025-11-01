package p000X;

import android.content.Context;
import com.facebook.endtoend.EndToEnd;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsOpenScreenConfig$BottomSheetMargins;
import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import com.meta.metaai.shared.nux.model.MetaAINuxArgs;
import com.meta.metaai.shared.nux.model.MetaAINuxUiConfig;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.KlD */
/* loaded from: classes8.dex */
public final class C43791KlD extends C0RQ implements Function1 {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ ImagineEditCanvasParams $editCanvasParams;
    public final /* synthetic */ AnonymousClass473 $foaUserSession;
    public final /* synthetic */ InterfaceC44183KsR $imagineNavigator;
    public final /* synthetic */ InterfaceC44163Ks7 $navigationObjectSet;
    public final /* synthetic */ Function0 $onDestroy;
    public final /* synthetic */ Function1 $onMEmuOnboardingResult;
    public final /* synthetic */ Function1 $onResult;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43791KlD(Context context, InterfaceC44163Ks7 interfaceC44163Ks7, AnonymousClass473 anonymousClass473, ImagineEditCanvasParams imagineEditCanvasParams, InterfaceC44183KsR interfaceC44183KsR, Function0 function0, Function1 function1, Function1 function12) {
        super(1);
        this.$context = context;
        this.$foaUserSession = anonymousClass473;
        this.$editCanvasParams = imagineEditCanvasParams;
        this.$imagineNavigator = interfaceC44183KsR;
        this.$onResult = function1;
        this.$onMEmuOnboardingResult = function12;
        this.$navigationObjectSet = interfaceC44163Ks7;
        this.$onDestroy = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        if (!AnonymousClass001.A1U(obj) || EndToEnd.isRunningEndToEndTest()) {
            JJR.A00(this.$context, this.$navigationObjectSet, this.$foaUserSession, this.$editCanvasParams, this.$imagineNavigator, this.$onDestroy, this.$onResult, this.$onMEmuOnboardingResult);
        } else {
            Context context = this.$context;
            AnonymousClass473 anonymousClass473 = this.$foaUserSession;
            ImagineEditCanvasParams imagineEditCanvasParams = this.$editCanvasParams;
            HXQ hxq = new HXQ(7, imagineEditCanvasParams, anonymousClass473, context, this.$imagineNavigator, this.$onResult, this.$onMEmuOnboardingResult, this.$onDestroy, this.$navigationObjectSet);
            MetaAINuxUiConfig metaAINuxUiConfig = new MetaAINuxUiConfig(context.getString(2132026511), false, true, false, AbstractC26615Cgf.A00(context));
            EnumC39908Iwr enumC39908Iwr = EnumC39908Iwr.A05;
            String string = imagineEditCanvasParams.A03.toString();
            String str = imagineEditCanvasParams.A09;
            String str2 = imagineEditCanvasParams.A06;
            String str3 = imagineEditCanvasParams.A0A;
            String str4 = imagineEditCanvasParams.A05;
            MetaAINuxArgs metaAINuxArgs = new MetaAINuxArgs(new MetaAILoggingParams(EnumC40066Izg.MISC, imagineEditCanvasParams.A00, str2, str3, str4, string, null, null, null, null, null), enumC39908Iwr, metaAINuxUiConfig, C0RG.A00, string, str, false, false, false, false, false);
            LG3 lg3 = new LG3(0.75f, false);
            CdsOpenScreenConfig$BottomSheetMargins cdsOpenScreenConfig$BottomSheetMargins = new CdsOpenScreenConfig$BottomSheetMargins(0, 0, 0, 0);
            LEA lea = LEA.A03;
            LFq lFq = LG4.A0b;
            AbstractC47449MiJ.A00(context, AbstractC44828L7k.A03(null, CdsBottomSheetDimmingBehaviour.Default.A00, LG4.A0Y, cdsOpenScreenConfig$BottomSheetMargins, LG4.A0a, lFq, lg3), metaAINuxArgs, anonymousClass473, C43753Kkb.A00(hxq, metaAINuxArgs, 46));
        }
        return C0Es.A00;
    }
}
