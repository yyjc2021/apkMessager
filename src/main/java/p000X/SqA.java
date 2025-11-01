package p000X;

import com.facebook.common.util.StringLocaleUtil;
import com.facebook.messaging.model.messagemetadata.MessageMetadataAtTextRange;
import com.facebook.messaging.model.messagemetadata.common.MessageMetadata;
import com.facebook.messaging.model.messagemetadata.types.businesspurchase.BusinessPurchaseMetadata;
import com.facebook.messaging.model.messagemetadata.types.p2ppayments.P2PPaymentMetadata;
import com.facebook.messaging.model.messagemetadata.types.timestamp.TimestampMetadata;
import com.facebook.messaging.model.messagemetadata.types.watchmovie.WatchMovieMetadata;
import com.google.common.collect.ImmutableMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class SqA {
    /* JADX WARN: Multi-variable type inference failed */
    public static final MessageMetadata A00(C0NH c0nh, AbstractC38141kx abstractC38141kx) {
        EnumC56745SUd enumC56745SUd;
        InterfaceC60155UBk interfaceC60155UBk;
        BusinessPurchaseMetadata businessPurchaseMetadata;
        if (abstractC38141kx == null) {
            return null;
        }
        String strA0q = AbstractC93744aC.A0q(abstractC38141kx, "name", null);
        EnumC56745SUd[] enumC56745SUdArrValues = EnumC56745SUd.values();
        int length = enumC56745SUdArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                enumC56745SUd = EnumC56745SUd.A04;
                break;
            }
            enumC56745SUd = enumC56745SUdArrValues[i];
            if (C24750yX.areEqual(enumC56745SUd.value, strA0q)) {
                break;
            }
            i++;
        }
        ImmutableMap immutableMapA16 = MessageMetadataAtTextRange.A04;
        if (immutableMapA16 == null) {
            ImmutableMap.Builder builder = new ImmutableMap.Builder();
            builder.put(EnumC56745SUd.A06, TimestampMetadata.CREATOR);
            builder.put(EnumC56745SUd.A07, WatchMovieMetadata.CREATOR);
            builder.put(EnumC56745SUd.A05, P2PPaymentMetadata.CREATOR);
            immutableMapA16 = ECF.A16(builder, EnumC56745SUd.A02, BusinessPurchaseMetadata.CREATOR);
            MessageMetadataAtTextRange.A04 = immutableMapA16;
        }
        if (immutableMapA16 == null || (interfaceC60155UBk = (InterfaceC60155UBk) immutableMapA16.get(enumC56745SUd)) == null) {
            c0nh.DBI(ECE.A00(343), StringLocaleUtil.A00("Could not create metadata for type %s", enumC56745SUd.value));
            return null;
        }
        switch (((C58578TWi) interfaceC60155UBk).f3338$t) {
            case 0:
                String strA0q2 = AbstractC93744aC.A0q(abstractC38141kx, "name", null);
                float fA01 = C0FA.A01(abstractC38141kx.A0G("confidence"), 0.0f);
                long jA03 = C0FA.A03(abstractC38141kx.A0G("amount"), 0L);
                String strA0q3 = AbstractC93744aC.A0q(abstractC38141kx, "trigger_id", null);
                long jA032 = C0FA.A03(abstractC38141kx.A0G("page_id"), 0L);
                String strA0q4 = AbstractC93744aC.A0q(abstractC38141kx, "currency_code", null);
                BusinessPurchaseMetadata businessPurchaseMetadata2 = new BusinessPurchaseMetadata();
                businessPurchaseMetadata2.A04 = strA0q2;
                businessPurchaseMetadata2.A00 = fA01;
                businessPurchaseMetadata2.A01 = jA03;
                businessPurchaseMetadata2.A05 = strA0q3;
                businessPurchaseMetadata2.A02 = jA032;
                businessPurchaseMetadata2.A03 = strA0q4;
                businessPurchaseMetadata = businessPurchaseMetadata2;
                break;
            case 1:
                String strA0q5 = AbstractC93744aC.A0q(abstractC38141kx, "name", null);
                float fA012 = C0FA.A01(abstractC38141kx.A0G("confidence"), 0.0f);
                long jA033 = C0FA.A03(abstractC38141kx.A0G("amount"), 0L);
                String strA0q6 = AbstractC93744aC.A0q(abstractC38141kx, "currency", null);
                String strA0q7 = AbstractC93744aC.A0q(abstractC38141kx, "type", null);
                P2PPaymentMetadata p2PPaymentMetadata = new P2PPaymentMetadata();
                p2PPaymentMetadata.A03 = strA0q5;
                p2PPaymentMetadata.A00 = fA012;
                p2PPaymentMetadata.A01 = jA033;
                p2PPaymentMetadata.A02 = strA0q6;
                p2PPaymentMetadata.A04 = strA0q7;
                businessPurchaseMetadata = p2PPaymentMetadata;
                break;
            case 2:
                long jA034 = C0FA.A03(abstractC38141kx.A0G("value"), 0L);
                String strA0q8 = AbstractC93744aC.A0q(abstractC38141kx, "action_sheet_data", null);
                TimestampMetadata timestampMetadata = new TimestampMetadata();
                timestampMetadata.A00 = jA034;
                timestampMetadata.A01 = strA0q8;
                businessPurchaseMetadata = timestampMetadata;
                break;
            case 3:
                int iA02 = C0FA.A02(abstractC38141kx.A0G("confidence"), 0);
                WatchMovieMetadata watchMovieMetadata = new WatchMovieMetadata();
                watchMovieMetadata.A00 = iA02;
                businessPurchaseMetadata = watchMovieMetadata;
                break;
            default:
                return null;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return businessPurchaseMetadata;
    }
}
