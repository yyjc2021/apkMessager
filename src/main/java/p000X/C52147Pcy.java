package p000X;

import java.io.IOException;

/* renamed from: X.Pcy, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52147Pcy extends IOException {
    public final PfY error;

    public C52147Pcy(PfY pfY, String str, Throwable th) {
        super(AnonymousClass001.A0Z(pfY, ": ", AnonymousClass001.A0n(str)), th);
        this.error = pfY;
    }
}
