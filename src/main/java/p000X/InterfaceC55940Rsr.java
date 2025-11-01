package p000X;

import android.graphics.Bitmap;
import com.facebook.spectrum.BitmapTarget;
import com.facebook.spectrum.SpectrumResult;
import com.facebook.spectrum.image.ImageFormat;
import com.facebook.spectrum.options.DecodeOptions;
import com.facebook.spectrum.options.EncodeOptions;
import com.facebook.spectrum.options.TranscodeOptions;

/* renamed from: X.Rsr, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public interface InterfaceC55940Rsr {
    SpectrumResult AMe(BitmapTarget bitmapTarget, RJQ rjq, DecodeOptions decodeOptions, Object obj);

    SpectrumResult AQo(Bitmap bitmap, RJN rjn, EncodeOptions encodeOptions, Object obj);

    boolean BVY();

    boolean BYE(ImageFormat imageFormat);

    SpectrumResult DFU(RJN rjn, RJQ rjq, TranscodeOptions transcodeOptions, Object obj);
}
