package p000X;

import android.net.Uri;
import com.facebook.msys.mci.TranscodeImageCompletionCallback;
import com.facebook.msys.mci.transcoder.DefaultMediaTranscoder;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Map;

/* loaded from: classes10.dex */
public final class P23 extends AbstractRunnableC50869Og6 {
    public static final String __redex_internal_original_name = "DefaultMediaTranscoder$transcodeImageAsync$1";
    public final /* synthetic */ double A00;
    public final /* synthetic */ double A01;
    public final /* synthetic */ TranscodeImageCompletionCallback A02;
    public final /* synthetic */ DefaultMediaTranscoder A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ Map A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P23(TranscodeImageCompletionCallback transcodeImageCompletionCallback, DefaultMediaTranscoder defaultMediaTranscoder, String str, Map map, double d, double d2) {
        super("transcodeImageAsync");
        this.A04 = str;
        this.A03 = defaultMediaTranscoder;
        this.A02 = transcodeImageCompletionCallback;
        this.A01 = d;
        this.A00 = d2;
        this.A05 = map;
    }

    @Override // java.lang.Runnable
    public void run() throws NumberFormatException, IOException {
        String path;
        String str = this.A04;
        if (str != null) {
            try {
                path = AbstractC53950Qjh.A02(str).getPath();
            } catch (IOException | IllegalArgumentException | SecurityException e) {
                e = e;
                C18960nH.A0N("DefaultMediaTranscoder", "transcodeImage: Error parsing inputFileURL: %s, Exception %s", str, e);
                DefaultMediaTranscoder.A06(this.A03, e, str);
                this.A02.failure(0.0d, 0.0d, e);
            }
        } else {
            path = null;
        }
        DefaultMediaTranscoder defaultMediaTranscoder = this.A03;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        C52835PuE c52835PuEA01 = DefaultMediaTranscoder.A01(defaultMediaTranscoder, byteArrayOutputStream, path, this.A05, this.A01, this.A00);
        if (!c52835PuEA01.A00()) {
            TranscodeImageCompletionCallback transcodeImageCompletionCallback = this.A02;
            double d = c52835PuEA01.A03;
            double d2 = c52835PuEA01.A01;
            Throwable thA0T = c52835PuEA01.A09;
            if (thA0T == null) {
                thA0T = AnonymousClass001.A0T("transcodeImage: Transcode failed with an unknown error");
            }
            transcodeImageCompletionCallback.failure(d, d2, thA0T);
            return;
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            String strA0i = C18P.A0i();
            C24750yX.A0F(byteArray);
            C24750yX.A0G(byteArray, 1);
            File fileCreateTempFile = File.createTempFile(strA0i, null);
            FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(fileCreateTempFile);
            fileOutputStreamA0b.write(byteArray);
            fileOutputStreamA0b.close();
            String strA03 = C24750yX.A03(Uri.fromFile(fileCreateTempFile));
            if (path != null) {
                try {
                    if (defaultMediaTranscoder.A06.A0p) {
                        try {
                            String strA0W = new C54098Qox(path).A0W("Xmp");
                            if (strA0W != null) {
                                try {
                                    C54098Qox c54098Qox = new C54098Qox(AbstractC22352AkD.A0y(C18M.A00(431)).A02(strA03, ""));
                                    c54098Qox.A0Y("Xmp", strA0W);
                                    c54098Qox.A0X();
                                } catch (IOException e2) {
                                    C18960nH.A0N("DefaultMediaTranscoder", "writeXmpToFile: Unable to write xmp from file: %s to file: $s", path, strA03, e2);
                                    throw AnonymousClass001.A0T("Failed to write xmp to output file");
                                }
                            }
                        } catch (IOException e3) {
                            C18960nH.A0N("DefaultMediaTranscoder", "getXmpFromExif: Unable to retrieve xmp from exif for file: %s", path, e3);
                            throw AnonymousClass001.A0T("Failed to retrieve xmp from exif for input file path");
                        }
                    }
                } catch (RuntimeException e4) {
                    this.A02.failure(c52835PuEA01.A03, c52835PuEA01.A01, e4);
                }
            }
            this.A02.success(strA03, c52835PuEA01.A03, c52835PuEA01.A01, c52835PuEA01.A06, c52835PuEA01.A04, c52835PuEA01.A05, c52835PuEA01.A00, AbstractC93754aD.A1U(c52835PuEA01.A02, 0), 0, false, 0.0d, 0.0d, 0.0d);
        } catch (IOException e5) {
            e = e5;
            C18960nH.A0H("DefaultMediaTranscoder", "transcodeImage: Unable to create output file", e);
            this.A02.failure(0.0d, 0.0d, e);
        }
    }
}
