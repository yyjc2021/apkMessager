package com.facebook.spectrum;

import p000X.AbstractC36438HSt;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public class SpectrumException extends Exception {
    public final String description;
    public final String location;
    public final String name;

    public SpectrumException(String str, String str2, String str3, String str4) {
        this(str, str2, str3, str4, null);
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SpectrumException{name='");
        char cA00 = AbstractC44814L6t.A00(this.name, sbA0k);
        AbstractC36438HSt.A1W(", message='", sbA0k, this);
        sbA0k.append(cA00);
        sbA0k.append(", location='");
        sbA0k.append(this.location);
        sbA0k.append(cA00);
        sbA0k.append(", description='");
        sbA0k.append(this.description);
        sbA0k.append(cA00);
        return AnonymousClass001.A0f(sbA0k);
    }

    public SpectrumException(String str, String str2, String str3, String str4, Exception exc) {
        super(str2, exc);
        this.name = str;
        this.location = str3;
        this.description = str4;
    }
}
