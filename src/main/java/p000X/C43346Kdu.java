package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelKt;
import com.facebook.dsp.core.ColorData;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsOpenScreenConfig$BottomSheetMargins;
import com.meta.metaai.imagine.cameraroll.model.CanvasCameraRollParams;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.feedback.model.FeedbackBadResultParams;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import com.meta.metaai.shared.feedback.model.FeedbackMedia;
import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import com.meta.wearable.warp.core.api.transport.acdc.Device;
import com.meta.wearable.warp.core.api.transport.acdc.Transport;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kdu */
/* loaded from: classes8.dex */
public final class C43346Kdu extends C0L1 implements Function2 {

    /* renamed from: $t */
    public final int f2536$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C43346Kdu(Object obj, int i) {
        Class cls;
        String str;
        int i2;
        int i3;
        String str2;
        this.f2536$t = i;
        switch (i) {
            case 0:
                cls = C39570IrK.class;
                str = "onMediaSelected$fbandroid_java_com_meta_metaai_imagine_creation_impl_fragment_fragment(Ljava/util/List;Lkotlinx/collections/immutable/PersistentMap;)V";
                i2 = 0;
                i3 = 2;
                str2 = "onMediaSelected";
                break;
            case 1:
                cls = C39624IsE.class;
                str = "openCameraRollClicked(Lcom/meta/foa/hostapp/mediapicker/MediaPickerType;Lcom/meta/metaai/imagine/canvas/model/CanvasIcebreakersNavigationState;)V";
                i2 = 0;
                i3 = 2;
                str2 = "openCameraRollClicked";
                break;
            case 2:
                cls = C39570IrK.class;
                str = "onImageSaved(ZLjava/lang/String;)V";
                i2 = 0;
                i3 = 2;
                str2 = "onImageSaved";
                break;
            case 3:
                cls = C39644IsY.class;
                str = "onImageSaved(ZLjava/lang/String;)V";
                i2 = 0;
                i3 = 2;
                str2 = "onImageSaved";
                break;
            case 4:
                cls = C39644IsY.class;
                str = "navToResults$fbandroid_java_com_meta_metaai_imagine_creation_impl_fragment_fragment(Ljava/lang/String;Lcom/meta/metaai/imagine/service/model/ImagineGeneratedMedia;)V";
                i2 = 0;
                i3 = 2;
                str2 = "navToResults";
                break;
            case 5:
                cls = C39625IsF.class;
                str = "openCameraRollClicked(Lcom/meta/foa/hostapp/mediapicker/MediaPickerType;Lcom/meta/metaai/imagine/canvas/model/InspirationNavigationDestination;)V";
                i2 = 0;
                i3 = 2;
                str2 = "openCameraRollClicked";
                break;
            case 6:
                cls = C39656Isk.class;
                str = "showSavedToast(ZLjava/lang/String;)V";
                i2 = 0;
                i3 = 2;
                str2 = "showSavedToast";
                break;
            case 7:
                cls = C37447Hqo.class;
                str = "onImageClicked(Lcom/meta/metaai/imagine/service/model/ImagineGeneratedMedia;I)V";
                i2 = 0;
                i3 = 2;
                str2 = "onImageClicked";
                break;
            case 8:
                cls = C37447Hqo.class;
                str = "onGeneratedMediaVisible(Lcom/meta/metaai/imagine/service/model/ImagineGeneratedMedia;I)V";
                i2 = 0;
                i3 = 2;
                str2 = "onGeneratedMediaVisible";
                break;
            case 9:
                cls = C39571IrL.class;
                str = "onCurrentMediaUpdated$fbandroid_java_com_meta_metaai_imagine_edit_fragment_fragment(Lcom/meta/metaai/imagine/service/model/ImagineGeneratedMedia;Z)V";
                i2 = 0;
                i3 = 2;
                str2 = "onCurrentMediaUpdated";
                break;
            case 10:
                cls = C39571IrL.class;
                str = "navToNegativeFeedback$fbandroid_java_com_meta_metaai_imagine_edit_fragment_fragment(Lcom/meta/metaai/imagine/service/model/ImagineGeneratedMedia;F)V";
                i2 = 0;
                i3 = 2;
                str2 = "navToNegativeFeedback";
                break;
            case 11:
                cls = C39571IrL.class;
                str = "onImageSaved(ZLjava/lang/String;)V";
                i2 = 0;
                i3 = 2;
                str2 = "onImageSaved";
                break;
            case 12:
                cls = C39647Isb.class;
                str = "onImageSaved(ZLjava/lang/String;)V";
                i2 = 0;
                i3 = 2;
                str2 = "onImageSaved";
                break;
            case 13:
                cls = C39647Isb.class;
                str = "navToNegativeFeedback$fbandroid_java_com_meta_metaai_imagine_edit_fragment_fragment(Lcom/meta/metaai/imagine/service/model/ImagineGeneratedMedia;F)V";
                i2 = 0;
                i3 = 2;
                str2 = "navToNegativeFeedback";
                break;
            case 14:
                cls = C37446Hqn.class;
                str = "onNegativeFeedbackOptionClicked(Lcom/meta/metaai/shared/feedback/model/FeedbackSource;Lcom/meta/metaai/shared/feedback/model/FeedbackSuggestionPreviewState;)V";
                i2 = 0;
                i3 = 2;
                str2 = "onNegativeFeedbackOptionClicked";
                break;
            case 15:
                cls = ImagineVideoViewModel.class;
                str = "onTrimStartUpdated(FZ)V";
                i2 = 0;
                i3 = 2;
                str2 = "onTrimStartUpdated";
                break;
            case 16:
                cls = ImagineVideoViewModel.class;
                str = "onTrimEndUpdated(FZ)V";
                i2 = 0;
                i3 = 2;
                str2 = "onTrimEndUpdated";
                break;
            case 17:
                cls = C39650Ise.class;
                str = "handleMenuClick(Lcom/facebook/litho/ComponentContext;Lcom/meta/metaai/shared/litho/ui/tooltip/AnchorHandle;)V";
                i2 = 0;
                i3 = 2;
                str2 = "handleMenuClick";
                break;
            case 18:
                cls = InterfaceC44629Kzn.class;
                str = "onScrollStateChanged(Landroid/view/View;I)V";
                i2 = 0;
                i3 = 2;
                str2 = "onScrollStateChanged";
                break;
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                cls = C53999QlK.class;
                str = "send(Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;)Lcom/facebook/wearable/datax/Error;";
                i2 = 0;
                i3 = 2;
                str2 = "send";
                break;
            case 24:
                cls = Device.class;
                str = "onLinkStateUpdated(Lcom/meta/wearable/acdc/sdk/api/LinkState;Lcom/meta/wearable/acdc/sdk/api/ACDCReason;)V";
                i2 = 0;
                i3 = 2;
                str2 = "onLinkStateUpdated";
                break;
            case 25:
                cls = Device.class;
                str = "onPeerBuildInfoError(Ljava/lang/String;Ljava/lang/String;)V";
                i2 = 0;
                i3 = 2;
                str2 = "onPeerBuildInfoError";
                break;
            case 26:
                cls = Transport.class;
                str = "onDeviceUpdated(Lcom/meta/wearable/acdc/sdk/api/LinkedDevice;Z)V";
                i2 = 0;
                i3 = 2;
                str2 = "onDeviceUpdated";
                break;
            case 27:
                cls = Transport.class;
                str = "onDeviceStateChanged(Lcom/meta/wearable/warp/core/intf/device/DeviceConfig;Lcom/meta/wearable/warp/core/intf/device/DeviceState;)V";
                i2 = 0;
                i3 = 2;
                str2 = "onDeviceStateChanged";
                break;
            default:
                cls = Transport.class;
                str = "onDeviceAppLinkConnectedStateChanged(Lcom/meta/wearable/warp/core/intf/device/DeviceConfig;Z)V";
                i2 = 0;
                i3 = 2;
                str2 = "onDeviceAppLinkConnectedStateChanged";
                break;
        }
        super(i3, obj, cls, str2, str, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:327:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x05b4  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        String str;
        Context contextRequireContext;
        AnonymousClass473 anonymousClass473A09;
        CanvasCameraRollParams canvasCameraRollParams;
        C36486HVd c36486HVd;
        Context context;
        String strA0t;
        EnumC39807IvE enumC39807IvE;
        FeedbackBadResultParams feedbackBadResultParams;
        Context contextRequireContext2;
        AnonymousClass473 anonymousClass473A092;
        int i;
        C39571IrL c39571IrL;
        FeedbackMedia feedbackMedia;
        Object value;
        JZY jzy;
        int iA07;
        long j;
        float f;
        Object value2;
        C42034JuE c42034JuE;
        Object value3;
        JZY jzy2;
        int iA072;
        long j2;
        float f2;
        Object value4;
        C42034JuE c42034JuE2;
        boolean z;
        EnumC39827IvY enumC39827IvY;
        EnumC39827IvY enumC39827IvY2;
        int iOrdinal;
        int iIncrementAndGet;
        StringBuilder sbA0k;
        Device device;
        int iDecrementAndGet;
        Map map;
        Device device2;
        switch (this.f2536$t) {
            case 0:
                List list = (List) obj;
                InterfaceC44807L6m interfaceC44807L6m = (InterfaceC44807L6m) obj2;
                C24750yX.A0I(list, interfaceC44807L6m);
                C39570IrK c39570IrK = (C39570IrK) this.receiver;
                Function1 function1 = c39570IrK.A04;
                if (function1 == null) {
                    str = "onResult";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayListA1R.add(AbstractC41136Jcl.A01((C40966JZv) it.next(), false));
                }
                JV2.A01(function1, new C42816KMn(arrayListA1R, interfaceC44807L6m));
                if (AbstractC36435HSq.A19(c39570IrK.A0A).A0O) {
                    c39570IrK.A09();
                }
                c39570IrK.A0H(null);
                return C0Es.A00;
            case 1:
                EnumC39780Iun enumC39780Iun = (EnumC39780Iun) obj;
                Fragment fragment = (Fragment) AbstractC22356AkH.A0o(enumC39780Iun, this);
                C39646Isa c39646IsaA00 = AbstractC40489JGi.A00(fragment);
                C43345Kdp c43345KdpA1L = AbstractC36435HSq.A1L(fragment, 8);
                contextRequireContext = c39646IsaA00.requireContext();
                anonymousClass473A09 = c39646IsaA00.A09();
                canvasCameraRollParams = new CanvasCameraRollParams();
                canvasCameraRollParams.A00 = 1;
                canvasCameraRollParams.A01 = enumC39780Iun;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c36486HVd = new C36486HVd(8, c43345KdpA1L, obj2, c39646IsaA00);
                ColorData colorDataA00 = AbstractC40517JHk.A00(contextRequireContext, EnumC40033Iyx.A1i);
                LES les = new LES(null, false, false);
                LFq lFq = LFq.A05;
                CdsOpenScreenConfig$BottomSheetMargins cdsOpenScreenConfig$BottomSheetMargins = new CdsOpenScreenConfig$BottomSheetMargins(0, 0, 0, 0);
                LEA lea = LEA.A03;
                AbstractC47449MiJ.A00(contextRequireContext, AbstractC44828L7k.A03(colorDataA00, CdsBottomSheetDimmingBehaviour.Default.A00, LG4.A0Y, cdsOpenScreenConfig$BottomSheetMargins, LG4.A0a, lFq, les), canvasCameraRollParams, anonymousClass473A09, C43751KkZ.A00(c36486HVd, canvasCameraRollParams, 30));
                return C0Es.A00;
            case 2:
                boolean zA1U = AnonymousClass001.A1U(obj);
                C39570IrK c39570IrK2 = (C39570IrK) this.receiver;
                C39570IrK.A02(c39570IrK2, C43991Kom.A01(c39570IrK2.requireContext(), zA1U ? 34 : 35));
                return C0Es.A00;
            case 3:
                boolean zA1U2 = AnonymousClass001.A1U(obj);
                C39644IsY c39644IsY = (C39644IsY) this.receiver;
                View view = c39644IsY.mView;
                if (view != null && (context = view.getContext()) != null) {
                    C39644IsY.A02(c39644IsY, C43991Kom.A01(context, zA1U2 ? 38 : 39));
                }
                return C0Es.A00;
            case 4:
                String str2 = (String) obj;
                C39644IsY c39644IsY2 = (C39644IsY) AbstractC22356AkH.A0o(str2, this);
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putString("prompt", str2);
                bundleA0G.putParcelable("passthrough_image", AbstractC08260Ek.A00((ImagineGeneratedMedia) obj2));
                AbstractC36439HSu.A16(bundleA0G, AbstractC22360AkL.A0H(c39644IsY2), C39622IsC.class);
                return C0Es.A00;
            case 5:
                EnumC39780Iun enumC39780Iun2 = (EnumC39780Iun) obj;
                Fragment fragment2 = (Fragment) AbstractC22356AkH.A0o(enumC39780Iun2, this);
                C39645IsZ c39645IsZA00 = AbstractC40491JGk.A00(fragment2);
                C43345Kdp c43345KdpA1L2 = AbstractC36435HSq.A1L(fragment2, 20);
                contextRequireContext = c39645IsZA00.requireContext();
                anonymousClass473A09 = c39645IsZA00.A09();
                canvasCameraRollParams = new CanvasCameraRollParams();
                canvasCameraRollParams.A00 = 1;
                canvasCameraRollParams.A01 = enumC39780Iun2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c36486HVd = new C36486HVd(10, c43345KdpA1L2, obj2, c39645IsZA00);
                ColorData colorDataA002 = AbstractC40517JHk.A00(contextRequireContext, EnumC40033Iyx.A1i);
                LES les2 = new LES(null, false, false);
                LFq lFq2 = LFq.A05;
                CdsOpenScreenConfig$BottomSheetMargins cdsOpenScreenConfig$BottomSheetMargins2 = new CdsOpenScreenConfig$BottomSheetMargins(0, 0, 0, 0);
                LEA lea2 = LEA.A03;
                AbstractC47449MiJ.A00(contextRequireContext, AbstractC44828L7k.A03(colorDataA002, CdsBottomSheetDimmingBehaviour.Default.A00, LG4.A0Y, cdsOpenScreenConfig$BottomSheetMargins2, LG4.A0a, lFq2, les2), canvasCameraRollParams, anonymousClass473A09, C43751KkZ.A00(c36486HVd, canvasCameraRollParams, 30));
                return C0Es.A00;
            case 6:
                boolean zA1U3 = AnonymousClass001.A1U(obj);
                C39656Isk c39656Isk = (C39656Isk) this.receiver;
                Context context2 = ((AbstractC41978Jt9) c39656Isk).A00;
                if (zA1U3) {
                    strA0t = C18N.A0t(context2, 2132026512);
                    enumC39807IvE = EnumC39807IvE.A05;
                } else {
                    strA0t = C18N.A0t(context2, 2132026510);
                    enumC39807IvE = EnumC39807IvE.A02;
                }
                C39656Isk.A00(enumC39807IvE, c39656Isk, strA0t);
                return C0Es.A00;
            case 7:
                ImagineGeneratedMedia imagineGeneratedMedia = (ImagineGeneratedMedia) obj;
                int iA01 = AnonymousClass001.A01(obj2);
                C24750yX.A0G(imagineGeneratedMedia, 0);
                C37447Hqo c37447Hqo = (C37447Hqo) this.receiver;
                ImagineCreateParams imagineCreateParams = c37447Hqo.A07;
                if (imagineCreateParams.A0Z || !AbstractC22353AkE.A1Z(imagineGeneratedMedia.A08)) {
                    if (AbstractC41824JoH.A02(c37447Hqo.A01, imagineCreateParams)) {
                        boolean z2 = imagineGeneratedMedia.A01 == EnumC40013Iyc.A04;
                        C41805Jnw c41805Jnw = c37447Hqo.A02;
                        boolean z3 = imagineGeneratedMedia.A0L;
                        String str3 = imagineGeneratedMedia.A0C;
                        c41805Jnw.A08("suggested", str3, iA01, z2, z3);
                        c41805Jnw.A0D("suggested", imagineGeneratedMedia.A0A, str3, imagineGeneratedMedia.A0D, imagineGeneratedMedia.A08, z2, false);
                    }
                    return C0Es.A00;
                }
                c37447Hqo.A0H.invoke(imagineGeneratedMedia);
                return C0Es.A00;
            case 8:
                ImagineGeneratedMedia imagineGeneratedMedia2 = (ImagineGeneratedMedia) obj;
                int iA06 = AbstractC22360AkL.A06(obj2, imagineGeneratedMedia2);
                C37447Hqo c37447Hqo2 = (C37447Hqo) this.receiver;
                C41854JqZ.A00(c37447Hqo2.A03, "topical_result_tile_visible");
                C42000JtW c42000JtW = c37447Hqo2.A04;
                String str4 = imagineGeneratedMedia2.A0C;
                c42000JtW.A07(str4);
                c37447Hqo2.A02.A0B("suggested", null, imagineGeneratedMedia2.A0B, str4, imagineGeneratedMedia2.A0A, iA06, C18O.A1W(imagineGeneratedMedia2.A01, EnumC40013Iyc.A04));
                return C0Es.A00;
            case 9:
                boolean zA1U4 = AnonymousClass001.A1U(obj2);
                C39571IrL c39571IrL2 = (C39571IrL) this.receiver;
                c39571IrL2.A01 = (ImagineGeneratedMedia) obj;
                c39571IrL2.A07 = zA1U4;
                return C0Es.A00;
            case 10:
                ImagineGeneratedMedia imagineGeneratedMedia3 = (ImagineGeneratedMedia) obj;
                float fA00 = C18N.A00(obj2);
                C24750yX.A0G(imagineGeneratedMedia3, 0);
                C39571IrL c39571IrL3 = (C39571IrL) this.receiver;
                feedbackBadResultParams = new FeedbackBadResultParams(AbstractC36439HSu.A0k(c39571IrL3.A0E).A03, imagineGeneratedMedia3, fA00, false);
                contextRequireContext2 = c39571IrL3.requireContext();
                anonymousClass473A092 = c39571IrL3.A09();
                i = 11;
                c39571IrL = c39571IrL3;
                AbstractC40498JGr.A00(contextRequireContext2, anonymousClass473A092, feedbackBadResultParams, C43758Kkg.A01(c39571IrL, i));
                return C0Es.A00;
            case 11:
                boolean zA1U5 = AnonymousClass001.A1U(obj);
                C39571IrL c39571IrL4 = (C39571IrL) this.receiver;
                C39571IrL.A03(c39571IrL4, C43990Kol.A01(c39571IrL4.requireContext(), zA1U5 ? 26 : 27));
                return C0Es.A00;
            case 12:
                boolean zA1U6 = AnonymousClass001.A1U(obj);
                C39647Isb c39647Isb = (C39647Isb) this.receiver;
                C39647Isb.A03(c39647Isb, C43990Kol.A01(c39647Isb.requireContext(), zA1U6 ? 31 : 32));
                return C0Es.A00;
            case 13:
                ImagineGeneratedMedia imagineGeneratedMedia4 = (ImagineGeneratedMedia) obj;
                float fA01 = AbstractC22360AkL.A01(obj2, imagineGeneratedMedia4);
                C39647Isb c39647Isb2 = (C39647Isb) this.receiver;
                feedbackBadResultParams = new FeedbackBadResultParams(AbstractC36435HSq.A1C(c39647Isb2.A0C).A03, imagineGeneratedMedia4, fA01, C18O.A1W(c39647Isb2.A0E(), EnumC39955Ixc.A03));
                contextRequireContext2 = c39647Isb2.requireContext();
                anonymousClass473A092 = c39647Isb2.A09();
                i = 25;
                c39571IrL = c39647Isb2;
                AbstractC40498JGr.A00(contextRequireContext2, anonymousClass473A092, feedbackBadResultParams, C43758Kkg.A01(c39571IrL, i));
                return C0Es.A00;
            case 14:
                FeedbackSuggestionPreviewState feedbackSuggestionPreviewState = (FeedbackSuggestionPreviewState) obj2;
                C37446Hqn c37446Hqn = (C37446Hqn) AbstractC22356AkH.A0o(obj, this);
                if (feedbackSuggestionPreviewState == null || (feedbackMedia = feedbackSuggestionPreviewState.A00) == null) {
                    c37446Hqn.A08.invoke();
                } else {
                    String str5 = feedbackMedia.A03;
                    String str6 = feedbackMedia.A04;
                    if (str5 != null && str6 != null) {
                        AbstractC42681u7.A02(null, null, new C43321KdO(c37446Hqn, obj, str5, str6, null, 8), ViewModelKt.getViewModelScope(c37446Hqn), 3);
                    }
                }
                return C0Es.A00;
            case 15:
                float fA002 = C18N.A00(obj);
                boolean zA1U7 = AnonymousClass001.A1U(obj2);
                ImagineVideoViewModel imagineVideoViewModel = (ImagineVideoViewModel) this.receiver;
                C37450Hqr c37450HqrA00 = ImagineVideoViewModel.A00(imagineVideoViewModel);
                c37450HqrA00.A0B = false;
                long jCeil = (long) Math.ceil(fA002 * c37450HqrA00.A02);
                c37450HqrA00.A01 = jCeil;
                long jA04 = AbstractC066207a.A04(c37450HqrA00.A00 - jCeil, 0L, c37450HqrA00.A03);
                C0WC c0wc = c37450HqrA00.A09;
                do {
                    value = c0wc.getValue();
                    jzy = (JZY) value;
                    iA07 = AbstractC36435HSq.A07(AbstractC36437HSs.A00(jA04));
                    if (zA1U7) {
                        j = c37450HqrA00.A01;
                        f = j / c37450HqrA00.A02;
                    } else {
                        j = jzy.A03;
                        f = jzy.A01;
                    }
                } while (!c0wc.AH4(value, JZY.A00(jzy.A04, f, jzy.A00, iA07, j, jzy.A05)));
                C0WC c0wc2 = imagineVideoViewModel.A0O;
                do {
                    value2 = c0wc2.getValue();
                    c42034JuE = (C42034JuE) value2;
                } while (!c0wc2.AH4(value2, C42034JuE.A00(null, null, null, c42034JuE, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, 0, -5, 2047, 0L, zA1U7 ? false : c42034JuE.A0S, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
                return C0Es.A00;
            case 16:
                float fA003 = C18N.A00(obj);
                boolean zA1U8 = AnonymousClass001.A1U(obj2);
                ImagineVideoViewModel imagineVideoViewModel2 = (ImagineVideoViewModel) this.receiver;
                C37450Hqr c37450HqrA002 = ImagineVideoViewModel.A00(imagineVideoViewModel2);
                long jFloor = (long) Math.floor(fA003 * c37450HqrA002.A02);
                c37450HqrA002.A00 = jFloor;
                long jA042 = AbstractC066207a.A04(jFloor - c37450HqrA002.A01, 0L, c37450HqrA002.A03);
                C0WC c0wc3 = c37450HqrA002.A09;
                do {
                    value3 = c0wc3.getValue();
                    jzy2 = (JZY) value3;
                    iA072 = AbstractC36435HSq.A07(AbstractC36437HSs.A00(jA042));
                    if (zA1U8) {
                        j2 = c37450HqrA002.A00;
                        f2 = j2 / c37450HqrA002.A02;
                    } else {
                        j2 = jzy2.A03;
                        f2 = jzy2.A01;
                    }
                } while (!c0wc3.AH4(value3, JZY.A00(jzy2.A04, f2, jzy2.A00, iA072, j2, jzy2.A05)));
                C0WC c0wc4 = imagineVideoViewModel2.A0O;
                do {
                    value4 = c0wc4.getValue();
                    c42034JuE2 = (C42034JuE) value4;
                } while (!c0wc4.AH4(value4, C42034JuE.A00(null, null, null, c42034JuE2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, 0, -5, 2047, 0L, zA1U8 ? false : c42034JuE2.A0S, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
                return C0Es.A00;
            case 17:
                C24750yX.A0I(obj, obj2);
                C39650Ise c39650Ise = (C39650Ise) this.receiver;
                C37463HrA c37463HrA = c39650Ise.A00;
                if (c37463HrA != null) {
                    c37463HrA.A05(C0RG.A00, null, C43764Kkm.A00(obj, obj2, c39650Ise, 28));
                    return C0Es.A00;
                }
                str = "feedbackViewModel";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 18:
                View view2 = (View) obj;
                ((InterfaceC44629Kzn) this.receiver).CS0(view2, AbstractC22360AkL.A06(obj2, view2));
                return C0Es.A00;
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            default:
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                ByteBuffer byteBuffer2 = (ByteBuffer) obj2;
                C24750yX.A0I(byteBuffer, byteBuffer2);
                return ((C53999QlK) this.receiver).A05(byteBuffer, byteBuffer2);
            case 24:
                EnumC39827IvY enumC39827IvY3 = (EnumC39827IvY) obj;
                BT8 bt8 = (BT8) obj2;
                boolean zA0Q = C24750yX.A0Q(0, enumC39827IvY3, bt8);
                Device device3 = (Device) this.receiver;
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append("Link State Updated: ");
                sbA0k2.append(enumC39827IvY3);
                sbA0k2.append(". Type: ");
                Integer num = (Integer) bt8.A01;
                sbA0k2.append(AbstractC40528JHv.A00(num));
                sbA0k2.append(" Reason: ");
                int i2 = bt8.A00;
                Device.A0A(device3, AbstractC93734aB.A1A(sbA0k2, i2));
                WarpLog.Companion companion = WarpLog.Companion;
                companion.m478d("WARP.ACDCDevice", AbstractC10760Rg.A0Z("Link State Update Message: ", bt8.A02));
                EnumC39827IvY enumC39827IvY4 = device3.A0S;
                device3.A0S = enumC39827IvY3;
                boolean z4 = enumC39827IvY4 != null && ((iOrdinal = enumC39827IvY4.ordinal()) == 4 || iOrdinal == 5);
                int iOrdinal2 = enumC39827IvY3.ordinal();
                boolean z5 = true;
                if (iOrdinal2 != 4 && iOrdinal2 != 5) {
                    z5 = false;
                }
                if (iOrdinal2 == 3 || iOrdinal2 == 0) {
                    z = true;
                    boolean zA1W = C18O.A1W(num, C0RG.A01);
                    boolean z6 = device3.A0N.get();
                    enumC39827IvY = device3.A0S;
                    enumC39827IvY2 = EnumC39827IvY.A02;
                    if (enumC39827IvY != enumC39827IvY2) {
                        Device.A0C(device3, "Connecting...");
                        EnumC39789Iuw enumC39789Iuw = device3.A01 != null ? EnumC39789Iuw.A04 : EnumC39789Iuw.A02;
                        C39707Itc c39707Itc = new C39707Itc();
                        c39707Itc.A00 = enumC39789Iuw;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        Device.A08(device3, c39707Itc);
                    } else if (device3.A0S == EnumC39827IvY.A07) {
                        Device.A08(device3, C39709Ite.A00);
                    } else if (z) {
                        Device.A08(device3, new PbY(null));
                    }
                    EnumC39827IvY enumC39827IvY5 = EnumC39827IvY.A04;
                    Device.A0G(device3, enumC39827IvY3 == enumC39827IvY5);
                    Device.A0E(device3, z5);
                    Device.A0F(device3, !z);
                    if (z4) {
                        if (z5) {
                            Function1 function12 = device3.A08;
                            if (function12 == null || AbstractC165627oS.A1Z(device3.A00, function12) == zA0Q) {
                                AbstractC42681u7.A02(null, null, new C43328KdV(device3, null, 24), device3.A0P, 3);
                            } else {
                                StringBuilder sbA0k3 = AnonymousClass001.A0k();
                                sbA0k3.append("Not starting DataX connection because it is not set to active ");
                                companion.m483i("WARP.ACDCDevice", AnonymousClass001.A0b(device3.A00.A01, sbA0k3));
                                Device.A0C(device3, "Inactive");
                            }
                        } else if (enumC39827IvY4 == enumC39827IvY5 && z5) {
                            Device.A0D(device3, "[Connection] Lost high bandwidth link but still connected", AbstractC10760Rg.A0V("ACDCResultCode: ", i2));
                        } else {
                            if (z4 && !z5 && z6) {
                                Device.A0C(device3, AbstractC10760Rg.A0h("Lost Connection: ", zA1W ? " (Regrettable)" : "", i2));
                                Device.A0D(device3, zA1W ? "[Connection][Regrettable] Lost connection" : "[Connection] Lost connection", AbstractC10760Rg.A0V("ACDCResultCode: ", i2));
                                AbstractC42681u7.A02(null, null, new C43328KdV(device3, null, 25), device3.A0P, 3);
                            } else if (enumC39827IvY4 == enumC39827IvY2 && enumC39827IvY3 == EnumC39827IvY.A03 && z6) {
                                Device.A0C(device3, AbstractC10760Rg.A0h("Link Failed: ", zA1W ? " (Regrettable)" : "", i2));
                                Device.A0D(device3, zA1W ? "[Connection][Regrettable] Connection failed" : "[Connection] Connection failed", AbstractC10760Rg.A0V("ACDCResultCode: ", i2));
                            }
                        }
                    } else if (enumC39827IvY3 == enumC39827IvY5) {
                        Integer num2 = device3.A07;
                        if (num2 != null) {
                            int iIntValue = num2.intValue();
                            Device.A0C(device3, AbstractC10760Rg.A0V("Link Ready: ", iIntValue));
                            C08Q c08q = device3.A0B;
                            if (c08q != null) {
                                c08q.invoke(Integer.valueOf(iIntValue), Boolean.valueOf(zA0Q), device3, enumC39827IvY3);
                            }
                            EnumC39789Iuw enumC39789Iuw2 = EnumC39789Iuw.A04;
                            C39706Itb c39706Itb = new C39706Itb();
                            c39706Itb.A00 = enumC39789Iuw2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            Device.A08(device3, c39706Itb);
                        }
                    }
                } else {
                    z = false;
                    if (iOrdinal2 == zA0Q) {
                    }
                    boolean zA1W2 = C18O.A1W(num, C0RG.A01);
                    boolean z62 = device3.A0N.get();
                    enumC39827IvY = device3.A0S;
                    enumC39827IvY2 = EnumC39827IvY.A02;
                    if (enumC39827IvY != enumC39827IvY2) {
                    }
                    EnumC39827IvY enumC39827IvY52 = EnumC39827IvY.A04;
                    Device.A0G(device3, enumC39827IvY3 == enumC39827IvY52);
                    Device.A0E(device3, z5);
                    Device.A0F(device3, !z);
                    if (z4) {
                    }
                }
                return C0Es.A00;
            case 25:
                String str7 = (String) obj;
                Device.A0D((Device) AbstractC22356AkH.A0o(str7, this), str7, (String) obj2);
                return C0Es.A00;
            case 26:
                InterfaceC44566Kym interfaceC44566Kym = (InterfaceC44566Kym) obj;
                boolean zA1U9 = AnonymousClass001.A1U(obj2);
                C24750yX.A0G(interfaceC44566Kym, 0);
                Transport transport = (Transport) this.receiver;
                WarpLog.Companion companion2 = WarpLog.Companion;
                StringBuilder sbA0k4 = AnonymousClass001.A0k();
                sbA0k4.append("Device updated: ");
                sbA0k4.append(interfaceC44566Kym);
                sbA0k4.append(", isValid: ");
                sbA0k4.append(zA1U9);
                companion2.m478d("WARP.ACDCTransport", sbA0k4.toString());
                IFF iffB02 = interfaceC44566Kym.B02();
                int i3 = iffB02.A00;
                EnumEntries enumEntries = EnumC39954Ixb.A00;
                EnumC39954Ixb enumC39954IxbA00 = JI2.A00(i3);
                if (enumC39954IxbA00 != null) {
                    IF0 if0 = transport.A05;
                    if (if0.A04.contains(enumC39954IxbA00)) {
                        UUID uuid = (UUID) iffB02.A02;
                        if (zA1U9) {
                            if (if0.A07) {
                                Set set = transport.A09;
                                synchronized (set) {
                                    set.add(enumC39954IxbA00);
                                }
                            }
                            Transport.A06(transport, AnonymousClass001.A0Z(uuid, "Device paired: ", AnonymousClass001.A0k()));
                            map = transport.A07;
                            synchronized (map) {
                                if (map.containsKey(uuid)) {
                                    Transport.A06(transport, AnonymousClass001.A0Z(uuid, "Device already exists: ", AnonymousClass001.A0k()));
                                } else {
                                    C46119Lqo c46119Lqo = new C46119Lqo(enumC39954IxbA00, uuid);
                                    Transport.A04(c46119Lqo, transport, C39708Itd.A00);
                                    InterfaceC44618Kzc interfaceC44618Kzc = if0.A02;
                                    if (interfaceC44618Kzc != null) {
                                        interfaceC44618Kzc.C0O(c46119Lqo, C24750yX.A03((UUID) c46119Lqo.A01), c46119Lqo.A05);
                                    }
                                    InterfaceC44402Kw5 interfaceC44402Kw5 = transport.A00;
                                    if (interfaceC44402Kw5 == null) {
                                        C24750yX.A0O("inQueue");
                                        throw C0RU.createAndThrow();
                                    }
                                    device2 = new Device(c46119Lqo, interfaceC44566Kym, if0, interfaceC44402Kw5);
                                    device2.A0B = new C43358Ke6(transport, 2);
                                    device2.A0A = new C43346Kdu(transport, 27);
                                    device2.A09 = new C43346Kdu(transport, 28);
                                    device2.A08 = AbstractC36435HSq.A1L(transport, 92);
                                    map.put(uuid, device2);
                                }
                            }
                            C36564HYr.A00(device2, transport, transport.A0G, 49);
                            iDecrementAndGet = transport.A0C.incrementAndGet();
                        } else {
                            Transport.A06(transport, AnonymousClass001.A0Z(uuid, "Device removed: ", AnonymousClass001.A0k()));
                            Map map2 = transport.A07;
                            synchronized (map2) {
                                device = (Device) map2.remove(uuid);
                            }
                            if (device != null) {
                                AbstractC42681u7.A02(null, null, new C36551HYe(device, transport, null, 0), transport.A0G, 3);
                            }
                            iDecrementAndGet = transport.A0C.decrementAndGet();
                        }
                        sbA0k = AnonymousClass001.A0k();
                        sbA0k.append(iDecrementAndGet);
                        sbA0k.append(" devices, ");
                        iIncrementAndGet = transport.A0D.get();
                    } else {
                        AtomicInteger atomicInteger = transport.A0D;
                        iIncrementAndGet = zA1U9 ? atomicInteger.incrementAndGet() : atomicInteger.decrementAndGet();
                        sbA0k = AnonymousClass001.A0k();
                        sbA0k.append(transport.A0C.get());
                        sbA0k.append(" devices, ");
                    }
                    sbA0k.append(iIncrementAndGet);
                    Transport.A05(transport, AnonymousClass001.A0e(" skipped", sbA0k));
                }
                return C0Es.A00;
            case 27:
                C46119Lqo c46119Lqo2 = (C46119Lqo) obj;
                J1K j1k = (J1K) obj2;
                C24750yX.A0I(c46119Lqo2, j1k);
                Transport.A04(c46119Lqo2, (Transport) this.receiver, j1k);
                return C0Es.A00;
            case 28:
                C46119Lqo c46119Lqo3 = (C46119Lqo) obj;
                boolean zA1a = AbstractC22360AkL.A1a(obj2, c46119Lqo3);
                map = ((Transport) this.receiver).A06;
                synchronized (map) {
                    UUID uuid2 = (UUID) c46119Lqo3.A01;
                    EnumC39788Iuv enumC39788Iuv = ((EnumC39954Ixb) c46119Lqo3.A00).category;
                    if (zA1a) {
                        if (!map.containsKey(enumC39788Iuv)) {
                            WarpLog.Companion companion3 = WarpLog.Companion;
                            StringBuilder sbA0k5 = AnonymousClass001.A0k();
                            sbA0k5.append("Setting active device for ");
                            sbA0k5.append(enumC39788Iuv);
                            companion3.m478d("WARP.ACDCTransport", AnonymousClass001.A0Z(uuid2, " to ", sbA0k5));
                            map.put(enumC39788Iuv, uuid2);
                        }
                    } else if (C24750yX.areEqual(map.get(enumC39788Iuv), uuid2)) {
                        map.remove(enumC39788Iuv);
                    }
                    return C0Es.A00;
                }
        }
    }
}
