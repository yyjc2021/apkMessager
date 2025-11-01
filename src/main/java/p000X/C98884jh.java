package p000X;

import java.io.File;
import java.io.FileOutputStream;

/* renamed from: X.4jh */
/* loaded from: classes4.dex */
public final class C98884jh extends AbstractC64462w0 {
    public final File A00;
    public final FileOutputStream A01;
    public final /* synthetic */ C95354dM A02;

    public C98884jh(C42L c42l, C95354dM c95354dM, File file) {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        this.A02 = c95354dM;
        super(c42l, c95354dM, fileOutputStream);
        this.A00 = file;
        this.A01 = fileOutputStream;
    }
}
