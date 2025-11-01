package p000X;

import com.facebook.common.stringformat.StringFormatUtil;

/* renamed from: X.3s4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C82443s4 {
    public final float A00;
    public final String A01;
    public final String A02;

    public C82443s4(String str, String str2, float f) {
        this.A01 = str;
        this.A00 = f;
        this.A02 = str2;
    }

    public String toString() {
        return StringFormatUtil.formatStrLocaleSafe("id: %s -> score: %f", this.A01, Float.valueOf(this.A00));
    }
}
