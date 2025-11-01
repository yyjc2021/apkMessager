package com.facebook.payments.p2p.model.verification;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes9.dex */
public class UserInputSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new UserInputSerializer(), UserInput.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        UserInput userInput = (UserInput) obj;
        if (userInput == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A0E(c4mk, "first_name", userInput.mFirstName);
        AbstractC39481nm.A0E(c4mk, "last_name", userInput.mLastName);
        AbstractC39481nm.A0E(c4mk, "card_first_six", userInput.mCardFirstSix);
        AbstractC39481nm.A0E(c4mk, "dob_year", userInput.mDobYear);
        AbstractC39481nm.A0E(c4mk, "dob_month", userInput.mDobMonth);
        AbstractC39481nm.A0E(c4mk, "dob_day", userInput.mDobDay);
        AbstractC39481nm.A0E(c4mk, "ssn_last_four", userInput.mSsnLastFour);
        c4mk.A0j();
    }
}
