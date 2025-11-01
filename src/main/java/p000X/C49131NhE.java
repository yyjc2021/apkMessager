package p000X;

import java.io.File;
import java.io.IOException;
import java.io.OutputStreamWriter;

/* renamed from: X.NhE, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49131NhE implements OW2 {
    public final /* synthetic */ OTK A00;
    public final /* synthetic */ File A01;

    public C49131NhE(OTK otk, File file) {
        this.A00 = otk;
        this.A01 = file;
    }

    @Override // p000X.OW2
    public void C4R() {
        this.A00.C5l(null);
    }

    @Override // p000X.OW2
    public void CQQ(String str) throws IOException {
        OutputStreamWriter outputStreamWriter;
        File fileA0F;
        try {
            if (str == null) {
                this.A00.C5l(null);
                return;
            }
            try {
                fileA0F = AnonymousClass001.A0F(this.A01, "iab_source.html");
                outputStreamWriter = new OutputStreamWriter(AbstractC44810L6p.A0b(fileA0F), "UTF-8");
            } catch (Exception unused) {
                outputStreamWriter = null;
            } catch (Throwable th) {
                throw th;
            }
            try {
                try {
                    outputStreamWriter.write(str);
                    this.A00.C5l(fileA0F);
                } catch (Exception unused2) {
                    this.A00.C5l(null);
                    if (outputStreamWriter == null) {
                        return;
                    }
                    outputStreamWriter.close();
                }
                outputStreamWriter.close();
            } catch (IOException unused3) {
            }
        } finally {
        }
    }
}
