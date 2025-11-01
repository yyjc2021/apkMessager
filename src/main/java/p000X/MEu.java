package p000X;

import java.io.FilterOutputStream;
import java.io.OutputStream;

/* loaded from: classes9.dex */
public final class MEu extends FilterOutputStream {
    public final /* synthetic */ AbstractC46044LoX A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MEu(AbstractC46044LoX abstractC46044LoX, OutputStream outputStream) {
        super(outputStream);
        this.A00 = abstractC46044LoX;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
