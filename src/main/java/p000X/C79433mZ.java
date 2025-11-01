package p000X;

import java.io.IOException;

/* renamed from: X.3mZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C79433mZ extends IOException {
    public final C53919Qis error;

    /* JADX WARN: Illegal instructions before constructor call */
    public C79433mZ(C53919Qis c53919Qis) {
        C24750yX.A0G(c53919Qis, 1);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Protocol error ");
        sbA0k.append(c53919Qis);
        super(AnonymousClass001.A0e("", sbA0k));
        this.error = c53919Qis;
    }
}
