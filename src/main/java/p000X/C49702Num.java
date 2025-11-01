package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import com.facebook.inject.FbInjector;
import com.facebook.payments.confirmation.ConfirmationCommonParams;
import com.facebook.payments.confirmation.ConfirmationCommonParamsCore;
import com.facebook.payments.confirmation.ConfirmationData;
import com.facebook.payments.confirmation.ConfirmationMessageParams;
import com.facebook.payments.confirmation.ConfirmationViewParams;
import com.facebook.payments.confirmation.HeroImageParams;
import com.facebook.payments.confirmation.InviteFriendsActionData;
import com.facebook.payments.confirmation.PostPurchaseAction;
import com.facebook.payments.confirmation.PostPurchaseActionSpec$PostPurchaseActionData;
import com.facebook.payments.confirmation.SimpleConfirmationData;
import com.facebook.payments.confirmation.SubscriptionConfirmationViewParam;
import com.facebook.payments.confirmation.ViewPurchasedItemsActionData;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Num */
/* loaded from: classes9.dex */
public final class C49702Num implements OUC {
    public final Context A00 = FbInjector.A00();
    public final NOr A01 = AbstractC44814L6t.A0W();

    private void A00(PostPurchaseAction postPurchaseAction, ImmutableList.Builder builder, boolean z) throws Resources.NotFoundException {
        PostPurchaseActionSpec$PostPurchaseActionData postPurchaseActionSpec$PostPurchaseActionData = postPurchaseAction.A00;
        Preconditions.checkArgument(AnonymousClass001.A1S(postPurchaseActionSpec$PostPurchaseActionData));
        String string = postPurchaseAction.A02;
        if (string == null) {
            string = this.A00.getResources().getString(2132024420);
        }
        String str = ((InviteFriendsActionData) postPurchaseActionSpec$PostPurchaseActionData).A00;
        C49709Nut c49709Nut = new C49709Nut();
        c49709Nut.A01 = str;
        c49709Nut.A00 = string;
        c49709Nut.A02 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        builder.add((Object) c49709Nut);
    }

    private void A01(SimpleConfirmationData simpleConfirmationData, ImmutableList.Builder builder) throws Resources.NotFoundException {
        Resources resources;
        int i;
        if (NOr.A01() || simpleConfirmationData.A00.A02.A0A) {
            if (!NOr.A01() || NOr.A03()) {
                resources = this.A00.getResources();
                i = 2132020698;
            } else {
                resources = this.A00.getResources();
                i = 2132025090;
            }
            String string = resources.getString(i);
            boolean zContains = simpleConfirmationData.A01.contains(MGl.ACTIVATE_SECURITY_PIN);
            boolean zA01 = NOr.A01();
            C49708Nus c49708Nus = new C49708Nus();
            c49708Nus.A00 = string;
            c49708Nus.A01 = zContains;
            c49708Nus.A02 = zA01;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            builder.add((Object) c49708Nus);
        }
    }

    private void A02(SimpleConfirmationData simpleConfirmationData, ImmutableList.Builder builder) {
        if (NOr.A02()) {
            ConfirmationCommonParams confirmationCommonParams = simpleConfirmationData.A00;
            if ("BACKLOADED".equals(confirmationCommonParams.A04)) {
                if (simpleConfirmationData.A01.contains(MGl.BACKLOADED_CREATE_PIN)) {
                    return;
                }
                ConfirmationCommonParamsCore confirmationCommonParamsCore = confirmationCommonParams.A02;
                PaymentsLoggingSessionData paymentsLoggingSessionData = confirmationCommonParamsCore.A05;
                PaymentItemType paymentItemType = confirmationCommonParamsCore.A06;
                C49696Nug c49696Nug = new C49696Nug();
                c49696Nug.A00 = paymentsLoggingSessionData;
                c49696Nug.A01 = paymentItemType;
                builder.add((Object) c49696Nug);
            }
        }
    }

