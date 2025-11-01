package com.facebook.images.encoder;

import android.graphics.Bitmap;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.spectrum.Configuration;
import com.facebook.spectrum.SpectrumException;
import com.facebook.spectrum.image.EncodedImageFormat;
import com.facebook.spectrum.image.ImageChromaSamplingMode;
import com.facebook.spectrum.options.EncodeOptions;
import com.facebook.spectrum.options.Transformations;
import com.facebook.spectrum.requirements.EncodeRequirement;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import p000X.AbstractC19000nL;
import p000X.AbstractC44810L6p;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C271818c;
import p000X.InterfaceC55796Rpq;
import p000X.InterfaceC55940Rsr;
import p000X.RJN;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class SpectrumJpegEncoder implements InterfaceC55796Rpq, CallerContextable {
    public static final CallerContext A01 = CallerContext.A06(SpectrumJpegEncoder.class);
    public final C0M4 A00 = C271818c.A00(148486);

    @Override // p000X.InterfaceC55796Rpq
    public void AHD(Bitmap bitmap, File file, int i) throws IOException {
        AHE(bitmap, file, i, false);
    }

    @Override // p000X.InterfaceC55796Rpq
    public boolean AHE(Bitmap bitmap, File file, int i, boolean z) throws IOException {
        boolean z2;
        FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(file);
        try {
            EncodeRequirement encodeRequirement = new EncodeRequirement(EncodedImageFormat.JPEG, i, EncodeRequirement.Mode.LOSSY);
            Configuration configuration = null;
            if (z) {
                Boolean boolA0K = AnonymousClass001.A0K();
                configuration = new Configuration(null, null, null, null, ImageChromaSamplingMode.S444, boolA0K, null, null, null, boolA0K, null, null, null, null);
            }
            try {
                InterfaceC55940Rsr interfaceC55940Rsr = (InterfaceC55940Rsr) this.A00.get();
                RJN rjn = new RJN();
                rjn.A00 = fileOutputStreamA0b;
                rjn.A01 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                EncodeOptions encodeOptions = new EncodeOptions();
                encodeOptions.encodeRequirement = encodeRequirement;
                Transformations transformations = new Transformations();
                transformations.resizeRequirement = null;
                transformations.cropRequirement = null;
                transformations.rotateRequirement = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                encodeOptions.transformations = transformations;
                encodeOptions.metadata = null;
                encodeOptions.configuration = configuration;
                encodeOptions.outputPixelSpecification = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC55940Rsr.AQo(bitmap, rjn, encodeOptions, A01);
                z2 = true;
            } catch (SpectrumException e) {
                AbstractC19000nL.A05("SpectrumJpegEncoder", e, "Failed to encode bitmap with Spectrum");
                z2 = false;
            }
            return z2;
        } finally {
            fileOutputStreamA0b.close();
        }
    }
}
