package p000X;

import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.google.common.base.Preconditions;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import redex.C$StoreFenceHelper;

/* renamed from: X.Loc, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46049Loc extends AbstractC46050Lod {
    public final long A00;
    public final long A01;
    public final File A02;

    public C46049Loc(File file, String str, String str2, long j, long j2) {
        super(str);
        ((AbstractC46050Lod) this).A00 = j2;
        super.A01 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = file;
        this.A01 = j;
        this.A00 = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0055 A[Catch: all -> 0x006f, TryCatch #3 {all -> 0x006f, blocks: (B:11:0x0040, B:13:0x0048, B:21:0x006d, B:15:0x0055, B:17:0x005e, B:18:0x0060), top: B:48:0x0040, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008a A[Catch: all -> 0x00a5, TryCatch #1 {all -> 0x00a5, blocks: (B:6:0x0031, B:33:0x0090, B:34:0x009b, B:23:0x0070, B:27:0x0081, B:28:0x0084, B:32:0x008a, B:24:0x0078, B:25:0x007f, B:11:0x0040, B:13:0x0048, B:21:0x006d, B:15:0x0055, B:17:0x005e, B:18:0x0060), top: B:45:0x0031, inners: #0, #3 }] */
    @Override // p000X.AbstractC46050Lod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A05(OutputStream outputStream) {
        InputStream c46543MEq;
        C101564oY c101564oY = new C101564oY(this.A02);
        long j = this.A01;
        long j2 = this.A00;
        Preconditions.checkArgument(C18O.A1S((j > 0L ? 1 : (j == 0L ? 0 : -1))), "offset (%s) may not be negative", j);
        Preconditions.checkArgument(j2 >= 0, "length (%s) may not be negative", j2);
        Preconditions.checkNotNull(outputStream);
        C101574oZ c101574oZ = new C101574oZ(C101574oZ.A03);
        try {
            InputStream inputStreamA02 = c101564oY.A02();
            if (j > 0) {
                byte[] bArr = null;
                long j3 = 0;
                while (j3 < j) {
                    try {
                        long j4 = j - j3;
                        int iAvailable = inputStreamA02.available();
                        if (iAvailable != 0) {
                            long jSkip = inputStreamA02.skip(Math.min(iAvailable, j4));
                            if (jSkip == 0) {
                                int iMin = (int) Math.min(j4, OdexSchemeArtXdex.STATE_PGO_ATTEMPTED);
                                if (bArr == null) {
                                    bArr = new byte[iMin];
                                }
                                jSkip = inputStreamA02.read(bArr, 0, iMin);
                                if (jSkip == -1) {
                                    break;
                                }
                            } else {
                                continue;
                            }
                            j3 += jSkip;
                        }
                    } finally {
                    }
                }
                if (j3 < j) {
                    inputStreamA02.close();
                    c46543MEq = new ByteArrayInputStream(new byte[0]);
                } else {
                    c46543MEq = new C46543MEq(inputStreamA02, j2);
                }
            }
            c101574oZ.A00(c46543MEq);
            AbstractC112445Ot.A00(c46543MEq, outputStream);
        } finally {
        }
    }
}
