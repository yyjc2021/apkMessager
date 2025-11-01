package p000X;

import java.io.IOException;
import java.io.OutputStream;
import redex.C$StoreFenceHelper;

/* renamed from: X.LoZ, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46046LoZ extends AbstractC46050Lod {
    public byte[] A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C46046LoZ(byte[] bArr, String str, String str2) {
        super(str);
        long length = bArr.length;
        ((AbstractC46050Lod) this).A00 = length;
        this.A01 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = bArr;
    }

    @Override // p000X.AbstractC46050Lod
    public void A05(OutputStream outputStream) throws IOException {
        outputStream.write(this.A00);
    }
}
