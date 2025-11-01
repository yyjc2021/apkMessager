package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.messaging.msys.thread.customization.theme.creation.CustomThemeCreationFragment;
import com.facebook.messaging.quickpromotion.model.MessengerQuickPromotionViewModel;
import com.facebook.messaging.quickpromotion.plugins.threadviewmsys.banner.ThreadViewMsysQpBanner;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.google.common.util.concurrent.SettableFuture;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.DcE, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28524DcE implements C4LW {

    /* renamed from: $t */
    public final int f1389$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C28524DcE(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f1389$t = i;
        this.A02 = obj4;
        this.A03 = obj3;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C0NH c0nhA06;
        String str;
        String str2;
        switch (this.f1389$t) {
            case 0:
                c0nhA06 = C273418w.A06(((CUP) this.A03).A02);
                str = "GamingLoginOpenGamingProfileCardInformationDialogHelper";
                str2 = "Fetch failed for NT Gaming Profile Card Information Dialog";
                break;
            case 1:
                c0nhA06 = C273418w.A06(((CX9) this.A03).A02);
                str = "GamingLoginWinbackExperienceHelper";
                str2 = "Fetch failed for NT Winback dialog";
                break;
            case 2:
                C24750yX.A0G(th, 0);
                String strA1C = AbstractC10760Rg.A1C("[Debugging] onFailure, ", th);
                Context context = (Context) this.A00;
                C1CI c1ci = (C1CI) this.A02;
                if (C18N.A1X(AbstractC93744aC.A0L(((C23D) this.A01).A00), 36324024482157686L)) {
                    c1ci.A06(new RunnableC28722Dfj(context, strA1C));
                }
                th.getMessage();
                return;
            case 3:
                C24750yX.A0G(th, 0);
                ((AbstractC62992t9) this.A02).setException(th);
                return;
            default:
                C24750yX.A0G(th, 0);
                C18960nH.A0H("ThreadViewMsysQpBanner", "Failed to fetch Msys QP banner", th);
                return;
        }
        c0nhA06.softReport(str, str2, th);
        AbstractC165617oR.A1Z((Function1) this.A02, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0075  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        C58462jc c58462jc;
        Object obj2;
        Context context;
        FbUserSession fbUserSession;
        Function1 function1;
        C36705Hbs c36705Hbs;
        HT4 ht4A0J;
        boolean z;
        Object obj3;
        HT4 ht4A0J2;
        boolean z2;
        switch (this.f1389$t) {
            case 0:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                c58462jc = null;
                if (abstractC1519679d != null && (obj2 = abstractC1519679d.A03) != null) {
                    CUP cup = (CUP) this.A03;
                    context = (Context) this.A00;
                    fbUserSession = (FbUserSession) this.A01;
                    HT4 ht4 = (HT4) obj2;
                    if (ht4 != null && (ht4A0J = C18N.A0J(ht4, C23424B7t.class, 138906628, -437238491)) != null) {
                        c58462jc = (C58462jc) AbstractC165607oQ.A0H(ht4A0J, C58462jc.class, -650232105, -988564847);
                    }
                    function1 = (Function1) this.A02;
                    if (c58462jc != null) {
                        c36705Hbs = cup.A04;
                        new C42607KEb(c58462jc, c36705Hbs.A01(fbUserSession, c58462jc.A0t(642643451)).A00(context)).A00();
                        z = true;
                        AbstractC165617oR.A1Z(function1, z);
                        break;
                    }
                    AbstractC165617oR.A1Z(function1, false);
                    z = true;
                    AbstractC165617oR.A1Z(function1, z);
                }
                function1 = (Function1) this.A02;
                z = false;
                AbstractC165617oR.A1Z(function1, z);
                break;
            case 1:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                c58462jc = null;
                if (abstractC1519679d2 != null && (obj3 = abstractC1519679d2.A03) != null) {
                    CX9 cx9 = (CX9) this.A03;
                    context = (Context) this.A00;
                    fbUserSession = (FbUserSession) this.A01;
                    HT4 ht42 = (HT4) obj3;
                    if (ht42 != null && (ht4A0J2 = C18N.A0J(ht42, C23428B7x.class, 1838877490, 1914353041)) != null) {
                        c58462jc = (C58462jc) AbstractC165607oQ.A0H(ht4A0J2, C58462jc.class, -650232105, -988564847);
                    }
                    function1 = (Function1) this.A02;
                    if (c58462jc != null) {
                        c36705Hbs = cx9.A04;
                        new C42607KEb(c58462jc, c36705Hbs.A01(fbUserSession, c58462jc.A0t(642643451)).A00(context)).A00();
                        z = true;
                        AbstractC165617oR.A1Z(function1, z);
                        break;
                    }
                    AbstractC165617oR.A1Z(function1, false);
                    z = true;
                    AbstractC165617oR.A1Z(function1, z);
                }
                function1 = (Function1) this.A02;
                z = false;
                AbstractC165617oR.A1Z(function1, z);
                break;
            case 2:
                Context context2 = (Context) this.A00;
                C1CI c1ci = (C1CI) this.A02;
                if (C18N.A1X(AbstractC93744aC.A0L(((C23D) this.A01).A00), 36324024482157686L)) {
                    c1ci.A06(new RunnableC28722Dfj(context2, "[Debugging] Successfully Sent to friends"));
                    break;
                }
                break;
            case 3:
                C24750yX.A0G(obj, 0);
                CustomThemeCreationFragment customThemeCreationFragment = (CustomThemeCreationFragment) this.A03;
                boolean zIsAdded = customThemeCreationFragment.isAdded();
                AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) this.A02;
                if (!zIsAdded) {
                    abstractC62992t9.setException(AnonymousClass001.A0P("Fragment is not added"));
                    break;
                } else {
                    CHG chg = MigBottomSheetDialogFragment.A00;
                    C27150Cph c27150Cph = (C27150Cph) C273418w.A0D(customThemeCreationFragment.A02);
                    Object obj4 = this.A00;
                    FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                    C24750yX.A0G(fbUserSession2, 1);
                    SettableFuture settableFutureA0f = C18N.A0f();
                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    GraphQlQueryParamSet.A00(AbstractC93734aB.A0Q(GraphQlCallInput.A02, obj, "file_handle"), graphQlQueryParamSetA0U, "input");
                    C273418w.A0J(c27150Cph.A00, new C28520DcA(9, obj4, c27150Cph, settableFutureA0f), AbstractC22361AkM.A0h(fbUserSession2, graphQlQueryParamSetA0U, new C84803wu(BC6.class, "MsgrCustomThemeUploadMutation", null, null, "fbandroid", 1662544978, 0, 976432477L, 976432477L, false, true)));
                    abstractC62992t9.setFuture(settableFutureA0f);
                    break;
                }
            default:
                C86253zw c86253zw = (C86253zw) obj;
                ThreadViewMsysQpBanner threadViewMsysQpBanner = (ThreadViewMsysQpBanner) this.A03;
                C27240CrE c27240CrE = (C27240CrE) C273418w.A0D(threadViewMsysQpBanner.A07);
                Context context3 = threadViewMsysQpBanner.A04;
                FbUserSession fbUserSession3 = threadViewMsysQpBanner.A05;
                LC1 lc1 = (LC1) this.A00;
                InterstitialTrigger interstitialTrigger = (InterstitialTrigger) this.A02;
                Object obj5 = this.A01;
                C24750yX.A0G(obj5, 5);
                if (c86253zw != null) {
                    InterstitialTriggerContext interstitialTriggerContext = interstitialTrigger.A01;
                    String strA00 = interstitialTriggerContext != null ? interstitialTriggerContext.A00("client_context_id") : null;
                    if (c86253zw.equals(c27240CrE.A02)) {
                        z2 = C24750yX.areEqual(interstitialTriggerContext, c27240CrE.A00);
                    }
                    if (!c86253zw.equals(c27240CrE.A02) || !C24750yX.areEqual(interstitialTriggerContext, c27240CrE.A00)) {
                        c27240CrE.A02 = c86253zw;
                        c27240CrE.A00 = interstitialTriggerContext;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        MessengerQuickPromotionViewModel messengerQuickPromotionViewModel = new MessengerQuickPromotionViewModel(interstitialTriggerContext, c86253zw);
                        c27240CrE.A01 = messengerQuickPromotionViewModel;
                        C27294Cs9 c27294Cs9 = null;
                        C27294Cs9 c27294Cs92 = null;
                        C2N6.A07(lc1, "updateHandler");
                        String strValueOf = String.valueOf(messengerQuickPromotionViewModel.A09);
                        String strValueOf2 = String.valueOf(messengerQuickPromotionViewModel.A05);
                        String strValueOf3 = String.valueOf(messengerQuickPromotionViewModel.A06);
                        String str = messengerQuickPromotionViewModel.A07;
                        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession3, 115545);
                        if (str != null && str.length() > 0) {
                            c27294Cs92 = new C27294Cs9(new GaL(c273418wA02, context3, messengerQuickPromotionViewModel, interstitialTriggerContext, lc1, strA00, 3), MFO.PRIMARY, str);
                        }
                        String str2 = messengerQuickPromotionViewModel.A08;
                        if (str2 != null && str2.length() > 0) {
                            c27294Cs9 = new C27294Cs9(new GaL(c273418wA02, context3, messengerQuickPromotionViewModel, interstitialTriggerContext, lc1, strA00, 4), MFO.SECONDARY, str2);
                        }
                        lc1.A01(new C6Y8(new DR5(context3, c273418wA02, messengerQuickPromotionViewModel, strA00), lc1, c27294Cs9, c27294Cs92, null, null, strValueOf2, strValueOf3, strValueOf));
                    }
                    if (c27240CrE.A02 != null && obj5 != C0RG.A00) {
                        if (obj5 != C0RG.A01 || !z2) {
                            C23Q c23q = (C23Q) C1C7.A02(null, fbUserSession3, 115545);
                            C86253zw c86253zw2 = c27240CrE.A02;
                            c23q.A04(strA00, null, Long.parseLong(String.valueOf(c86253zw2 != null ? Long.valueOf(c86253zw2.mResultSet.getLong(0, 0)) : null)));
                            break;
                        }
                    }
                } else {
                    C86253zw c86253zw3 = c27240CrE.A02;
                    if (c86253zw3 != null) {
                        Integer numValueOf = Integer.valueOf(c86253zw3.mResultSet.getInteger(0, 2));
                        if (numValueOf != null) {
                            Object objA00 = AbstractC479329b.A00(interstitialTrigger.A00);
                            if (objA00 == null) {
                                objA00 = false;
                            }
                            if (!objA00.equals(numValueOf)) {
                            }
                        }
                    }
                    lc1.A00();
                    c27240CrE.A02 = null;
                    c27240CrE.A00 = null;
                    c27240CrE.A01 = null;
                    break;
                }
                break;
        }
    }
}
