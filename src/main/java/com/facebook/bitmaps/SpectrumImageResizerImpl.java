package com.facebook.bitmaps;

import android.content.Context;
import android.graphics.Bitmap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bitmaps.exceptions.ImageResizingException;
import com.facebook.bitmaps.exceptions.ImageResizingInputFileException;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.inject.FbInjector;
import com.facebook.media.upload.photo.model.UploadFile;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.photos.base.analytics.upload.images.ImageData;
import com.facebook.photos.upload.mediaqualitykit.imagequalityutils.ImageQualityUtils;
import com.facebook.spectrum.BitmapTarget;
import com.facebook.spectrum.Configuration;
import com.facebook.spectrum.SpectrumResult;
import com.facebook.spectrum.image.EncodedImageFormat;
import com.facebook.spectrum.image.ImageSize;
import com.facebook.spectrum.image.ImageSpecification;
import com.facebook.spectrum.options.DecodeOptions;
import com.facebook.spectrum.options.TranscodeOptions;
import com.facebook.spectrum.requirements.CropRequirement;
import com.facebook.spectrum.requirements.EncodeRequirement;
import com.facebook.spectrum.requirements.ResizeRequirement;
import com.facebook.spectrum.requirements.RotateRequirement;
import java.io.File;
import java.io.FileOutputStream;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12610aP;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC36434HSp;
import p000X.AbstractC44810L6p;
import p000X.AbstractC53008Pxl;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C1CO;
import p000X.C2Da;
import p000X.C2E0;
import p000X.C2E4;
import p000X.C2N6;
import p000X.C51819P4t;
import p000X.C51820P4u;
import p000X.C52434PnF;
import p000X.C52527Pou;
import p000X.C54035Qmg;
import p000X.C54081QoA;
import p000X.C54331R1c;
import p000X.InterfaceC55900Rs2;
import p000X.InterfaceC55940Rsr;
import p000X.InterfaceC76673fl;
import p000X.QQ3;
import p000X.RJN;
import p000X.RJQ;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class SpectrumImageResizerImpl implements InterfaceC55900Rs2, CallerContextable {
    public Context A00;
    public C0M4 A01;
    public C0M4 A02;
    public InterfaceC76673fl A03;
    public ImageQualityUtils A04;
    public InterfaceC55940Rsr A05;
    public ResizeRequirement.Mode A06;

    public static ImageData A00(ImageSpecification imageSpecification, Double d, long j) {
        ImageData imageData = new ImageData();
        if (imageSpecification != null) {
            ImageSize imageSize = imageSpecification.size;
            if (imageSize != null) {
                imageData.width = imageSize.width;
                imageData.height = imageSize.height;
            }
            imageData.format = String.valueOf(imageSpecification.format);
        }
        if (d != null) {
            imageData.msSsim = d;
        }
        imageData.bytes = j;
        int i = -1;
        if (imageSpecification != null) {
            switch (imageSpecification.orientation) {
                case UP:
                case UP_MIRRORED:
                    i = 0;
                    break;
                case BOTTOM:
                case BOTTOM_MIRRORED:
                    i = 180;
                    break;
                case LEFT_MIRRORED:
                case LEFT:
                    i = 270;
                    break;
                case RIGHT:
                case RIGHT_MIRRORED:
                    i = 90;
                    break;
            }
        }
        imageData.rotation = i;
        return imageData;
    }

    public static boolean A01(InterfaceC55940Rsr interfaceC55940Rsr, String str) throws Throwable {
        EncodedImageFormat encodedImageFormat;
        C2Da c2DaA01 = C2E4.A03.A01(str);
        if (c2DaA01 == null) {
            return false;
        }
        if (C2E0.A07.equals(c2DaA01)) {
            encodedImageFormat = EncodedImageFormat.JPEG;
        } else if (C2E0.A08.equals(c2DaA01)) {
            encodedImageFormat = EncodedImageFormat.PNG;
        } else if (C2E0.A04.equals(c2DaA01)) {
            encodedImageFormat = EncodedImageFormat.GIF;
        } else if (C2E0.A00(c2DaA01)) {
            encodedImageFormat = EncodedImageFormat.WEBP;
        } else {
            if (!C2E0.A05.equals(c2DaA01)) {
                return false;
            }
            encodedImageFormat = EncodedImageFormat.HEIF;
        }
        return interfaceC55940Rsr.BYE(encodedImageFormat);
    }

    public static boolean A02(Throwable th) {
        String message;
        Throwable cause = th.getCause();
        return (cause != null && A02(cause)) || (th instanceof OutOfMemoryError) || ((message = th.getMessage()) != null && (message.matches(".*[mM]emory.*") || message.matches(".*bad_alloc.*")));
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0281: INVOKE (r0v3 ?? I:X.QoA), (r2 I:com.facebook.media.upload.photo.model.UploadFile), (r4 I:java.lang.Throwable) VIRTUAL call: X.QoA.A0E(com.facebook.media.upload.photo.model.UploadFile, java.lang.Throwable):void A[MD:(com.facebook.media.upload.photo.model.UploadFile, java.lang.Throwable):void (m)], block:B:72:0x0279 */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0279: IGET (r0 I:X.0M4) = (r3 I:com.facebook.bitmaps.SpectrumImageResizerImpl) com.facebook.bitmaps.SpectrumImageResizerImpl.A02 X.0M4, block:B:72:0x0279 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c4  */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.facebook.bitmaps.SpectrumImageResizerImpl] */
    @Override // p000X.InterfaceC55900Rs2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C52527Pou Cto(QQ3 qq3, UploadFile uploadFile, String str) throws ImageResizingException {
        ?? r3;
        UploadFile uploadFileA0E;
        boolean z;
        ImageResizingException imageResizingInputFileException;
        String strValueOf;
        Double dValueOf;
        ImageSize imageSize;
        int i;
        ImageSize imageSize2;
        CropRequirement cropRequirementMakeRelativeToOrigin;
        FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(FbInjector.A00());
        try {
            String strA00 = AbstractC53008Pxl.A00(uploadFile);
            if (qq3.A04) {
                z = false;
                try {
                    String str2 = uploadFile.A02;
                    File fileA0G = AnonymousClass001.A0G(str2);
                    File fileA0G2 = AnonymousClass001.A0G(str);
                    C0M4 c0m4 = this.A02;
                    ((C54081QoA) c0m4.get()).A0B(uploadFile, 100);
                    AbstractC12610aP.A01(fileA0G, fileA0G2);
                    Dimension dimensionA03 = C54035Qmg.A03(str2);
                    ImageData imageData = new ImageData();
                    int i2 = dimensionA03.A01;
                    imageData.width = i2;
                    int i3 = dimensionA03.A00;
                    imageData.height = i3;
                    imageData.format = XplatRemoteAsset.UNKNOWN;
                    imageData.bytes = fileA0G.length();
                    ((C54081QoA) c0m4.get()).A0A(fbUserSessionA0N, uploadFile, imageData, imageData, "Transcoding skipped");
                    C52434PnF c52434PnF = new C52434PnF();
                    c52434PnF.A01 = i2;
                    c52434PnF.A00 = i3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    QQ3 qq32 = new QQ3(1.0f, 100, i3, i2, false, false, false);
                    C52527Pou c52527Pou = new C52527Pou();
                    c52527Pou.A00 = qq32;
                    c52527Pou.A01 = c52434PnF;
                    c52527Pou.A02 = c52434PnF;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c52527Pou;
                } catch (Exception e) {
                    ((C54081QoA) this.A02.get()).A0E(uploadFile, e);
                    imageResizingInputFileException = new ImageResizingException(AbstractC10760Rg.A0k(AnonymousClass001.A0X(e), ", ", e.getMessage()), e);
                }
            } else if (AnonymousClass001.A1V(strA00)) {
                InterfaceC55940Rsr interfaceC55940Rsr = this.A05;
                if (!A01(interfaceC55940Rsr, strA00)) {
                    return ((C54331R1c) this.A01.get()).Ctp(qq3, strA00, str);
                }
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                if (mobileConfigUnsafeContext.Ac4(36310804581451226L)) {
                    boolean z2 = Math.random() < mobileConfigUnsafeContext.AkJ(37155229511712922L);
                    EncodeRequirement.Mode mode = EncodeRequirement.Mode.LOSSY;
                    EncodedImageFormat encodedImageFormat = EncodedImageFormat.JPEG;
                    int i4 = qq3.A01;
                    EncodeRequirement encodeRequirement = new EncodeRequirement(encodedImageFormat, i4, mode);
                    C51820P4u c51820P4u = new C51820P4u();
                    c51820P4u.A03 = encodeRequirement;
                    c51820P4u.A00 = new Configuration(null, true, null, null, null, null, null, null, null, null, null, null, null, null);
                    c51820P4u.A00(new ImageSize(qq3.A03, qq3.A02), this.A06);
                    float f = qq3.A00;
                    if (f != 1.0f) {
                        if (f > 1.0f) {
                            float f2 = (1.0f - (1.0f / f)) / 2.0f;
                            cropRequirementMakeRelativeToOrigin = CropRequirement.makeRelativeToOrigin(f2, 0.0f, 1.0f - f2, 1.0f, true);
                        } else {
                            float f3 = (1.0f - (f / 1.0f)) / 2.0f;
                            cropRequirementMakeRelativeToOrigin = CropRequirement.makeRelativeToOrigin(0.0f, f3, 1.0f, 1.0f - f3, true);
                        }
                        c51820P4u.A02 = cropRequirementMakeRelativeToOrigin;
                    }
                    if (qq3.A06) {
                        c51820P4u.A05 = new RotateRequirement(true);
                    }
                    C0M4 c0m42 = this.A02;
                    ((C54081QoA) c0m42.get()).A0B(uploadFile, i4);
                    RJQ rjqA00 = RJQ.A00(strA00);
                    FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(AnonymousClass001.A0G(str));
                    RJN rjn = new RJN();
                    rjn.A00 = fileOutputStreamA0b;
                    rjn.A01 = true;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    SpectrumResult spectrumResultDFU = interfaceC55940Rsr.DFU(rjn, rjqA00, new TranscodeOptions(c51820P4u), CallerContext.A08(SpectrumImageResizer.class, "scaleImageAndWriteToFile"));
                    if (z2) {
                        try {
                            ImageSpecification imageSpecification = spectrumResultDFU.outputImageSpecification;
                            if (imageSpecification == null) {
                                strValueOf = "OutputImageSpecification is null";
                                dValueOf = null;
                            } else {
                                ImageSize imageSize3 = imageSpecification.size;
                                ImageQualityUtils imageQualityUtils = this.A04;
                                if (imageQualityUtils == null) {
                                    imageQualityUtils = new ImageQualityUtils();
                                    this.A04 = imageQualityUtils;
                                }
                                int i5 = imageSize3.width;
                                int i6 = imageSize3.height;
                                C51819P4t c51819P4tBuilder = DecodeOptions.Builder();
                                c51819P4tBuilder.A00(new ImageSize(i5, i6), ResizeRequirement.Mode.EXACT);
                                DecodeOptions decodeOptions = new DecodeOptions(c51819P4tBuilder);
                                CallerContext callerContextA08 = CallerContext.A08(SpectrumImageResizer.class, "callerContext");
                                BitmapTarget bitmapTarget = new BitmapTarget();
                                BitmapTarget bitmapTarget2 = new BitmapTarget();
                                interfaceC55940Rsr.AMe(bitmapTarget2, RJQ.A00(str), decodeOptions, callerContextA08);
                                Bitmap bitmap = bitmapTarget2.mBitmap;
                                dValueOf = null;
                                if (bitmap != null) {
                                    interfaceC55940Rsr.AMe(bitmapTarget, RJQ.A00(strA00), decodeOptions, callerContextA08);
                                    Bitmap bitmap2 = bitmapTarget.mBitmap;
                                    if (bitmap2 != null) {
                                        dValueOf = Double.valueOf(imageQualityUtils.calculateGrayscaleMSSSIM(bitmap2, bitmap));
                                    }
                                }
                                strValueOf = null;
                            }
                        } catch (Exception | OutOfMemoryError e2) {
                            strValueOf = String.valueOf(e2);
                            dValueOf = null;
                        }
                    } else {
                        dValueOf = null;
                        strValueOf = null;
                    }
                    ((C54081QoA) c0m42.get()).A0A(fbUserSessionA0N, uploadFile, A00(spectrumResultDFU.inputImageSpecification, null, spectrumResultDFU.totalBytesRead), A00(spectrumResultDFU.outputImageSpecification, dValueOf, spectrumResultDFU.totalBytesWritten), strValueOf);
                    ImageSpecification imageSpecification2 = spectrumResultDFU.outputImageSpecification;
                    if (imageSpecification2 != null && (imageSize = imageSpecification2.size) != null) {
                        ImageSpecification imageSpecification3 = spectrumResultDFU.inputImageSpecification;
                        int i7 = -1;
                        if (imageSpecification3 == null || (imageSize2 = imageSpecification3.size) == null) {
                            i = -1;
                        } else {
                            i7 = imageSize2.width;
                            i = imageSize2.height;
                        }
                        C52434PnF c52434PnF2 = new C52434PnF();
                        c52434PnF2.A01 = i7;
                        c52434PnF2.A00 = i;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        int i8 = imageSize.width;
                        int i9 = imageSize.height;
                        C52434PnF c52434PnF3 = new C52434PnF();
                        c52434PnF3.A01 = i8;
                        c52434PnF3.A00 = i9;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C52527Pou c52527Pou2 = new C52527Pou();
                        c52527Pou2.A00 = qq3;
                        c52527Pou2.A01 = c52434PnF2;
                        c52527Pou2.A02 = c52434PnF3;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c52527Pou2;
                    }
                    z = false;
                    imageResizingInputFileException = new ImageResizingException("empty result");
                }
            } else {
                z = false;
                imageResizingInputFileException = new ImageResizingInputFileException(AbstractC10760Rg.A0Z("N/missing file: ", strA00));
            }
            imageResizingInputFileException.mRetryMightWork = z;
            throw imageResizingInputFileException;
        } catch (Exception | OutOfMemoryError e3) {
            ((C54081QoA) r3.A02.get()).A0E(uploadFileA0E, e3);
            throw new ImageResizingException("Future execution failed", e3, A02(e3));
        }
    }

    @Override // p000X.InterfaceC55900Rs2
    public C52527Pou Ctp(QQ3 qq3, String str, String str2) {
        C2N6.A07(str, AbstractC36434HSp.A00(40));
        C2N6.A07(str, "inputPath");
        return Cto(qq3, new UploadFile(str, null, str, true, true, false), str2);
    }

    @Override // p000X.InterfaceC55900Rs2
    public Bitmap Ctq(String str, int i, int i2) throws ImageResizingException {
        InterfaceC55940Rsr interfaceC55940Rsr = this.A05;
        if (!A01(interfaceC55940Rsr, str)) {
            return ((C54331R1c) this.A01.get()).Ctq(str, i, i2);
        }
        C51819P4t c51819P4tBuilder = DecodeOptions.Builder();
        c51819P4tBuilder.A00(new ImageSize(i, i2), this.A06);
        c51819P4tBuilder.A05 = new RotateRequirement(true);
        try {
            BitmapTarget bitmapTarget = new BitmapTarget();
            interfaceC55940Rsr.AMe(bitmapTarget, RJQ.A00(str), new DecodeOptions(c51819P4tBuilder), CallerContext.A08(SpectrumImageResizer.class, "scaleImageToBitmap"));
            Bitmap bitmap = bitmapTarget.mBitmap;
            if (bitmap != null) {
                return bitmap;
            }
            ImageResizingException imageResizingException = new ImageResizingException("Resize operation returned null bitmap");
            imageResizingException.mRetryMightWork = false;
            throw imageResizingException;
        } catch (Exception | OutOfMemoryError e) {
            throw new ImageResizingException("Future execution failed", e, A02(e));
        }
    }

    @Override // p000X.InterfaceC55900Rs2
    public void D4y() {
        ((C54331R1c) this.A01.get()).D4y();
        this.A06 = ResizeRequirement.Mode.EXACT;
    }
}
