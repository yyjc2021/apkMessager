package p000X;

import android.animation.ValueAnimator;
import android.app.Application;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.messagelist.layoutmanager.ThreadMessageListLayoutManager;
import com.facebook.messaging.threadview.plugins.quickpromotion.triggers.mediasend.ThreadViewMediaSendTrigger;
import com.facebook.messaging.threadview.summary.bottomsheet.MetaAiThreadSummaryBottomSheet;
import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummaryRepository;
import com.facebook.messaging.tincan.tincanoverwamsys.plugins.pushnotificationhandler.pushnotificationhandler.SecureMessageOverWAPushNotificationHandlerImplementation;
import com.facebook.messaging.wearable.callengine.RsysBridge;
import com.facebook.messaging.wearable.plugins.hera.impl.HeraMessengerPluginImplementation;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R$dimen.C01882;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Alj */
/* loaded from: classes6.dex */
public final class C22443Alj extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f916$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22443Alj(Object obj, int i) {
        super(0);
        this.f916$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:211:0x019d  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        Long lA0j;
        Integer numA0h;
        Parcelable parcelable;
        boolean z;
        switch (this.f916$t) {
            case 0:
                return C18P.A0b(C1CO.A08(), 36326489792273530L);
            case 1:
                int i = C30446ENl.A0E;
                Fragment fragment = (Fragment) this.A00;
                C24750yX.A0G(fragment, 0);
                Bundle bundle = fragment.mArguments;
                if (bundle == null || (parcelable = bundle.getParcelable("params")) == null) {
                    throw C18N.A0j();
                }
                return parcelable;
            case 2:
                Bundle bundle2 = ((Fragment) this.A00).mArguments;
                if (bundle2 == null || (lA0j = AbstractC22356AkH.A0j(bundle2, "current_normal_theme_id")) == null) {
                    throw C18N.A0j();
                }
                return lA0j;
            case 3:
                Bundle bundle3 = ((Fragment) this.A00).mArguments;
                if (bundle3 != null) {
                    return bundle3.getParcelable("for_participant");
                }
                return null;
            case 4:
                Bundle bundle4 = ((Fragment) this.A00).mArguments;
                if (bundle4 == null || (numA0h = AbstractC22356AkH.A0h(bundle4, C18M.A00(435))) == null) {
                    throw C18N.A0j();
                }
                return numA0h;
            case 5:
                Bundle bundle5 = ((Fragment) this.A00).mArguments;
                return Boolean.valueOf(bundle5 != null ? bundle5.getBoolean("open_secondary_surface_directly") : false);
            case 6:
                Bundle bundle6 = ((Fragment) this.A00).mArguments;
                if (bundle6 != null) {
                    return bundle6.getParcelable(ECE.A00(90));
                }
                return null;
            case 7:
                Bundle bundle7 = ((Fragment) this.A00).mArguments;
                if (bundle7 == null || (parcelable = bundle7.getParcelable("thread_key")) == null) {
                    throw C18N.A0j();
                }
                return parcelable;
            case 8:
                Bundle bundle8 = ((Fragment) this.A00).mArguments;
                if (bundle8 != null) {
                    return bundle8.getParcelable("thread_summary");
                }
                return null;
            case 9:
                Bundle bundle9 = ((Fragment) this.A00).mArguments;
                if (bundle9 != null) {
                    return bundle9.getString("thread_view_session_id");
                }
                return null;
            case 10:
                C32819Fcg c32819Fcg = ((FVp) this.A00).A00;
                return C33945Fye.A00(c32819Fcg.A00, c32819Fcg.A02, c32819Fcg.A03, c32819Fcg.A08.A01, c32819Fcg.A05, c32819Fcg.A06, c32819Fcg.A07);
            case 11:
                C35544Gu7 c35544Gu7 = (C35544Gu7) this.A00;
                Context context = c35544Gu7.A06;
                return ((HTL) C273318u.A05(context, 115490)).A15(context, c35544Gu7.A07);
            case 12:
                return AbstractC93744aC.A0f((C1Ae) this.A00, 68195);
            case 13:
                C41681s6 c41681s6 = ((C479229a) this.A00).A06;
                C199559bu c199559bu = new C199559bu();
                c199559bu.A00 = c41681s6;
                return c199559bu;
            case 14:
                C9cU c9cU = ((C179578cH) this.A00).A02;
                if (c9cU != null) {
                    return c9cU.A00.As8();
                }
                return null;
            case 15:
                return ((C179578cH) this.A00).A02;
            case 16:
                AnonymousClass666 anonymousClass666 = (AnonymousClass666) this.A00;
                anonymousClass666.A01(null);
                anonymousClass666.clearColorFilter();
                return C0Es.A00;
            case 17:
                C272118f.A01(67762);
                return Boolean.valueOf(C34781ei.A0e(((ThreadMessageListLayoutManager) this.A00).A00));
            case 18:
                return new LC7((ThreadViewMediaSendTrigger) this.A00);
            case 19:
                C9OT c9ot = (C9OT) this.A00;
                return C9OT.A05(null, c9ot, c9ot.A05, c9ot.A01, c9ot.A07);
            case 20:
                AbstractC22361AkM.A1J((C1075453g) this.A00);
                return C0Es.A00;
            case 21:
                C479229a c479229a = (C479229a) this.A00;
                long jA05 = AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190015);
                C41731sB c41731sB = c479229a.A06.A0E;
                C24750yX.A0C(c41731sB);
                return Integer.valueOf(-(C2H6.A00(c41731sB, jA05) + C2H6.A00(c41731sB, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190004))));
            case 22:
                C479229a c479229a2 = (C479229a) this.A00;
                return Integer.valueOf(AbstractC22356AkH.A01(c479229a2.A06, AbstractC480029j.A05(c479229a2, EnumC45451zD.A03.sizeRes)) / 2);
            case 23:
                MetaAiThreadSummaryBottomSheet metaAiThreadSummaryBottomSheet = (MetaAiThreadSummaryBottomSheet) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                return ((C144876pX) AbstractC22353AkE.A0r(metaAiThreadSummaryBottomSheet, 83153)).A00((ThreadKey) metaAiThreadSummaryBottomSheet.A04.getValue());
            case 24:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return this.A00;
            case 25:
                return AbstractC22353AkE.A0t(this.A00);
            case 26:
                return AbstractC22360AkL.A0I(this.A00);
            case 27:
                Parcelable parcelable2 = AbstractC22353AkE.A0E(this.A00).getParcelable("THREAD_KEY");
                if (parcelable2 == null) {
                    throw AnonymousClass001.A0O();
                }
                return parcelable2;
            case 28:
                MetaAiThreadSummaryBottomSheet metaAiThreadSummaryBottomSheet2 = (MetaAiThreadSummaryBottomSheet) this.A00;
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                AbstractC93754aD.A13(metaAiThreadSummaryBottomSheet2.requireContext());
                ((EEN) C273418w.A0D(metaAiThreadSummaryBottomSheet2.A02)).A00(metaAiThreadSummaryBottomSheet2.requireContext(), 2132022757);
                metaAiThreadSummaryBottomSheet2.A0z();
                return C0Es.A00;
            case 29:
                MetaAiThreadSummaryBottomSheet metaAiThreadSummaryBottomSheet3 = (MetaAiThreadSummaryBottomSheet) this.A00;
                Application application = (Application) AbstractC22361AkM.A04(metaAiThreadSummaryBottomSheet3);
                FbUserSession fbUserSession = metaAiThreadSummaryBottomSheet3.fbUserSession;
                CHG chg3 = MigBottomSheetDialogFragment.A00;
                return new C27976DGy(application, fbUserSession, (ThreadKey) metaAiThreadSummaryBottomSheet3.A04.getValue(), new C22443Alj(metaAiThreadSummaryBottomSheet3, 28), metaAiThreadSummaryBottomSheet3.requireArguments().getLong("ENTRY_POINT_TYPE_ARG"));
            case 30:
                AbstractC272018e.A05(83151);
                C23139Axq c23139Axq = (C23139Axq) this.A00;
                ThreadKey threadKey = c23139Axq.A04;
                long jA0x = threadKey.A0x();
                long j = c23139Axq.A00;
                long jA02 = C140686i6.A00.A02(threadKey);
                boolean zA15 = threadKey.A15();
                if (zA15) {
                    z = C18N.A1X(C1CO.A03(), 72339764802095948L) ? false : true;
                }
                return new C140706i8(jA0x, j, jA02, zA15, z);
            case 31:
                C23139Axq c23139Axq2 = (C23139Axq) this.A00;
                Application application2 = c23139Axq2.A01;
                FbUserSession fbUserSession2 = c23139Axq2.A02;
                D8O d8o = (D8O) C273418w.A0D(c23139Axq2.A03);
                ThreadKey threadKey2 = c23139Axq2.A04;
                C24750yX.A0C(c23139Axq2.A05.A01.toString());
                return new MetaAiThreadSummaryRepository(application2, fbUserSession2, threadKey2, d8o, c23139Axq2.A07, c23139Axq2.A00);
            case 32:
                MetaAiThreadSummaryRepository metaAiThreadSummaryRepository = (MetaAiThreadSummaryRepository) this.A00;
                return new DAw(metaAiThreadSummaryRepository.A01, metaAiThreadSummaryRepository.A02, (C2AU) C273418w.A0D(metaAiThreadSummaryRepository.A05), C18P.A0i(), metaAiThreadSummaryRepository.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C1XD c1xd = SecureMessageOverWAPushNotificationHandlerImplementation.A00((SecureMessageOverWAPushNotificationHandlerImplementation) this.A00).A00.A06;
                InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c1xd);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0I);
                C18P.A19(mailboxFutureImplA04, interfaceExecutorC879147rA0I, new C56232Ryg(c1xd, mailboxFutureImplA04, 0));
                return C0Es.A00;
            case 34:
                ((C195869Lh) this.A00).A02.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C23019AvY c23019AvY = (C23019AvY) this.A00;
                ValueAnimator valueAnimator = c23019AvY.A04;
                if (valueAnimator != null) {
                    valueAnimator.pause();
                }
                ValueAnimator valueAnimator2 = c23019AvY.A04;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                c23019AvY.A04 = null;
                c23019AvY.A0A.A07();
                c23019AvY.A06 = null;
                c23019AvY.A05 = null;
                c23019AvY.A08 = false;
                return C0Es.A00;
            case 36:
                AbstractC22361AkM.A1K((C1075453g) this.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return ((C24432Bfh) this.A00).A02;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                ((Handler) AbstractC22354AkF.A0w(this.A00)).removeCallbacksAndMessages(null);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return ((C24918BnX) this.A00).A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return ((C24700Bk1) this.A00).A03;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new C27541Cwy(AnonymousClass001.A09(), new C22439Ald(this.A00, 47), 200L);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new ENT(((RsysBridge) this.A00).A01);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                INY iny = (INY) this.A00;
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(iny.A02.CsG(EnumC41021qm.A0F));
                gradientDrawable.setCornerRadius(90.0f);
                return gradientDrawable;
            case 44:
                return new C51310OqA((HeraMessengerPluginImplementation) this.A00);
            case 45:
                return new C51257Ooh((HeraMessengerPluginImplementation) this.A00);
            case 46:
                return new C51250OoV((HeraMessengerPluginImplementation) this.A00);
            case 47:
                return ((HeraMessengerPluginImplementation) this.A00).A0J.A00.get();
            default:
                return ((HeraMessengerPluginImplementation) this.A00).A0c;
        }
    }
}
