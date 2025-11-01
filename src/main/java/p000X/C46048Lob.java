package p000X;

import java.io.File;
import java.io.OutputStream;
import redex.C$StoreFenceHelper;

/* renamed from: X.Lob, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public class C46048Lob extends AbstractC46050Lod {
    public final File A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C46048Lob(File file, String str, String str2) {
        super(str);
        long length = file.length();
        ((AbstractC46050Lod) this).A00 = length;
        this.A01 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = file;
    }

    @Override // p000X.AbstractC46050Lod
    public void A05(OutputStream outputStream) {
        new C101564oY(this.A00).A01(outputStream);
    }
}
