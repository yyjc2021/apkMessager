package p000X;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

/* loaded from: classes10.dex */
public final class PcU extends ByteArrayOutputStream {
    public final /* synthetic */ RJR A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PcU(RJR rjr, int i) {
        super(i);
        this.A00 = rjr;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x000e  */
    @Override // java.io.ByteArrayOutputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        int i;
        int i2 = ((ByteArrayOutputStream) this).count;
        if (i2 > 0) {
            i = i2 - 1;
            if (((ByteArrayOutputStream) this).buf[i] != 13) {
                i = i2;
            }
        }
        try {
            return new String(((ByteArrayOutputStream) this).buf, 0, i, this.A00.A04.name());
        } catch (UnsupportedEncodingException e) {
            throw AnonymousClass001.A0J(e);
        }
    }
}
