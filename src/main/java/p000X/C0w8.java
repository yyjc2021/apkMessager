package p000X;

import android.content.pm.ApplicationInfo;
import java.io.File;
import java.io.FileInputStream;

/* renamed from: X.0w8, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0w8 extends C0w7 {
    public ApplicationInfo A00;

    @Override // p000X.C0w7
    public File A00() {
        return AnonymousClass001.A0G(AbstractC10760Rg.A0Z(this.A00.dataDir, "/files"));
    }

    @Override // p000X.C0w7
    public FileInputStream A01(String str) {
        return new FileInputStream(AnonymousClass001.A0F(A00(), str));
    }

    @Override // p000X.C0w7
    public void A02(String str) {
        AnonymousClass001.A0F(A00(), str).delete();
    }
}
