package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.messaging.groups.threadactions.AdminActionDialogFragment;
import com.facebook.messaging.integrity.frx.model.AdditionalAction;
import com.facebook.messaging.integrity.frx.model.AdditionalActionsPage;
import com.facebook.messaging.integrity.frx.model.FRXPage;
import com.facebook.messaging.integrity.frx.model.ProactiveWarningAdditionalActionsPageConfig;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.phoneconfirmation.protocol.ResponseConfirmationCodeParams;
import com.facebook.messaging.service.model.RemoveMemberParams;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.HashSet;

/* renamed from: X.EYk */
/* loaded from: classes7.dex */
public final class C30625EYk extends N1H {

    /* renamed from: $t */
    public final int f1715$t;
    public final Object A00;
    public final Object A01;

    public C30625EYk(Object obj, Object obj2, int i) {
        this.f1715$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.N1H
    public void A01(OperationResult operationResult) {
        RemoveMemberParams removeMemberParams;
        AdditionalActionsPage additionalActionsPage;
        ImmutableList immutableListM413of;
        FLF[] flfArr;
        FLF flf;
        switch (this.f1715$t) {
            case 0:
                AdminActionDialogFragment adminActionDialogFragment = (AdminActionDialogFragment) this.A01;
                HQ1 hq1 = adminActionDialogFragment.A03;
                if (hq1 != null) {
                    hq1.onSuccess();
                }
                adminActionDialogFragment.A10();
                Bundle bundle = (Bundle) this.A00;
                if (adminActionDialogFragment.A01 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (C18N.A1X(C1CO.A08(), 36319476110605645L)) {
                    String str = adminActionDialogFragment.A09;
                    if (str == null || str.equals("remove_member")) {
                        String strA00 = C18M.A00(236);
                        if (bundle.containsKey(strA00) && (removeMemberParams = (RemoveMemberParams) bundle.getParcelable(strA00)) != null && removeMemberParams.A03) {
                            if (adminActionDialogFragment.A04 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            C1OF c1of = (C1OF) C273418w.A0D(adminActionDialogFragment.A0F);
                            FbUserSession fbUserSession = adminActionDialogFragment.A01;
                            if (fbUserSession == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            c1of.A0B(fbUserSession, ImmutableList.m411of((Object) adminActionDialogFragment.A04), "AdminActionDialogFragment");
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                FeedbackReportFragment feedbackReportFragment = (FeedbackReportFragment) this.A01;
                FRXPage fRXPageA06 = FeedbackReportFragment.A06(feedbackReportFragment);
                if (fRXPageA06 == null || (additionalActionsPage = fRXPageA06.A01) == null) {
                    return;
                }
                boolean zA11 = ((ThreadKey) this.A00).A11();
                GSC gsc = feedbackReportFragment.A0E;
                if (zA11) {
                    if (gsc == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (feedbackReportFragment.A00 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    immutableListM413of = ImmutableList.m413of((Object) FLF.A0C, (Object) FLF.A03, (Object) FLF.A0G);
                    C24750yX.A0C(immutableListM413of);
                    flfArr = new FLF[1];
                    flf = FLF.A0A;
                } else {
                    if (gsc == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (feedbackReportFragment.A00 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    immutableListM413of = ImmutableList.m413of((Object) FLF.A0C, (Object) FLF.A03, (Object) FLF.A0G);
                    C24750yX.A0C(immutableListM413of);
                    flfArr = new FLF[1];
                    flf = FLF.A0B;
                }
                flfArr[0] = flf;
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                C4GG c4ggA0e = C18N.A0e(additionalActionsPage.A01);
                while (c4ggA0e.hasNext()) {
                    AdditionalAction additionalAction = (AdditionalAction) c4ggA0e.next();
                    if (!immutableListM413of.contains(additionalAction.A01())) {
                        builderA0x.add((Object) additionalAction);
                    }
                }
                new HashSet();
                String str2 = additionalActionsPage.A05;
                String str3 = additionalActionsPage.A06;
                ImmutableList immutableList = additionalActionsPage.A02;
                String str4 = additionalActionsPage.A07;
                ImmutableList immutableList2 = additionalActionsPage.A03;
                Integer num = additionalActionsPage.A04;
                ProactiveWarningAdditionalActionsPageConfig proactiveWarningAdditionalActionsPageConfig = additionalActionsPage.A00;
                boolean z = additionalActionsPage.A0C;
                boolean z2 = additionalActionsPage.A0D;
                String str5 = additionalActionsPage.A08;
                String str6 = additionalActionsPage.A09;
                String str7 = additionalActionsPage.A0A;
                HashSet hashSetA0y = C18N.A0y(additionalActionsPage.A0B);
                ImmutableList immutableListBuild = builderA0x.build();
                C2N6.A07(immutableListBuild, "additionalActions");
                FeedbackReportFragment.A0B(gsc.A06(new AdditionalActionsPage(proactiveWarningAdditionalActionsPageConfig, immutableListBuild, immutableList, immutableList2, num, str2, str3, str4, str5, str6, str7, hashSetA0y, z, z2), (FLF[]) Arrays.copyOf(flfArr, 1)), feedbackReportFragment);
                return;
            case 2:
                HQ8 hq8 = ((GD0) this.A00).A03;
                if (hq8 != null) {
                    hq8.CPa((ResponseConfirmationCodeParams) operationResult.A09());
                    return;
                }
                return;
            case 3:
                C32798Fc6 c32798Fc6 = (C32798Fc6) this.A01;
                ((C1OF) C273418w.A0D(c32798Fc6.A03)).A0B(c32798Fc6.A00, ImmutableList.m411of(this.A00), "ChannelsDirectJoinToast");
                return;
            default:
                AbstractC36680HbT.A00((C36624HaZ) this.A01, new C44871L9k(C24750yX.A07(AnonymousClass001.A0K())), (InterfaceC44543KyP) this.A00);
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x012b  */
    @Override // p000X.N1H
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(ServiceException serviceException) {
        C125865w9 c125865w9;
        Context contextA09;
        GD1 gd1;
        int i;
        C125865w9 c125865w92;
        GD1 gd1A00;
        ApiErrorResult apiErrorResult;
        switch (this.f1715$t) {
            case 0:
                C24750yX.A0G(serviceException, 0);
                AdminActionDialogFragment adminActionDialogFragment = (AdminActionDialogFragment) this.A01;
                HQ1 hq1 = adminActionDialogFragment.A03;
                if (hq1 != null) {
                    hq1.C4K();
                }
                if (serviceException.getCause() instanceof C79183m8) {
                    C79183m8 c79183m8 = (C79183m8) serviceException.getCause();
                    if (c79183m8 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    if (C18O.A1Z(adminActionDialogFragment.A0J, c79183m8.result.mErrorSubCode)) {
                        C79183m8 c79183m82 = (C79183m8) serviceException.getCause();
                        C24750yX.A0F(c79183m82);
                        ApiErrorResult apiErrorResult2 = c79183m82.result;
                        String str = apiErrorResult2.mErrorUserTitle;
                        String strA04 = apiErrorResult2.A04();
                        if (str != null && strA04 != null) {
                            c125865w9 = (C125865w9) C273418w.A0D(adminActionDialogFragment.A0D);
                            contextA09 = ECF.A09(adminActionDialogFragment);
                            gd1 = new GD1(AbstractC93744aC.A05(adminActionDialogFragment));
                            gd1.A05 = str;
                            gd1.A04 = strA04;
                            i = 35;
                        }
                    }
                } else {
                    c125865w9 = (C125865w9) C273418w.A0D(adminActionDialogFragment.A0D);
                    contextA09 = ECF.A09(adminActionDialogFragment);
                    gd1 = new GD1(AbstractC93744aC.A05(adminActionDialogFragment));
                    gd1.A05 = AbstractC22360AkL.A0q(adminActionDialogFragment.requireContext());
                    gd1.A03 = serviceException;
                    i = 34;
                }
                gd1.A02 = GUS.A00(adminActionDialogFragment, i);
                c125865w9.A01(contextA09, new GRP(gd1));
                return;
            case 1:
            case 3:
            default:
                return;
            case 2:
                GD0 gd0 = (GD0) this.A00;
                if (serviceException.errorCode != EnumC37701k2.API_ERROR || (apiErrorResult = (ApiErrorResult) serviceException.result.A0A()) == null) {
                    Context context = gd0.A00;
                    c125865w92 = (C125865w9) C28231Dh.A01(context, 49309);
                    C125865w9 c125865w93 = (C125865w9) C28231Dh.A01(context, 49309);
                    int iAjy = ((MigColorScheme) AbstractC272018e.A09(gd0.A02, 66203)).Ajy();
                    gd1A00 = GRP.A00(c125865w93.A00);
                    gd1A00.A00 = iAjy;
                    gd1A00.A03 = serviceException;
                    GRP.A01(gd1A00, c125865w92);
                } else {
                    int iA00 = apiErrorResult.A00();
                    C18960nH.A03(GD0.class, AbstractC10760Rg.A0I(iA00, "Error: ", " (", apiErrorResult.A03(), ")"));
                    if (iA00 == 3309) {
                        gd0.A04.A02(C0RG.A01);
                    } else {
                        if (iA00 == 3304) {
                            Context context2 = gd0.A00;
                            c125865w92 = (C125865w9) C28231Dh.A01(context2, 49309);
                            gd1A00 = new GD1(context2.getResources());
                            gd1A00.A01(2132029678);
                            gd1A00.A00(2132029677);
                            gd1A00.A00 = ((MigColorScheme) AbstractC272018e.A09(gd0.A02, 66203)).Ajy();
                        }
                        GRP.A01(gd1A00, c125865w92);
                    }
                }
                HQ8 hq8 = gd0.A03;
                if (hq8 != null) {
                    hq8.CPZ(serviceException);
                    return;
                }
                return;
            case 4:
                AbstractC36680HbT.A00((C36624HaZ) this.A01, new C44871L9k(C24750yX.A07(C18N.A0g())), (InterfaceC44543KyP) this.A00);
                return;
        }
    }
}
