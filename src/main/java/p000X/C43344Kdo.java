package p000X;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.PromptParams;
import com.meta.metaai.imagine.video.data.ImagineVideoRepository;
import com.meta.metaai.imagine.video.model.ImagineVideoParams;
import com.meta.metaai.imagine.video.model.ImagineVideoResponse;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import com.meta.metaai.shared.nux.model.MetaAINuxArgs;
import com.meta.metaai.writewithai.creation.impl.viewmodel.WriteWithAICreationViewModel;
import com.meta.wearable.warp.core.api.transport.acdc.Device;
import java.io.File;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kdo */
/* loaded from: classes8.dex */
public final class C43344Kdo extends C0L1 implements Function0 {

    /* renamed from: $t */
    public final int f2534$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C43344Kdo(Object obj, int i) {
        Class cls;
        String str;
        int i2;
        String str2;
        this.f2534$t = i;
        switch (i) {
            case 0:
                cls = InterfaceC30154EAo.class;
                str = "onSeeAllClick()V";
                i2 = 0;
                str2 = "onSeeAllClick";
                break;
            case 1:
                cls = InterfaceC30164EAy.class;
                str = "onSeeAllClick()V";
                i2 = 0;
                str2 = "onSeeAllClick";
                break;
            case 2:
                cls = C41998JtT.class;
                str = "onQpBannerDismissed()V";
                i2 = 0;
                str2 = "onQpBannerDismissed";
                break;
            case 3:
                cls = CanvasCreationViewModel.class;
                str = "onRetryClicked()V";
                i2 = 0;
                str2 = "onRetryClicked";
                break;
            case 4:
                cls = C39570IrK.class;
                str = "onPositiveFeedback$fbandroid_java_com_meta_metaai_imagine_creation_impl_fragment_fragment()V";
                i2 = 0;
                str2 = "onPositiveFeedback";
                break;
            case 5:
            case 8:
                cls = C39644IsY.class;
                str = "navToNullState$fbandroid_java_com_meta_metaai_imagine_creation_impl_fragment_fragment()V";
                i2 = 0;
                str2 = "navToNullState";
                break;
            case 6:
            case 7:
                cls = C39644IsY.class;
                str = "showPositiveFeedbackSnackbar$fbandroid_java_com_meta_metaai_imagine_creation_impl_fragment_fragment()V";
                i2 = 0;
                str2 = "showPositiveFeedbackSnackbar";
                break;
            case 9:
                cls = C37456Hr1.class;
                str = "onPromptBarLostFocus()V";
                i2 = 0;
                str2 = "onPromptBarLostFocus";
                break;
            case 10:
                cls = C37447Hqo.class;
                str = "onLongPressTooltipDismissed()V";
                i2 = 0;
                str2 = "onLongPressTooltipDismissed";
                break;
            case 11:
                cls = C37447Hqo.class;
                str = "onListScrolled()V";
                i2 = 0;
                str2 = "onListScrolled";
                break;
            case 12:
                cls = C37447Hqo.class;
                str = "onPromptBarFocused()V";
                i2 = 0;
                str2 = "onPromptBarFocused";
                break;
            case 13:
                cls = C39571IrL.class;
                str = "onPositiveFeedback$fbandroid_java_com_meta_metaai_imagine_edit_fragment_fragment()V";
                i2 = 0;
                str2 = "onPositiveFeedback";
                break;
            case 14:
                cls = C39571IrL.class;
                str = "onActionButtonClickHandled$fbandroid_java_com_meta_metaai_imagine_edit_fragment_fragment()V";
                i2 = 0;
                str2 = "onActionButtonClickHandled";
                break;
            case 15:
                cls = C39631IsL.class;
                str = "launchNativeMediaPicker()V";
                i2 = 0;
                str2 = "launchNativeMediaPicker";
                break;
            case 16:
                cls = C39647Isb.class;
                str = "onPositiveFeedback$fbandroid_java_com_meta_metaai_imagine_edit_fragment_fragment()V";
                i2 = 0;
                str2 = "onPositiveFeedback";
                break;
            case 17:
                cls = C39568IrI.class;
                str = "onFeedbackSubmitted$fbandroid_java_com_meta_metaai_imagine_feedback_fragment_fragment()V";
                i2 = 0;
                str2 = "onFeedbackSubmitted";
                break;
            case 18:
                cls = C39568IrI.class;
                str = "onFeedbackSkipped$fbandroid_java_com_meta_metaai_imagine_feedback_fragment_fragment()V";
                i2 = 0;
                str2 = "onFeedbackSkipped";
                break;
            case 19:
                cls = C37446Hqn.class;
                str = "onLearnMoreUrlClicked()V";
                i2 = 0;
                str2 = "onLearnMoreUrlClicked";
                break;
            case 20:
                cls = ImagineVideoViewModel.class;
                str = "onUpgradeFinish()V";
                i2 = 0;
                str2 = "onUpgradeFinish";
                break;
            case 21:
                cls = C39632IsM.class;
                str = "close()V";
                i2 = 0;
                str2 = "close";
                break;
            case 22:
                cls = C39632IsM.class;
                str = "openPremiumUpgradeBottomSheet()V";
                i2 = 0;
                str2 = "openPremiumUpgradeBottomSheet";
                break;
            case 23:
                cls = ImagineVideoViewModel.class;
                str = "onAudioToggled()V";
                i2 = 0;
                str2 = "onAudioToggled";
                break;
            case 24:
                cls = ImagineVideoViewModel.class;
                str = "onUndoClicked()V";
                i2 = 0;
                str2 = "onUndoClicked";
                break;
            case 25:
                cls = ImagineVideoViewModel.class;
                str = "onRedoClicked()V";
                i2 = 0;
                str2 = "onRedoClicked";
                break;
            case 26:
                cls = ImagineVideoViewModel.class;
                str = "onRegenerateClicked()V";
                i2 = 0;
                str2 = "onRegenerateClicked";
                break;
            case 27:
                cls = ImagineVideoViewModel.class;
                str = "onDescribeTileClicked()V";
                i2 = 0;
                str2 = "onDescribeTileClicked";
                break;
            case 28:
                cls = ImagineVideoViewModel.class;
                str = "onPlayPauseToggled()V";
                i2 = 0;
                str2 = "onPlayPauseToggled";
                break;
            case 29:
                cls = ImagineVideoViewModel.class;
                str = "fetchPresets()V";
                i2 = 0;
                str2 = "fetchPresets";
                break;
            case 30:
                cls = ImagineVideoViewModel.class;
                str = "trimVideo()V";
                i2 = 0;
                str2 = "trimVideo";
                break;
            case 31:
                cls = AbstractC41978Jt9.class;
                str = "onBottomSheetCreated()V";
                i2 = 0;
                str2 = "onBottomSheetCreated";
                break;
            case 32:
                cls = C42895KPv.class;
                str = "onMwaBinderDeath()V";
                i2 = 0;
                str2 = "onMwaBinderDeath";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                cls = Device.class;
                str = "onServiceLauncherReady()V";
                i2 = 0;
                str2 = "onServiceLauncherReady";
                break;
            default:
                cls = Device.class;
                str = "onConnectionClosed()V";
                i2 = 0;
                str2 = "onConnectionClosed";
                break;
        }
        super(i2, obj, cls, str2, str, i2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:346:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x0273 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:492:0x0303 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        C42023Ju0 c42023Ju0;
        EnumC40067Izh enumC40067Izh;
        String str;
        Object value;
        Object value2;
        List list;
        ImagineVideoResponse imagineVideoResponse;
        ImagineVideoResponse.Success success;
        String str2;
        C0WC c0wc;
        Object value3;
        C42034JuE c42034JuE;
        String str3;
        boolean zA1W;
        ImagineVideoResponse imagineVideoResponse2;
        ImagineVideoResponse.Success success2;
        String string;
        Uri uriFromFile;
        String string2;
        C0WC c0wc2;
        Object value4;
        C42034JuE c42034JuE2;
        boolean zA1S;
        boolean zA1T;
        boolean z;
        String str4;
        ImagineVideoParams.StartingAsset.UserImage userImage;
        Uri uri;
        Object value5;
        Object value6;
        C40337JAg c40337JAg;
        Context context;
        switch (this.f2534$t) {
            case 0:
                ((InterfaceC30154EAo) this.receiver).CSZ();
                return C0Es.A00;
            case 1:
                ((InterfaceC30164EAy) this.receiver).CSZ();
                return C0Es.A00;
            case 2:
                ((C41998JtT) this.receiver).A08.setValue(null);
                return C0Es.A00;
            case 3:
                CanvasCreationViewModel canvasCreationViewModel = (CanvasCreationViewModel) this.receiver;
                canvasCreationViewModel.A06(((C40963JZs) canvasCreationViewModel.A0L.getValue()).A03);
                return C0Es.A00;
            case 4:
                C39570IrK c39570IrK = (C39570IrK) this.receiver;
                C39570IrK.A02(c39570IrK, C43991Kom.A01(c39570IrK, 37));
                return C0Es.A00;
            case 5:
            case 8:
            default:
                AbstractC36439HSu.A16(null, AbstractC22360AkL.A0H((C39644IsY) this.receiver), C39616Is6.class);
                return C0Es.A00;
            case 6:
            case 7:
                C39644IsY c39644IsY = (C39644IsY) this.receiver;
                View view = c39644IsY.mView;
                if (view != null && (context = view.getContext()) != null) {
                    C39644IsY.A02(c39644IsY, C43991Kom.A01(context, 40));
                }
                return C0Es.A00;
            case 9:
                return C0Es.A00;
            case 10:
                C37447Hqo c37447Hqo = (C37447Hqo) this.receiver;
                C41854JqZ.A00(c37447Hqo.A03, "topical_result_tool_tip_dismissed");
                c37447Hqo.A09.A00.getSharedPreferences("MetaAINuxImpressionCache", 0).edit().putBoolean("topical_results_long_press_tooltip", true).commit();
                C0WC c0wc3 = c37447Hqo.A0J;
                do {
                    value6 = c0wc3.getValue();
                    C40337JAg c40337JAg2 = (C40337JAg) value6;
                    String str5 = c40337JAg2.A03;
                    String str6 = c40337JAg2.A02;
                    List list2 = c40337JAg2.A04;
                    ImageAspectRatio imageAspectRatio = c40337JAg2.A00;
                    String str7 = c40337JAg2.A01;
                    boolean z2 = c40337JAg2.A05;
                    C24750yX.A0G(str5, 0);
                    AbstractC22363AkO.A1U(str6, list2, imageAspectRatio, str7);
                    c40337JAg = new C40337JAg();
                    c40337JAg.A03 = str5;
                    c40337JAg.A02 = str6;
                    c40337JAg.A04 = list2;
                    c40337JAg.A00 = imageAspectRatio;
                    c40337JAg.A01 = str7;
                    c40337JAg.A05 = z2;
                    c40337JAg.A06 = false;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                } while (!c0wc3.AH4(value6, c40337JAg));
                return C0Es.A00;
            case 11:
                C37447Hqo c37447Hqo2 = (C37447Hqo) this.receiver;
                C41854JqZ.A00(c37447Hqo2.A03, "topical_result_list_scrolled");
                c37447Hqo2.A02.A07(EnumC40060Iza.TOPICAL_RESULT, false);
                return C0Es.A00;
            case 12:
                C37447Hqo c37447Hqo3 = (C37447Hqo) this.receiver;
                if (C42031JuB.A05(c37447Hqo3.A01)) {
                    c37447Hqo3.A0A.invoke();
                }
                return C0Es.A00;
            case 13:
                C39571IrL c39571IrL = (C39571IrL) this.receiver;
                C39571IrL.A03(c39571IrL, C43990Kol.A01(c39571IrL, 29));
                return C0Es.A00;
            case 14:
                C39571IrL c39571IrL2 = (C39571IrL) this.receiver;
                C39571IrL.A02(c39571IrL2, null);
                if (AbstractC36439HSu.A0k(c39571IrL2.A0E).A0F) {
                    c39571IrL2.A09();
                }
                if (c39571IrL2.isAdded()) {
                    c39571IrL2.A0H(null);
                }
                return C0Es.A00;
            case 15:
                Fragment fragment = (Fragment) this.receiver;
                Integer num = C0RG.A00;
                C43990Kol c43990KolA01 = C43990Kol.A01(fragment, 25);
                C24750yX.A0H(fragment, 1, num);
                if (fragment.isAdded()) {
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putInt("max_selection_count", 1);
                    LLF llf = new LLF();
                    llf.setArguments(bundleA0G);
                    C0A7 c0a7A0L = AbstractC22358AkJ.A0L(fragment);
                    c0a7A0L.A0R(llf, "foa_common_media_picker_fragment");
                    c0a7A0L.A08();
                    llf.A00(c43990KolA01);
                }
                return C0Es.A00;
            case 16:
                C39647Isb c39647Isb = (C39647Isb) this.receiver;
                C39647Isb.A03(c39647Isb, C43990Kol.A01(c39647Isb, 34));
                return C0Es.A00;
            case 17:
                C39568IrI c39568IrI = (C39568IrI) this.receiver;
                Function0 function0 = c39568IrI.A00;
                if (function0 != null) {
                    function0.invoke();
                    c39568IrI.A0H(null);
                    return C0Es.A00;
                }
                str = "onNegativeFeedbackSubmitted";
                break;
            case 18:
                ((AbstractC39424Ioo) this.receiver).A0H(null);
                return C0Es.A00;
            case 19:
                C37446Hqn c37446Hqn = (C37446Hqn) this.receiver;
                InterfaceC22272Ais.A00.A00(AbstractC22353AkE.A08(c37446Hqn.A00), c37446Hqn.A01, C0RG.A01, C0RG.A0C, "https://www.facebook.com/privacy/guide/generative-ai/");
                return C0Es.A00;
            case 20:
                ImagineVideoRepository.A00();
                return C0Es.A00;
            case 21:
                C39632IsM.A01((C39632IsM) this.receiver);
                return C0Es.A00;
            case 22:
                C39632IsM c39632IsM = (C39632IsM) this.receiver;
                C05A.A0D(AbstractC22356AkH.A1b("should_skip_transition", "true", C18N.A17(AbstractC44809L6o.A00(138), "nme_gai")));
                C39632IsM.A02(c39632IsM);
                return C0Es.A00;
            case 23:
                ImagineVideoViewModel imagineVideoViewModel = (ImagineVideoViewModel) this.receiver;
                C0WC c0wc4 = imagineVideoViewModel.A0O;
                do {
                    value5 = c0wc4.getValue();
                } while (!c0wc4.AH4(value5, C42034JuE.A00(null, null, null, (C42034JuE) value5, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, 0, Integer.MAX_VALUE, 2047, 0L, false, false, false, false, false, false, false, false, !r6.A0U, false, false, false, false, false, false, false)));
                C41786JnX c41786JnX = imagineVideoViewModel.A0D;
                Integer num2 = C0RG.A04;
                ImagineVideoParams imagineVideoParams = imagineVideoViewModel.A0G;
                c41786JnX.A03(num2, imagineVideoParams.A08, ((C42034JuE) c0wc4.getValue()).A0U ? "mute" : "unmute", imagineVideoParams.A01.name(), ImagineVideoViewModel.A02(imagineVideoViewModel, null));
                return C0Es.A00;
            case 24:
                ImagineVideoViewModel imagineVideoViewModel2 = (ImagineVideoViewModel) this.receiver;
                JWO jwo = imagineVideoViewModel2.A0F;
                synchronized (jwo) {
                    int i = jwo.A00;
                    if (i <= 1) {
                        jwo.A00 = 0;
                        imagineVideoResponse2 = null;
                    } else {
                        int i2 = i - 1;
                        jwo.A00 = i2;
                        imagineVideoResponse2 = (ImagineVideoResponse) jwo.A01.get(i2 - 1);
                    }
                }
                if (imagineVideoResponse2 instanceof ImagineVideoResponse.Success) {
                    success2 = (ImagineVideoResponse.Success) imagineVideoResponse2;
                    if (success2 == null || (string = success2.A00.A04) == null) {
                    }
                    ImagineVideoParams imagineVideoParams2 = imagineVideoViewModel2.A0G;
                    ImagineVideoParams.StartingAsset startingAsset = imagineVideoParams2.A02;
                    string2 = ((startingAsset instanceof ImagineVideoParams.StartingAsset.UserImage) || (userImage = (ImagineVideoParams.StartingAsset.UserImage) startingAsset) == null || (uri = userImage.A00) == null) ? null : uri.toString();
                    c0wc2 = imagineVideoViewModel2.A0O;
                    do {
                        value4 = c0wc2.getValue();
                        c42034JuE2 = (C42034JuE) value4;
                        zA1S = AnonymousClass001.A1S(success2);
                        synchronized (jwo) {
                            zA1T = C18O.A1T(jwo.A00);
                        }
                        if (success2 != null) {
                            z = true;
                            str4 = success2.A00.A05;
                        } else {
                            z = false;
                            str4 = null;
                        }
                    } while (!c0wc2.AH4(value4, C42034JuE.A00(null, null, null, c42034JuE2, null, null, null, null, null, null, null, str4, string, null, string2, null, null, null, 0.0f, 0.0f, 0, 1073741820, 1892, 0L, false, false, false, false, false, false, false, zA1S, true, zA1T, true, false, true, z, false, false)));
                    imagineVideoViewModel2.A0D.A03(C0RG.A03, imagineVideoParams2.A08, "Undo", imagineVideoParams2.A01.name(), ImagineVideoViewModel.A02(imagineVideoViewModel2, null));
                    return C0Es.A00;
                }
                success2 = null;
                File file = imagineVideoViewModel2.A02;
                string = (file == null || (uriFromFile = Uri.fromFile(file)) == null) ? null : uriFromFile.toString();
                ImagineVideoParams imagineVideoParams22 = imagineVideoViewModel2.A0G;
                ImagineVideoParams.StartingAsset startingAsset2 = imagineVideoParams22.A02;
                if (startingAsset2 instanceof ImagineVideoParams.StartingAsset.UserImage) {
                    c0wc2 = imagineVideoViewModel2.A0O;
                    do {
                        value4 = c0wc2.getValue();
                        c42034JuE2 = (C42034JuE) value4;
                        zA1S = AnonymousClass001.A1S(success2);
                        synchronized (jwo) {
                        }
                    } while (!c0wc2.AH4(value4, C42034JuE.A00(null, null, null, c42034JuE2, null, null, null, null, null, null, null, str4, string, null, string2, null, null, null, 0.0f, 0.0f, 0, 1073741820, 1892, 0L, false, false, false, false, false, false, false, zA1S, true, zA1T, true, false, true, z, false, false)));
                    imagineVideoViewModel2.A0D.A03(C0RG.A03, imagineVideoParams22.A08, "Undo", imagineVideoParams22.A01.name(), ImagineVideoViewModel.A02(imagineVideoViewModel2, null));
                }
                return C0Es.A00;
            case 25:
                ImagineVideoViewModel imagineVideoViewModel3 = (ImagineVideoViewModel) this.receiver;
                JWO jwo2 = imagineVideoViewModel3.A0F;
                synchronized (jwo2) {
                    int i3 = jwo2.A00;
                    list = jwo2.A01;
                    if (AbstractC22357AkI.A1W(i3, list.size())) {
                        int i4 = jwo2.A00 + 1;
                        jwo2.A00 = i4;
                        imagineVideoResponse = (ImagineVideoResponse) list.get(i4 - 1);
                    } else {
                        imagineVideoResponse = (ImagineVideoResponse) list.get(jwo2.A00 - 1);
                    }
                }
                if (imagineVideoResponse instanceof ImagineVideoResponse.Success) {
                    success = (ImagineVideoResponse.Success) imagineVideoResponse;
                    str2 = success != null ? success.A00.A04 : null;
                    c0wc = imagineVideoViewModel3.A0O;
                    do {
                        value3 = c0wc.getValue();
                        c42034JuE = (C42034JuE) value3;
                        str3 = success == null ? success.A00.A05 : null;
                        synchronized (jwo2) {
                            zA1W = AbstractC22357AkI.A1W(jwo2.A00, list.size());
                        }
                    } while (!c0wc.AH4(value3, C42034JuE.A00(null, null, null, c42034JuE, null, null, null, null, null, null, null, str3, str2, null, null, null, null, null, 0.0f, 0.0f, 0, 1073741820, 2028, 0L, false, false, false, false, false, false, false, true, true, true, zA1W, false, false, true, false, false)));
                    C41786JnX c41786JnX2 = imagineVideoViewModel3.A0D;
                    Integer num3 = C0RG.A1O;
                    ImagineVideoParams imagineVideoParams3 = imagineVideoViewModel3.A0G;
                    c41786JnX2.A03(num3, imagineVideoParams3.A08, "Redo", imagineVideoParams3.A01.name(), ImagineVideoViewModel.A02(imagineVideoViewModel3, null));
                    return C0Es.A00;
                }
                success = null;
                c0wc = imagineVideoViewModel3.A0O;
                do {
                    value3 = c0wc.getValue();
                    c42034JuE = (C42034JuE) value3;
                    if (success == null) {
                    }
                    synchronized (jwo2) {
                    }
                } while (!c0wc.AH4(value3, C42034JuE.A00(null, null, null, c42034JuE, null, null, null, null, null, null, null, str3, str2, null, null, null, null, null, 0.0f, 0.0f, 0, 1073741820, 2028, 0L, false, false, false, false, false, false, false, true, true, true, zA1W, false, false, true, false, false)));
                C41786JnX c41786JnX22 = imagineVideoViewModel3.A0D;
                Integer num32 = C0RG.A1O;
                ImagineVideoParams imagineVideoParams32 = imagineVideoViewModel3.A0G;
                c41786JnX22.A03(num32, imagineVideoParams32.A08, "Redo", imagineVideoParams32.A01.name(), ImagineVideoViewModel.A02(imagineVideoViewModel3, null));
                return C0Es.A00;
            case 26:
                ImagineVideoViewModel imagineVideoViewModel4 = (ImagineVideoViewModel) this.receiver;
                if (imagineVideoViewModel4 instanceof C39572IrM) {
                    C0WF c0wf = imagineVideoViewModel4.A0Q;
                    if (AbstractC36435HSq.A1D(c0wf).A05 != null) {
                        ImagineVideoViewModel.A05(AbstractC36435HSq.A1D(c0wf).A05, imagineVideoViewModel4);
                    }
                }
                return C0Es.A00;
            case 27:
                C0WC c0wc5 = ((ImagineVideoViewModel) this.receiver).A0O;
                do {
                    value2 = c0wc5.getValue();
                } while (!c0wc5.AH4(value2, C42034JuE.A00(null, null, null, (C42034JuE) value2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, 0, -1025, 2047, 0L, false, false, true, false, false, false, false, false, false, false, false, false, false, false, false, false)));
                return C0Es.A00;
            case 28:
                ImagineVideoViewModel imagineVideoViewModel5 = (ImagineVideoViewModel) this.receiver;
                C37450Hqr.A00(ImagineVideoViewModel.A00(imagineVideoViewModel5));
                C0WC c0wc6 = imagineVideoViewModel5.A0O;
                do {
                    value = c0wc6.getValue();
                } while (!c0wc6.AH4(value, C42034JuE.A00(null, null, null, (C42034JuE) value, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, 0, -5, 2047, 0L, !r1.A0S, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
                return C0Es.A00;
            case 29:
                ImagineVideoViewModel.A08((ImagineVideoViewModel) this.receiver);
                return C0Es.A00;
            case 30:
                ImagineVideoViewModel.A0B((ImagineVideoViewModel) this.receiver);
                return C0Es.A00;
            case 31:
                AbstractC41978Jt9 abstractC41978Jt9 = (AbstractC41978Jt9) this.receiver;
                if (!(abstractC41978Jt9 instanceof C39655Isj)) {
                    if (abstractC41978Jt9 instanceof C39654Isi) {
                        C39654Isi c39654Isi = (C39654Isi) abstractC41978Jt9;
                        AbstractC36435HSq.A1B(c39654Isi.A06).A07(c39654Isi.A03);
                        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(C41969Jsg.A00(c39654Isi));
                        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                        AbstractC75223cg abstractC75223cg = AbstractC42631u1.A00;
                        c39654Isi.A0A = AbstractC42681u7.A02(null, abstractC75223cg, new C43335Kdc(c39654Isi, null, 24), lifecycleScope, 2);
                        c39654Isi.A0C = AbstractC42681u7.A02(null, abstractC75223cg, new C43335Kdc(c39654Isi, null, 25), LifecycleOwnerKt.getLifecycleScope(C41969Jsg.A00(c39654Isi)), 2);
                        c39654Isi.A09 = AbstractC42681u7.A02(null, abstractC75223cg, new C43335Kdc(c39654Isi, null, 26), LifecycleOwnerKt.getLifecycleScope(C41969Jsg.A00(c39654Isi)), 2);
                        c39654Isi.A0B = AbstractC42681u7.A02(null, abstractC75223cg, new C43335Kdc(c39654Isi, null, 27), LifecycleOwnerKt.getLifecycleScope(C41969Jsg.A00(c39654Isi)), 2);
                    } else if (abstractC41978Jt9 instanceof C39656Isk) {
                        C39656Isk c39656Isk = (C39656Isk) abstractC41978Jt9;
                        C41854JqZ.A00(c39656Isk.A07, "bottom_sheet_created");
                        c39656Isk.A0H = new JTa(C41969Jsg.A01(c39656Isk.A09()).A00);
                        c39656Isk.A0A = (C37455Hqz) AbstractC41978Jt9.A05(c39656Isk, 6).get(C37455Hqz.class);
                        c39656Isk.A0B = (C37454Hqy) AbstractC41978Jt9.A05(c39656Isk, 7).get(C37454Hqy.class);
                        if (!c39656Isk.A0C.A0e) {
                            C37465HrF c37465HrF = (C37465HrF) AbstractC41978Jt9.A05(c39656Isk, 8).get(C37465HrF.class);
                            c39656Isk.A0G = c37465HrF;
                            if (c37465HrF != null) {
                                c37465HrF.A0F();
                            }
                            str = "nuxViewModel";
                        }
                        c39656Isk.A0F(new C43331KdY(c39656Isk, null, 17));
                        c39656Isk.A0F(new C43331KdY(c39656Isk, null, 18));
                        c39656Isk.A0F(new C43331KdY(c39656Isk, null, 19));
                        c39656Isk.A0F(new C43331KdY(c39656Isk, null, 20));
                        c39656Isk.A0F(new C43331KdY(c39656Isk, null, 21));
                        C41805Jnw c41805Jnw = c39656Isk.A06;
                        ImagineCreateParams imagineCreateParams = c41805Jnw.A01;
                        switch (imagineCreateParams.A05.ordinal()) {
                            case 0:
                            case 2:
                                enumC40067Izh = EnumC40067Izh.CREATE;
                                break;
                            case 1:
                            case 3:
                            case 4:
                            case 5:
                                enumC40067Izh = EnumC40067Izh.EDIT;
                                break;
                            default:
                                throw C18N.A16();
                        }
                        c41805Jnw.A02.A07(enumC40067Izh, TIM.A00(imagineCreateParams.A06), imagineCreateParams.A0L);
                        C37455Hqz c37455Hqz = c39656Isk.A0A;
                        if (c37455Hqz == null) {
                            str = "viewModel";
                            break;
                        } else {
                            ImagineCreateParams imagineCreateParams2 = c37455Hqz.A0D;
                            PromptParams promptParams = imagineCreateParams2.A09;
                            String str8 = promptParams != null ? promptParams.A01 : null;
                            boolean zA0C = C37455Hqz.A0C(c37455Hqz, str8);
                            if (!c37455Hqz.A0g || ((str8 == null && !imagineCreateParams2.A0Q) || !(zA0C || imagineCreateParams2.A0Y))) {
                                C37455Hqz.A05(c37455Hqz, C39523IqQ.A00);
                                if (c37455Hqz.A0g) {
                                    C43335Kdc.A04(c37455Hqz, ViewModelKt.getViewModelScope(c37455Hqz), 0);
                                }
                            } else {
                                AbstractC42681u7.A02(null, null, new C43331KdY(c37455Hqz, null, 28), ViewModelKt.getViewModelScope(c37455Hqz), 3);
                            }
                        }
                    } else if (abstractC41978Jt9 instanceof C39658Ism) {
                        C39658Ism c39658Ism = (C39658Ism) abstractC41978Jt9;
                        Fragment fragmentA04 = c39658Ism.A09().A04();
                        Application applicationA08 = c39658Ism.A08();
                        AnonymousClass473 anonymousClass473 = ((AbstractC41978Jt9) c39658Ism).A01;
                        C40971Ja0 c40971Ja0 = c39658Ism.A07.A01;
                        C18P.A1J(applicationA08, c40971Ja0);
                        C42305K2k c42305K2k = new C42305K2k();
                        c42305K2k.A00 = applicationA08;
                        c42305K2k.A01 = anonymousClass473;
                        c42305K2k.A02 = c40971Ja0;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c39658Ism.A06 = (WriteWithAICreationViewModel) new ViewModelProvider(fragmentA04, c42305K2k).get(WriteWithAICreationViewModel.class);
                        Fragment fragmentA042 = c39658Ism.A09().A04();
                        Application applicationA082 = c39658Ism.A08();
                        C40971Ja0 c40971Ja02 = c39658Ism.A07.A01;
                        EnumC39908Iwr enumC39908Iwr = c40971Ja02.A0G ? EnumC39908Iwr.A0D : c40971Ja02.A0F ? EnumC39908Iwr.A0C : EnumC39908Iwr.A0B;
                        Integer num4 = c40971Ja0.A05;
                        String strA01 = AbstractC41152Jd1.A01(num4);
                        MetaAILoggingParams metaAILoggingParams = c40971Ja0.A01;
                        c39658Ism.A03 = (C37465HrF) new ViewModelProvider(fragmentA042, new C42316K2v(applicationA082, new Bundle(0), anonymousClass473, c39658Ism.A01, metaAILoggingParams, enumC39908Iwr, c40971Ja0.A04.A00, strA01, null, true, c40971Ja0.A0G, c40971Ja0.A0F, false, true)).get(C37465HrF.class);
                        C41715JmL c41715JmL = (C41715JmL) c39658Ism.A08.getValue();
                        Fragment fragmentA043 = c39658Ism.A09().A04();
                        Integer num5 = C0RG.A00;
                        C39602Irs c39602Irs = new C39602Irs();
                        c39602Irs.A00 = num4;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c39658Ism.A02 = c41715JmL.A01(fragmentA043, new JTZ(c39602Irs, metaAILoggingParams, num5, "", ""), c39658Ism.A0A);
                        C43328KdV.A01(c39658Ism, LifecycleOwnerKt.getLifecycleScope(C41969Jsg.A00(c39658Ism)), 10);
                        C43328KdV.A01(c39658Ism, LifecycleOwnerKt.getLifecycleScope(C41969Jsg.A00(c39658Ism)), 12);
                        C43328KdV.A01(c39658Ism, LifecycleOwnerKt.getLifecycleScope(C41969Jsg.A00(c39658Ism)), 14);
                        C43328KdV.A01(c39658Ism, LifecycleOwnerKt.getLifecycleScope(C41969Jsg.A00(c39658Ism)), 16);
                        C37465HrF c37465HrF2 = c39658Ism.A03;
                        if (c37465HrF2 != null) {
                            c37465HrF2.A0F();
                        }
                        str = "nuxViewModel";
                    } else {
                        C39657Isl c39657Isl = (C39657Isl) abstractC41978Jt9;
                        JAD jad = c39657Isl.A01;
                        InterfaceC44187KsV interfaceC44187KsV = jad.A02;
                        if (jad.A03) {
                            AbstractC33121bL.A05("IMPLEMENTATION");
                        }
                        C39672It0 c39672It0 = C39672It0.A00;
                        if (interfaceC44187KsV instanceof KOQ) {
                            Context context2 = ((AbstractC41978Jt9) c39657Isl).A00;
                            String strA0e = ((KOQ) interfaceC44187KsV).A01;
                            if (strA0e.length() > 0) {
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                String strValueOf = String.valueOf(strA0e.charAt(0));
                                C24750yX.A0K(strValueOf, "null cannot be cast to non-null type java.lang.String");
                                sbA0k.append((Object) AbstractC93754aD.A0t(strValueOf));
                                strA0e = AnonymousClass001.A0e(AbstractC93734aB.A18(strA0e, 1), sbA0k);
                            }
                            String strA14 = AbstractC165627oS.A14(context2, strA0e, 2132026467);
                            EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0U;
                            long jA03 = AbstractC165617oR.A03();
                            EnumC39955Ixc enumC39955Ixc = c39657Isl.A00;
                            EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A1K;
                            Integer num6 = C0RG.A00;
                            EnumC40028Iys enumC40028Iys2 = EnumC40028Iys.A02;
                            C43955Ko3 c43955Ko3 = C43955Ko3.A00;
                            AbstractC165617oR.A1U(num6, 5, c43955Ko3);
                            EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A3e;
                            c42023Ju0 = new C42023Ju0(null, null, null, enumC39955Ixc, new C41778JnO(EnumC40032Iyw.A0q, null, enumC40033Iyx2, null, null, null, enumC40028Iys2, null, num6, c43955Ko3, 2132026375), c39672It0, enumC40033Iyx, null, enumC40028Iys, strA14, null, null, C24750yX.A07(new C41775JnL(EnumC40032Iyw.A0v, enumC40033Iyx2, EnumC40033Iyx.A2G, EnumC40028Iys.A0P, null, num6, C18N.A0t(context2, 2132026378), new C36627Hac(24, interfaceC44187KsV, c39657Isl), true)), jA03, true, false, false, true, true, false, false, false, true, false);
                        } else if (interfaceC44187KsV instanceof KOR) {
                            EnumC40033Iyx enumC40033Iyx3 = EnumC40033Iyx.A1K;
                            Integer num7 = C0RG.A00;
                            EnumC40028Iys enumC40028Iys3 = EnumC40028Iys.A02;
                            C43955Ko3 c43955Ko32 = C43955Ko3.A00;
                            AbstractC165617oR.A1U(num7, 5, c43955Ko32);
                            c42023Ju0 = new C42023Ju0(null, null, null, new C41778JnO(EnumC40032Iyw.A0q, null, EnumC40033Iyx.A3e, null, null, null, enumC40028Iys3, null, num7, c43955Ko32, 2132026375), c39672It0, enumC40033Iyx3, null, null, "", null, null, 16644782, false, true, false, false, false);
                        } else {
                            if (!(interfaceC44187KsV instanceof KOS)) {
                                throw AnonymousClass001.A0L("Unsupported widget type");
                            }
                            String strA0t = C18N.A0t(((AbstractC41978Jt9) c39657Isl).A00, 2132026594);
                            long jA032 = AbstractC165617oR.A03();
                            EnumC40033Iyx enumC40033Iyx4 = EnumC40033Iyx.A1K;
                            EnumC40028Iys enumC40028Iys4 = EnumC40028Iys.A0S;
                            Integer num8 = C0RG.A00;
                            EnumC40028Iys enumC40028Iys5 = EnumC40028Iys.A02;
                            C43955Ko3 c43955Ko33 = C43955Ko3.A00;
                            AbstractC165617oR.A1U(num8, 5, c43955Ko33);
                            c42023Ju0 = new C42023Ju0(null, null, null, EnumC39955Ixc.A02, new C41778JnO(EnumC40032Iyw.A0V, null, EnumC40033Iyx.A3e, null, null, null, enumC40028Iys5, null, num8, c43955Ko33, 2132026375), c39672It0, enumC40033Iyx4, null, enumC40028Iys4, strA0t, null, null, C17700kr.A00, jA032, false, false, false, true, true, false, false, false, true, false);
                        }
                        c39657Isl.A0C(c42023Ju0);
                    }
                    return C0Es.A00;
                }
                C39655Isj c39655Isj = (C39655Isj) abstractC41978Jt9;
                Fragment fragmentA044 = c39655Isj.A09().A04();
                Application applicationA083 = c39655Isj.A08();
                AnonymousClass473 anonymousClass4732 = ((AbstractC41978Jt9) c39655Isj).A01;
                MetaAINuxArgs metaAINuxArgs = c39655Isj.A02;
                C37465HrF c37465HrF3 = (C37465HrF) new ViewModelProvider(fragmentA044, new C42316K2v(applicationA083, new Bundle(0), anonymousClass4732, c39655Isj.A01, metaAINuxArgs.A00, metaAINuxArgs.A01, metaAINuxArgs.A03, metaAINuxArgs.A04, metaAINuxArgs.A05, true, metaAINuxArgs.A09, metaAINuxArgs.A06, false, true)).get(C37465HrF.class);
                c39655Isj.A03 = c37465HrF3;
                if (c37465HrF3 != null) {
                    c37465HrF3.A0D();
                    C43329KdW.A02(c39655Isj, LifecycleOwnerKt.getLifecycleScope(C41969Jsg.A00(c39655Isj)), 22);
                    return C0Es.A00;
                }
                str = "nuxViewModel";
                break;
            case 32:
                C42895KPv.A0R((C42895KPv) this.receiver);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                Device device = (Device) this.receiver;
                AbstractC42681u7.A02(null, null, new C43336Kdd(device, null, 41), device.A0P, 3);
                return C0Es.A00;
            case 34:
                Device device2 = (Device) this.receiver;
                if (device2.A0N.get() && !device2.A0O.get()) {
                    Device.A0D(device2, "[DataX] Channel closed", null);
                }
                Device.A0B(device2, "DataX Connection Closed");
                return C0Es.A00;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
