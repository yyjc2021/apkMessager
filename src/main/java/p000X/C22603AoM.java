package p000X;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Path;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.quicksnap.creation.composer.MsgrQuicksnapComposerFragment;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudienceList;
import com.facebook.messaging.rtc.incall.activity.InCallActivity;
import com.facebook.msys.mca.MailboxFeature;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;

/* renamed from: X.AoM */
/* loaded from: classes6.dex */
public final class C22603AoM extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f985$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22603AoM(Object obj, int i) {
        super(0);
        this.f985$t = i;
        this.A00 = obj;
    }

    public static C0K4 A00(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C22603AoM(obj, i));
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        InterfaceC90164Io interfaceC90164IoA08;
        long j;
        MsgrQuicksnapAudienceList msgrQuicksnapAudienceListA00;
        switch (this.f985$t) {
            case 0:
            case 12:
                return ((Fragment) this.A00).requireActivity().getDefaultViewModelProviderFactory();
            case 1:
            case 13:
            case 28:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return this.A00;
            case 2:
            case 14:
            case 29:
            case 34:
                return AbstractC22353AkE.A0t(this.A00);
            case 3:
            case 15:
            case 30:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            default:
                return AbstractC22360AkL.A0I(this.A00);
            case 4:
                AbstractC272018e.A05(164234);
                FbUserSession fbUserSession = ((C23110AxH) this.A00).A00;
                if (fbUserSession != null) {
                    return new C27243CrH(fbUserSession);
                }
                C18N.A1A();
                throw C0RU.createAndThrow();
            case 5:
                AbstractC272018e.A05(164235);
                FbUserSession fbUserSession2 = ((C23110AxH) this.A00).A00;
                if (fbUserSession2 != null) {
                    return new C27165Cpw(fbUserSession2);
                }
                C18N.A1A();
                throw C0RU.createAndThrow();
            case 6:
                AbstractC272018e.A05(164236);
                FbUserSession fbUserSession3 = ((C23110AxH) this.A00).A00;
                if (fbUserSession3 != null) {
                    return new C27244CrI(fbUserSession3);
                }
                C18N.A1A();
                throw C0RU.createAndThrow();
            case 7:
                return AbstractC165617oR.A0l((Fragment) this.A00, 66204);
            case 8:
                AbstractC272018e.A05(164106);
                return new C26981Cmj(((Fragment) this.A00).getParentFragmentManager());
            case 9:
                return new C27967DGp(((MsgrQuicksnapComposerFragment) this.A00).A0B);
            case 10:
                C51641Owo c51641Owo = ((MsgrQuicksnapComposerFragment) this.A00).A05;
                if (c51641Owo != null) {
                    c51641Owo.A1X();
                }
                return C0Es.A00;
            case 11:
                return AbstractC22359AkK.A0G(this.A00);
            case 16:
                MsgrQuicksnapComposerFragment msgrQuicksnapComposerFragment = (MsgrQuicksnapComposerFragment) this.A00;
                D8H.A00(null, CNa.QUICKSNAP_CREATION_HOMEBASE, EnumC26021CNv.QUICKSNAP_TRAY, EnumC26015CNp.AUDIENCE_LIST, (D8H) C273418w.A0D(msgrQuicksnapComposerFragment.A0H));
                C0VW.A00(null, new C23977BVx(msgrQuicksnapComposerFragment.A06), (C0VW) AbstractC22356AkH.A0X(msgrQuicksnapComposerFragment).A00);
                return C0Es.A00;
            case 17:
                if (((C23087Awt) this.A00).A07) {
                    C47R[] c47rArr = MsgrQuicksnapAudienceList.A06;
                    msgrQuicksnapAudienceListA00 = new MsgrQuicksnapAudienceList(AbstractC26484CeJ.A00(C0RG.A00), "\u1f3af", "Practice Round", null, C17700kr.A00, false);
                } else {
                    msgrQuicksnapAudienceListA00 = AbstractC26483CeI.A00();
                }
                return AbstractC07270Ab.A00(ImmutableList.m411of((Object) msgrQuicksnapAudienceListA00));
            case 18:
                return ((C23087Awt) this.A00).A05.getValue();
            case 19:
                return new C27166Cpx(((C24536BhN) this.A00).A00);
            case 20:
                Fragment fragment = (Fragment) this.A00;
                AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C22411AlB(fragment, null, 10), AbstractC22355AkG.A0D(fragment), 2);
                return C0Es.A00;
            case 21:
                CEN cen = (CEN) this.A00;
                cen.A00 = new Path();
                cen.invalidate();
                return C0Es.A00;
            case 22:
                CEN cen2 = (CEN) this.A00;
                LithoView lithoView = cen2.A01;
                if (lithoView != null) {
                    cen2.removeView(lithoView);
                    lithoView.A12(null);
                }
                cen2.A01 = null;
                return C0Es.A00;
            case 23:
                return ComponentTree.A02(((C479229a) this.A00).A06).A00();
            case 24:
                Animator animator = (Animator) AbstractC22354AkF.A0w(this.A00);
                if (animator != null) {
                    AnonymousClass001.A09().post(new RunnableC28630DeF(animator));
                }
                return C0Es.A00;
            case 25:
                return AbstractC22352AkD.A0K(new C22603AoM(this.A00, 24));
            case 26:
                return Integer.valueOf(((C31975Ewf) this.A00).A00);
            case 27:
                MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
                return new C113215Ss((C4KV) AbstractC22353AkE.A0u(this.A00, 16585));
            case 31:
                FbUserSession fbUserSession4 = ((B4X) this.A00).A00;
                if (fbUserSession4 != null) {
                    return new C27968DGq(fbUserSession4);
                }
                C18N.A1A();
                throw C0RU.createAndThrow();
            case 32:
                return AbstractC165627oS.A0L().A05((Fragment) this.A00);
            case 36:
                AbstractC272018e.A05(147964);
                return new C27969DGr(AbstractC165607oQ.A0C(((C23321B3q) this.A00).A04));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C23321B3q c23321B3q = ((C24537BhO) this.A00).A01.A00;
                ((C23124Axb) c23321B3q.A05.getValue()).A00(c23321B3q.requireContext());
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                ((AbstractC36482HUz) this.A00).A0L();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return C1CO.A08();
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return Long.valueOf(C18N.A0B(AbstractC93744aC.A0L(((C1918291z) this.A00).A00), 36606663393877998L));
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                interfaceC90164IoA08 = AbstractC93744aC.A0L(((C1918291z) this.A00).A00);
                j = 36325188417116352L;
                return C18P.A0b(interfaceC90164IoA08, j);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                interfaceC90164IoA08 = AbstractC93744aC.A0L(((C1918291z) this.A00).A00);
                j = 36325188417312962L;
                return C18P.A0b(interfaceC90164IoA08, j);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                interfaceC90164IoA08 = AbstractC93744aC.A0L(((C1918291z) this.A00).A00);
                j = 36325188417247425L;
                return C18P.A0b(interfaceC90164IoA08, j);
            case 44:
                interfaceC90164IoA08 = C1CO.A08();
                j = 36321619299288814L;
                return C18P.A0b(interfaceC90164IoA08, j);
            case 45:
                return ((InCallActivity) this.A00).A07;
            case 46:
                return ((C174148Bf) C273418w.A0D(((C8RR) this.A00).A0E)).A01.getValue();
            case 47:
                C8RR c8rr = (C8RR) this.A00;
                Context context = c8rr.A00;
                FbUserSession fbUserSession5 = c8rr.A01;
                InterfaceC22261Aih interfaceC22261Aih = (InterfaceC22261Aih) AbstractC29061Hl.A06(fbUserSession5, 67576);
                C24750yX.A0G(fbUserSession5, 0);
                return new C185578o2(context, interfaceC22261Aih, null, fbUserSession5, 504);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return AbstractC175878It.A00((Context) this.A00, "AudioParticipantScreenSharingPipViewExtension");
            case 49:
                return AbstractC22353AkE.A0u(((C98M) this.A00).A02.getValue(), 68132);
        }
    }
}
