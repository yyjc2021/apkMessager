package com.facebook.securedaction.challenges;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import p000X.AbstractC78133k5;
import p000X.C4MV;

@JsonDeserialize(using = Deserializer.class)
/* loaded from: classes11.dex */
public enum ChallengeType {
    PASSWORD("PASSWORD"),
    TWO_FAC("2FAC"),
    FIDO("FIDO"),
    UNKNOWN(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);

    public final String mChallengeType;

    public class Deserializer extends JsonDeserializer {
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA24 = abstractC78133k5.A24();
            ChallengeType challengeType = ChallengeType.PASSWORD;
            if (challengeType.mChallengeType.equalsIgnoreCase(strA24)) {
                return challengeType;
            }
            ChallengeType challengeType2 = ChallengeType.TWO_FAC;
            if (challengeType2.mChallengeType.equalsIgnoreCase(strA24)) {
                return challengeType2;
            }
            ChallengeType challengeType3 = ChallengeType.FIDO;
            return !challengeType3.mChallengeType.equalsIgnoreCase(strA24) ? ChallengeType.UNKNOWN : challengeType3;
        }
    }

    ChallengeType(String str) {
        this.mChallengeType = str;
    }
}
