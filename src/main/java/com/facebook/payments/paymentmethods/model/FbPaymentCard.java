package com.facebook.payments.paymentmethods.model;

import android.os.Parcelable;
import com.facebook.common.locale.Country;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import p000X.AbstractC78133k5;
import p000X.C3ET;
import p000X.C4MV;

@JsonDeserialize(using = Deserializer.class)
/* loaded from: classes9.dex */
public interface FbPaymentCard extends Parcelable, PaymentMethod {

    public class Deserializer extends JsonDeserializer {
        public static final Map A00 = ImmutableMap.m424of((Object) "cc", (Object) "com.facebook.payments.paymentmethods.model.CreditCard");

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            return C3ET.A00(abstractC78133k5, c4mv, A00);
        }
    }

    Country AbT();

    String AbU();

    String AeE();

    String AnM();

    String AnN();

    Integer Ao1();

    FbPaymentCardType Ao2();

    String AvQ();

    ImmutableList BN0();

    boolean BRL();

    boolean BbK();

    boolean Bck();
}
