package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.fbpay.hub.contactinfo.address.api.FBPayAddress;
import com.fbpay.hub.paymentmethods.api.FbPayCreditCard;
import com.fbpay.hub.paymentmethods.api.FbPayPaymentMethod;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.NDd */
/* loaded from: classes9.dex */
public final class C48629NDd {
    public final Context A05 = C18N.A0D();
    public final C273418w A03 = C273518x.A00(16408);
    public final C273418w A00 = AbstractC93754aD.A0Q(49521);
    public final C273418w A04 = C273518x.A00(65648);
    public final C273418w A01 = C273518x.A00(16469);
    public final C273418w A02 = AbstractC44810L6p.A0I();

    public static final FbPayPaymentMethod A00(I38 i38, String str) {
        String strA0F;
        String strA0F2;
        HT4 ht4A0J = C18N.A0J(i38, C45582LgM.class, -516244944, 2106900009);
        String strA0v = i38.A0v(GraphQLStringDefUtil.A00(), "GraphQLCreditCardAssociation", -583819822);
        if (strA0v == null) {
            strA0v = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        }
        MIC micA00 = NEL.A00(strA0v);
        C2N6.A07(micA00, "cardType");
        String strA0t = i38.A0t(-1485040125);
        if (strA0t == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String strA0t2 = i38.A0t(1877315700);
        FBPayAddress fBPayAddress = null;
        if (strA0t2 == null || (strA0F = AbstractC18130li.A0F(strA0t2, 2)) == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String strA0t3 = i38.A0t(476548041);
        if (strA0t3 == null || (strA0F2 = AbstractC18130li.A0F(strA0t3, 2)) == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String strA0t4 = i38.A0t(824862198);
        if (strA0t4 == null) {
            strA0t4 = ConstantsKt.CAMERA_ID_FRONT;
        }
        String strA0t5 = i38.A0t(824862198);
        if (strA0t5 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String strA0t6 = ht4A0J != null ? ht4A0J.A0t(120609) : null;
        String strA0t7 = i38.A0t(315347599);
        SXM sxm = (SXM) i38.A0h(SXM.A01, -1397062562);
        String strName = sxm != null ? sxm.name() : null;
        boolean booleanValue = i38.getBooleanValue(191074576);
        boolean booleanValue2 = i38.getBooleanValue(1216812188);
        Boolean boolA0n = AbstractC22355AkG.A0n(i38, -1833133564);
        String strA0t8 = i38.A0t(-984586769);
        String strA0v2 = i38.A0v(GraphQLStringDefUtil.A00(), "GraphQLAllPaymentTypeFields", 1871633068);
        if (strA0v2 != null && strA0v2.equals("UNSET_OR_UNRECOGNIZED_ENUM_VALUE")) {
            strA0v2 = null;
        }
        String strA0v3 = i38.A0v(GraphQLStringDefUtil.A00(), "GraphQLAllPaymentTypeFields", -197658424);
        if (strA0v3 != null && strA0v3.equals("UNSET_OR_UNRECOGNIZED_ENUM_VALUE")) {
            strA0v3 = null;
        }
        if (ht4A0J != null) {
            String strA0t9 = ht4A0J.A0t(263786198);
            String strA0t10 = ht4A0J.A0t(1481071862);
            String strA0t11 = ht4A0J.A0t(-397476730);
            String strA0t12 = ht4A0J.A0t(-1881886578);
            String strA0t13 = ht4A0J.A0t(-1881886577);
            String strA0t14 = ht4A0J.A0t(120609);
            String strA0b = AbstractC10760Rg.A0b(ht4A0J.A0t(-160985414), ht4A0J.A0t(2013122196), ' ');
            FBPayAddress fBPayAddress2 = new FBPayAddress();
            fBPayAddress2.A00 = strA0b;
            fBPayAddress2.A01 = strA0t9;
            fBPayAddress2.A02 = strA0t10;
            fBPayAddress2.A03 = null;
            fBPayAddress2.A09 = false;
            fBPayAddress2.A04 = null;
            fBPayAddress2.A05 = strA0t14;
            fBPayAddress2.A06 = strA0t11;
            fBPayAddress2.A07 = strA0t12;
            fBPayAddress2.A08 = strA0t13;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            fBPayAddress = fBPayAddress2;
        }
        ImmutableList immutableListA0R = AbstractC93764aE.A0R(i38, -1675198874);
        FbPayCreditCard fbPayCreditCard = new FbPayCreditCard();
        fbPayCreditCard.A00 = fBPayAddress;
        fbPayCreditCard.A03 = immutableListA0R;
        fbPayCreditCard.A05 = null;
        C2N6.A07(micA00, "cardType");
        fbPayCreditCard.A02 = micA00;
        fbPayCreditCard.A06 = strA0t7;
        fbPayCreditCard.A07 = strName;
        fbPayCreditCard.A08 = strA0t;
        fbPayCreditCard.A09 = strA0F;
        fbPayCreditCard.A0A = strA0F2;
        C2N6.A07(strA0t4, "id");
        fbPayCreditCard.A0B = strA0t4;
        fbPayCreditCard.A04 = boolA0n;
        fbPayCreditCard.A0I = false;
        fbPayCreditCard.A0J = booleanValue;
        fbPayCreditCard.A0K = booleanValue2;
        fbPayCreditCard.A0C = strA0t5;
        fbPayCreditCard.A0D = strA0t8;
        fbPayCreditCard.A0E = strA0v3;
        fbPayCreditCard.A0F = strA0v2;
        fbPayCreditCard.A0G = str;
        fbPayCreditCard.A01 = null;
        fbPayCreditCard.A0H = strA0t6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String strA0t15 = i38.A0t(1238223289);
        String strA0t16 = i38.A0t(-1754505961);
        String strA0t17 = i38.A0t(295465566);
        Uri uriA04 = strA0t17 != null ? C0C4.A04(strA0t17) : null;
        FbPayPaymentMethod fbPayPaymentMethod = new FbPayPaymentMethod();
        fbPayPaymentMethod.A02 = null;
        fbPayPaymentMethod.A03 = fbPayCreditCard;
        fbPayPaymentMethod.A06 = null;
        fbPayPaymentMethod.A07 = null;
        fbPayPaymentMethod.A01 = uriA04;
        fbPayPaymentMethod.A04 = null;
        fbPayPaymentMethod.A05 = null;
        fbPayPaymentMethod.A08 = strA0t16;
        fbPayPaymentMethod.A09 = strA0t15;
        fbPayPaymentMethod.A00 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return fbPayPaymentMethod;
    }
}
