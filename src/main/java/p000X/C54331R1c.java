package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.ExifInterface;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bitmaps.Dimension;
import com.facebook.bitmaps.exceptions.ImageResizingException;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.media.upload.photo.model.UploadFile;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.photos.base.analytics.upload.images.ImageData;
import com.facebook.photos.upload.mediaqualitykit.imagequalityutils.ImageQualityUtils;
import java.io.File;
import java.io.IOException;
import java.util.Locale;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.R1c, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54331R1c implements InterfaceC55900Rs2, CallerContextable {
    public static final String __redex_internal_original_name = "JavaImageResizer";
    public Context A00;
    public C54035Qmg A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public InterfaceC76673fl A05;
    public ImageQualityUtils A06;

    private Integer A00() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A09(this.A05, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        String strBGD = ((MobileConfigUnsafeContext) C1CO.A03()).BGD(72906056237318663L);
        if (strBGD == null) {
            return C0RG.A00;
        }
        try {
            String upperCase = strBGD.toUpperCase(Locale.getDefault());
            if (upperCase.equals("JPEG")) {
                return C0RG.A00;
            }
            if (upperCase.equals("AVIF")) {
                return C0RG.A01;
            }
            if (upperCase.equals("HEIC")) {
                return C0RG.A0C;
            }
            if (upperCase.equals("PNG")) {
                return C0RG.A0N;
            }
            if (upperCase.equals("WEBP")) {
                return C0RG.A0Y;
            }
            throw AnonymousClass001.A0L(upperCase);
        } catch (IllegalArgumentException e) {
            C18960nH.A08(C54331R1c.class, "Invalid upload image format: %s", e, strBGD);
            return C0RG.A00;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0227 A[Catch: Pk3 -> 0x0286, all -> 0x02ba, TryCatch #4 {all -> 0x02ba, blocks: (B:8:0x005e, B:10:0x007f, B:11:0x008a, B:13:0x00be, B:37:0x0151, B:38:0x0154, B:40:0x015a, B:42:0x015e, B:43:0x0165, B:45:0x016b, B:48:0x0171, B:50:0x0182, B:52:0x018a, B:54:0x0190, B:55:0x0194, B:64:0x01ba, B:67:0x01e9, B:70:0x0227, B:71:0x0229, B:73:0x024f, B:75:0x025a, B:61:0x01b1, B:89:0x0294, B:90:0x02b9, B:84:0x028b, B:85:0x028e, B:86:0x0291, B:14:0x00cf), top: B:104:0x005e }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0282  */
    @Override // p000X.InterfaceC55900Rs2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C52527Pou Cto(QQ3 qq3, UploadFile uploadFile, String str) {
        boolean z;
        boolean z2;
        C54035Qmg c54035Qmg;
        File fileA0G;
        int i;
        int i2;
        Integer numA00;
        float f;
        String strValueOf;
        ImageQualityUtils imageQualityUtils;
        int i3;
        int i4;
        float f2;
        Double dValueOf;
        Bitmap bitmapDecodeFile;
        String str2 = uploadFile.A02;
        C0Js c0Js = (C0Js) this.A03.get();
        C24750yX.A0G(c0Js, 3);
        QQq qQq = new QQq(c0Js, C54331R1c.class.getName(), "scaleImageAndWriteToFile");
        File fileA0G2 = AnonymousClass001.A0G(str);
        Context context = this.A00;
        FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(context);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        if (mobileConfigUnsafeContext.Ac4(36310804581451226L)) {
            z = Math.random() < mobileConfigUnsafeContext.AkJ(37155229511712922L);
        }
        boolean zAc4 = mobileConfigUnsafeContext.Ac4(36310804582565342L);
        try {
            try {
                qQq.A01(Pe1.A04);
                C2E5 c2e5 = C2E4.A03;
                C2Da c2DaA01 = c2e5.A01(str2);
                String strValueOf2 = String.valueOf(c2DaA01);
                long jA0N = AbstractC50864Ofz.A0N(str2);
                Dimension dimensionA03 = C54035Qmg.A03(str2);
                int iA00 = C54035Qmg.A00(str2);
                if (strValueOf2 != null) {
                    qQq.A01.A0E("input_type", AbstractC93754aD.A0t(strValueOf2));
                }
                C2R7 c2r7 = qQq.A01;
                c2r7.A0D("input_length", jA0N);
                int i5 = dimensionA03.A01;
                int i6 = dimensionA03.A00;
                c2r7.A0C("input_width", i5);
                c2r7.A0C("input_height", i6);
                C0M4 c0m4 = this.A02;
                C54081QoA c54081QoA = (C54081QoA) c0m4.get();
                int i7 = qq3.A01;
                c54081QoA.A0B(uploadFile, i7);
                if (zAc4) {
                    c54035Qmg = this.A01;
                    fileA0G = AnonymousClass001.A0G(str2);
                    i = qq3.A03;
                    i2 = qq3.A02;
                    numA00 = A00();
                    f = qq3.A00;
                } else {
                    c54035Qmg = this.A01;
                    fileA0G = AnonymousClass001.A0G(str2);
                    i = qq3.A03;
                    i2 = qq3.A02;
                    numA00 = A00();
                    f = 1.0f;
                }
                Bitmap bitmapA04 = null;
                try {
                    AbstractC93744aC.A17(context);
                    bitmapA04 = c54035Qmg.A04(context, Uri.fromFile(fileA0G), i, i2, false);
                    C52584Ppr c52584PprA02 = C54035Qmg.A02(f);
                    if (c52584PprA02 != null) {
                        bitmapA04 = C54035Qmg.A01(bitmapA04, c52584PprA02);
                    }
                    JIH.A00.A01(bitmapA04, fileA0G2, numA00, i7);
                    if (numA00 == C0RG.A00 || numA00 == C0RG.A0N || numA00 == C0RG.A0Y) {
                        String absolutePath = fileA0G.getAbsolutePath();
                        String absolutePath2 = fileA0G2.getAbsolutePath();
                        try {
                            ExifInterface exifInterface = new ExifInterface(absolutePath);
                            ExifInterface exifInterface2 = new ExifInterface(absolutePath2);
                            String[] strArr = C54035Qmg.A01;
                            int i8 = 0;
                            do {
                                String str3 = strArr[i8];
                                String attribute = exifInterface.getAttribute(str3);
                                if (attribute != null) {
                                    exifInterface2.setAttribute(str3, attribute);
                                }
                                i8++;
                            } while (i8 < 19);
                            exifInterface2.saveAttributes();
                        } catch (IOException e) {
                            throw new C51646Owt(AbstractC10760Rg.A0Z("I/O error while loading: ", AbstractC10760Rg.A0x("copyExif from ", absolutePath, " to ", absolutePath2)), e);
                        }
                    }
                    if (bitmapA04 != null) {
                        bitmapA04.recycle();
                    }
                    Dimension dimensionA032 = C54035Qmg.A03(str);
                    if (z) {
                        try {
                            imageQualityUtils = this.A06;
                            if (imageQualityUtils == null) {
                                imageQualityUtils = new ImageQualityUtils();
                                this.A06 = imageQualityUtils;
                            }
                            i3 = dimensionA032.A01;
                            i4 = dimensionA032.A00;
                            f2 = zAc4 ? qq3.A00 : 1.0f;
                            z2 = false;
                            z2 = false;
                            z2 = false;
                        } catch (Exception | OutOfMemoryError e2) {
                            e = e2;
                            z2 = false;
                        }
                        try {
                            try {
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inSampleSize = 1;
                                Bitmap bitmapDecodeFile2 = BitmapFactory.decodeFile(str, options);
                                dValueOf = null;
                                if (bitmapDecodeFile2 != null && (bitmapDecodeFile = BitmapFactory.decodeFile(str2, options)) != null) {
                                    C52584Ppr c52584PprA022 = C54035Qmg.A02(f2);
                                    if (c52584PprA022 != null) {
                                        bitmapDecodeFile = C54035Qmg.A01(bitmapDecodeFile, c52584PprA022);
                                    }
                                    AbstractC11090Sv.A00(bitmapDecodeFile2);
                                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeFile2, i3, i4, true);
                                    AbstractC11090Sv.A00(bitmapDecodeFile);
                                    dValueOf = Double.valueOf(imageQualityUtils.calculateGrayscaleMSSSIM(Bitmap.createScaledBitmap(bitmapDecodeFile, i3, i4, true), bitmapCreateScaledBitmap));
                                }
                                strValueOf = null;
                            } catch (Pk3 e3) {
                                e = e3;
                                qQq.A02(e);
                                qQq.A01.A0G("transcoder_success", z2);
                                ((C54081QoA) this.A02.get()).A0E(uploadFile, e);
                                throw new ImageResizingException(AbstractC10760Rg.A0Z("J/scaleJpegFile ", str2), e, z2);
                            }
                        } catch (Exception | OutOfMemoryError e4) {
                            e = e4;
                            strValueOf = String.valueOf(e);
                            dValueOf = null;
                            long jA0N2 = AbstractC50864Ofz.A0N(str);
                            int iA002 = C54035Qmg.A00(str);
                            C2Da c2DaA012 = c2e5.A01(str);
                            int i9 = dimensionA032.A01;
                            int i10 = dimensionA032.A00;
                            c2r7.A0C("output_width", i9);
                            c2r7.A0C("output_height", i10);
                            c2r7.A0D("output_length", jA0N2);
                            c2r7.A0E("output_type", C0RG.A01.intValue() != 0 ? "JPEG" : "BITMAP");
                            c2r7.A0G("transcoder_success", true);
                            C54081QoA c54081QoA2 = (C54081QoA) c0m4.get();
                            ImageData imageData = new ImageData();
                            imageData.width = dimensionA03.A01;
                            imageData.height = dimensionA03.A00;
                            imageData.format = String.valueOf(c2DaA01);
                            imageData.bytes = jA0N;
                            imageData.rotation = iA00;
                            ImageData imageData2 = new ImageData();
                            imageData2.width = dimensionA032.A01;
                            imageData2.height = dimensionA032.A00;
                            if (dValueOf != null) {
                            }
                            imageData2.format = String.valueOf(c2DaA012);
                            imageData2.bytes = jA0N2;
                            imageData2.rotation = iA002;
                            c54081QoA2.A0A(fbUserSessionA0N, uploadFile, imageData, imageData2, strValueOf);
                            C52434PnF c52434PnF = new C52434PnF();
                            c52434PnF.A01 = i5;
                            c52434PnF.A00 = i6;
                            C$StoreFenceHelper.DUMMY_VOLATILE = z2 ? 1 : 0;
                            C52434PnF c52434PnF2 = new C52434PnF();
                            c52434PnF2.A01 = i9;
                            c52434PnF2.A00 = i10;
                            C$StoreFenceHelper.DUMMY_VOLATILE = z2 ? 1 : 0;
                            C52527Pou c52527Pou = new C52527Pou();
                            c52527Pou.A00 = qq3;
                            c52527Pou.A01 = c52434PnF;
                            c52527Pou.A02 = c52434PnF2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = z2 ? 1 : 0;
                            qQq.A00();
                            C51584Ovq.A00((C35291fi) this.A04.get()).A03(c2r7);
                            if (C18960nH.A01.BYv(2)) {
                            }
                            return c52527Pou;
                        }
                        long jA0N22 = AbstractC50864Ofz.A0N(str);
                        int iA0022 = C54035Qmg.A00(str);
                        C2Da c2DaA0122 = c2e5.A01(str);
                        int i92 = dimensionA032.A01;
                        int i102 = dimensionA032.A00;
                        c2r7.A0C("output_width", i92);
                        c2r7.A0C("output_height", i102);
                        c2r7.A0D("output_length", jA0N22);
                        c2r7.A0E("output_type", C0RG.A01.intValue() != 0 ? "JPEG" : "BITMAP");
                        c2r7.A0G("transcoder_success", true);
                        C54081QoA c54081QoA22 = (C54081QoA) c0m4.get();
                        ImageData imageData3 = new ImageData();
                        imageData3.width = dimensionA03.A01;
                        imageData3.height = dimensionA03.A00;
                        imageData3.format = String.valueOf(c2DaA01);
                        imageData3.bytes = jA0N;
                        imageData3.rotation = iA00;
                        ImageData imageData22 = new ImageData();
                        imageData22.width = dimensionA032.A01;
                        imageData22.height = dimensionA032.A00;
                        if (dValueOf != null) {
                            imageData22.msSsim = dValueOf;
                        }
                        imageData22.format = String.valueOf(c2DaA0122);
                        imageData22.bytes = jA0N22;
                        imageData22.rotation = iA0022;
                        c54081QoA22.A0A(fbUserSessionA0N, uploadFile, imageData3, imageData22, strValueOf);
                        C52434PnF c52434PnF3 = new C52434PnF();
                        c52434PnF3.A01 = i5;
                        c52434PnF3.A00 = i6;
                        C$StoreFenceHelper.DUMMY_VOLATILE = z2 ? 1 : 0;
                        C52434PnF c52434PnF22 = new C52434PnF();
                        c52434PnF22.A01 = i92;
                        c52434PnF22.A00 = i102;
                        C$StoreFenceHelper.DUMMY_VOLATILE = z2 ? 1 : 0;
                        C52527Pou c52527Pou2 = new C52527Pou();
                        c52527Pou2.A00 = qq3;
                        c52527Pou2.A01 = c52434PnF3;
                        c52527Pou2.A02 = c52434PnF22;
                        C$StoreFenceHelper.DUMMY_VOLATILE = z2 ? 1 : 0;
                        qQq.A00();
                        C51584Ovq.A00((C35291fi) this.A04.get()).A03(c2r7);
                        if (C18960nH.A01.BYv(2)) {
                            C2R7.A01(c2r7);
                        }
                        return c52527Pou2;
                    }
                    z2 = false;
                    strValueOf = null;
                    dValueOf = null;
                    long jA0N222 = AbstractC50864Ofz.A0N(str);
                    int iA00222 = C54035Qmg.A00(str);
                    C2Da c2DaA01222 = c2e5.A01(str);
                    int i922 = dimensionA032.A01;
                    int i1022 = dimensionA032.A00;
                    c2r7.A0C("output_width", i922);
                    c2r7.A0C("output_height", i1022);
                    c2r7.A0D("output_length", jA0N222);
                    c2r7.A0E("output_type", C0RG.A01.intValue() != 0 ? "JPEG" : "BITMAP");
                    c2r7.A0G("transcoder_success", true);
                    C54081QoA c54081QoA222 = (C54081QoA) c0m4.get();
                    ImageData imageData32 = new ImageData();
                    imageData32.width = dimensionA03.A01;
                    imageData32.height = dimensionA03.A00;
                    imageData32.format = String.valueOf(c2DaA01);
                    imageData32.bytes = jA0N;
                    imageData32.rotation = iA00;
                    ImageData imageData222 = new ImageData();
                    imageData222.width = dimensionA032.A01;
                    imageData222.height = dimensionA032.A00;
                    if (dValueOf != null) {
                    }
                    imageData222.format = String.valueOf(c2DaA01222);
                    imageData222.bytes = jA0N222;
                    imageData222.rotation = iA00222;
                    c54081QoA222.A0A(fbUserSessionA0N, uploadFile, imageData32, imageData222, strValueOf);
                    C52434PnF c52434PnF32 = new C52434PnF();
                    c52434PnF32.A01 = i5;
                    c52434PnF32.A00 = i6;
                    C$StoreFenceHelper.DUMMY_VOLATILE = z2 ? 1 : 0;
                    C52434PnF c52434PnF222 = new C52434PnF();
                    c52434PnF222.A01 = i922;
                    c52434PnF222.A00 = i1022;
                    C$StoreFenceHelper.DUMMY_VOLATILE = z2 ? 1 : 0;
                    C52527Pou c52527Pou22 = new C52527Pou();
                    c52527Pou22.A00 = qq3;
                    c52527Pou22.A01 = c52434PnF32;
                    c52527Pou22.A02 = c52434PnF222;
                    C$StoreFenceHelper.DUMMY_VOLATILE = z2 ? 1 : 0;
                    qQq.A00();
                    C51584Ovq.A00((C35291fi) this.A04.get()).A03(c2r7);
                    if (C18960nH.A01.BYv(2)) {
                    }
                    return c52527Pou22;
                } catch (Throwable th) {
                    if (bitmapA04 != null) {
                        bitmapA04.recycle();
                    }
                    AbstractC44812L6r.A1T(fileA0G2);
                    throw th;
                }
            } catch (Pk3 e5) {
                e = e5;
                z2 = false;
            }
        } catch (Throwable th2) {
            qQq.A00();
            C51584Ovq c51584OvqA00 = C51584Ovq.A00((C35291fi) this.A04.get());
            C2R7 c2r72 = qQq.A01;
            c51584OvqA00.A03(c2r72);
            if (C18960nH.A01.BYv(2)) {
                C2R7.A01(c2r72);
            }
            throw th2;
        }
    }

    @Override // p000X.InterfaceC55900Rs2
    public C52527Pou Ctp(QQ3 qq3, String str, String str2) {
        C2N6.A07(str, AbstractC36434HSp.A00(40));
        C2N6.A07(str, "inputPath");
        return Cto(qq3, new UploadFile(str, null, str, true, true, false), str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v8, types: [android.graphics.Bitmap] */
    @Override // p000X.InterfaceC55900Rs2
    public Bitmap Ctq(String str, int i, int i2) throws C51650Owx, C51651Owy, C51648Owv, C51649Oww, IOException {
        String strA04 = "J/scaleImage ";
        try {
            Context context = this.A00;
            AbstractC93744aC.A17(context);
            strA04 = this.A01.A04(context, AbstractC50864Ofz.A0S(str), i, i2, true);
            return strA04;
        } catch (C51644Owr e) {
            throw new C51650Owx(AbstractC10760Rg.A0Z(strA04, str), e, false);
        } catch (AbstractC51645Ows e2) {
            throw new C51648Owv(AbstractC10760Rg.A0Z(strA04, str), e2, false);
        } catch (C51646Owt e3) {
            throw new C51649Oww("J/scaleImage", e3, true);
        } catch (C51647Owu e4) {
            throw new C51651Owy(AbstractC10760Rg.A0Z(strA04, str), e4, true);
        }
    }

    @Override // p000X.InterfaceC55900Rs2
    public void D4y() {
        this.A01.A00 = false;
    }
}
