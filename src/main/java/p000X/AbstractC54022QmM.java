package p000X;

import android.graphics.RectF;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.util.Pair;
import android.util.Range;
import java.util.List;
import org.webrtc.legacy.MediaCodecVideoDecoder;

/* renamed from: X.QmM */
/* loaded from: classes10.dex */
public abstract class AbstractC54022QmM {
    public static int A00(Object obj, double d, int i) {
        C24750yX.A0C(obj);
        return ((int) (d * ((Number) obj).doubleValue())) / i;
    }

    public static final MediaCodecInfo.CodecCapabilities A01() {
        C09U c09uA00 = C09T.A00(new MediaCodecList(1).getCodecInfos());
        while (c09uA00.hasNext()) {
            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) c09uA00.next();
            if (mediaCodecInfo.isEncoder()) {
                C09U c09uA002 = C09T.A00(mediaCodecInfo.getSupportedTypes());
                while (c09uA002.hasNext()) {
                    String str = (String) c09uA002.next();
                    if (str != null && str.equalsIgnoreCase("video/avc")) {
                        return mediaCodecInfo.getCapabilitiesForType(str);
                    }
                }
            }
        }
        return null;
    }

    public static final Range A02(int i) {
        MediaCodecInfo.CodecCapabilities codecCapabilitiesA01 = A01();
        Range<Integer> rangeCreate = (codecCapabilitiesA01 == null || codecCapabilitiesA01.getVideoCapabilities() == null) ? Range.create(32, 720) : codecCapabilitiesA01.getVideoCapabilities().getSupportedWidthsFor(i);
        C24750yX.A0C(rangeCreate);
        return rangeCreate;
    }

    /* JADX WARN: Removed duplicated region for block: B:278:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x04e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C53734QZx A03(C53733QZw c53733QZw, C53734QZx c53734QZx, C53868Qhf c53868Qhf, C54044Qmv c54044Qmv, boolean z, boolean z2) {
        List list;
        boolean z3;
        int i;
        boolean z4;
        float f;
        int i2;
        C52872Pus c52872Pus;
        int i3;
        boolean z5;
        int widthAlignment;
        int heightAlignment;
        int i4;
        int iA08;
        String string;
        int i5;
        int i6;
        int i7;
        List listA14;
        int i8 = c53733QZw.A05;
        int i9 = c53733QZw.A03;
        RectF rectF = C53734QZx.A0P;
        Integer num = C0RG.A00;
        int i10 = c53868Qhf.A02;
        if (c53734QZx != null) {
            i = c53734QZx.A05;
            RectF rectF2 = c53734QZx.A0E;
            if (rectF2 == null) {
                rectF2 = rectF;
            }
            num = c53734QZx.A0H;
            c52872Pus = c53734QZx.A0G;
            f = c53734QZx.A00;
            i2 = c53734QZx.A0D;
            z4 = c53734QZx.A0M;
            i10 = c53734QZx.A03;
            List list2 = c53734QZx.A0J;
            list = list2;
            z3 = ((list2 == null || list.isEmpty()) && (c54044Qmv == null || (listA14 = AbstractC50863Ofy.A14(PfR.A05, c54044Qmv.A00)) == null || listA14.isEmpty())) ? false : true;
            rectF = rectF2;
        } else {
            list = null;
            z3 = false;
            i = 0;
            z4 = false;
            f = 0.0f;
            i2 = -1;
            c52872Pus = null;
        }
        int i11 = c53733QZw.A04;
        if (i11 == 90 || i11 == 270) {
            i3 = i9;
        } else {
            i3 = i8;
            i8 = i9;
        }
        float f2 = i3;
        float fWidth = f2 * rectF.width();
        float f3 = i8;
        float fHeight = f3 * rectF.height();
        int iA00 = (int) fWidth;
        int iA06 = (int) fHeight;
        float f4 = fWidth / fHeight;
        if (f <= 0.0f || AbstractC18580mU.A00(f, f4)) {
            z5 = false;
        } else {
            if (f4 > f) {
                iA06 = (int) (fWidth / f);
            } else {
                iA00 = (int) (f * fHeight);
            }
            z5 = true;
        }
        int i12 = c53868Qhf.A04;
        if (i12 == -1) {
            if (iA00 > iA06 && iA00 > (i7 = c53868Qhf.A03)) {
                iA06 = (iA06 * i7) / iA00;
                iA00 = i7;
            } else if (iA06 > iA00 && iA06 > (i6 = c53868Qhf.A03)) {
                iA00 = (iA00 * i6) / iA06;
                iA06 = i6;
            }
            if (c53868Qhf.A05) {
                int i13 = c53868Qhf.A03;
                if (iA00 > iA06) {
                    if (iA00 < i13) {
                        iA06 = (iA06 * i13) / iA00;
                        iA00 = i13;
                    }
                } else if (iA06 < i13) {
                    iA00 = (iA00 * i13) / iA06;
                    iA06 = i13;
                }
            }
        } else {
            if (iA00 < iA06 && iA00 > i12) {
                iA06 = (iA06 * i12) / iA00;
                iA00 = i12;
            } else if (iA06 < iA00 && iA06 > i12) {
                iA00 = (iA00 * i12) / iA06;
                iA06 = i12;
            }
            if (c53868Qhf.A05) {
                if (iA00 < iA06) {
                    if (iA00 < i12) {
                        iA06 = (iA06 * i12) / iA00;
                        iA00 = i12;
                    }
                } else if (iA06 < i12) {
                    iA00 = (iA00 * i12) / iA06;
                    iA06 = i12;
                }
            }
        }
        if (z) {
            MediaCodecInfo.CodecCapabilities codecCapabilitiesA01 = A01();
            widthAlignment = (codecCapabilitiesA01 == null || codecCapabilitiesA01.getVideoCapabilities() == null) ? 16 : codecCapabilitiesA01.getVideoCapabilities().getWidthAlignment();
            MediaCodecInfo.CodecCapabilities codecCapabilitiesA012 = A01();
            if (codecCapabilitiesA012 != null && codecCapabilitiesA012.getVideoCapabilities() != null) {
                heightAlignment = codecCapabilitiesA012.getVideoCapabilities().getHeightAlignment();
            }
            if (!z2) {
                int i14 = iA00 % widthAlignment;
                if (i14 != 0) {
                    int i15 = (widthAlignment - i14) + iA00;
                    iA06 = (int) (iA06 * (i15 / iA00));
                    iA00 = i15;
                }
                int i16 = iA06 % heightAlignment;
                if (i16 != 0) {
                    iA06 += heightAlignment - i16;
                }
                Pair pairA09 = C18O.A09(Integer.valueOf(iA00), iA06);
                iA00 = AbstractC50864Ofz.A07(pairA09);
                iA06 = AbstractC50864Ofz.A06(pairA09);
            }
            int i17 = iA06;
            float f5 = iA00;
            float f6 = f5 / fWidth;
            float f7 = iA06;
            float f8 = f7 / fHeight;
            float f9 = rectF.left;
            float f10 = rectF.top;
            RectF rectF3 = new RectF(f9, f10, f9 + (f5 / (f6 * f2)), (f7 / (f8 * f3)) + f10);
            if (iA06 <= iA00) {
                i4 = 0;
                if (z3) {
                    if (i % 180 != 0) {
                        i17 = iA00;
                        iA00 = iA06;
                    }
                    i4 = -i;
                }
            } else if (!z3) {
                if (!z5) {
                    i4 = 90;
                    i17 = iA00;
                    iA00 = iA06;
                }
            }
            if (z2) {
                iA08 = iA00;
                iA00 = i17;
                string = null;
            } else {
                MediaCodecInfo.CodecCapabilities codecCapabilitiesA013 = A01();
                Range<Integer> rangeCreate = (codecCapabilitiesA013 == null || codecCapabilitiesA013.getVideoCapabilities() == null) ? Range.create(32, 1280) : codecCapabilitiesA013.getVideoCapabilities().getSupportedWidths();
                C24750yX.A0C(rangeCreate);
                MediaCodecInfo.CodecCapabilities codecCapabilitiesA014 = A01();
                Range<Integer> rangeCreate2 = (codecCapabilitiesA014 == null || codecCapabilitiesA014.getVideoCapabilities() == null) ? Range.create(32, 1280) : codecCapabilitiesA014.getVideoCapabilities().getSupportedHeights();
                C24750yX.A0C(rangeCreate2);
                C53734QZx c53734QZx2 = new C53734QZx();
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(AbstractC10760Rg.A0C(iA00, i17, "getCorrectedResolution: Input targetWidth=", " targetHeight = "));
                if (i17 == 0 || iA00 == 0) {
                    sbA0k.append("getCorrectedResolution-1");
                    iA00 = 720;
                    i17 = 1280;
                }
                if (A05(iA00, i17) || !A05(i17, iA00)) {
                    iA08 = iA00;
                    iA00 = i17;
                } else {
                    sbA0k.append("getCorrectedResolution-2");
                    c53734QZx2.A0B = 90;
                    iA08 = i17;
                }
                int i18 = iA08;
                int i19 = iA00;
                int i20 = iA08 % widthAlignment;
                if (i20 != 0) {
                    i18 = (widthAlignment - i20) + iA08;
                    i19 = (int) (iA00 * (i18 / iA08));
                }
                int i21 = i19 % heightAlignment;
                if (i21 != 0) {
                    i19 += heightAlignment - i21;
                }
                Pair pairA092 = C18O.A09(Integer.valueOf(i18), i19);
                if (!A05(iA08, iA00) && A05(AbstractC50864Ofz.A0B(pairA092.first), AbstractC50864Ofz.A0B(pairA092.second))) {
                    sbA0k.append("getCorrectedResolution-3");
                    iA08 = AbstractC50864Ofz.A07(pairA092);
                    iA00 = AbstractC50864Ofz.A06(pairA092);
                }
                if (!A05(iA08, iA00) && A05(AbstractC50864Ofz.A0B(pairA092.second), AbstractC50864Ofz.A0B(pairA092.first))) {
                    sbA0k.append("getCorrectedResolution-4");
                    iA08 = AbstractC50864Ofz.A06(pairA092);
                    iA00 = AbstractC50864Ofz.A07(pairA092);
                    c53734QZx2.A0B = 90;
                }
                int i22 = iA08;
                int i23 = iA00;
                int i24 = iA08 % widthAlignment;
                if (i24 != 0) {
                    i22 = iA08 - i24;
                    i23 = (int) (iA00 * (i22 / iA08));
                }
                int i25 = i23 % heightAlignment;
                if (i25 != 0) {
                    i23 -= i25;
                }
                Pair pairA093 = C18O.A09(Integer.valueOf(i22), i23);
                if (!A05(iA08, iA00) && A05(AbstractC50864Ofz.A0B(pairA093.first), AbstractC50864Ofz.A0B(pairA093.second))) {
                    sbA0k.append("getCorrectedResolution-5");
                    iA08 = AbstractC50864Ofz.A07(pairA093);
                    iA00 = AbstractC50864Ofz.A06(pairA093);
                }
                if (!A05(iA08, iA00) && A05(AbstractC50864Ofz.A0B(pairA093.second), AbstractC50864Ofz.A0B(pairA093.first))) {
                    sbA0k.append("getCorrectedResolution-6");
                    iA08 = AbstractC50864Ofz.A06(pairA093);
                    iA00 = AbstractC50864Ofz.A07(pairA093);
                    c53734QZx2.A0B = 90;
                }
                boolean zA1W = AbstractC165627oS.A1W(iA00, iA08);
                boolean z6 = AbstractC50864Ofz.A08(rangeCreate2) > AbstractC50864Ofz.A08(rangeCreate);
                boolean zA05 = A05(iA08, iA00);
                if (zA1W != z6) {
                    if (!zA05 && iA00 > AbstractC50864Ofz.A08(rangeCreate)) {
                        sbA0k.append("getCorrectedResolution-7");
                        double d = iA08 / iA00;
                        iA08 = AbstractC50864Ofz.A08(rangeCreate);
                        iA00 = heightAlignment * A00(rangeCreate.getUpper(), d, heightAlignment);
                        c53734QZx2.A0B = 90;
                    }
                    if (!A05(iA08, iA00) && iA08 > AbstractC50864Ofz.A08(rangeCreate2)) {
                        sbA0k.append("getCorrectedResolution-8");
                        double d2 = iA00 / iA08;
                        iA00 = AbstractC50864Ofz.A08(rangeCreate2);
                        iA08 = widthAlignment * A00(rangeCreate2.getUpper(), d2, widthAlignment);
                        c53734QZx2.A0B = 90;
                    }
                } else {
                    if (!zA05 && iA00 > AbstractC50864Ofz.A08(rangeCreate2)) {
                        sbA0k.append("getCorrectedResolution-9");
                        double d3 = iA08 / iA00;
                        iA00 = AbstractC50864Ofz.A08(rangeCreate2);
                        iA08 = (int) Math.min(Math.max(A00(rangeCreate2.getUpper(), d3, widthAlignment) * widthAlignment, AnonymousClass001.A01(A02(iA00).getLower())), AbstractC50864Ofz.A08(A02(iA00)));
                    }
                    if (!A05(iA08, iA00) && iA08 > AbstractC50864Ofz.A08(rangeCreate)) {
                        sbA0k.append("getCorrectedResolution-10");
                        double d4 = iA00 / iA08;
                        iA08 = AbstractC50864Ofz.A08(rangeCreate);
                        iA00 = heightAlignment * A00(rangeCreate.getUpper(), d4, heightAlignment);
                    }
                }
                if (!A05(iA08, iA00) && iA00 < AnonymousClass001.A01(rangeCreate2.getLower())) {
                    sbA0k.append("getCorrectedResolution-11");
                    double d5 = iA08 / iA00;
                    iA00 = AnonymousClass001.A01(rangeCreate2.getLower());
                    iA08 = widthAlignment * A00(rangeCreate2.getLower(), d5, widthAlignment);
                }
                if (!A05(iA08, iA00) && iA08 < AnonymousClass001.A01(rangeCreate.getLower())) {
                    sbA0k.append("getCorrectedResolution-12");
                    double d6 = iA00 / iA08;
                    iA08 = AnonymousClass001.A01(rangeCreate.getLower());
                    iA00 = heightAlignment * A00(rangeCreate.getLower(), d6, heightAlignment);
                }
                if (!A05(iA08, iA00)) {
                    sbA0k.append("getCorrectedResolution-13");
                    iA08 = AbstractC50864Ofz.A08(rangeCreate);
                    MediaCodecInfo.CodecCapabilities codecCapabilitiesA015 = A01();
                    Range<Integer> rangeCreate3 = (codecCapabilitiesA015 == null || codecCapabilitiesA015.getVideoCapabilities() == null) ? Range.create(32, 1280) : codecCapabilitiesA015.getVideoCapabilities().getSupportedHeightsFor(iA08);
                    C24750yX.A0C(rangeCreate3);
                    iA00 = AbstractC50864Ofz.A08(rangeCreate3);
                }
                try {
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    sbA0k2.append("getSupportedFrameRatesFor =");
                    MediaCodecInfo.CodecCapabilities codecCapabilitiesA016 = A01();
                    Range<Double> rangeCreate4 = (codecCapabilitiesA016 == null || codecCapabilitiesA016.getVideoCapabilities() == null) ? Range.create(AbstractC50864Ofz.A0o(), Double.valueOf(30.0d)) : codecCapabilitiesA016.getVideoCapabilities().getSupportedFrameRatesFor(iA08, iA00);
                    C24750yX.A0C(rangeCreate4);
                    sbA0k2.append(rangeCreate4);
                    AnonymousClass001.A1H(sbA0k, sbA0k2);
                    StringBuilder sbA0k3 = AnonymousClass001.A0k();
                    sbA0k3.append("getBitrateRange =");
                    MediaCodecInfo.CodecCapabilities codecCapabilitiesA017 = A01();
                    Range<Integer> rangeCreate5 = (codecCapabilitiesA017 == null || codecCapabilitiesA017.getVideoCapabilities() == null) ? Range.create(AbstractC93734aB.A10(), Integer.valueOf(MediaCodecVideoDecoder.DEQUEUE_INPUT_TIMEOUT)) : codecCapabilitiesA017.getVideoCapabilities().getBitrateRange();
                    C24750yX.A0C(rangeCreate5);
                    sbA0k3.append(rangeCreate5);
                    AnonymousClass001.A1H(sbA0k, sbA0k3);
                    AbstractC93764aE.A18("mediaTranscodeParams.targetRotationDegreesClockwise = ", sbA0k, c53734QZx2.A0B);
                } catch (IllegalArgumentException e) {
                    AbstractC93764aE.A17(ECE.A00(500), e.getMessage(), sbA0k);
                }
                c53734QZx2.A0C = iA08;
                c53734QZx2.A0A = iA00;
                string = sbA0k.toString();
                c53734QZx2.A0I = string;
                i4 += c53734QZx2.A0B;
            }
            C53734QZx c53734QZx3 = new C53734QZx();
            c53734QZx3.A06 = i9;
            c53734QZx3.A08 = i8;
            c53734QZx3.A07 = i11;
            c53734QZx3.A05 = i;
            c53734QZx3.A0O = z5;
            c53734QZx3.A0B = i4;
            c53734QZx3.A0A = iA00;
            c53734QZx3.A0C = iA08;
            c53734QZx3.A0E = rectF3;
            c53734QZx3.A0H = num;
            i5 = c53868Qhf.A01;
            if (i5 <= 0) {
                i5 = (int) c53733QZw.A06;
            }
            c53734QZx3.A01 = i5;
            c53734QZx3.A02 = Math.round(c53868Qhf.A00);
            c53734QZx3.A03 = i10;
            c53734QZx3.A0G = c52872Pus;
            c53734QZx3.A0J = list;
            c53734QZx3.A0D = i2;
            c53734QZx3.A0I = string;
            c53734QZx3.A0M = z4;
            return c53734QZx3;
        }
        widthAlignment = 16;
        heightAlignment = 16;
        if (!z2) {
        }
        int i172 = iA06;
        float f52 = iA00;
        float f62 = f52 / fWidth;
        float f72 = iA06;
        float f82 = f72 / fHeight;
        float f92 = rectF.left;
        float f102 = rectF.top;
        RectF rectF32 = new RectF(f92, f102, f92 + (f52 / (f62 * f2)), (f72 / (f82 * f3)) + f102);
        if (iA06 <= iA00) {
        }
        if (z2) {
        }
        C53734QZx c53734QZx32 = new C53734QZx();
        c53734QZx32.A06 = i9;
        c53734QZx32.A08 = i8;
        c53734QZx32.A07 = i11;
        c53734QZx32.A05 = i;
        c53734QZx32.A0O = z5;
        c53734QZx32.A0B = i4;
        c53734QZx32.A0A = iA00;
        c53734QZx32.A0C = iA08;
        c53734QZx32.A0E = rectF32;
        c53734QZx32.A0H = num;
        i5 = c53868Qhf.A01;
        if (i5 <= 0) {
        }
        c53734QZx32.A01 = i5;
        c53734QZx32.A02 = Math.round(c53868Qhf.A00);
        c53734QZx32.A03 = i10;
        c53734QZx32.A0G = c52872Pus;
        c53734QZx32.A0J = list;
        c53734QZx32.A0D = i2;
        c53734QZx32.A0I = string;
        c53734QZx32.A0M = z4;
        return c53734QZx32;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C53734QZx A04(C53733QZw c53733QZw, C53868Qhf c53868Qhf, List list, boolean z, boolean z2) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z3 = true;
        C18O.A1L(c53733QZw, 1, c53868Qhf);
        RectF rectF = C53734QZx.A0P;
        if (!z2) {
            if (list != null) {
                boolean z4 = list.isEmpty();
                z3 = !z4;
            }
        }
        C53734QZx c53734QZx = new C53734QZx();
        int i5 = c53733QZw.A05;
        c53734QZx.A08 = i5;
        int i6 = c53733QZw.A03;
        c53734QZx.A06 = i6;
        int i7 = c53733QZw.A04;
        c53734QZx.A07 = i7;
        c53734QZx.A02 = (int) c53868Qhf.A00;
        c53734QZx.A03 = c53868Qhf.A02;
        c53734QZx.A0J = list;
        if (i7 % 180 == 0 || !z3) {
            c53734QZx.A0C = i5;
            i = i5;
            c53734QZx.A0A = i6;
            i2 = i6;
            c53734QZx.A0B = i7;
        } else {
            c53734QZx.A0C = i6;
            i = i6;
            c53734QZx.A0A = i5;
            i2 = i5;
            c53734QZx.A0B = 0;
        }
        double dMax = Math.max(i5, i6);
        int i8 = c53868Qhf.A03;
        int iMin = (int) Math.min(dMax, i8);
        float f = i / i2;
        if (f > 1.0f) {
            c53734QZx.A0C = iMin;
            i4 = iMin;
            i3 = (int) (iMin / f);
            c53734QZx.A0A = i3;
        } else {
            c53734QZx.A0A = iMin;
            i3 = iMin;
            i4 = (int) (iMin * f);
            c53734QZx.A0C = i4;
        }
        if (z) {
            int i9 = i4;
            int i10 = i4 % 16;
            if (i10 != 0) {
                i9 = i4 + (16 - i10);
            }
            i3 = (int) (i3 * (i9 / i4));
            c53734QZx.A0A = i3;
            c53734QZx.A0C = i9;
            i4 = i9;
            int i11 = i3 % 16;
            if (i11 != 0) {
                i3 += 16 - i11;
            }
            c53734QZx.A0A = i3;
        }
        c53734QZx.A01 = iMin >= i8 ? c53868Qhf.A01 : ((int) (((((i4 * i3) * r5) * 1.3f) * 0.07d) / 1000.0d)) * 1024;
        return c53734QZx;
    }

    public static final boolean A05(int i, int i2) {
        MediaCodecInfo.CodecCapabilities codecCapabilitiesA01 = A01();
        if (codecCapabilitiesA01 == null || codecCapabilitiesA01.getVideoCapabilities() == null) {
            return true;
        }
        return codecCapabilitiesA01.getVideoCapabilities().isSizeSupported(i, i2);
    }
}
