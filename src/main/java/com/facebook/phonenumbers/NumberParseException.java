package com.facebook.phonenumbers;

import p000X.AnonymousClass001;

/* loaded from: classes4.dex */
public class NumberParseException extends Exception {
    public ErrorType errorType;
    public String message;

    public enum ErrorType {
        INVALID_COUNTRY_CODE,
        NOT_A_NUMBER,
        TOO_SHORT_AFTER_IDD,
        TOO_SHORT_NSN,
        TOO_LONG
    }

    public NumberParseException(ErrorType errorType, String str) {
        super(str);
        this.message = str;
        this.errorType = errorType;
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Error type: ");
        sbA0k.append(this.errorType);
        sbA0k.append(". ");
        return AnonymousClass001.A0e(this.message, sbA0k);
    }
}
