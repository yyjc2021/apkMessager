package p000X;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Handler;
import android.util.Range;
import android.view.Surface;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.IOException;
import java.util.Arrays;
import java.util.Locale;

/* renamed from: X.Qn3 */
/* loaded from: classes10.dex */
public final class C54048Qn3 {
    public static final int A00(MediaFormat mediaFormat, String str) {
        try {
            return mediaFormat.getInteger(str);
        } catch (Exception unused) {
            C18960nH.A0B(QYO.class, "reading error with key %s, from %s", str, mediaFormat);
            return -1;
        }
    }

    public static final C53783Qb5 A01(MediaCodec mediaCodec, MediaFormat mediaFormat, Surface surface, C54048Qn3 c54048Qn3, QSX qsx, C51346OrA c51346OrA) {
        String strA0x;
        String name = mediaCodec.getName();
        C24750yX.A0C(name);
        if (name.equals("OMX.Exynos.avc.dec") && Build.VERSION.SDK_INT >= 31) {
            mediaFormat.removeKey("color-range");
        }
        c54048Qn3.A04(mediaCodec, mediaFormat, qsx, false, qsx.A1G());
        if (c51346OrA != null) {
            Handler handlerA0A = AnonymousClass001.A0A(c51346OrA.A07);
            mediaCodec.setCallback(c51346OrA, handlerA0A);
            c51346OrA.A04 = handlerA0A;
        }
        try {
            mediaCodec.getName();
            mediaCodec.configure(mediaFormat, surface, (MediaCrypto) null, 0);
            try {
                strA0x = C18N.A0x(Locale.US, "media codec:%s, format:%s", Arrays.copyOf(new Object[]{A03(mediaCodec, mediaFormat), mediaFormat}, 2));
            } catch (Throwable unused) {
                strA0x = "";
            }
            boolean zA1S = AnonymousClass001.A1S(surface);
            boolean zA1S2 = qsx.A1S();
            boolean zA2J = qsx.A2J();
            return new C53783Qb5(mediaCodec, null, c51346OrA, C0RG.A00, strA0x, qsx.A0J(), zA1S, zA1S2, zA2J);
        } catch (IllegalStateException e) {
            throw AbstractC50863Ofy.A0h(AbstractC10760Rg.A0Z("codec name:", mediaCodec.getName()), e);
        }
    }

