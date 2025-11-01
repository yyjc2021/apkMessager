package p000X;

import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class RUL implements Runnable {
    public static final String __redex_internal_original_name = "IOLinkPipeline$send$1";
    public final /* synthetic */ C53999QlK A00;
    public final /* synthetic */ ByteBuffer A01;
    public final /* synthetic */ ByteBuffer A02;

    public RUL(C53999QlK c53999QlK, ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        this.A00 = c53999QlK;
        this.A01 = byteBuffer;
        this.A02 = byteBuffer2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C53999QlK c53999QlK = this.A00;
            ByteBuffer byteBuffer = this.A01;
            C53999QlK.A00(c53999QlK, byteBuffer, false);
            ByteBuffer byteBuffer2 = this.A02;
            C53999QlK.A00(c53999QlK, byteBuffer2, !C18O.A1T(c53999QlK.A08.A02.get()));
            QPz qPz = c53999QlK.A07;
            qPz.A02(byteBuffer);
            qPz.A02(byteBuffer2);
        } catch (Throwable th) {
            QPz qPz2 = this.A00.A07;
            qPz2.A02(this.A01);
            qPz2.A02(this.A02);
            throw th;
        }
    }
}
