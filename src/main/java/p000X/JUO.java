package p000X;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.MediaCodec;
import android.net.Uri;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* loaded from: classes8.dex */
public final class JUO {
    public float A00;
    public int A01;
    public int A02;
    public long A03;
    public Uri A04;
    public C4KU A05;
    public HTL A06;
    public File A07;
    public String A08;

    public static void A00(JUO juo, J5N j5n, int i) throws MediaCodec.CryptoException, InterruptedException {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(juo.A07.getPath());
        sbA0k.append(File.separator);
        sbA0k.append("video_editing_frame_");
        sbA0k.append(juo.A08);
        sbA0k.append("_");
        String strA1A = AbstractC93734aB.A1A(sbA0k, i);
        File fileA0G = AnonymousClass001.A0G(AbstractC10760Rg.A0Z(strA1A, ".jpg"));
        if (fileA0G.exists()) {
            return;
        }
        try {
            float f = juo.A00;
            C2D2 c2d2A02 = j5n.A03.A02(f, i);
            if (c2d2A02 != null) {
                c2d2A02.A09();
                Bitmap bitmapA0D = AbstractC22353AkE.A0D(c2d2A02);
                int i2 = juo.A02;
                float f2 = i2;
                float width = f2 / bitmapA0D.getWidth();
                Matrix matrixA0T = AbstractC36435HSq.A0T();
                matrixA0T.setScale(width, width);
                C2D2 c2d2A03 = juo.A05.A03(i2, (int) (f2 / f));
                AbstractC22360AkL.A0D(c2d2A03).drawBitmap(bitmapA0D, matrixA0T, null);
                c2d2A02.close();
                c2d2A03.A09();
                try {
                    try {
                        File fileA0G2 = AnonymousClass001.A0G(AbstractC10760Rg.A0Z(strA1A, ".tmp"));
                        FileOutputStream fileOutputStream = new FileOutputStream(fileA0G2);
                        AbstractC22353AkE.A0D(c2d2A03).compress(Bitmap.CompressFormat.JPEG, 30, fileOutputStream);
                        fileOutputStream.close();
                        fileA0G2.renameTo(fileA0G);
                    } catch (IOException e) {
                        C18960nH.A0H("VideoEditGalleryFrameExtractor", "Couldn't save bitmap file", e);
                    }
                } finally {
                    c2d2A03.close();
                }
            }
        } catch (IOException e2) {
            C18960nH.A0H("VideoEditGalleryFrameExtractor", "Unable to extract frame", e2);
        }
    }
}
