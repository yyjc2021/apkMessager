package p000X;

import java.io.File;
import java.io.FilenameFilter;

/* renamed from: X.RJc, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54703RJc implements FilenameFilter {
    public final /* synthetic */ QRb A00;

    public C54703RJc(QRb qRb) {
        this.A00 = qRb;
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        C24750yX.A0G(str, 1);
        return C24750yX.A0W(this.A00.A02, 1, str) && AbstractC44810L6p.A1a("_ready.png", str);
    }
}
