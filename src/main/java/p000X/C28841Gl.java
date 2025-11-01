package p000X;

import android.content.Context;
import java.io.File;

/* renamed from: X.1Gl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C28841Gl extends AbstractC89554Fs {
    public static C28841Gl A01;
    public final C28871Gq A00;

    public C28841Gl(Context context) {
        this.A00 = C28871Gq.A04.A01(context);
    }

    @Override // p000X.AbstractC89554Fs
    public C28871Gq A00() {
        return this.A00;
    }

    @Override // p000X.C46H
    public String BC0() {
        return null;
    }

    @Override // p000X.AbstractC89554Fs, p000X.C46H
    public File BOp(C2OR c2or, int i) {
        C1S3 c1s3A02 = C1S2.A02(i);
        if (c1s3A02 == null || !c1s3A02.A00) {
            return super.BOp(c2or, i);
        }
        throw AnonymousClass001.A0L("Cannot use scoped paths with ContextCask");
    }
}
