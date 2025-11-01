package p000X;

import android.graphics.Bitmap;
import android.util.Log;
import com.facebook.jni.HybridData;
import com.facebook.spectrum.BitmapTarget;
import com.facebook.spectrum.SpectrumException;
import com.facebook.spectrum.SpectrumHybrid;
import com.facebook.spectrum.SpectrumResult;
import com.facebook.spectrum.facebook.FacebookSpectrumLogger;
import com.facebook.spectrum.image.EncodedImageFormat;
import com.facebook.spectrum.image.ImageFormat;
import com.facebook.spectrum.options.DecodeOptions;
import com.facebook.spectrum.options.EncodeOptions;
import com.facebook.spectrum.options.TranscodeOptions;
import java.io.Closeable;
import java.io.IOException;

/* renamed from: X.R8s, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54509R8s implements InterfaceC55940Rsr {
    public SpectrumHybrid A00;
    public FacebookSpectrumLogger A01;

    public static void A00(Closeable closeable) throws IOException {
        try {
            closeable.close();
        } catch (IOException e) {
            Log.e("Spectrum", "Could not close stream", e);
        }
    }

    @Override // p000X.InterfaceC55940Rsr
    public SpectrumResult AMe(BitmapTarget bitmapTarget, RJQ rjq, DecodeOptions decodeOptions, Object obj) throws SpectrumException {
        FacebookSpectrumLogger facebookSpectrumLogger = this.A01;
        QQq qQqA00 = facebookSpectrumLogger.A00(decodeOptions, obj);
        try {
            try {
                try {
                    SpectrumResult spectrumResultDecode = this.A00.decode(rjq.A00, bitmapTarget, decodeOptions);
                    facebookSpectrumLogger.A01(spectrumResultDecode, qQqA00);
                    return spectrumResultDecode;
                } finally {
                    A00(rjq);
                }
            } catch (SpectrumException e) {
                facebookSpectrumLogger.A02(e, qQqA00);
                throw e;
            } catch (Exception e2) {
                facebookSpectrumLogger.A02(e2, qQqA00);
                throw new SpectrumException(null, null, null, null, e2);
            }
        } catch (Throwable th) {
            facebookSpectrumLogger.A01(null, qQqA00);
            throw th;
        }
    }

    @Override // p000X.InterfaceC55940Rsr
    public SpectrumResult AQo(Bitmap bitmap, RJN rjn, EncodeOptions encodeOptions, Object obj) throws SpectrumException {
        FacebookSpectrumLogger facebookSpectrumLogger = this.A01;
        QQq qQqA00 = facebookSpectrumLogger.A00(encodeOptions, obj);
        try {
            try {
                try {
                    SpectrumResult spectrumResultEncode = this.A00.encode(bitmap, rjn.A00, encodeOptions);
                    facebookSpectrumLogger.A01(spectrumResultEncode, qQqA00);
                    return spectrumResultEncode;
                } finally {
                    A00(rjn);
                }
            } catch (SpectrumException e) {
                facebookSpectrumLogger.A02(e, qQqA00);
                throw e;
            } catch (Exception e2) {
                facebookSpectrumLogger.A02(e2, qQqA00);
                throw new SpectrumException(null, null, null, null, e2);
            }
        } catch (Throwable th) {
            facebookSpectrumLogger.A01(null, qQqA00);
            throw th;
        }
    }

    @Override // p000X.InterfaceC55940Rsr
    public boolean BVY() {
        SpectrumHybrid spectrumHybrid = this.A00;
        try {
            spectrumHybrid.ensureNativeLibraryInitialized();
            HybridData hybridData = spectrumHybrid.mHybridData;
            if (hybridData != null) {
                if (hybridData.isValid()) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            Log.e("SpectrumHybrid", String.format(null, "Failed to load and initialize native: %s", AbstractC50863Ofy.A1a(th)), th);
            return false;
        }
    }

    @Override // p000X.InterfaceC55940Rsr
    public boolean BYE(ImageFormat imageFormat) {
        return ImageFormat.BITMAP.equals(imageFormat) || EncodedImageFormat.JPEG.equals(imageFormat) || EncodedImageFormat.PNG.equals(imageFormat) || EncodedImageFormat.WEBP.equals(imageFormat);
    }

    @Override // p000X.InterfaceC55940Rsr
    public SpectrumResult DFU(RJN rjn, RJQ rjq, TranscodeOptions transcodeOptions, Object obj) throws SpectrumException {
        FacebookSpectrumLogger facebookSpectrumLogger = this.A01;
        QQq qQqA00 = facebookSpectrumLogger.A00(transcodeOptions, obj);
        try {
            try {
                try {
                    try {
                        SpectrumResult spectrumResultTranscode = this.A00.transcode(rjq.A00, rjn.A00, transcodeOptions);
                        facebookSpectrumLogger.A01(spectrumResultTranscode, qQqA00);
                        return spectrumResultTranscode;
                    } finally {
                        A00(rjq);
                        A00(rjn);
                    }
                } catch (SpectrumException e) {
                    facebookSpectrumLogger.A02(e, qQqA00);
                    throw e;
                }
            } catch (Exception e2) {
                facebookSpectrumLogger.A02(e2, qQqA00);
                throw new SpectrumException(null, null, null, null, e2);
            }
        } catch (Throwable th) {
            facebookSpectrumLogger.A01(null, qQqA00);
            throw th;
        }
    }
}
