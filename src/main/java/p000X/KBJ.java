package p000X;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.facebook.common.dextricks.Constants;
import com.google.common.base.Preconditions;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes8.dex */
public final class KBJ implements InterfaceC44572Kys {
    public ContentResolver A00;
    public Uri A01;
    public InterfaceC44553KyZ A02;

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x00c1: IF  (r5 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:66:?, block:B:45:0x00c1 */
    private Bitmap A00(int i, int i2) throws IOException {
        ParcelFileDescriptor parcelFileDescriptorOpen;
        InputStream inputStreamOpenInputStream;
        InputStream inputStream;
        int i3;
        Uri uri;
        C54098Qox c54098Qox;
        try {
            try {
                Uri uri2 = this.A01;
                parcelFileDescriptorOpen = "file".equals(uri2.getScheme()) ? ParcelFileDescriptor.open(AnonymousClass001.A0G(AiZ()), 268435456) : this.A00.openFileDescriptor(uri2, "r");
            } catch (FileNotFoundException e) {
                AbstractC19000nL.A01(KBJ.class, "Failed to open ParcelFileDescriptor for URI", e);
                parcelFileDescriptorOpen = null;
            }
            Preconditions.checkNotNull(parcelFileDescriptorOpen);
            Bitmap bitmapA00 = C42002Jta.A00(null, null, parcelFileDescriptorOpen, i, i2);
            if (bitmapA00 == null) {
                return bitmapA00;
            }
            try {
                try {
                    uri = this.A01;
                } catch (IOException e2) {
                    e = e2;
                    inputStreamOpenInputStream = null;
                } catch (Throwable th) {
                    throw th;
                }
                if (!"file".equals(uri.getScheme())) {
                    if ("content".equals(uri.getScheme())) {
                        inputStreamOpenInputStream = this.A00.openInputStream(uri);
                        Preconditions.checkNotNull(inputStreamOpenInputStream);
                        try {
                            c54098Qox = new C54098Qox(inputStreamOpenInputStream);
                            if (inputStreamOpenInputStream != null) {
                                try {
                                    inputStreamOpenInputStream.close();
                                } catch (IOException e3) {
                                    AbstractC19000nL.A01(KBJ.class, "Failed to close InputStream", e3);
                                }
                            }
                        } catch (IOException e4) {
                            e = e4;
                            AbstractC19000nL.A01(KBJ.class, "Failed to create ExifInterface", e);
                            if (inputStreamOpenInputStream != null) {
                                try {
                                    inputStreamOpenInputStream.close();
                                } catch (IOException e5) {
                                    AbstractC19000nL.A01(KBJ.class, "Failed to close InputStream", e5);
                                }
                            }
                            i3 = 0;
                            return C42002Jta.A01(bitmapA00, i3);
                        }
                    }
                    i3 = 0;
                    return C42002Jta.A01(bitmapA00, i3);
                }
                c54098Qox = new C54098Qox(AiZ());
                int iA0V = c54098Qox.A0V("Orientation", 1);
                if (iA0V == 3) {
                    i3 = 180;
                } else if (iA0V == 6) {
                    i3 = 90;
                } else {
                    i3 = 270;
                    if (iA0V != 8) {
                        i3 = 0;
                    }
                }
                return C42002Jta.A01(bitmapA00, i3);
            } catch (Throwable th2) {
                if (inputStream == null) {
                    throw th2;
                }
                try {
                    inputStream.close();
                    throw th2;
                } catch (IOException e6) {
                    AbstractC19000nL.A01(KBJ.class, "Failed to close InputStream", e6);
                    throw th2;
                }
            }
        } catch (Exception e7) {
            C18960nH.A05(KBJ.class, "got exception decoding bitmap ", e7);
            return null;
        }
    }

    @Override // p000X.InterfaceC44572Kys
    public Bitmap AVf() {
        return A00(-1, Constants.LOAD_RESULT_NEED_REOPTIMIZATION);
    }

    @Override // p000X.InterfaceC44572Kys
    public String AiZ() {
        String path = this.A01.getPath();
        Preconditions.checkNotNull(path);
        return path;
    }

    @Override // p000X.InterfaceC44572Kys
    public long Aij() {
        return 0L;
    }

    @Override // p000X.InterfaceC44572Kys
    public String BJz() {
        return this.A01.toString();
    }

    @Override // p000X.InterfaceC44572Kys
    public Bitmap DEv() {
        return A00(320, 196608);
    }
}
