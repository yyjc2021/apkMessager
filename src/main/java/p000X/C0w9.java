package p000X;

import android.content.Context;
import java.io.File;
import java.io.FileInputStream;

/* renamed from: X.0w9, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0w9 extends C0w7 {
    public Context A00;

    @Override // p000X.C0w7
    public File A00() {
        return this.A00.getFilesDir();
    }

    @Override // p000X.C0w7
    public FileInputStream A01(String str) {
        return this.A00.openFileInput(str);
    }

    @Override // p000X.C0w7
    public void A02(String str) {
        this.A00.deleteFile(str);
    }
}