    public static final C53783Qb5 A02(MediaCodec mediaCodec, MediaFormat mediaFormat, EnumC52166Pdw enumC52166Pdw, C54048Qn3 c54048Qn3, QSX qsx) {
        String strA0x;
        EnumC52166Pdw enumC52166Pdw2 = EnumC52166Pdw.A03;
        boolean z = false;
        if ("c2.google.av1.encoder".equals(mediaCodec.getName())) {
            if (qsx == null) {
                throw AnonymousClass001.A0O();
            }
            mediaFormat.getInteger(TraceFieldType.Bitrate);
        }
        c54048Qn3.A04(mediaCodec, mediaFormat, qsx, true, false);
        mediaCodec.getName();
        mediaCodec.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 1);
        try {
            strA0x = C18N.A0x(Locale.US, "media codec:%s, format:%s, input type:%s", Arrays.copyOf(new Object[]{A03(mediaCodec, mediaFormat), mediaFormat, enumC52166Pdw}, 3));
        } catch (Throwable unused) {
            strA0x = "";
        }
        Surface surfaceCreateInputSurface = enumC52166Pdw == enumC52166Pdw2 ? mediaCodec.createInputSurface() : null;
        if (qsx != null && qsx.A1S()) {
            z = true;
        }
        return new C53783Qb5(mediaCodec, surfaceCreateInputSurface, null, C0RG.A01, strA0x, -1L, false, z, false);
    }

    public static final String A03(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        boolean z;
        int[] iArr;
        boolean z2;
        MediaCodecInfo codecInfo = mediaCodec.getCodecInfo();
        C24750yX.A0C(codecInfo);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        AbstractC93764aE.A17("name=", codecInfo.getName(), sbA0k);
        AbstractC93764aE.A1A(" is encoder=", sbA0k, codecInfo.isEncoder());
        String string = Arrays.toString(codecInfo.getSupportedTypes());
        C24750yX.A0C(string);
        AbstractC93764aE.A17(" supported types=", string, sbA0k);
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC93764aE.A1A(" is vendor=", sbA0k, codecInfo.isVendor());
            AbstractC93764aE.A1A(" is alias=", sbA0k, codecInfo.isAlias());
            AbstractC93764aE.A1A(" is software only=", sbA0k, codecInfo.isSoftwareOnly());
        }
        MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfo.getCapabilitiesForType(AbstractC50863Ofy.A0q(mediaFormat));
        int iA00 = A00(mediaFormat, "color-format");
        if (iA00 > 0 && (iArr = capabilitiesForType.colorFormats) != null) {
            int length = iArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z2 = false;
                    break;
                }
                if (iArr[i] == iA00) {
                    z2 = true;
                    break;
                }
                i++;
            }
            AbstractC93764aE.A1A(" color format supported=", sbA0k, z2);
        }
        int iA002 = A00(mediaFormat, "profile");
        int iA003 = A00(mediaFormat, "level");
        sbA0k.append(AbstractC10760Rg.A0C(iA002, iA003, " Checking for profile=", " level="));
        if (iA002 > 0 && iA003 > 0 && (codecProfileLevelArr = capabilitiesForType.profileLevels) != null) {
            C09U c09u = new C09U(codecProfileLevelArr);
            while (true) {
                if (!c09u.hasNext()) {
                    z = false;
                    break;
                }
                MediaCodecInfo.CodecProfileLevel codecProfileLevel = (MediaCodecInfo.CodecProfileLevel) c09u.next();
                int i2 = codecProfileLevel.profile;
                int i3 = codecProfileLevel.level;
                sbA0k.append(AbstractC10760Rg.A0C(i2, i3, " codecProfileLevel.profile=", " codecProfileLevel.level="));
                if (i2 == iA002 && i3 >= iA003) {
                    z = true;
                    break;
                }
            }
            AbstractC93764aE.A1A(" profile level supported=", sbA0k, z);
        }
        MediaCodecInfo.EncoderCapabilities encoderCapabilities = capabilitiesForType.getEncoderCapabilities();
        MediaCodecInfo.VideoCapabilities videoCapabilities = capabilitiesForType.getVideoCapabilities();
        int iA004 = A00(mediaFormat, Property.ICON_TEXT_FIT_WIDTH);
        int iA005 = A00(mediaFormat, Property.ICON_TEXT_FIT_HEIGHT);
        boolean zIsSizeSupported = videoCapabilities.isSizeSupported(iA004, iA005);
        AbstractC93764aE.A1A(" size supported=", sbA0k, zIsSizeSupported);
        if (zIsSizeSupported) {
            double dA00 = A00(mediaFormat, "frame-rate");
            if (dA00 > 0.0d) {
                AbstractC93764aE.A1A(" frame-rate supported=", sbA0k, videoCapabilities.getSupportedFrameRatesFor(iA004, iA005).contains((Range<Double>) Double.valueOf(dA00)));
            }
            sbA0k.append(C18N.A0x(Locale.US, " supported frame-rates for %d x %d = [%.2f, %.2f]", Arrays.copyOf(new Object[]{Integer.valueOf(iA004), Integer.valueOf(iA005), videoCapabilities.getSupportedFrameRatesFor(iA004, iA005).getLower(), videoCapabilities.getSupportedFrameRatesFor(iA004, iA005).getUpper()}, 4)));
        }
        AbstractC93764aE.A18(" width alignment=", sbA0k, videoCapabilities.getWidthAlignment());
        AbstractC93764aE.A18(" height alignment=", sbA0k, videoCapabilities.getHeightAlignment());
        int iA006 = A00(mediaFormat, TraceFieldType.Bitrate);
        if (iA006 > 0) {
            AbstractC93764aE.A1A(" bitrate supported=", sbA0k, videoCapabilities.getBitrateRange().contains((Range<Integer>) Integer.valueOf(iA006)));
        }
        int iA007 = A00(mediaFormat, "bitrate-mode");
        if (iA007 > 0) {
            if (encoderCapabilities == null) {
                throw AnonymousClass001.A0O();
            }
            AbstractC93764aE.A1A(" bitrate mode supported=", sbA0k, encoderCapabilities.isBitrateModeSupported(iA007));
        }
        String strA0e = AnonymousClass001.A0e(C18N.A0x(Locale.US, " supported widths=[%d, %d] supported heights=[%d, %d] supported bitrate=[%d, %d]", Arrays.copyOf(new Object[]{videoCapabilities.getSupportedWidths().getLower(), videoCapabilities.getSupportedWidths().getUpper(), videoCapabilities.getSupportedHeights().getLower(), videoCapabilities.getSupportedHeights().getUpper(), videoCapabilities.getBitrateRange().getLower(), videoCapabilities.getBitrateRange().getUpper()}, 6)), sbA0k);
        C24750yX.A0C(strA0e);
        return strA0e;
    }

    private final void A04(MediaCodec mediaCodec, MediaFormat mediaFormat, QSX qsx, boolean z, boolean z2) {
        BTF btf;
        Class<QYO> cls;
        Object[] objArr;
        String str;
        if (!z ? C53849QhG.A00 != 0 : C53849QhG.A01 != 0) {
            int iA1J = -1;
            if (z) {
                if (qsx != null) {
                    iA1J = qsx.A1L();
                }
            } else if (qsx != null) {
                iA1J = qsx.A1J();
            }
            btf = new BTF(C0RG.A00, iA1J, 11);
        } else {
            btf = QDL.A02;
        }
        C53849QhG.A02 = btf;
        int i = btf.A00;
        Object obj = btf.A01;
        if (i > -1 && i <= 1) {
            mediaFormat.setInteger("priority", i);
        }
        if (obj == C0RG.A01) {
            MediaCodecInfo codecInfo = mediaCodec.getCodecInfo();
            C24750yX.A0C(codecInfo);
            MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfo.getCapabilitiesForType(AbstractC50863Ofy.A0q(mediaFormat));
            if (capabilitiesForType == null) {
                cls = QYO.class;
                objArr = new Object[]{mediaFormat.toString(), mediaCodec.getName()};
                str = "Format %s not supported by codec: %s";
            } else {
                MediaCodecInfo.VideoCapabilities videoCapabilities = capabilitiesForType.getVideoCapabilities();
                if (videoCapabilities == null) {
                    cls = QYO.class;
                    objArr = new Object[]{mediaCodec.getName()};
                    str = " % is not a video codec";
                } else {
                    int iA00 = A00(mediaFormat, Property.ICON_TEXT_FIT_WIDTH);
                    int iA002 = A00(mediaFormat, Property.ICON_TEXT_FIT_HEIGHT);
                    if (videoCapabilities.isSizeSupported(iA00, iA002)) {
                        int iA01 = (int) AbstractC50863Ofy.A01(videoCapabilities.getSupportedFrameRatesFor(iA00, iA002).getUpper());
                        if (iA01 > -1) {
                            mediaFormat.setInteger("operating-rate", iA01);
                        }
                    } else {
                        cls = QYO.class;
                        objArr = new Object[]{Integer.valueOf(iA00), Integer.valueOf(iA002), mediaCodec.getName()};
                        str = "Resolution %dx%d not supported by codec: %s";
                    }
                }
            }
            C18960nH.A0C(cls, str, objArr);
        }
        if (Build.VERSION.SDK_INT < 30 || !z2) {
            return;
        }
        mediaFormat.setInteger("low-latency", 1);
    }

    public static final boolean A05(String str) {
        C24750yX.A0G(str, 0);
        return str.equals(Pfp.A0B.value) || str.equals(Pfp.A0C.value) || str.equals(Pfp.A09.value) || str.equals(Pfp.A0A.value) || str.equals(Pfp.A0D.value) || str.equals(Pfp.A0E.value) || str.equals(Pfp.A08.value);
    }

    public final C53783Qb5 A06(MediaFormat mediaFormat, Surface surface, QSX qsx, C51346OrA c51346OrA, String str) throws P6E, IOException {
        if (!A05(str) && !qsx.A29()) {
            throw new P6E(AbstractC50864Ofz.A16("Unsupported codec for ", str));
        }
        try {
            MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(str);
            C24750yX.A0C(mediaCodecCreateDecoderByType);
            return A01(mediaCodecCreateDecoderByType, mediaFormat, surface, this, qsx, c51346OrA);
        } catch (IOException e) {
            throw new P6E(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [android.media.MediaCodec] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.Qb5] */
    public final C53783Qb5 A07(MediaFormat mediaFormat, EnumC52166Pdw enumC52166Pdw, QSX qsx, String str, String str2) throws P6F, P6E, IOException {
        MediaCodec mediaCodecCreateEncoderByType;
        C24750yX.A0G(str, 1);
        if (!str.equals(Pfp.A0B.value) && !str.equals(Pfp.A0C.value) && !str.equals(Pfp.A09.value) && !str.equals(Pfp.A0A.value) && !str.equals(Pfp.A03.value) && !str.equals(Pfp.A02.value)) {
            String strA0Z = AbstractC10760Rg.A0Z("Unsupported codec for ", str);
            C24750yX.A0G(strA0Z, 1);
            throw new P6E(strA0Z);
        }
        try {
            mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(str);
            try {
                mediaCodecCreateEncoderByType = A02(mediaCodecCreateEncoderByType, mediaFormat, enumC52166Pdw, this, qsx);
                return mediaCodecCreateEncoderByType;
            } catch (Exception e) {
                e = e;
                Locale locale = Locale.US;
                String strA02 = StrictModeDI.empty;
                String strA03 = mediaCodecCreateEncoderByType != 0 ? A03(mediaCodecCreateEncoderByType, mediaFormat) : StrictModeDI.empty;
                if (e instanceof MediaCodec.CodecException) {
                    strA02 = AbstractC54086QoK.A02((MediaCodec.CodecException) e);
                }
                throw new P6F(C18N.A0x(locale, "media codec:%s, format:%s, input type:%s, mimeType:%s, mediaCodecException:%s, debugInfo:", Arrays.copyOf(new Object[]{strA03, mediaFormat, enumC52166Pdw, str, strA02, str2}, 6)), e);
            }
        } catch (Exception e2) {
            e = e2;
            mediaCodecCreateEncoderByType = 0;
        }
    }
}
