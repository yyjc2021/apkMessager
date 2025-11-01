package com.facebook.payments.simplescreen.model;

import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import p000X.AbstractC78133k5;
import p000X.C3ET;
import p000X.C4MV;

@JsonDeserialize(using = Deserializer.class)
/* loaded from: classes9.dex */
public interface SimpleScreenExtraData extends Parcelable {

    public class Deserializer extends JsonDeserializer {
        public static final Map A00 = ImmutableMap.m424of((Object) "edit_paypal", (Object) "com.facebook.payments.simplescreen.model.EditPayPalScreenExtraData");

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            return C3ET.A00(abstractC78133k5, c4mv, A00);
        }
    }
}
