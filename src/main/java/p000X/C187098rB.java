package p000X;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.raisehand.RaiseHandImplementation;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.screensharing.ScreenSharingImplementation;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.userstateupdate.UserStateUpdateImplementation;
import com.facebook.messaging.rtc.rsys.sdk.OrcaRsysSdk;
import com.facebook.messaging.search.lists.item.aiagent.contextmenu.AiSearchSnippetContextMenuFragment;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.Mailbox;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.rsys.videorender.gen.VideoRenderApi;
import com.facebook.rsys.videorender.gen.VideoRenderSurface;
import com.facebook.widget.tiles.BlurThreadTileView;
import com.mapbox.mapboxsdk.C0424R;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.webrtc.legacy.videoengine.OneShotDrawListener;

/* renamed from: X.8rB */
/* loaded from: classes5.dex */
public final class C187098rB extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f469$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C187098rB(Object obj, int i) {
        super(0);
        this.f469$t = i;
        this.A00 = obj;
    }

    public static C0K4 A00(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C187098rB(obj, i));
    }

    public static C03b A01(Object obj, int i) {
        return AnonymousClass016.A01(new C187098rB(obj, i));
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() throws ExecutionException, InterruptedException {
        switch (this.f469$t) {
            case 0:
                AbstractC272018e.A05(164102);
                View view = (View) this.A00;
                return new C176118Ka(view.getContext(), AbstractC175878It.A01(view, "AudioParticipantView"), C8J1.A01(view));
            case 1:
                C197309Rd c197309Rd = (C197309Rd) this.A00;
                int[] iArrA00 = C91U.A00();
                c197309Rd.A07 = iArrA00;
                c197309Rd.A0a(new C91S(iArrA00));
                return C0Es.A00;
            case 2:
                View view2 = (View) this.A00;
                AbstractC272018e.A05(69354);
                return new C8Kq(AbstractC175878It.A01(view2, "GradientCallBackgroundView"), view2.getContext());
            case 3:
                ((Function1) this.A00).invoke(C91U.A00());
                return C0Es.A00;
            case 4:
                AbstractC272018e.A05(67454);
                C1929798o c1929798o = (C1929798o) this.A00;
                return C210009yv.A00(c1929798o.getContext(), c1929798o.A02, C8J1.A01(c1929798o));
            case 5:
                ((OneShotDrawListener) this.A00).onDraw();
                return C0Es.A00;
            case 6:
                C8KY c8ky = (C8KY) this.A00;
                AbstractC93754aD.A0I(c8ky.A0K).post(new AQG(c8ky));
                return C0Es.A00;
            case 7:
                C8KY c8ky2 = (C8KY) this.A00;
                AbstractC93754aD.A0I(c8ky2.A0K).post(new AQH(c8ky2));
                return C0Es.A00;
            case 8:
                return new AnonymousClass925((C8KY) this.A00);
            case 9:
                return C18P.A0b(C1CO.A08(), 2342168575587998341L);
            case 10:
                AbstractC272018e.A05(67455);
                C9RP c9rp = (C9RP) this.A00;
                return C210019yw.A00(c9rp.getContext(), c9rp.A01, C8J1.A01(c9rp));
            case 11:
                AbstractC272018e.A05(147920);
                return new EGE(((RaiseHandImplementation) this.A00).A01);
            case 12:
                return AbstractC79973nY.A01(null, ((ScreenSharingImplementation) this.A00).A05, false);
            case 13:
                AbstractC272018e.A05(147920);
                return new EGE(((UserStateUpdateImplementation) this.A00).A02);
            case 14:
                View viewRequireViewById = ((View) this.A00).requireViewById(R.id._name_removed__res_0x7f0b0276);
                BlurThreadTileView blurThreadTileView = (BlurThreadTileView) viewRequireViewById;
                blurThreadTileView.A0U(blurThreadTileView.getContext().getColor(C01872._name_removed__res_0x7f18004a));
                C24750yX.A0C(viewRequireViewById);
                return blurThreadTileView;
            case 15:
                View viewRequireViewById2 = ((View) this.A00).requireViewById(R.id._name_removed__res_0x7f0b096f);
                C24750yX.A0C(viewRequireViewById2);
                return viewRequireViewById2;
            case 16:
                return AbstractC29061Hl.A06(AbstractC175878It.A01((View) this.A00, "ScreenSharingParticipantView"), 66850);
            case 17:
                C197609Tn c197609Tn = (C197609Tn) this.A00;
                C273418w.A0G(c197609Tn.A04);
                return C210029yx.A00(c197609Tn.getContext(), AbstractC175878It.A01(c197609Tn, "ScreenSharingParticipantView"), C8J1.A01(c197609Tn));
            case 18:
                InterfaceC873644t interfaceC873644t = (InterfaceC873644t) C272118f.A01(68522);
                C191158zE c191158zE = (C191158zE) this.A00;
                c191158zE.A04.A00.get();
                return new C191168zF(interfaceC873644t, AbstractC10760Rg.A0Z("file://", C101714ov.A00(c191158zE.A01).getPath()));
            case 19:
                return Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342162360770313451L));
            case 20:
                return ((C1RO) C272118f.A01(16609)).A00(((C191158zE) this.A00).A01);
            case 21:
                return AbstractC29061Hl.A06(AbstractC175878It.A02((Fragment) this.A00, C193609Bs.__redex_internal_original_name), 67478);
            case 22:
                return Boolean.valueOf(C24750yX.areEqual(this.A00, C9RX.A00));
            case 23:
                return Boolean.valueOf(!C24750yX.areEqual(this.A00, C9RX.A00));
            case 24:
                return Boolean.valueOf(this.A00 instanceof C9RU);
            case 25:
                C9HS c9hsA00 = AbstractC203099kC.A00(((Fragment) this.A00).requireArguments());
                if (c9hsA00 == null) {
                    throw AnonymousClass001.A0O();
                }
                return c9hsA00;
            case 26:
                C193609Bs c193609Bs = (C193609Bs) this.A00;
                return new A5X(c193609Bs.requireContext(), AbstractC175878It.A02(c193609Bs, C193609Bs.__redex_internal_original_name), (C9HS) c193609Bs.A04.getValue());
            case 27:
                Bundle bundleA0G = C18N.A0G();
                C9HS c9hs = (C9HS) this.A00;
                bundleA0G.putString("multi_call_local_call_id", c9hs.A00);
                bundleA0G.putString("multi_call_ongoing_call_local_call_id", c9hs.A01);
                bundleA0G.putBoolean("multi_call_is_video", c9hs.A04);
                bundleA0G.putBoolean("multi_call_auto_answer", c9hs.A03);
                return bundleA0G;
            case 28:
                return AbstractC29061Hl.A06(((C80113nm) this.A00).A00(), 69339);
            case 29:
                C200589f8 c200589f8 = (C200589f8) this.A00;
                return new C185488ns(c200589f8.A01, c200589f8.A02);
            case 30:
                return ((C30821Pt) AbstractC29061Hl.A06(((OrcaRsysSdk) this.A00).A02, 16600)).A00().A02;
            case 31:
                Object obj = this.A00;
                C24750yX.A0F(obj);
                return obj;
            case 32:
                Object obj2 = ((CompletableFuture) this.A00).get();
                C24750yX.A0C(obj2);
                return obj2;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return ((OrcaRsysSdk) this.A00).A0G;
            case 34:
                return C78413kd.A04.A00(C1CO.A08());
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                OrcaRsysSdk orcaRsysSdk = (OrcaRsysSdk) this.A00;
                return orcaRsysSdk.A0I == C0RG.A01 ? orcaRsysSdk.A06.A00.get() : C1E5.A01;
            case 36:
                C02M.A05("OrcaRsysSdk.initMailbox", 256450527);
                OrcaRsysSdk orcaRsysSdk2 = (OrcaRsysSdk) this.A00;
                orcaRsysSdk2.A08.A00.get();
                Mailbox mailboxA00 = C177218Ro.A00(orcaRsysSdk2.A02);
                C02M.A00(626701285);
                return mailboxA00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                AbstractC29061Hl.A04(C18N.A0D(), ((C90h) this.A00).A02, 66857);
                return C18N.A0g();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                InterfaceC186928qq interfaceC186928qq = ((C90h) this.A00).A05;
                InterfaceC881448s interfaceC881448s = VideoRenderApi.CONVERTER;
                C24750yX.A0D(interfaceC881448s);
                VideoRenderSurface videoRenderSurfaceCreateRenderSurface = ((VideoRenderApi) interfaceC186928qq.Crh(interfaceC881448s)).createRenderSurface();
                C24750yX.A0C(videoRenderSurfaceCreateRenderSurface);
                return videoRenderSurfaceCreateRenderSurface;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                AbstractC272018e.A05(69157);
                Fragment fragment = (Fragment) this.A00;
                return C210039yy.A00(fragment.requireContext(), AbstractC175878It.A02(fragment, C193619Bt.__redex_internal_original_name), C8J1.A02(fragment));
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                InterfaceC880948m interfaceC880948m = (InterfaceC880948m) ((C03G) this.A00).element;
                if (interfaceC880948m != null) {
                    interfaceC880948m.ADv(null);
                    break;
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                ((InterfaceC44248KtU) this.A00).cancel();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C25234Bsl c25234Bsl = (C25234Bsl) this.A00;
                C29T c29t = C25234Bsl.A06;
                return c25234Bsl.A02.A03 == null ? "thinking" : "searching";
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return AbstractC165627oS.A0L().A05((Fragment) this.A00);
            case 44:
                return AbstractC29061Hl.A06((AnonymousClass473) ((AiSearchSnippetContextMenuFragment) this.A00).A01.getValue(), 49281);
            case 45:
                ((RecyclerView) this.A00).A19(null);
                return C0Es.A00;
            case 46:
                GJ5 gj5 = (GJ5) this.A00;
                return AbstractC29061Hl.A04(gj5.A01, gj5.A02, 66145);
            case 47:
                ((C09Z) this.A00).A0z();
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C24817Blu c24817Blu = (C24817Blu) this.A00;
                if (c24817Blu.A09) {
                    c24817Blu.A07.invoke();
                    break;
                }
                break;
            default:
                EWF ewf = (EWF) this.A00;
                FhD fhD = ewf.A03;
                if (fhD != null) {
                    fhD.A02();
                }
                C23122AxY c23122AxY = ewf.A05;
                if (c23122AxY != null) {
                    AbstractC42681u7.A02(null, null, new C22411AlB(c23122AxY, null, 30), ViewModelKt.getViewModelScope(c23122AxY), 3);
                    break;
                }
                break;
        }
        return C0Es.A00;
    }
}
