package p000X;

import android.content.ComponentName;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.service.chooser.ChooserTarget;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.messaging.browser.MessengerBrowserLiteCallbackService;
import com.facebook.messaging.sharing.ShareLauncherActivity;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.p2p.model.Address;
import com.facebook.payments.p2p.model.PaymentCard;
import com.facebook.payments.paymentmethods.model.PayPalBillingAgreement;
import com.facebook.payments.paymentmethods.model.StoredValueAccountPaymentMethod;
import com.facebook.payments.paymentmethods.model.VerifyField;
import com.facebook.user.model.User;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.AbstractCollection;
import java.util.Currency;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class O46 implements Function {

    /* renamed from: $t */
    public final int f2987$t;
    public final Object A00;
    public final Object A01;

    public O46(Object obj, Object obj2, int i) {
        this.f2987$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) throws NumberFormatException {
        Tree result;
        TreeBuilderJNI treeBuilderJNI;
        Object obj2;
        CurrencyAmount currencyAmount;
        PaymentCard paymentCard;
        ImmutableList immutableListA0R;
        switch (this.f2987$t) {
            case 0:
                Boolean bool = (Boolean) obj;
                MessengerBrowserLiteCallbackService messengerBrowserLiteCallbackService = (MessengerBrowserLiteCallbackService) this.A01;
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                C24750yX.A0F(bool);
                boolean zBooleanValue = bool.booleanValue();
                MQ6 mq6 = new MQ6();
                mq6.A00 = fbUserSession;
                mq6.A01 = zBooleanValue;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                messengerBrowserLiteCallbackService.A01 = mq6;
                return null;
            case 1:
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putString("ShareType", "ShareType.directShare");
                User user = (User) this.A01;
                bundleA0G.putStringArray(ECE.A00(193), new String[]{user.A17});
                return new ChooserTarget(user.A0a.A00(), Icon.createWithBitmap((Bitmap) obj), 1.0f, new ComponentName(((C121685oA) this.A00).A01, (Class<?>) ShareLauncherActivity.class), bundleA0G);
            case 2:
                C45879Llj c45879Llj = (C45879Llj) obj;
                if (c45879Llj == null || c45879Llj.A0w() == null || c45879Llj.A0w().A0v(GraphQLStringDefUtil.A00(), "GraphQLUserVerificationScreen", -907689876) == null) {
                    return null;
                }
                ((C49728Nvm) this.A00).A05 = ECG.A10(c45879Llj.A0w(), "GraphQLUserVerificationScreen", -907689876);
                HT4 ht4A0J = C18N.A0J(c45879Llj.A0w(), C45675LiG.class, 106629499, 804207669);
                Preconditions.checkNotNull(ht4A0J);
                return AbstractC44813L6s.A0N((C58462jc) AbstractC165607oQ.A0H(ht4A0J, C58462jc.class, -346845387, -1637705107), null);
            case 3:
                ImmutableCollection immutableCollection = (ImmutableCollection) obj;
                if (immutableCollection != null) {
                    C49729Nvn c49729Nvn = (C49729Nvn) this.A00;
                    ImmutableList immutableList = C49729Nvn.A07;
                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                    C4GG it = immutableCollection.iterator();
                    while (it.hasNext()) {
                        C58462jc c58462jcA0S = ECF.A0S(it);
                        String strA0v = c58462jcA0S.A0v(GraphQLStringDefUtil.A00(), "GraphQLPaymentPhaseType", -310905986);
                        if ("ONBOARDING".equals(strA0v) || "DEFAULT".equals(strA0v)) {
                            TreeBuilderJNI treeBuilderJNI2 = null;
                            if ((c58462jcA0S instanceof Tree) && c58462jcA0S.isValidGraphServicesJNIModel()) {
                                treeBuilderJNI2 = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("PaymentPhase", C64Z.class, -1637705107, c58462jcA0S);
                            }
                            ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                            C4GG it2 = c58462jcA0S.A1K(109761319, 1525500545).iterator();
                            int i = 0;
                            while (it2.hasNext()) {
                                C58462jc c58462jcA0S2 = ECF.A0S(it2);
                                ImmutableList immutableList2 = C49729Nvn.A07;
                                String strA1M = c58462jcA0S2.A1M();
                                if (immutableList2.contains(strA1M) && (!(!C18N.A1X(C1CO.A08(), 36310512522035597L)) || !C49729Nvn.A06.contains(strA1M))) {
                                    if (c58462jcA0S2.isValidGraphServicesJNIModel()) {
                                        result = c58462jcA0S2.reinterpret(C58462jc.class, 1525500545);
                                    } else {
                                        String typeName = c58462jcA0S2.getTypeName();
                                        result = (typeName == null || !(c58462jcA0S2 instanceof Tree) || !c58462jcA0S2.isValidGraphServicesJNIModel() || (treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder(typeName, C64Z.class, 1525500545, c58462jcA0S2)) == null) ? null : treeBuilderJNI.getResult(C58462jc.class, 1525500545);
                                    }
                                    builderA0x2.add((Object) result);
                                    i++;
                                }
                            }
                            treeBuilderJNI2.setTreeList("steps", (Iterable) builderA0x2.build());
                            if (i > 0) {
                                c58462jcA0S = (C58462jc) treeBuilderJNI2.getResult(C58462jc.class, -1637705107);
                            }
                        }
                        builderA0x.add((Object) AbstractC44813L6s.A0N(c58462jcA0S, null));
                    }
                    ImmutableList immutableListBuild = builderA0x.build();
                    c49729Nvn.A03 = immutableListBuild;
                    if (!immutableListBuild.isEmpty()) {
                        return C18N.A0p(c49729Nvn.A03);
                    }
                }
                return null;
            case 4:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d != null && (obj2 = abstractC1519679d.A03) != null) {
                    HT4 ht4 = (HT4) obj2;
                    if (ht4.A0O(C45669LiA.class, 418412598) != null && AbstractC165607oQ.A0F(ht4, C45669LiA.class, 418412598).A0L(-1062319133, C45668Li9.class, -92382479) != null && !AbstractC165607oQ.A0x(C18N.A0J(AbstractC165607oQ.A0F(ht4, C45669LiA.class, 418412598), C45668Li9.class, -1062319133, -92382479), C45906LmC.class, -272701181, 608251670).isEmpty()) {
                        ImmutableList immutableListA0x = AbstractC165607oQ.A0x(C18N.A0J(AbstractC165607oQ.A0F(ht4, C45669LiA.class, 418412598), C45668Li9.class, -1062319133, -92382479), C45906LmC.class, -272701181, 608251670);
                        ImmutableList.Builder builderA0x3 = AbstractC93734aB.A0x();
                        C4GG it3 = immutableListA0x.iterator();
                        while (it3.hasNext()) {
                            C45906LmC c45906LmC = (C45906LmC) it3.next();
                            if (((AbstractCollection) this.A01).contains(c45906LmC.A0y())) {
                                if ("STORED_VALUE_ACCOUNT".equals(c45906LmC.A0y())) {
                                    if (c45906LmC.A0x() != null && c45906LmC.A0x().A0W(C45674LiF.class, 1298339551, -651432898, -1792134162) != null) {
                                        String strA0t = AbstractC22353AkE.A0O(c45906LmC.A0x(), C45674LiF.class, 1298339551, -651432898, -1792134162).A0t(-96125927);
                                        HT4 ht4A0J2 = C18N.A0J(AbstractC22353AkE.A0O(c45906LmC.A0x(), C45674LiF.class, 1298339551, -651432898, -1792134162), C45673LiE.class, -87078378, 1079857691);
                                        if (strA0t != null && ht4A0J2 != null) {
                                            String strA0t2 = ht4A0J2.A0t(1814466875);
                                            Locale locale = Locale.US;
                                            String strA0l = AbstractC44810L6p.A0l(ht4A0J2);
                                            String strA0t3 = ht4A0J2.A0t(-1413853096);
                                            try {
                                                CurrencyAmount.A01(strA0l);
                                                currencyAmount = CurrencyAmount.A00(strA0t3, Currency.getInstance(strA0l), locale);
                                            } catch (ParseException unused) {
                                                currencyAmount = new CurrencyAmount(strA0l, BigDecimal.ZERO);
                                            }
                                            String strA0t4 = c45906LmC.A0t(-1485040125);
                                            StoredValueAccountPaymentMethod storedValueAccountPaymentMethod = new StoredValueAccountPaymentMethod();
                                            storedValueAccountPaymentMethod.A02 = strA0t4;
                                            storedValueAccountPaymentMethod.A03 = strA0t;
                                            storedValueAccountPaymentMethod.A01 = strA0t2;
                                            storedValueAccountPaymentMethod.A00 = currencyAmount;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            builderA0x3.add((Object) storedValueAccountPaymentMethod);
                                        }
                                    }
                                } else if ("DEBIT_CARD".equals(c45906LmC.A0y()) || "CREDIT_CARD".equals(c45906LmC.A0y())) {
                                    if (c45906LmC.A0w() != null) {
                                        Address address = null;
                                        MHE mhe = null;
                                        String strA0t5 = c45906LmC.A0w().A0t(-87499647);
                                        String strA0v2 = c45906LmC.A0w().A0v(GraphQLStringDefUtil.A00(), "GraphQLCreditCardCoBadgingType", 1116774213);
                                        String strA0t6 = c45906LmC.A0w().A0t(-1034364087);
                                        String strA0t7 = c45906LmC.A0t(-1485040125);
                                        boolean booleanValue = c45906LmC.getBooleanValue(723316262);
                                        boolean booleanValue2 = c45906LmC.getBooleanValue(-1009658227);
                                        int i2 = Integer.parseInt(c45906LmC.A0w().A0t(-96034979));
                                        int i3 = Integer.parseInt(c45906LmC.A0w().A0t(1307111264));
                                        if (c45906LmC.A0w().A0L(-1147692044, C45666Li7.class, -966725975) != null) {
                                            String strA0t8 = C18N.A0J(c45906LmC.A0w(), C45666Li7.class, -1147692044, -966725975).A0t(-2053263135);
                                            address = new Address();
                                            address.mPostalCode = strA0t8;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        }
                                        if (c45906LmC.A0y() != null) {
                                            String strA0y = c45906LmC.A0y();
                                            MHE[] mheArrValues = MHE.values();
                                            int length = mheArrValues.length;
                                            int i4 = 0;
                                            while (true) {
                                                if (i4 < length) {
                                                    mhe = mheArrValues[i4];
                                                    if (!mhe.name().equalsIgnoreCase(strA0y)) {
                                                        i4++;
                                                    }
                                                } else {
                                                    mhe = MHE.A03;
                                                }
                                            }
                                        }
                                        boolean booleanValue3 = c45906LmC.getBooleanValue(1216812188);
                                        ImmutableList immutableListA0R2 = AbstractC93764aE.A0R(c45906LmC, -73782977);
                                        if (!c45906LmC.getBooleanValue(1216812188) || immutableListA0R2.contains("CSC")) {
                                            immutableListA0R = AbstractC93764aE.A0R(c45906LmC, -73782977);
                                        } else {
                                            ImmutableList.Builder builderA0x4 = AbstractC93734aB.A0x();
                                            builderA0x4.addAll(immutableListA0R2);
                                            immutableListA0R = ECF.A14(builderA0x4, "CSC");
                                        }
                                        ImmutableList.Builder builderA0x5 = AbstractC93734aB.A0x();
                                        C4GG it4 = immutableListA0R.iterator();
                                        while (it4.hasNext()) {
                                            builderA0x5.add((Object) VerifyField.forValue(AnonymousClass001.A0h(it4)));
                                        }
                                        paymentCard = new PaymentCard(address, mhe, builderA0x5.build(), strA0t5, strA0v2, strA0t7, strA0t6, i3, i2, booleanValue2, booleanValue3, booleanValue);
                                        builderA0x3.add((Object) paymentCard);
                                    }
                                } else if ("PAYPAL_BA".equals(c45906LmC.A0y())) {
                                    if (c45906LmC.A0x() != null && c45906LmC.A0x().A0w() != null && c45906LmC.A0x().A0w().A0t(96619420) != null) {
                                        String strA0t9 = c45906LmC.A0x().A0w().A0t(96619420);
                                        String strA0t10 = c45906LmC.A0t(-1485040125);
                                        PayPalBillingAgreement.Type type = PayPalBillingAgreement.Type.UNKNOWN;
                                        String strA0t11 = c45906LmC.A0t(-1485040125);
                                        boolean booleanValue4 = c45906LmC.getBooleanValue(-1009658227);
                                        boolean booleanValue5 = c45906LmC.getBooleanValue(1216812188);
                                        String strA0t12 = c45906LmC.A0x().A0w().A0t(912648679);
                                        PayPalBillingAgreement payPalBillingAgreement = new PayPalBillingAgreement();
                                        payPalBillingAgreement.f3805id = strA0t10;
                                        payPalBillingAgreement.emailId = strA0t9;
                                        payPalBillingAgreement.baType = type;
                                        payPalBillingAgreement.cibConsentText = null;
                                        payPalBillingAgreement.cibTermsUrl = null;
                                        payPalBillingAgreement.isCibConversionNeeded = false;
                                        payPalBillingAgreement.A01 = strA0t11;
                                        payPalBillingAgreement.A03 = strA0t9;
                                        payPalBillingAgreement.A04 = booleanValue4;
                                        payPalBillingAgreement.A00 = null;
                                        payPalBillingAgreement.A05 = booleanValue5;
                                        payPalBillingAgreement.A02 = strA0t12;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        paymentCard = payPalBillingAgreement;
                                        builderA0x3.add((Object) paymentCard);
                                    }
                                } else if (c45906LmC.A0y() != null) {
                                    c45906LmC.A0y();
                                }
                            }
                        }
                        return builderA0x3.build();
                    }
                }
                return ImmutableList.m410of();
            case 5:
                throw AnonymousClass001.A0R("onDataChanged");
            case 6:
                throw AnonymousClass001.A0R("onMessageReceived");
            case 7:
                throw AnonymousClass001.A0R("onPeerConnected");
            case 8:
                throw AnonymousClass001.A0R(AbstractC36434HSp.A00(380));
            case 9:
                return ((InterfaceC163327kG) this.A01).DFl(this.A00, obj);
            default:
                return null;
        }
    }
}
