package p000X;

import android.content.Context;
import android.graphics.RectF;
import android.media.MediaCodec;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.QoK */
/* loaded from: classes10.dex */
public abstract class AbstractC54086QoK {
    public static final int A00 = Build.VERSION.SDK_INT;

    public static final long A00() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
        } catch (Exception unused) {
            return -1L;
        }
    }

    public static final PnM A01(JSONObject jSONObject) {
        String strA03 = C24750yX.A03(jSONObject);
        Charset charsetForName = Charset.forName("UTF-8");
        C24750yX.A0C(charsetForName);
        byte[] bytes = strA03.getBytes(charsetForName);
        C24750yX.A0C(bytes);
        C44926LCt c44926LCt = new C44926LCt("application/json", "", new ByteArrayInputStream(bytes));
        PnM pnM = new PnM();
        pnM.A01 = c44926LCt;
        pnM.A00 = 0L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pnM;
    }

    public static final String A02(MediaCodec.CodecException codecException) {
        C24750yX.A0G(codecException, 0);
        return C18N.A0x(Locale.US, "mediaCodecErrorCode: %s, mediaCodecErrorDiagnosticInfo: %s, isRecoverable: %s, isTransient: %s", Arrays.copyOf(new Object[]{Integer.valueOf(codecException.getErrorCode()), codecException.getDiagnosticInfo(), Boolean.valueOf(codecException.isRecoverable()), Boolean.valueOf(codecException.isTransient())}, 4));
    }

    public static final String A03(Class cls, Map map) {
        StringBuilder sbA0l = AnonymousClass001.A0l(32);
        sbA0l.append(cls.getSimpleName());
        sbA0l.append('{');
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            String strA0j = AnonymousClass001.A0j(entryA13);
            Object value = entryA13.getValue();
            sbA0l.append(strA0j);
            sbA0l.append('=');
            AbstractC50864Ofz.A1T(sbA0l, value);
        }
        if (sbA0l.charAt(sbA0l.length() - 2) == ',') {
            sbA0l.delete(sbA0l.length() - 2, sbA0l.length());
        }
        String strA0f = AnonymousClass001.A0f(sbA0l);
        C24750yX.A0C(strA0f);
        return strA0f;
    }

    public static final String A04(String str) {
        C24750yX.A0G(str, 0);
        byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(AbstractC44812L6r.A1Z(str));
        C24750yX.A0F(bArrDigest);
        return A05(bArrDigest);
    }

    public static final String A05(byte[] bArr) {
        StringBuilder sbA13 = ECI.A13(bArr);
        for (byte b : bArr) {
            sbA13.append(C18N.A0x(Locale.ROOT, "%02X", AbstractC44811L6q.A1a(Byte.valueOf(b), 1)));
        }
        return C24750yX.A03(sbA13);
    }

    public static final void A06(Context context, Uri uri, File file) throws IOException {
        C24750yX.A0G(file, 2);
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
        if (inputStreamOpenInputStream == null) {
            throw new FileNotFoundException(AnonymousClass001.A0Z(uri, AbstractC36434HSp.A00(210), AnonymousClass001.A0k()));
        }
        AbstractC44812L6r.A1T(file);
        FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(file);
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int i = inputStreamOpenInputStream.read(bArr);
                if (i < 0) {
                    fileOutputStreamA0b.flush();
                    try {
                        fileOutputStreamA0b.getFD().sync();
                        fileOutputStreamA0b.close();
                        return;
                    } catch (IOException unused) {
                        throw AnonymousClass001.A0H("IOException when getting file from URI:\" + contentURIFilePath");
                    }
                }
                fileOutputStreamA0b.write(bArr, 0, i);
            }
        } catch (Throwable th) {
            fileOutputStreamA0b.flush();
            try {
                fileOutputStreamA0b.getFD().sync();
                fileOutputStreamA0b.close();
                throw th;
            } catch (IOException unused2) {
                throw AnonymousClass001.A0H("IOException when getting file from URI:\" + contentURIFilePath");
            }
        }
    }

    public static final void A07(File file, File file2) throws IOException {
        FileOutputStream fileOutputStreamA0b = null;
        try {
            if (!file.exists()) {
                return;
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                fileOutputStreamA0b = AbstractC44810L6p.A0b(file2);
                FileChannel channel = fileInputStream.getChannel();
                channel.transferTo(0L, channel.size(), fileOutputStreamA0b.getChannel());
                try {
                    fileInputStream.close();
                } catch (IOException unused) {
                }
                try {
                    fileOutputStreamA0b.close();
                } catch (IOException unused2) {
                }
            } finally {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static final void A08(Object obj) {
        if (obj == null) {
            throw AnonymousClass001.A0L("argument cannot be null");
        }
    }

    public static final void A09(boolean z, String str) {
        if (z) {
            return;
        }
        if (str == null) {
            str = "";
        }
        throw AnonymousClass001.A0L(str);
    }

    public static final boolean A0A(RectF rectF, RectF rectF2) {
        return AbstractC18580mU.A00(rectF.left, rectF2.left) && AbstractC18580mU.A00(rectF.bottom, rectF2.bottom) && AbstractC18580mU.A00(rectF.top, rectF2.top) && AbstractC18580mU.A00(rectF.right, rectF2.right);
    }

    public static final boolean A0B(File file) {
        return file.exists() && file.isFile() && file.canRead();
    }

    public static final boolean A0C(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
