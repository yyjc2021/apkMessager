package com.facebook.images.encoder;

import android.graphics.Bitmap;
import com.facebook.common.callercontext.CallerContextable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.Map;
import p000X.AbstractC44810L6p;
import p000X.AbstractC93754aD;
import p000X.C0Js;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C18960nH;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C2R7;
import p000X.C35291fi;
import p000X.C51577Ovj;
import p000X.C52792Wy;
import p000X.InterfaceC44429KwX;
import p000X.InterfaceC55648RmB;
import p000X.InterfaceC55796Rpq;
import p000X.Pe1;
import p000X.QQq;

/* loaded from: classes10.dex */
public class AndroidSystemEncoder implements InterfaceC55796Rpq, InterfaceC44429KwX, InterfaceC55648RmB, CallerContextable {
    public final C0M4 A01 = C271818c.A00(65723);
    public final C0M4 A00 = C271818c.A00(65750);

    private QQq A00(Bitmap.CompressFormat compressFormat, Bitmap bitmap, String str) {
        C0Js c0Js = (C0Js) this.A00.get();
        C24750yX.A0G(c0Js, 3);
        QQq qQq = new QQq(c0Js, AndroidSystemEncoder.class.getName(), str);
        Integer num = C0RG.A00;
        C2R7 c2r7 = qQq.A01;
        c2r7.A0E("input_type", num.intValue() != 0 ? "JPEG" : "BITMAP");
        c2r7.A0D("input_length", bitmap.getByteCount());
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        c2r7.A0C("input_width", width);
        c2r7.A0C("input_height", height);
        String strValueOf = String.valueOf(compressFormat);
        if (strValueOf != null) {
            c2r7.A0E("output_type", AbstractC93754aD.A0t(strValueOf));
        }
        return qQq;
    }

    private void A01(QQq qQq, Boolean bool) {
        qQq.A00();
        if (bool != null) {
            Map mapA00 = C52792Wy.A00("containsGraphics", String.valueOf(bool));
            C24750yX.A0G(mapA00, 0);
            Map map = qQq.A03;
            map.putAll(mapA00);
            qQq.A01.A0A(map, "transcoder_extra");
        }
        C35291fi c35291fi = (C35291fi) this.A01.get();
        if (C51577Ovj.A00 == null) {
            synchronized (C51577Ovj.class) {
                if (C51577Ovj.A00 == null) {
                    C51577Ovj.A00 = new C51577Ovj(c35291fi);
                }
            }
        }
        C51577Ovj c51577Ovj = C51577Ovj.A00;
        C2R7 c2r7 = qQq.A01;
        c51577Ovj.A03(c2r7);
        if (C18960nH.A01.BYv(2)) {
            C2R7.A01(c2r7);
        }
    }

    private boolean A02(Bitmap.CompressFormat compressFormat, Bitmap bitmap, File file, Boolean bool, String str, int i) {
        QQq qQqA00 = A00(compressFormat, bitmap, str);
        try {
            try {
                qQqA00.A01(Pe1.A04);
                C2R7 c2r7 = qQqA00.A01;
                c2r7.A0C("transcoder_quality", i);
                try {
                    FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(file);
                    try {
                        boolean zCompress = bitmap.compress(compressFormat, i, fileOutputStreamA0b);
                        fileOutputStreamA0b.close();
                        c2r7.A0G("transcoder_success", zCompress);
                        c2r7.A0D("output_length", file.length());
                        A01(qQqA00, bool);
                        return zCompress;
                    } catch (Throwable th) {
                        fileOutputStreamA0b.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            } catch (Exception e) {
                qQqA00.A01.A0G("transcoder_success", false);
                qQqA00.A02(e);
                throw e;
            }
        } catch (Throwable th3) {
            qQqA00.A01.A0D("output_length", file.length());
            A01(qQqA00, bool);
            throw th3;
        }
    }

    private boolean A03(Bitmap.CompressFormat compressFormat, Bitmap bitmap, OutputStream outputStream, String str, int i) {
        QQq qQqA00 = A00(compressFormat, bitmap, str);
        try {
            try {
                qQqA00.A01(Pe1.A04);
                C2R7 c2r7 = qQqA00.A01;
                c2r7.A0C("transcoder_quality", i);
                boolean zCompress = bitmap.compress(compressFormat, i, outputStream);
                c2r7.A0G("transcoder_success", zCompress);
                return zCompress;
            } catch (Exception e) {
                qQqA00.A01.A0G("transcoder_success", false);
                qQqA00.A02(e);
                throw e;
            }
        } finally {
            A01(qQqA00, null);
        }
    }

    @Override // p000X.InterfaceC55796Rpq
    public void AHD(Bitmap bitmap, File file, int i) {
        AHE(bitmap, file, i, false);
    }

    @Override // p000X.InterfaceC55796Rpq
    public boolean AHE(Bitmap bitmap, File file, int i, boolean z) {
        return A02(Bitmap.CompressFormat.JPEG, bitmap, file, Boolean.valueOf(z), "compressJpeg", i);
    }

    @Override // p000X.InterfaceC44429KwX
    public boolean AHF(Bitmap bitmap, File file) {
        return A02(Bitmap.CompressFormat.PNG, bitmap, file, null, "compressPng", 100);
    }

    @Override // p000X.InterfaceC44429KwX
    public boolean AHG(Bitmap bitmap, OutputStream outputStream) {
        return A03(Bitmap.CompressFormat.PNG, bitmap, outputStream, "compressPng", 100);
    }

    @Override // p000X.InterfaceC55648RmB
    public boolean AHH(Bitmap bitmap, OutputStream outputStream) {
        return A03(Bitmap.CompressFormat.WEBP, bitmap, outputStream, "compressWebp", 90);
    }
}
