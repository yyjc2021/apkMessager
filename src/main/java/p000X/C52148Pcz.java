package p000X;

import java.io.IOException;

/* renamed from: X.Pcz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52148Pcz extends IOException {
    public final PfW errorCode;

    public C52148Pcz(PfW pfW) {
        super(AnonymousClass001.A0Z(pfW, "stream was reset: ", AnonymousClass001.A0k()));
        this.errorCode = pfW;
    }
}
