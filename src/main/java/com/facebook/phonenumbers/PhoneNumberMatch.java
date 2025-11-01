package com.facebook.phonenumbers;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC36437HSs;
import p000X.AnonymousClass001;

/* loaded from: classes9.dex */
public final class PhoneNumberMatch {
    public final Phonenumber$PhoneNumber number;
    public final String rawString;
    public final int start;

    @NeverInline
    public PhoneNumberMatch(int i, String str, Phonenumber$PhoneNumber phonenumber$PhoneNumber) {
        if (i < 0) {
            throw AnonymousClass001.A0L("Start index must be >= 0.");
        }
        if (str == null) {
            throw new NullPointerException();
        }
        this.start = i;
        this.rawString = str;
        this.number = phonenumber$PhoneNumber;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PhoneNumberMatch) {
                PhoneNumberMatch phoneNumberMatch = (PhoneNumberMatch) obj;
                if (!this.rawString.equals(phoneNumberMatch.rawString) || this.start != phoneNumberMatch.start || !this.number.equals(phoneNumberMatch.number)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36437HSs.A0M(Integer.valueOf(this.start), this.rawString, this.number);
    }

    public String toString() {
        int i = this.start;
        String str = this.rawString;
        int length = i + str.length();
        StringBuilder sbA0n = AnonymousClass001.A0n("PhoneNumberMatch [");
        sbA0n.append(i);
        sbA0n.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        sbA0n.append(length);
        sbA0n.append(") ");
        return AnonymousClass001.A0e(str, sbA0n);
    }
}
