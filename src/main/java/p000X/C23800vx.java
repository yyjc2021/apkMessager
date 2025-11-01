package p000X;

import android.content.Context;
import java.io.File;
import java.io.IOException;

/* renamed from: X.0vx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C23800vx extends AbstractC258612w {
    public final File A00;
    public final String A01;

    public C23800vx(Context context, File file, File file2, String str) {
        super(context, file, true);
        this.A00 = file2;
        this.A01 = str;
    }

    @Override // p000X.AnonymousClass144, p000X.C15G
    public String A06() {
        return "ExtractFromZipSoSource";
    }

    @Override // p000X.AbstractC258612w
    public AbstractC263114q A0A() {
        return new C23880wW(this, this);
    }

    @Override // p000X.AnonymousClass144, p000X.C15G
    public String toString() throws IOException {
        String name;
        String strA06 = A06();
        File file = this.A00;
        try {
            name = file.getCanonicalPath();
        } catch (IOException unused) {
            name = file.getName();
        }
        return AbstractC10760Rg.A0x(strA06, "[", name, "]");
    }

    public C23800vx(Context context, File file, String str, String str2) {
        super(context, str, true);
        this.A00 = file;
        this.A01 = str2;
    }
}
