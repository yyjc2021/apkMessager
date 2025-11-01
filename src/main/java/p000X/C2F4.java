package p000X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import androidx.core.view.inputmethod.EditorInfoCompat;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.2F4, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2F4 implements InterfaceC872143w {
    @Override // p000X.InterfaceC872143w
    public InterfaceC76353f8 createImageTranscoder(C2Da c2Da, final boolean z) throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        C24750yX.A0G(c2Da, 0);
        try {
            Class<?> cls = Class.forName("com.facebook.imagepipeline.nativecode.NativeJpegTranscoderFactory");
            Class cls2 = Integer.TYPE;
            Class cls3 = Boolean.TYPE;
            Object objNewInstance = cls.getConstructor(cls2, cls3, cls3).newInstance(Integer.valueOf(EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH), false, true);
            if (objNewInstance == null) {
                C24750yX.A0K(objNewInstance, "null cannot be cast to non-null type com.facebook.imagepipeline.transcoder.ImageTranscoderFactory");
                throw C0RU.createAndThrow();
            }
            InterfaceC76353f8 interfaceC76353f8CreateImageTranscoder = ((InterfaceC872143w) objNewInstance).createImageTranscoder(c2Da, z);
            return interfaceC76353f8CreateImageTranscoder == null ? new InterfaceC76353f8(z) { // from class: X.2bw
                public final boolean A00;

                {
                    this.A00 = z;
                }

                @Override // p000X.InterfaceC76353f8
                public boolean canResize(C2CF c2cf, C49272Fd c49272Fd, C78303kQ c78303kQ) {
                    return this.A00 && AbstractC54562bx.A00(c78303kQ, c49272Fd, c2cf, EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) > 1;
                }

                @Override // p000X.InterfaceC76353f8
                public boolean canTranscode(C2Da c2Da2) {
                    C24750yX.A0G(c2Da2, 0);
                    return c2Da2 == C2E0.A05 || c2Da2 == C2E0.A07;
                }

                @Override // p000X.InterfaceC76353f8
                public String getIdentifier() {
                    return "SimpleImageTranscoder";
                }

                /* JADX WARN: Can't wrap try/catch for region: R(4:19|(6:(3:21|(2:23|(8:25|(1:27)|38|65|39|(1:41)|42|(2:49|51)(2:(2:45|(2:47|50)(0))(1:48)|51))(1:29))(1:30)|28)(1:31)|65|39|(0)|42|(0)(0))|70|35) */
                /* JADX WARN: Code restructure failed: missing block: B:36:0x00a5, code lost:
                
                    r0 = e;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:37:0x00a6, code lost:
                
                    r7 = r10;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:58:0x00ee, code lost:
                
                    r0 = th;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:59:0x00ef, code lost:
                
                    r7 = r10;
                 */
                /* JADX WARN: Removed duplicated region for block: B:41:0x00b5  */
                /* JADX WARN: Removed duplicated region for block: B:44:0x00c0  */
                /* JADX WARN: Removed duplicated region for block: B:49:0x00c9 A[Catch: OutOfMemoryError -> 0x00d4, all -> 0x00ec, TryCatch #0 {OutOfMemoryError -> 0x00d4, blocks: (B:39:0x00a9, B:42:0x00b6, B:50:0x00cc, B:51:0x00ce, B:48:0x00c6, B:49:0x00c9), top: B:65:0x00a9 }] */
                @Override // p000X.InterfaceC76353f8
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public C113735Vf transcode(C2CF c2cf, OutputStream outputStream, C49272Fd c49272Fd, C78303kQ c78303kQ, C2Da c2Da2, Integer num, ColorSpace colorSpace) throws Throwable {
                    Matrix matrix;
                    Bitmap bitmapCreateBitmap;
                    C113735Vf c113735Vf;
                    int i;
                    C2Da c2Da3;
                    float f;
                    C49272Fd c49272Fd2 = c49272Fd;
                    if (c49272Fd == null) {
                        c49272Fd2 = C49272Fd.A02;
                    }
                    int iA00 = !this.A00 ? 1 : AbstractC54562bx.A00(c78303kQ, c49272Fd2, c2cf, EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH);
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inSampleSize = iA00;
                    if (colorSpace != null) {
                        options.inPreferredColorSpace = colorSpace;
                    }
                    try {
                        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(c2cf.A06(), null, options);
                        if (bitmapDecodeStream == null) {
                            AbstractC17300kB.A05("SimpleImageTranscoder", "Couldn't decode the EncodedImage InputStream ! ");
                            C2CF.A03(c2cf);
                            C2Da c2Da4 = c2cf.A07;
                            C24750yX.A0C(c2Da4);
                            return new C113735Vf(c2Da4, 2);
                        }
                        C08060Dl c08060Dl = AbstractC93904aU.A00;
                        C2CF.A03(c2cf);
                        if (C18O.A1Z(c08060Dl, c2cf.A00)) {
                            int iA01 = AbstractC93904aU.A01(c49272Fd2, c2cf);
                            matrix = new Matrix();
                            try {
                                try {
                                    if (iA01 != 2) {
                                        if (iA01 == 7) {
                                            f = -90.0f;
                                        } else if (iA01 != 4) {
                                            if (iA01 == 5) {
                                                f = 90.0f;
                                            }
                                            bitmapCreateBitmap = bitmapDecodeStream;
                                            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
                                            bitmapCreateBitmap.compress(compressFormat, 85, outputStream);
                                            int i2 = iA00 > 1 ? 0 : 1;
                                            i = C3F3.A00[compressFormat.ordinal()];
                                            if (i == 1) {
                                                c2Da3 = C2E0.A07;
                                                c113735Vf = new C113735Vf(c2Da3, i2);
                                            } else {
                                                if (i == 2) {
                                                    c2Da3 = C2E0.A08;
                                                } else if (i == 3) {
                                                    c2Da3 = C2E0.A0D;
                                                }
                                                c113735Vf = new C113735Vf(c2Da3, i2);
                                            }
                                        } else {
                                            f = 180.0f;
                                        }
                                        matrix.setRotate(f);
                                        matrix.postScale(-1.0f, 1.0f);
                                    } else {
                                        matrix.setScale(-1.0f, 1.0f);
                                    }
                                    Bitmap.CompressFormat compressFormat2 = Bitmap.CompressFormat.JPEG;
                                    bitmapCreateBitmap.compress(compressFormat2, 85, outputStream);
                                    if (iA00 > 1) {
                                    }
                                    i = C3F3.A00[compressFormat2.ordinal()];
                                    if (i == 1) {
                                    }
                                } catch (Throwable th) {
                                    Throwable th2 = th;
                                    bitmapCreateBitmap.recycle();
                                    bitmapDecodeStream.recycle();
                                    throw th2;
                                }
                            } catch (OutOfMemoryError e) {
                                OutOfMemoryError e2 = e;
                                AbstractC17300kB.A08("SimpleImageTranscoder", "Out-Of-Memory during transcode", e2);
                                C2CF.A03(c2cf);
                                C2Da c2Da5 = c2cf.A07;
                                C24750yX.A0C(c2Da5);
                                c113735Vf = new C113735Vf(c2Da5, 2);
                                bitmapCreateBitmap.recycle();
                                bitmapDecodeStream.recycle();
                                return c113735Vf;
                            }
                            int width = bitmapDecodeStream.getWidth();
                            int height = bitmapDecodeStream.getHeight();
                            AbstractC11090Sv.A00(bitmapDecodeStream);
                            bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeStream, 0, 0, width, height, matrix, false);
                        } else {
                            int iA02 = AbstractC93904aU.A02(c49272Fd2, c2cf);
                            if (iA02 != 0) {
                                matrix = new Matrix();
                                matrix.setRotate(iA02);
                                int width2 = bitmapDecodeStream.getWidth();
                                int height2 = bitmapDecodeStream.getHeight();
                                AbstractC11090Sv.A00(bitmapDecodeStream);
                                bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeStream, 0, 0, width2, height2, matrix, false);
                                Bitmap.CompressFormat compressFormat22 = Bitmap.CompressFormat.JPEG;
                                bitmapCreateBitmap.compress(compressFormat22, 85, outputStream);
                                if (iA00 > 1) {
                                }
                                i = C3F3.A00[compressFormat22.ordinal()];
                                if (i == 1) {
                                }
                            }
                            bitmapCreateBitmap = bitmapDecodeStream;
                            Bitmap.CompressFormat compressFormat222 = Bitmap.CompressFormat.JPEG;
                            bitmapCreateBitmap.compress(compressFormat222, 85, outputStream);
                            if (iA00 > 1) {
                            }
                            i = C3F3.A00[compressFormat222.ordinal()];
                            if (i == 1) {
                            }
                        }
                        bitmapCreateBitmap.recycle();
                        bitmapDecodeStream.recycle();
                        return c113735Vf;
                    } catch (OutOfMemoryError e3) {
                        AbstractC17300kB.A08("SimpleImageTranscoder", "Out-Of-Memory during transcode", e3);
                        C2CF.A03(c2cf);
                        C2Da c2Da6 = c2cf.A07;
                        C24750yX.A0C(c2Da6);
                        return new C113735Vf(c2Da6, 2);
                    }
                }
            } : interfaceC76353f8CreateImageTranscoder;
        } catch (ClassNotFoundException e) {
            throw C18N.A0r("Dependency ':native-imagetranscoder' is needed to use the default native image transcoder.", e);
        } catch (IllegalAccessException e2) {
            throw C18N.A0r("Dependency ':native-imagetranscoder' is needed to use the default native image transcoder.", e2);
        } catch (IllegalArgumentException e3) {
            throw C18N.A0r("Dependency ':native-imagetranscoder' is needed to use the default native image transcoder.", e3);
        } catch (InstantiationException e4) {
            throw C18N.A0r("Dependency ':native-imagetranscoder' is needed to use the default native image transcoder.", e4);
        } catch (NoSuchMethodException e5) {
            throw C18N.A0r("Dependency ':native-imagetranscoder' is needed to use the default native image transcoder.", e5);
        } catch (SecurityException e6) {
            throw C18N.A0r("Dependency ':native-imagetranscoder' is needed to use the default native image transcoder.", e6);
        } catch (InvocationTargetException e7) {
            throw C18N.A0r("Dependency ':native-imagetranscoder' is needed to use the default native image transcoder.", e7);
        }
    }
}