    private void A03(SimpleConfirmationData simpleConfirmationData, ImmutableList.Builder builder, String str) throws Resources.NotFoundException {
        if (str == null) {
            str = this.A00.getResources().getString(2132020699);
        }
        ConfirmationCommonParamsCore confirmationCommonParamsCore = simpleConfirmationData.A00.A02;
        PaymentItemType paymentItemType = confirmationCommonParamsCore.A06;
        String str2 = confirmationCommonParamsCore.A08;
        String str3 = confirmationCommonParamsCore.A07;
        C49710Nuu c49710Nuu = new C49710Nuu();
        c49710Nuu.A00 = paymentItemType;
        c49710Nuu.A01 = str2;
        c49710Nuu.A02 = str;
        c49710Nuu.A03 = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        builder.add((Object) c49710Nuu);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A04(ConfirmationMessageParams confirmationMessageParams, ImmutableList.Builder builder) {
        C48106Mtp c48106Mtp;
        boolean z;
        if (confirmationMessageParams == null) {
            c48106Mtp = new C48106Mtp();
            c48106Mtp.A01 = this.A00.getResources().getString(2132020707);
        } else {
            int iIntValue = confirmationMessageParams.A02.intValue();
            if (iIntValue == 0) {
                c48106Mtp = new C48106Mtp();
                c48106Mtp.A02 = confirmationMessageParams.A04;
            } else {
                if (iIntValue != 1) {
                    throw AbstractC44814L6t.A0s("Unsupported ", "DEFAULT");
                }
                Lf3 lf3 = confirmationMessageParams.A00;
                c48106Mtp = new C48106Mtp();
                if (lf3 != null) {
                    c48106Mtp.A00 = lf3;
                } else {
                    String str = confirmationMessageParams.A03;
                    ImmutableList immutableList = confirmationMessageParams.A01;
                    if (immutableList != null) {
                        Preconditions.checkState(AnonymousClass001.A1O(immutableList.size() % 2));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                        for (int i = 0; i < immutableList.size(); i += 2) {
                            spannableStringBuilder.setSpan(new StyleSpan(1), AbstractC93754aD.A06(immutableList, i), AbstractC93754aD.A06(immutableList, i) + AbstractC93754aD.A06(immutableList, i + 1), 17);
                        }
                        str = spannableStringBuilder;
                    }
                    c48106Mtp.A01 = str;
                }
                c48106Mtp.A03 = confirmationMessageParams.A05;
            }
        }
        C49698Nui c49698Nui = new C49698Nui();
        if (c48106Mtp.A01 != null) {
            z = c48106Mtp.A00 == null;
        }
        Preconditions.checkArgument(z);
        Preconditions.checkArgument(c48106Mtp.A02 == null || c48106Mtp.A03 == null);
        c49698Nui.A02 = c48106Mtp.A02;
        c49698Nui.A01 = c48106Mtp.A01;
        c49698Nui.A00 = c48106Mtp.A00;
        c49698Nui.A03 = c48106Mtp.A03;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        builder.add((Object) c49698Nui);
    }

    public void A05(PostPurchaseAction postPurchaseAction, ImmutableList.Builder builder) {
        String str;
        if (postPurchaseAction != null) {
            int iIntValue = postPurchaseAction.A01.intValue();
            if (iIntValue == 0) {
                A00(postPurchaseAction, builder, true);
                return;
            }
            switch (iIntValue) {
                case 1:
                    str = "SEE_RECEIPT";
                    break;
                case 2:
                    str = "VIEW_PURCHASED_ITEMS";
                    break;
                case 3:
                    str = "SHARE";
                    break;
                default:
                    str = "INVITE_FRIENDS";
                    break;
            }
            throw AbstractC44814L6t.A0s("Unsupported primary action", str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A06(SimpleConfirmationData simpleConfirmationData, ImmutableList.Builder builder, ImmutableList immutableList) {
        Object obj;
        SubscriptionConfirmationViewParam subscriptionConfirmationViewParam = simpleConfirmationData.A00.A02.A03;
        if (subscriptionConfirmationViewParam != null) {
            C49705Nup c49705Nup = new C49705Nup();
            c49705Nup.A00 = subscriptionConfirmationViewParam;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            builder.add((Object) c49705Nup);
        }
        if (immutableList != null) {
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                PostPurchaseAction postPurchaseAction = (PostPurchaseAction) it.next();
                int iIntValue = postPurchaseAction.A01.intValue();
                if (iIntValue == 0) {
                    A00(postPurchaseAction, builder, false);
                } else if (iIntValue != 1) {
                    if (iIntValue == 2) {
                        String str = postPurchaseAction.A02;
                        if (str != null) {
                            boolean z = postPurchaseAction.A00 != null;
                            Preconditions.checkArgument(z);
                            int i = ((ViewPurchasedItemsActionData) postPurchaseAction.A00).A00;
                            C49707Nur c49707Nur = new C49707Nur();
                            c49707Nur.A01 = str;
                            c49707Nur.A00 = i;
                            obj = c49707Nur;
                        }
                    } else {
                        if (iIntValue != 3) {
                            throw AbstractC44814L6t.A0s("Unsupported secondary action", "INVITE_FRIENDS");
                        }
                        boolean zContains = simpleConfirmationData.A01.contains(MGl.SHARE_ON_FB);
                        String str2 = postPurchaseAction.A02;
                        C49706Nuq c49706Nuq = new C49706Nuq();
                        c49706Nuq.A00 = str2;
                        c49706Nuq.A01 = zContains;
                        obj = c49706Nuq;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builder.add(obj);
                } else {
                    A03(simpleConfirmationData, builder, postPurchaseAction.A02);
                }
            }
        }
        AbstractC93744aC.A17(this.A00);
        A01(simpleConfirmationData, builder);
        A02(simpleConfirmationData, builder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.OUC
    public /* bridge */ /* synthetic */ ImmutableList Aft(ConfirmationData confirmationData) throws Resources.NotFoundException {
        Object obj;
        String str;
        String str2;
        SimpleConfirmationData simpleConfirmationData = (SimpleConfirmationData) confirmationData;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        ConfirmationViewParams confirmationViewParams = simpleConfirmationData.A00.A02.A02;
        if (confirmationViewParams != null) {
            HeroImageParams heroImageParams = confirmationViewParams.A03;
            if (heroImageParams != null && (str2 = heroImageParams.A01) != null) {
                Integer numA00 = heroImageParams.A00();
                C49695Nuf c49695Nuf = new C49695Nuf();
                c49695Nuf.A01 = str2;
                c49695Nuf.A00 = numA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builderA0x.add((Object) c49695Nuf);
            }
            ConfirmationMessageParams confirmationMessageParams = confirmationViewParams.A01;
            A04(confirmationMessageParams, builderA0x);
            A05(confirmationViewParams.A04, builderA0x);
            A06(simpleConfirmationData, builderA0x, confirmationViewParams.A05);
            if (confirmationMessageParams != null && confirmationMessageParams.A02 == C0RG.A01 && (str = confirmationMessageParams.A04) != null) {
                C49693Nud c49693Nud = new C49693Nud();
                c49693Nud.A00 = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builderA0x.add((Object) c49693Nud);
            }
        } else {
            ImmutableList.Builder builder = ImmutableList.builder();
            builder.add((Object) MGl.PRODUCT_PURCHASE_SECTION);
            ConfirmationCommonParams confirmationCommonParams = simpleConfirmationData.A00;
            if (confirmationCommonParams.A02.A03 != null) {
                builder.add((Object) MGl.SUBSCRIPTION_INFORMATION);
            }
            builder.add((Object) MGl.SEE_RECEIPT);
            if (confirmationCommonParams.A02.A0A) {
                builder.add((Object) MGl.ACTIVATE_SECURITY_PIN);
            }
            ImmutableList immutableListBuild = builder.build();
            for (int i = 0; i < immutableListBuild.size(); i++) {
                MGl mGl = (MGl) immutableListBuild.get(i);
                int iOrdinal = mGl.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 2) {
                        String string = this.A00.getResources().getString(2132020707);
                        C49694Nue c49694Nue = new C49694Nue();
                        c49694Nue.A00 = string;
                        obj = c49694Nue;
                    } else if (iOrdinal == 4) {
                        SubscriptionConfirmationViewParam subscriptionConfirmationViewParam = simpleConfirmationData.A00.A02.A03;
                        if (subscriptionConfirmationViewParam != null) {
                            C49705Nup c49705Nup = new C49705Nup();
                            c49705Nup.A00 = subscriptionConfirmationViewParam;
                            obj = c49705Nup;
                        }
                    } else {
                        if (iOrdinal != 5) {
                            throw AnonymousClass001.A0q(AnonymousClass001.A0Z(mGl, "Unsupported ", AnonymousClass001.A0k()));
                        }
                        A03(simpleConfirmationData, builderA0x, null);
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builderA0x.add(obj);
                } else if (!NOr.A01()) {
                    A01(simpleConfirmationData, builderA0x);
                }
                if (NOr.A01()) {
                    A01(simpleConfirmationData, builderA0x);
                }
                A02(simpleConfirmationData, builderA0x);
            }
        }
        return builderA0x.build();
    }
}
