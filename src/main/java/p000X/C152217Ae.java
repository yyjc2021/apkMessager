package p000X;

import java.io.IOException;

/* renamed from: X.7Ae, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C152217Ae extends IOException {
    public final boolean contentIsMalformed;
    public final int dataType;

    public C152217Ae(String str, Throwable th, int i, boolean z) {
        super(str, th);
        this.contentIsMalformed = z;
        this.dataType = i;
    }

    public static C152217Ae A00(String str) {
        return new C152217Ae(str, null, 1, true);
    }

    public static C152217Ae A01(String str) {
        return new C152217Ae(str, null, 1, false);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(message != null ? AbstractC10760Rg.A0Z(message, " ") : "");
        sbA0k.append("{contentIsMalformed=");
        sbA0k.append(this.contentIsMalformed);
        sbA0k.append(", dataType=");
        sbA0k.append(this.dataType);
        return C18O.A0n(sbA0k);
    }
}
