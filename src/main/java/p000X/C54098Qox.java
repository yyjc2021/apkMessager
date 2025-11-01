package p000X;

import android.content.res.AssetManager;
import android.media.MediaMetadataRetriever;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.DalvikInternals;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.facebook.profilo.provider.qpl.QplEventsProvider;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.wearable.common.comms.hera.shared.connectivity.datax.DataXConnectionTransportProvider;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qox, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54098Qox {
    public static SimpleDateFormat A0J;
    public static SimpleDateFormat A0K;
    public static final Charset A0L;
    public static final byte[] A0Q;
    public static final C53685QWs[][] A0l;
    public static final HashMap A0m;
    public static final HashSet A0n;
    public static final Pattern A0q;
    public static final Pattern A0r;
    public static final Pattern A0s;
    public static final Pattern A0t;
    public static final byte[] A0v;
    public static final C53685QWs[] A0w;
    public static final C53685QWs[] A0x;
    public static final C53685QWs[] A0y;
    public static final C53685QWs[] A0z;
    public static final C53685QWs[] A10;
    public static final C53685QWs[] A11;
    public static final C53685QWs[] A12;
    public static final C53685QWs[] A13;
    public static final C53685QWs[] A14;
    public static final C53685QWs[] A15;
    public static final HashMap[] A16;
    public static final HashMap[] A17;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public AssetManager.AssetInputStream A06;
    public FileDescriptor A07;
    public String A08;
    public ByteOrder A09;
    public Set A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public byte[] A0F;
    public int A0G;
    public int A0H;
    public final HashMap[] A0I;
    public static final boolean A0u = Log.isLoggable("ExifInterface", 3);
    public static final List A0p = Arrays.asList(1, 6, 3, 8);
    public static final List A0o = Arrays.asList(2, 7, 4, 5);
    public static final int[] A0i = {8, 8, 8};
    public static final int[] A0h = {8};
    public static final byte[] A0R = {-1, -40, -1};
    public static final byte[] A0P = {102, 116, 121, 112};
    public static final byte[] A0O = {109, 105, 102, 49};
    public static final byte[] A0N = {104, 101, 105, 99};
    public static final byte[] A0S = {79, 76, 89, 77, 80, 0};
    public static final byte[] A0T = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
    public static final byte[] A0X = {-119, 80, 78, 71, DalvikInternals.IOPRIO_CLASS_SHIFT, 10, 26, 10};
    public static final byte[] A0U = {101, 88, 73, 102};
    public static final byte[] A0W = {73, 72, 68, 82};
    public static final byte[] A0V = {73, 69, 78, 68};
    public static final byte[] A0e = {82, 73, 70, 70};
    public static final byte[] A0f = {87, 69, 66, 80};
    public static final byte[] A0a = {69, 88, 73, 70};
    public static final byte[] A0g = {-99, 1, 42};
    public static final byte[] A0d = "VP8X".getBytes(Charset.defaultCharset());
    public static final byte[] A0c = "VP8L".getBytes(Charset.defaultCharset());
    public static final byte[] A0b = "VP8 ".getBytes(Charset.defaultCharset());
    public static final byte[] A0Y = "ANIM".getBytes(Charset.defaultCharset());
    public static final byte[] A0Z = "ANMF".getBytes(Charset.defaultCharset());
    public static final String[] A0k = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
    public static final int[] A0j = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
    public static final byte[] A0M = {65, 83, 67, 73, 73, 0, 0, 0};

    static {
        C53685QWs[] c53685QWsArr = new C53685QWs[42];
        boolean zA1X = C18O.A1X(new C53685QWs[]{A06("NewSubfileType", 254, 4), A06("SubfileType", 255, 4), new C53685QWs("ImageWidth", 256, 3, 4), new C53685QWs("ImageLength", 257, 3, 4), A06("BitsPerSample", 258, 3), A06("Compression", 259, 3), A06("PhotometricInterpretation", 262, 3), A06("ImageDescription", 270, 2), A06("Make", 271, 2), A06("Model", 272, 2), new C53685QWs("StripOffsets", 273, 3, 4), A06("Orientation", 274, 3), A06("SamplesPerPixel", 277, 3), new C53685QWs("RowsPerStrip", 278, 3, 4), new C53685QWs("StripByteCounts", 279, 3, 4), A06("XResolution", 282, 5), A06("YResolution", 283, 5), A06("PlanarConfiguration", 284, 3), A06("ResolutionUnit", 296, 3), A06("TransferFunction", 301, 3), A06("Software", 305, 2), A06("DateTime", 306, 2), A06("Artist", 315, 2), A06("WhitePoint", 318, 5), A06("PrimaryChromaticities", 319, 5), A06("SubIFDPointer", 330, 4), A06("JPEGInterchangeFormat", 513, 4)}, c53685QWsArr);
        C53685QWs c53685QWsA06 = A06("JPEGInterchangeFormatLength", 514, 4);
        C53685QWs c53685QWsA062 = A06("YCbCrCoefficients", 529, 5);
        C53685QWs c53685QWsA063 = A06("YCbCrSubSampling", 530, 3);
        C53685QWs c53685QWsA064 = A06("YCbCrPositioning", 531, 3);
        C53685QWs c53685QWsA065 = A06("ReferenceBlackWhite", 532, 5);
        C53685QWs c53685QWsA066 = A06("Copyright", 33432, 2);
        C53685QWs c53685QWsA067 = A06("ExifIFDPointer", 34665, 4);
        C53685QWs c53685QWsA068 = A06("GPSInfoIFDPointer", 34853, 4);
        C53685QWs c53685QWs = new C53685QWs();
        c53685QWs.A03 = "SensorTopBorder";
        c53685QWs.A00 = 4;
        c53685QWs.A01 = 4;
        c53685QWs.A02 = -1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        System.arraycopy(new C53685QWs[]{c53685QWsA06, c53685QWsA062, c53685QWsA063, c53685QWsA064, c53685QWsA065, c53685QWsA066, c53685QWsA067, c53685QWsA068, c53685QWs, A06("SensorLeftBorder", 5, 4), A06("SensorBottomBorder", 6, 4), A06("SensorRightBorder", 7, 4), A06("ISO", 23, 3), A06("JpgFromRaw", 46, 7), A06("Xmp", 700, 1)}, zA1X ? 1 : 0, c53685QWsArr, 27, 15);
        A11 = c53685QWsArr;
        C53685QWs[] c53685QWsArr2 = new C53685QWs[74];
        System.arraycopy(new C53685QWs[]{A06("ExposureTime", 33434, 5), A06("FNumber", 33437, 5), A06("ExposureProgram", 34850, 3), A06("SpectralSensitivity", 34852, 2), A06("PhotographicSensitivity", 34855, 3), A06("OECF", 34856, 7), A06("SensitivityType", 34864, 3), A06("StandardOutputSensitivity", 34865, 4), A06("RecommendedExposureIndex", 34866, 4), A06("ISOSpeed", 34867, 4), A06("ISOSpeedLatitudeyyy", 34868, 4), A06("ISOSpeedLatitudezzz", 34869, 4), A06("ExifVersion", 36864, 2), A06("DateTimeOriginal", 36867, 2), A06("DateTimeDigitized", 36868, 2), A06("OffsetTime", 36880, 2), A06("OffsetTimeOriginal", 36881, 2), A06("OffsetTimeDigitized", 36882, 2), A06("ComponentsConfiguration", 37121, 7), A06("CompressedBitsPerPixel", 37122, 5), A06("ShutterSpeedValue", 37377, 10), A06("ApertureValue", 37378, 5), A06("BrightnessValue", 37379, 10), A06("ExposureBiasValue", 37380, 10), A06("MaxApertureValue", 37381, 5), A06("SubjectDistance", 37382, 5), A06("MeteringMode", 37383, 3)}, zA1X ? 1 : 0, c53685QWsArr2, zA1X ? 1 : 0, 27);
        System.arraycopy(new C53685QWs[]{A06("LightSource", 37384, 3), A06("Flash", 37385, 3), A06("FocalLength", 37386, 5), A06("SubjectArea", 37396, 3), A06("MakerNote", 37500, 7), A06("UserComment", 37510, 7), A06("SubSecTime", 37520, 2), A06("SubSecTimeOriginal", 37521, 2), A06("SubSecTimeDigitized", 37522, 2), A06("FlashpixVersion", 40960, 7), A06("ColorSpace", 40961, 3), new C53685QWs("PixelXDimension", 40962, 3, 4), new C53685QWs("PixelYDimension", 40963, 3, 4), A06("RelatedSoundFile", 40964, 2), A06("InteroperabilityIFDPointer", 40965, 4), A06("FlashEnergy", 41483, 5), A06("SpatialFrequencyResponse", 41484, 7), A06("FocalPlaneXResolution", 41486, 5), A06("FocalPlaneYResolution", 41487, 5), A06("FocalPlaneResolutionUnit", 41488, 3), A06("SubjectLocation", 41492, 3), A06("ExposureIndex", 41493, 5), A06("SensingMethod", 41495, 3), A06("FileSource", 41728, 7), A06("SceneType", 41729, 7), A06("CFAPattern", 41730, 7), A06("CustomRendered", 41985, 3)}, zA1X ? 1 : 0, c53685QWsArr2, 27, 27);
        System.arraycopy(new C53685QWs[]{A06("ExposureMode", 41986, 3), A06("WhiteBalance", 41987, 3), A06("DigitalZoomRatio", 41988, 5), A06("FocalLengthIn35mmFilm", 41989, 3), A06("SceneCaptureType", 41990, 3), A06("GainControl", 41991, 3), A06("Contrast", 41992, 3), A06("Saturation", 41993, 3), A06("Sharpness", 41994, 3), A06("DeviceSettingDescription", 41995, 7), A06("SubjectDistanceRange", 41996, 3), A06("ImageUniqueID", 42016, 2), A06("CameraOwnerName", 42032, 2), A06("BodySerialNumber", 42033, 2), A06("LensSpecification", 42034, 5), A06("LensMake", 42035, 2), A06("LensModel", 42036, 2), A06("Gamma", 42240, 5), A06("DNGVersion", 50706, 1), new C53685QWs("DefaultCropSize", 50720, 3, 4)}, zA1X ? 1 : 0, c53685QWsArr2, 54, 20);
        A0x = c53685QWsArr2;
        C53685QWs[] c53685QWsArr3 = new C53685QWs[32];
        System.arraycopy(new C53685QWs[]{A06("GPSVersionID", zA1X ? 1 : 0, 1), A06("GPSLatitudeRef", 1, 2), new C53685QWs("GPSLatitude", 2, 5, 10), A06("GPSLongitudeRef", 3, 2), new C53685QWs("GPSLongitude", 4, 5, 10), A06("GPSAltitudeRef", 5, 1), A06("GPSAltitude", 6, 5), A06("GPSTimeStamp", 7, 5), A06("GPSSatellites", 8, 2), A06("GPSStatus", 9, 2), A06("GPSMeasureMode", 10, 2), A06("GPSDOP", 11, 5), A06("GPSSpeedRef", 12, 2), A06("GPSSpeed", 13, 5), A06("GPSTrackRef", 14, 2), A06("GPSTrack", 15, 5), A06("GPSImgDirectionRef", 16, 2), A06("GPSImgDirection", 17, 5), A06("GPSMapDatum", 18, 2), A06("GPSDestLatitudeRef", 19, 2), A06("GPSDestLatitude", 20, 5), A06("GPSDestLongitudeRef", 21, 2), A06("GPSDestLongitude", 22, 5), A06("GPSDestBearingRef", 23, 2), A06("GPSDestBearing", 24, 5), A06("GPSDestDistanceRef", 25, 2), A06("GPSDestDistance", 26, 5)}, zA1X ? 1 : 0, c53685QWsArr3, zA1X ? 1 : 0, 27);
        System.arraycopy(new C53685QWs[]{A06("GPSProcessingMethod", 27, 7), A06("GPSAreaInformation", 28, 7), A06("GPSDateStamp", 29, 2), A06("GPSDifferential", 30, 3), A06("GPSHPositioningError", 31, 5)}, zA1X ? 1 : 0, c53685QWsArr3, 27, 5);
        A0y = c53685QWsArr3;
        C53685QWs[] c53685QWsArr4 = {A06("InteroperabilityIndex", 1, 2)};
        A0z = c53685QWsArr4;
        C53685QWs[] c53685QWsArr5 = new C53685QWs[37];
        System.arraycopy(new C53685QWs[]{A06("NewSubfileType", 254, 4), A06("SubfileType", 255, 4), new C53685QWs("ThumbnailImageWidth", 256, 3, 4), new C53685QWs("ThumbnailImageLength", 257, 3, 4), A06("BitsPerSample", 258, 3), A06("Compression", 259, 3), A06("PhotometricInterpretation", 262, 3), A06("ImageDescription", 270, 2), A06("Make", 271, 2), A06("Model", 272, 2), new C53685QWs("StripOffsets", 273, 3, 4), A06("ThumbnailOrientation", 274, 3), A06("SamplesPerPixel", 277, 3), new C53685QWs("RowsPerStrip", 278, 3, 4), new C53685QWs("StripByteCounts", 279, 3, 4), A06("XResolution", 282, 5), A06("YResolution", 283, 5), A06("PlanarConfiguration", 284, 3), A06("ResolutionUnit", 296, 3), A06("TransferFunction", 301, 3), A06("Software", 305, 2), A06("DateTime", 306, 2), A06("Artist", 315, 2), A06("WhitePoint", 318, 5), A06("PrimaryChromaticities", 319, 5), A06("SubIFDPointer", 330, 4), A06("JPEGInterchangeFormat", 513, 4)}, zA1X ? 1 : 0, c53685QWsArr5, zA1X ? 1 : 0, 27);
        System.arraycopy(new C53685QWs[]{A06("JPEGInterchangeFormatLength", 514, 4), A06("YCbCrCoefficients", 529, 5), A06("YCbCrSubSampling", 530, 3), A06("YCbCrPositioning", 531, 3), A06("ReferenceBlackWhite", 532, 5), A06("Copyright", 33432, 2), A06("ExifIFDPointer", 34665, 4), A06("GPSInfoIFDPointer", 34853, 4), A06("DNGVersion", 50706, 1), new C53685QWs("DefaultCropSize", 50720, 3, 4)}, zA1X ? 1 : 0, c53685QWsArr5, 27, 10);
        A10 = c53685QWsArr5;
        C53685QWs[] c53685QWsArr6 = {A06("ThumbnailImage", 256, 7), A06("CameraSettingsIFDPointer", 8224, 4), A06("ImageProcessingIFDPointer", 8256, 4)};
        A14 = c53685QWsArr6;
        C53685QWs[] c53685QWsArr7 = {A06("PreviewImageStart", 257, 4), A06("PreviewImageLength", 258, 4)};
        A12 = c53685QWsArr7;
        C53685QWs[] c53685QWsArr8 = {A06("AspectFrame", 4371, 3)};
        A13 = c53685QWsArr8;
        C53685QWs[] c53685QWsArr9 = {A06("ColorSpace", 55, 3)};
        A15 = c53685QWsArr9;
        A0l = new C53685QWs[][]{c53685QWsArr, c53685QWsArr2, c53685QWsArr3, c53685QWsArr4, c53685QWsArr5, c53685QWsArr, c53685QWsArr6, c53685QWsArr7, c53685QWsArr8, c53685QWsArr9};
        A0w = new C53685QWs[]{A06("SubIFDPointer", 330, 4), A06("ExifIFDPointer", 34665, 4), A06("GPSInfoIFDPointer", 34853, 4), A06("InteroperabilityIFDPointer", 40965, 4), A06("CameraSettingsIFDPointer", 8224, 1), A06("ImageProcessingIFDPointer", 8256, 1)};
        A16 = new HashMap[10];
        A17 = new HashMap[10];
        A0n = AnonymousClass001.A0y(new String[]{"FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"});
        A0m = AnonymousClass001.A0w();
        Charset charsetForName = Charset.forName("US-ASCII");
        A0L = charsetForName;
        A0Q = "Exif\u0000\u0000".getBytes(charsetForName);
        A0v = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale);
        A0J = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale);
        A0K = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            C53685QWs[][] c53685QWsArr10 = A0l;
            if (i >= 10) {
                HashMap map = A0m;
                C53685QWs[] c53685QWsArr11 = A0w;
                A0R(5, map, c53685QWsArr11, zA1X ? 1 : 0);
                A0R(1, map, c53685QWsArr11, 1);
                A0R(2, map, c53685QWsArr11, 2);
                A0R(3, map, c53685QWsArr11, 3);
                A0R(7, map, c53685QWsArr11, 4);
                A0R(8, map, c53685QWsArr11, 5);
                A0t = Pattern.compile(".*[1-9].*");
                A0s = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                A0q = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                A0r = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            HashMap[] mapArr = A16;
            mapArr[i] = AnonymousClass001.A0w();
            HashMap[] mapArr2 = A17;
            mapArr2[i] = AnonymousClass001.A0w();
            for (C53685QWs c53685QWs2 : c53685QWsArr10[i]) {
                mapArr[i].put(Integer.valueOf(c53685QWs2.A00), c53685QWs2);
                mapArr2[i].put(c53685QWs2.A03, c53685QWs2);
            }
            i++;
        }
    }

    public C54098Qox(InputStream inputStream) throws Throwable {
        this.A0I = new HashMap[10];
        this.A0A = new HashSet(10);
        this.A09 = ByteOrder.BIG_ENDIAN;
        if (inputStream == null) {
            throw AnonymousClass001.A0R("inputStream cannot be null");
        }
        this.A08 = null;
        if (inputStream instanceof AssetManager.AssetInputStream) {
            this.A06 = (AssetManager.AssetInputStream) inputStream;
            this.A07 = null;
        } else if (inputStream instanceof FileInputStream) {
            FileInputStream fileInputStream = (FileInputStream) inputStream;
            try {
                Os.lseek(fileInputStream.getFD(), 0L, OsConstants.SEEK_CUR);
                this.A06 = null;
                this.A07 = fileInputStream.getFD();
            } catch (Exception unused) {
            }
        } else {
            this.A06 = null;
            this.A07 = null;
        }
        A0O(inputStream);
    }

    public static double A00(String str, String str2) {
        try {
            String[] strArrSplit = str.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, -1);
            String[] strArrSplit2 = strArrSplit[0].split("/", -1);
            double d = Double.parseDouble(AbstractC50865Og0.A0z(strArrSplit2, 0)) / Double.parseDouble(AbstractC50865Og0.A0z(strArrSplit2, 1));
            String[] strArrSplit3 = strArrSplit[1].split("/", -1);
            double d2 = Double.parseDouble(AbstractC50865Og0.A0z(strArrSplit3, 0)) / Double.parseDouble(AbstractC50865Og0.A0z(strArrSplit3, 1));
            String[] strArrSplit4 = strArrSplit[2].split("/", -1);
            double d3 = d + (d2 / 60.0d) + ((Double.parseDouble(AbstractC50865Og0.A0z(strArrSplit4, 0)) / Double.parseDouble(AbstractC50865Og0.A0z(strArrSplit4, 1))) / 3600.0d);
            if (str2.equals("S") || str2.equals("W")) {
                return -d3;
            }
            if (str2.equals("N") || str2.equals("E")) {
                return d3;
            }
            throw AbstractC50863Ofy.A0f();
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException unused) {
            throw AbstractC50863Ofy.A0f();
        }
    }

    public static int A01(C53994QlB c53994QlB, C54098Qox c54098Qox) {
        return c53994QlB.A03(c54098Qox.A09);
    }

    public static Pair A02(String str) throws NumberFormatException {
        Integer numValueOf;
        if (!str.contains(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1)) {
            if (!str.contains("/")) {
                try {
                    long j = Long.parseLong(str);
                    return (j < 0 || j > QplEventsProvider.ACTION_ID_MASK) ? j < 0 ? AbstractC36435HSq.A0e(9, -1) : AbstractC36435HSq.A0e(4, -1) : C18O.A09(AbstractC165607oQ.A11(), 4);
                } catch (NumberFormatException unused) {
                    Double.parseDouble(str);
                    return AbstractC36435HSq.A0e(12, -1);
                }
            }
            String[] strArrSplit = str.split("/", -1);
            if (strArrSplit.length == 2) {
                long j2 = (long) Double.parseDouble(strArrSplit[0]);
                long j3 = (long) Double.parseDouble(strArrSplit[1]);
                return (j2 < 0 || j3 < 0) ? AbstractC36435HSq.A0e(10, -1) : (j2 > 2147483647L || j3 > 2147483647L) ? AbstractC36435HSq.A0e(5, -1) : C18O.A09(10, 5);
            }
            return AbstractC36435HSq.A0e(2, -1);
        }
        String[] strArrSplit2 = str.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, -1);
        Pair pairA02 = A02(strArrSplit2[0]);
        if (AbstractC50864Ofz.A07(pairA02) != 2) {
            for (int i = 1; i < strArrSplit2.length; i++) {
                Pair pairA022 = A02(strArrSplit2[i]);
                Object obj = pairA022.first;
                int iA07 = (obj.equals(pairA02.first) || pairA022.second.equals(pairA02.first)) ? AbstractC50864Ofz.A07(pairA02) : -1;
                int iA06 = (AbstractC50864Ofz.A06(pairA02) == -1 || !(obj.equals(pairA02.second) || pairA022.second.equals(pairA02.second))) ? -1 : AbstractC50864Ofz.A06(pairA02);
                if (iA07 == -1 && iA06 == -1) {
                    return AbstractC36435HSq.A0e(2, -1);
                }
                if (iA07 == -1) {
                    numValueOf = Integer.valueOf(iA06);
                } else if (iA06 == -1) {
                    numValueOf = Integer.valueOf(iA07);
                }
                pairA02 = AbstractC36435HSq.A0e(numValueOf, -1);
            }
        }
        return pairA02;
    }

    public static C53994QlB A03(C54098Qox c54098Qox, int i) {
        return C53994QlB.A01(c54098Qox.A09, new long[]{i});
    }

    public static C53994QlB A04(C54098Qox c54098Qox, int i) {
        return C53994QlB.A00(c54098Qox.A09, new int[]{i});
    }

    public static C53994QlB A05(Object obj, AbstractMap abstractMap) {
        return (C53994QlB) abstractMap.get(obj);
    }

    public static C53685QWs A06(String str, int i, int i2) {
        return new C53685QWs(str, i, i2);
    }

    public static ByteOrder A07(PdD pdD) throws IOException {
        short s = pdD.readShort();
        if (s == 18761) {
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s == 19789) {
            return ByteOrder.BIG_ENDIAN;
        }
        throw C18O.A0P("Invalid byte order: ", Integer.toHexString(s));
    }

    private void A08() {
        String strA0W = A0W("DateTimeOriginal");
        if (strA0W != null && A0W("DateTime") == null) {
            HashMap map = this.A0I[0];
            byte[] bytes = AbstractC10760Rg.A0M(strA0W, (char) 0).getBytes(A0L);
            map.put("DateTime", new C53994QlB(bytes, 2, bytes.length));
        }
        A0M(this, "ImageWidth");
        A0M(this, "ImageLength");
        A0M(this, "Orientation");
        if (A0W("LightSource") == null) {
            this.A0I[1].put("LightSource", C53994QlB.A01(this.A09, new long[]{0}));
        }
    }

    private void A09() throws Throwable {
        int i = 0;
        while (true) {
            HashMap[] mapArr = this.A0I;
            if (i >= 10) {
                return;
            }
            HashMap map = mapArr[i];
            map.size();
            Iterator itA10 = AnonymousClass001.A10(map);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                C53994QlB c53994QlB = (C53994QlB) entryA13.getValue();
                entryA13.getKey();
                c53994QlB.toString();
                c53994QlB.A05(this.A09);
            }
            i++;
        }
    }

    private void A0A() {
        A0B(0, 5);
        A0B(0, 4);
        A0B(5, 4);
        HashMap[] mapArr = this.A0I;
        Object obj = mapArr[1].get("PixelXDimension");
        Object obj2 = mapArr[1].get("PixelYDimension");
        if (obj != null && obj2 != null) {
            mapArr[0].put("ImageWidth", obj);
            mapArr[0].put("ImageLength", obj2);
        }
        if (mapArr[4].isEmpty()) {
            HashMap map = mapArr[5];
            C53994QlB c53994QlBA05 = A05("ImageLength", map);
            C53994QlB c53994QlBA052 = A05("ImageWidth", map);
            if (c53994QlBA05 != null && c53994QlBA052 != null) {
                int iA01 = A01(c53994QlBA05, this);
                int iA012 = A01(c53994QlBA052, this);
                if (iA01 <= 512 && iA012 <= 512) {
                    mapArr[4] = mapArr[5];
                    mapArr[5] = AnonymousClass001.A0w();
                }
            }
        }
        HashMap map2 = mapArr[4];
        C53994QlB c53994QlBA053 = A05("ImageLength", map2);
        C53994QlB c53994QlBA054 = A05("ImageWidth", map2);
        if (c53994QlBA053 != null && c53994QlBA054 != null) {
            A01(c53994QlBA053, this);
            A01(c53994QlBA054, this);
        }
        A0C(0, "ThumbnailOrientation", "Orientation");
        A0C(0, "ThumbnailImageLength", "ImageLength");
        A0C(0, "ThumbnailImageWidth", "ImageWidth");
        A0C(5, "ThumbnailOrientation", "Orientation");
        A0C(5, "ThumbnailImageLength", "ImageLength");
        A0C(5, "ThumbnailImageWidth", "ImageWidth");
        A0C(4, "Orientation", "ThumbnailOrientation");
        A0C(4, "ImageLength", "ThumbnailImageLength");
        A0C(4, "ImageWidth", "ThumbnailImageWidth");
    }

    private void A0B(int i, int i2) {
        HashMap[] mapArr = this.A0I;
        HashMap map = mapArr[i];
        if (map.isEmpty() || mapArr[i2].isEmpty()) {
            return;
        }
        C53994QlB c53994QlBA05 = A05("ImageLength", map);
        C53994QlB c53994QlBA052 = A05("ImageWidth", mapArr[i]);
        C53994QlB c53994QlBA053 = A05("ImageLength", mapArr[i2]);
        C53994QlB c53994QlBA054 = A05("ImageWidth", mapArr[i2]);
        if (c53994QlBA05 == null || c53994QlBA052 == null || c53994QlBA053 == null || c53994QlBA054 == null) {
            return;
        }
        int iA01 = A01(c53994QlBA05, this);
        int iA012 = A01(c53994QlBA052, this);
        int iA013 = A01(c53994QlBA053, this);
        int iA014 = A01(c53994QlBA054, this);
        if (iA01 >= iA013 || iA012 >= iA014) {
            return;
        }
        HashMap map2 = mapArr[i];
        mapArr[i] = mapArr[i2];
        mapArr[i2] = map2;
    }

    private void A0C(int i, String str, String str2) {
        HashMap[] mapArr = this.A0I;
        HashMap map = mapArr[i];
        if (map.isEmpty() || map.get(str) == null) {
            return;
        }
        HashMap map2 = mapArr[i];
        map2.put(str2, map2.get(str));
        mapArr[i].remove(str);
    }

    private void A0D(PdD pdD) throws IOException {
        ByteOrder byteOrderA07 = A07(pdD);
        this.A09 = byteOrderA07;
        pdD.A02 = byteOrderA07;
        int unsignedShort = pdD.readUnsignedShort();
        int i = this.A00;
        if (i != 7 && i != 10 && unsignedShort != 42) {
            throw C18O.A0P("Invalid start code: ", Integer.toHexString(unsignedShort));
        }
        int i2 = pdD.readInt();
        if (i2 < 8) {
            throw AbstractC50864Ofz.A0m("Invalid first Ifd offset: ", i2);
        }
        int i3 = i2 - 8;
        if (i3 > 0) {
            pdD.A00(i3);
        }
    }

    private void A0E(PdD pdD) throws Throwable {
        int iA01;
        int iA012;
        long[] jArr;
        long[] jArr2;
        String str;
        int length;
        int length2;
        C53994QlB c53994QlBA05;
        HashMap map = this.A0I[4];
        C53994QlB c53994QlBA052 = A05("Compression", map);
        if (c53994QlBA052 != null) {
            int iA013 = A01(c53994QlBA052, this);
            this.A03 = iA013;
            if (iA013 != 1) {
                if (iA013 != 6) {
                    if (iA013 != 7) {
                        return;
                    }
                }
            }
            C53994QlB c53994QlBA053 = A05("BitsPerSample", map);
            if (c53994QlBA053 != null) {
                int[] iArr = (int[]) c53994QlBA053.A04(this.A09);
                int[] iArr2 = A0i;
                if (!Arrays.equals(iArr2, iArr)) {
                    if (this.A00 != 3 || (c53994QlBA05 = A05("PhotometricInterpretation", map)) == null) {
                        return;
                    }
                    int iA014 = A01(c53994QlBA05, this);
                    if (iA014 == 1) {
                        if (!Arrays.equals(iArr, A0h)) {
                            return;
                        }
                    } else if (iA014 != 6 || !Arrays.equals(iArr, iArr2)) {
                        return;
                    }
                }
                C53994QlB c53994QlBA054 = A05("StripOffsets", map);
                C53994QlB c53994QlBA055 = A05("StripByteCounts", map);
                if (c53994QlBA054 == null || c53994QlBA055 == null) {
                    return;
                }
                Object objA04 = c53994QlBA054.A04(this.A09);
                if (objA04 instanceof int[]) {
                    int length3 = ((int[]) objA04).length;
                    jArr = new long[length3];
                    for (int i = 0; i < length3; i++) {
                        jArr[i] = r4[i];
                    }
                } else {
                    jArr = objA04 instanceof long[] ? (long[]) objA04 : null;
                }
                Object objA042 = c53994QlBA055.A04(this.A09);
                if (objA042 instanceof int[]) {
                    int length4 = ((int[]) objA042).length;
                    jArr2 = new long[length4];
                    for (int i2 = 0; i2 < length4; i2++) {
                        jArr2[i2] = r4[i2];
                    }
                } else {
                    jArr2 = objA042 instanceof long[] ? (long[]) objA042 : null;
                }
                if (jArr == null || (length = jArr.length) == 0) {
                    str = "stripOffsets should not be null or have zero length.";
                } else if (jArr2 == null || (length2 = jArr2.length) == 0) {
                    str = "stripByteCounts should not be null or have zero length.";
                } else {
                    if (length == length2) {
                        long j = 0;
                        int i3 = 0;
                        do {
                            j += jArr2[i3];
                            i3++;
                        } while (i3 < length2);
                        iA01 = (int) j;
                        byte[] bArr = new byte[iA01];
                        this.A0B = true;
                        this.A0D = true;
                        this.A0C = true;
                        int i4 = 0;
                        int i5 = 0;
                        int i6 = 0;
                        do {
                            int i7 = (int) jArr[i4];
                            int i8 = (int) jArr2[i4];
                            if (i4 < length - 1 && i7 + i8 != jArr[i4 + 1]) {
                                this.A0B = false;
                            }
                            int i9 = i7 - i5;
                            if (i9 < 0) {
                                return;
                            }
                            try {
                                pdD.A00(i9);
                                int i10 = i5 + i9;
                                byte[] bArr2 = new byte[i8];
                                pdD.readFully(bArr2);
                                i5 = i10 + i8;
                                System.arraycopy(bArr2, 0, bArr, i6, i8);
                                i6 += i8;
                                i4++;
                            } catch (EOFException unused) {
                                return;
                            }
                        } while (i4 < length);
                        this.A0F = bArr;
                        if (this.A0B) {
                            iA012 = (int) jArr[0];
                            this.A05 = iA012;
                            this.A04 = iA01;
                        }
                        return;
                    }
                    str = "stripOffsets and stripByteCounts should have same length.";
                }
                Log.w("ExifInterface", str);
                return;
            }
            return;
        }
        this.A03 = 6;
        C53994QlB c53994QlBA056 = A05("JPEGInterchangeFormat", map);
        C53994QlB c53994QlBA057 = A05("JPEGInterchangeFormatLength", map);
        if (c53994QlBA056 == null || c53994QlBA057 == null) {
            return;
        }
        iA012 = A01(c53994QlBA056, this);
        iA01 = A01(c53994QlBA057, this);
        if (this.A00 == 7) {
            iA012 += this.A02;
        }
        if (iA012 <= 0 || iA01 <= 0) {
            return;
        }
        this.A0C = true;
        if (this.A08 == null && this.A06 == null && this.A07 == null) {
            byte[] bArr3 = new byte[iA01];
            pdD.A00(iA012);
            pdD.readFully(bArr3);
            this.A0F = bArr3;
        }
        this.A05 = iA012;
        this.A04 = iA01;
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x0128, code lost:
    
        r12.A02 = r11.A09;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x012c, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0053 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e2 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0F(PdD pdD, int i, int i2) throws Throwable {
        byte[] bArr;
        int length;
        int i3;
        int length2;
        pdD.A02 = ByteOrder.BIG_ENDIAN;
        byte b = pdD.readByte();
        byte b2 = -1;
        if (b != -1) {
            throw C18O.A0P("Invalid marker: ", Integer.toHexString(b & 255));
        }
        if (pdD.readByte() != -40) {
            throw C18O.A0P("Invalid marker: ", Integer.toHexString(255));
        }
        int i4 = 2;
        while (true) {
            byte b3 = pdD.readByte();
            if (b3 != b2) {
                throw C18O.A0P("Invalid marker:", Integer.toHexString(b3 & 255));
            }
            byte b4 = pdD.readByte();
            int i5 = i4 + 1 + 1;
            if (b4 != -39 && b4 != -38) {
                int unsignedShort = pdD.readUnsignedShort() - 2;
                int i6 = i5 + 2;
                if (unsignedShort < 0) {
                    throw AnonymousClass001.A0H("Invalid length");
                }
                if (b4 == -31) {
                    byte[] bArr2 = new byte[unsignedShort];
                    pdD.readFully(bArr2);
                    int i7 = unsignedShort + i6;
                    byte[] bArr3 = A0Q;
                    if (bArr3 == null || unsignedShort < (length2 = bArr3.length)) {
                        bArr = A0v;
                        if (bArr != null && unsignedShort >= (length = bArr.length)) {
                            i3 = 0;
                            while (true) {
                                if (i3 < length) {
                                    int i8 = i6 + length;
                                    byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, length, unsignedShort);
                                    if (A0W("Xmp") == null) {
                                        HashMap map = this.A0I[0];
                                        int length3 = bArrCopyOfRange.length;
                                        C53994QlB c53994QlB = new C53994QlB();
                                        c53994QlB.A00 = 1;
                                        c53994QlB.A01 = length3;
                                        c53994QlB.A02 = i8;
                                        c53994QlB.A03 = bArrCopyOfRange;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        map.put("Xmp", c53994QlB);
                                        this.A0E = true;
                                    }
                                } else if (bArr2[i3] == bArr[i3]) {
                                    i3++;
                                }
                            }
                        }
                        i6 = i7;
                    } else {
                        for (int i9 = 0; i9 < length2; i9++) {
                            if (bArr2[i9] != bArr3[i9]) {
                                bArr = A0v;
                                if (bArr != null) {
                                    i3 = 0;
                                    while (true) {
                                        if (i3 < length) {
                                        }
                                        i3++;
                                    }
                                }
                                i6 = i7;
                            }
                        }
                        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr2, length2, unsignedShort);
                        this.A01 = i + i6 + length2;
                        A0T(bArrCopyOfRange2, i2);
                        A0E(new PdD(bArrCopyOfRange2));
                        i6 = i7;
                    }
                    pdD.A00(unsignedShort);
                    i4 = i6 + unsignedShort;
                    b2 = -1;
                } else if (b4 != -2) {
                    switch (b4) {
                        default:
                            switch (b4) {
                                default:
                                    switch (b4) {
                                        case -55:
                                        case -54:
                                        case -53:
                                            break;
                                        default:
                                            switch (b4) {
                                                case -51:
                                                case -50:
                                                case -49:
                                                    break;
                                                default:
                                                    continue;
                                            }
                                            pdD.A00(unsignedShort);
                                            i4 = i6 + unsignedShort;
                                            b2 = -1;
                                    }
                                case -59:
                                case -58:
                                case -57:
                                    pdD.A00(1);
                                    HashMap[] mapArr = this.A0I;
                                    mapArr[i2].put(i2 != 4 ? "ImageLength" : "ThumbnailImageLength", A03(this, pdD.readUnsignedShort()));
                                    mapArr[i2].put(i2 != 4 ? "ImageWidth" : "ThumbnailImageWidth", A03(this, pdD.readUnsignedShort()));
                                    unsignedShort -= 5;
                                    if (unsignedShort < 0) {
                                        throw AnonymousClass001.A0H("Invalid length");
                                    }
                                    pdD.A00(unsignedShort);
                                    i4 = i6 + unsignedShort;
                                    b2 = -1;
                            }
                        case -64:
                        case -63:
                        case -62:
                        case -61:
                            break;
                    }
                } else {
                    byte[] bArr4 = new byte[unsignedShort];
                    pdD.readFully(bArr4);
                    if (A0W("UserComment") == null) {
                        HashMap map2 = this.A0I[1];
                        Charset charset = A0L;
                        byte[] bytes = AbstractC10760Rg.A0M(new String(bArr4, charset), (char) 0).getBytes(charset);
                        map2.put("UserComment", new C53994QlB(bytes, 2, bytes.length));
                    }
                }
                unsignedShort = 0;
                pdD.A00(unsignedShort);
                i4 = i6 + unsignedShort;
                b2 = -1;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0G(PcX pcX) throws IOException {
        HashMap[] mapArr;
        byte[] bArr;
        int i;
        long j;
        int[] iArr = new int[10];
        int[] iArr2 = new int[10];
        C53685QWs[] c53685QWsArr = A0w;
        int i2 = 0;
        do {
            A0S(c53685QWsArr[i2].A03);
            i2++;
        } while (i2 < 6);
        if (this.A0C) {
            if (this.A0D) {
                A0S("StripOffsets");
                A0S("StripByteCounts");
            } else {
                A0S("JPEGInterchangeFormat");
                A0S("JPEGInterchangeFormatLength");
            }
        }
        int i3 = 0;
        do {
            mapArr = this.A0I;
            for (Object obj : mapArr[i3].entrySet().toArray()) {
                Map.Entry entry = (Map.Entry) obj;
                if (entry.getValue() == null) {
                    mapArr[i3].remove(entry.getKey());
                }
            }
            i3++;
        } while (i3 < 10);
        if (!mapArr[1].isEmpty()) {
            A0L(this, c53685QWsArr[1].A03, mapArr[0]);
        }
        if (!mapArr[2].isEmpty()) {
            A0L(this, c53685QWsArr[2].A03, mapArr[0]);
        }
        if (!mapArr[3].isEmpty()) {
            A0L(this, c53685QWsArr[3].A03, mapArr[1]);
        }
        if (this.A0C) {
            boolean z = this.A0D;
            HashMap map = mapArr[4];
            if (z) {
                map.put("StripOffsets", A04(this, 0));
                mapArr[4].put("StripByteCounts", A04(this, this.A04));
            } else {
                A0L(this, "JPEGInterchangeFormat", map);
                mapArr[4].put("JPEGInterchangeFormatLength", A03(this, this.A04));
            }
        }
        int i4 = 0;
        do {
            Iterator itA10 = AnonymousClass001.A10(mapArr[i4]);
            int i5 = 0;
            while (itA10.hasNext()) {
                C53994QlB c53994QlB = (C53994QlB) C18P.A0g(itA10);
                int i6 = A0j[c53994QlB.A00] * c53994QlB.A01;
                if (i6 > 4) {
                    i5 += i6;
                }
            }
            iArr2[i4] = iArr2[i4] + i5;
            i4++;
        } while (i4 < 10);
        int size = 8;
        int i7 = 0;
        do {
            if (!mapArr[i7].isEmpty()) {
                iArr[i7] = size;
                size += (mapArr[i7].size() * 12) + 2 + 4 + iArr2[i7];
            }
            i7++;
        } while (i7 < 10);
        if (this.A0C) {
            boolean z2 = this.A0D;
            HashMap map2 = mapArr[4];
            if (z2) {
                map2.put("StripOffsets", A04(this, size));
            } else {
                map2.put("JPEGInterchangeFormat", A03(this, size));
            }
            this.A05 = size;
            size += this.A04;
        }
        if (this.A00 == 4) {
            size += 8;
        }
        if (A0u) {
            int i8 = 0;
            do {
                mapArr[i8].size();
                i8++;
            } while (i8 < 10);
        }
        if (!mapArr[1].isEmpty()) {
            mapArr[0].put(c53685QWsArr[1].A03, A03(this, iArr[1]));
        }
        if (!mapArr[2].isEmpty()) {
            mapArr[0].put(c53685QWsArr[2].A03, A03(this, iArr[2]));
        }
        if (!mapArr[3].isEmpty()) {
            mapArr[1].put(c53685QWsArr[3].A03, A03(this, iArr[3]));
        }
        int i9 = this.A00;
        if (i9 != 4) {
            if (i9 != 13) {
                if (i9 == 14) {
                    pcX.write(A0a);
                    pcX.A00(size);
                }
                pcX.A02(this.A09 == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
                pcX.A00 = this.A09;
                pcX.A02((short) 42);
                pcX.A00(8);
                i = 0;
                do {
                    if (!mapArr[i].isEmpty()) {
                        pcX.A01(mapArr[i].size());
                        int i10 = iArr[i] + 2;
                        HashMap map3 = mapArr[i];
                        int size2 = i10 + (map3.size() * 12) + 4;
                        Iterator itA102 = AnonymousClass001.A10(map3);
                        while (itA102.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA102);
                            int i11 = ((C53685QWs) A17[i].get(entryA13.getKey())).A00;
                            C53994QlB c53994QlB2 = (C53994QlB) entryA13.getValue();
                            int i12 = A0j[c53994QlB2.A00] * c53994QlB2.A01;
                            pcX.A01(i11);
                            pcX.A01(c53994QlB2.A00);
                            pcX.A00(c53994QlB2.A01);
                            if (i12 > 4) {
                                long j2 = size2;
                                if (j2 > KeyPairVersion.UINT32MAX) {
                                    throw AnonymousClass001.A0L("val is larger than the maximum value of a 32-bit unsigned integer");
                                }
                                pcX.A00((int) j2);
                                size2 += i12;
                            } else {
                                pcX.write(c53994QlB2.A03);
                                while (i12 < 4) {
                                    pcX.A01.write(0);
                                    i12++;
                                }
                            }
                        }
                        if (i != 0 || mapArr[4].isEmpty()) {
                            j = 0;
                        } else {
                            j = iArr[4];
                            if (j > KeyPairVersion.UINT32MAX) {
                                throw AnonymousClass001.A0L("val is larger than the maximum value of a 32-bit unsigned integer");
                            }
                        }
                        pcX.A00((int) j);
                        Iterator itA103 = AnonymousClass001.A10(mapArr[i]);
                        while (itA103.hasNext()) {
                            byte[] bArr2 = ((C53994QlB) C18P.A0g(itA103)).A03;
                            int length = bArr2.length;
                            if (length > 4) {
                                pcX.write(bArr2, 0, length);
                            }
                        }
                    }
                    i++;
                } while (i < 10);
                if (this.A0C) {
                    pcX.write(A0U());
                }
                if (this.A00 == 14 && size % 2 == 1) {
                    pcX.A01.write(0);
                }
                pcX.A00 = ByteOrder.BIG_ENDIAN;
            }
            pcX.A00(size);
            bArr = A0U;
        } else {
            if (size > 65535) {
                throw AnonymousClass001.A0P(AbstractC10760Rg.A0i("Size of exif data (", " bytes) exceeds the max size of a JPEG APP1 segment (65536 bytes)", size));
            }
            pcX.A02((short) size);
            bArr = A0Q;
        }
        pcX.write(bArr);
        pcX.A02(this.A09 == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        pcX.A00 = this.A09;
        pcX.A02((short) 42);
        pcX.A00(8);
        i = 0;
        do {
            if (!mapArr[i].isEmpty()) {
            }
            i++;
        } while (i < 10);
        if (this.A0C) {
        }
        if (this.A00 == 14) {
            pcX.A01.write(0);
        }
        pcX.A00 = ByteOrder.BIG_ENDIAN;
    }

    private void A0H(C51406Osd c51406Osd) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(new C51347OrB(c51406Osd, this));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                if (strExtractMetadata != null) {
                    this.A0I[0].put("ImageWidth", C53994QlB.A00(this.A09, new int[]{Integer.parseInt(strExtractMetadata)}));
                }
                if (strExtractMetadata2 != null) {
                    this.A0I[0].put("ImageLength", C53994QlB.A00(this.A09, new int[]{Integer.parseInt(strExtractMetadata2)}));
                }
                if (strExtractMetadata3 != null) {
                    int i2 = Integer.parseInt(strExtractMetadata3);
                    if (i2 == 90) {
                        i = 6;
                    } else if (i2 != 180) {
                        i = 8;
                        if (i2 != 270) {
                            i = 1;
                        }
                    } else {
                        i = 3;
                    }
                    this.A0I[0].put("Orientation", C53994QlB.A00(this.A09, new int[]{i}));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i3 = Integer.parseInt(strExtractMetadata4);
                    int i4 = Integer.parseInt(strExtractMetadata5);
                    if (i4 <= 6) {
                        throw AnonymousClass001.A0H("Invalid exif length");
                    }
                    c51406Osd.A01(i3);
                    byte[] bArr = new byte[6];
                    c51406Osd.readFully(bArr);
                    int i5 = i3 + 6;
                    int i6 = i4 - 6;
                    if (!Arrays.equals(bArr, A0Q)) {
                        throw AnonymousClass001.A0H("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i6];
                    c51406Osd.readFully(bArr2);
                    this.A01 = i5;
                    A0T(bArr2, 0);
                }
            } catch (RuntimeException unused) {
                throw AnonymousClass001.A0q("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
            }
        } finally {
            mediaMetadataRetriever.release();
        }
    }

    private void A0I(C51406Osd c51406Osd) throws Throwable {
        A0D(c51406Osd);
        A0J(c51406Osd, 0);
        A0K(c51406Osd, 0);
        A0K(c51406Osd, 5);
        A0K(c51406Osd, 4);
        A0A();
        if (this.A00 == 8) {
            HashMap[] mapArr = this.A0I;
            C53994QlB c53994QlBA05 = A05("MakerNote", mapArr[1]);
            if (c53994QlBA05 != null) {
                C51406Osd c51406Osd2 = new C51406Osd(c53994QlBA05.A03);
                c51406Osd2.A04.mark(Integer.MAX_VALUE);
                c51406Osd2.A02 = this.A09;
                c51406Osd2.A00(6);
                A0J(c51406Osd2, 9);
                Object obj = mapArr[9].get("ColorSpace");
                if (obj != null) {
                    mapArr[1].put("ColorSpace", obj);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0J(C51406Osd c51406Osd, int i) throws IOException {
        long j;
        int unsignedShort;
        long j2;
        int i2;
        int i3;
        Set set = this.A0A;
        set.add(Integer.valueOf(c51406Osd.A01));
        short s = c51406Osd.readShort();
        boolean z = A0u;
        if (s > 0) {
            short s2 = 0;
            do {
                int unsignedShort2 = c51406Osd.readUnsignedShort();
                int unsignedShort3 = c51406Osd.readUnsignedShort();
                int i4 = c51406Osd.readInt();
                long j3 = c51406Osd.A01 + 4;
                HashMap map = A16[i];
                Integer numValueOf = Integer.valueOf(unsignedShort2);
                C53685QWs c53685QWs = (C53685QWs) map.get(numValueOf);
                if ((!z || c53685QWs != null) && c53685QWs != null && unsignedShort3 > 0) {
                    int[] iArr = A0j;
                    if (unsignedShort3 >= 14) {
                        c51406Osd.A01(j3);
                    } else {
                        int i5 = c53685QWs.A01;
                        if (i5 == 7) {
                            if (unsignedShort3 == 7) {
                                unsignedShort3 = i5;
                            }
                            j = i4 * iArr[unsignedShort3];
                            if (j < 0 && j <= 2147483647L) {
                                if (j > 4) {
                                    int i6 = c51406Osd.readInt();
                                    if (this.A00 == 7) {
                                        String str = c53685QWs.A03;
                                        if ("MakerNote".equals(str)) {
                                            this.A02 = i6;
                                        } else if (i == 6 && "ThumbnailImage".equals(str)) {
                                            this.A0H = i6;
                                            this.A0G = i4;
                                            C53994QlB c53994QlBA00 = C53994QlB.A00(this.A09, new int[]{6});
                                            C53994QlB c53994QlBA03 = A03(this, this.A0H);
                                            C53994QlB c53994QlBA032 = A03(this, this.A0G);
                                            HashMap[] mapArr = this.A0I;
                                            mapArr[4].put("Compression", c53994QlBA00);
                                            mapArr[4].put("JPEGInterchangeFormat", c53994QlBA03);
                                            mapArr[4].put("JPEGInterchangeFormatLength", c53994QlBA032);
                                        }
                                    }
                                    c51406Osd.A01(i6);
                                }
                                Number numberA0j = AbstractC50863Ofy.A0j(numValueOf, A0m);
                                if (numberA0j != null) {
                                    if (unsignedShort3 == 3) {
                                        unsignedShort = c51406Osd.readUnsignedShort();
                                    } else if (unsignedShort3 == 4) {
                                        j2 = c51406Osd.readInt() & KeyPairVersion.UINT32MAX;
                                        if (j2 > 0 && (((i2 = c51406Osd.A00) == -1 || j2 < i2) && !set.contains(Integer.valueOf((int) j2)))) {
                                            c51406Osd.A01(j2);
                                            A0J(c51406Osd, numberA0j.intValue());
                                        }
                                    } else if (unsignedShort3 == 8) {
                                        unsignedShort = c51406Osd.readShort();
                                    } else if (unsignedShort3 == 9 || unsignedShort3 == 13) {
                                        unsignedShort = c51406Osd.readInt();
                                    }
                                    j2 = unsignedShort;
                                    if (j2 > 0) {
                                        c51406Osd.A01(j2);
                                        A0J(c51406Osd, numberA0j.intValue());
                                    }
                                } else {
                                    int i7 = c51406Osd.A01 + this.A01;
                                    byte[] bArr = new byte[(int) j];
                                    c51406Osd.readFully(bArr);
                                    C53994QlB c53994QlB = new C53994QlB();
                                    c53994QlB.A00 = unsignedShort3;
                                    c53994QlB.A01 = i4;
                                    c53994QlB.A02 = i7;
                                    c53994QlB.A03 = bArr;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    HashMap map2 = this.A0I[i];
                                    String str2 = c53685QWs.A03;
                                    map2.put(str2, c53994QlB);
                                    if ("DNGVersion".equals(str2)) {
                                        this.A00 = 3;
                                    }
                                    if ((("Make".equals(str2) || "Model".equals(str2)) && c53994QlB.A05(this.A09).contains("PENTAX")) || ("Compression".equals(str2) && A01(c53994QlB, this) == 65535)) {
                                        this.A00 = 8;
                                    }
                                    if (c51406Osd.A01 != j3) {
                                    }
                                }
                                c51406Osd.A01(j3);
                            }
                        } else {
                            if (unsignedShort3 != 7) {
                                if (i5 != unsignedShort3 && (i3 = c53685QWs.A02) != unsignedShort3) {
                                    if (((i5 == 4 || i3 == 4) && unsignedShort3 == 3) || ((i5 == 9 || i3 == 9) && unsignedShort3 == 8)) {
                                    }
                                }
                            }
                            j = i4 * iArr[unsignedShort3];
                            if (j < 0) {
                                c51406Osd.A01(j3);
                            }
                        }
                    }
                }
                s2 = (short) (s2 + 1);
            } while (s2 < s);
            int i8 = c51406Osd.readInt();
            long j4 = i8;
            if (j4 <= 0 || set.contains(Integer.valueOf(i8))) {
                return;
            }
            c51406Osd.A01(j4);
            HashMap[] mapArr2 = this.A0I;
            if (mapArr2[4].isEmpty()) {
                A0J(c51406Osd, 4);
            } else if (mapArr2[5].isEmpty()) {
                A0J(c51406Osd, 5);
            }
        }
    }

    private void A0K(C51406Osd c51406Osd, int i) throws Throwable {
        StringBuilder sbA0n;
        String string;
        C53994QlB c53994QlBA04;
        C53994QlB c53994QlBA042;
        HashMap[] mapArr = this.A0I;
        C53994QlB c53994QlBA05 = A05("DefaultCropSize", mapArr[i]);
        C53994QlB c53994QlBA052 = A05("SensorTopBorder", mapArr[i]);
        C53994QlB c53994QlBA053 = A05("SensorLeftBorder", mapArr[i]);
        C53994QlB c53994QlBA054 = A05("SensorBottomBorder", mapArr[i]);
        C53994QlB c53994QlBA055 = A05("SensorRightBorder", mapArr[i]);
        if (c53994QlBA05 != null) {
            int i2 = c53994QlBA05.A00;
            Object objA04 = c53994QlBA05.A04(this.A09);
            if (i2 != 5) {
                int[] iArr = (int[]) objA04;
                if (iArr == null || iArr.length != 2) {
                    sbA0n = AnonymousClass001.A0n("Invalid crop size values. cropSize=");
                    string = Arrays.toString(iArr);
                    Log.w("ExifInterface", AnonymousClass001.A0e(string, sbA0n));
                    return;
                } else {
                    c53994QlBA04 = A04(this, iArr[0]);
                    c53994QlBA042 = A04(this, iArr[1]);
                    mapArr[i].put("ImageWidth", c53994QlBA04);
                    mapArr[i].put("ImageLength", c53994QlBA042);
                    return;
                }
            }
            QN7[] qn7Arr = (QN7[]) objA04;
            if (qn7Arr == null || qn7Arr.length != 2) {
                sbA0n = AnonymousClass001.A0n("Invalid crop size values. cropSize=");
                string = Arrays.toString(qn7Arr);
                Log.w("ExifInterface", AnonymousClass001.A0e(string, sbA0n));
                return;
            } else {
                c53994QlBA04 = C53994QlB.A02(this.A09, new QN7[]{qn7Arr[0]});
                c53994QlBA042 = C53994QlB.A02(this.A09, new QN7[]{qn7Arr[1]});
                mapArr[i].put("ImageWidth", c53994QlBA04);
                mapArr[i].put("ImageLength", c53994QlBA042);
                return;
            }
        }
        if (c53994QlBA052 != null && c53994QlBA053 != null && c53994QlBA054 != null && c53994QlBA055 != null) {
            int iA01 = A01(c53994QlBA052, this);
            int iA012 = A01(c53994QlBA054, this);
            int iA013 = A01(c53994QlBA055, this);
            int iA014 = A01(c53994QlBA053, this);
            if (iA012 <= iA01 || iA013 <= iA014) {
                return;
            }
            C53994QlB c53994QlBA043 = A04(this, iA012 - iA01);
            C53994QlB c53994QlBA044 = A04(this, iA013 - iA014);
            mapArr[i].put("ImageLength", c53994QlBA043);
            mapArr[i].put("ImageWidth", c53994QlBA044);
            return;
        }
        Object obj = mapArr[i].get("ImageLength");
        Object obj2 = mapArr[i].get("ImageWidth");
        if (obj == null || obj2 == null) {
            C53994QlB c53994QlBA056 = A05("JPEGInterchangeFormat", mapArr[i]);
            Object obj3 = mapArr[i].get("JPEGInterchangeFormatLength");
            if (c53994QlBA056 == null || obj3 == null) {
                return;
            }
            int iA015 = A01(c53994QlBA056, this);
            int iA016 = A01(c53994QlBA056, this);
            c51406Osd.A01(iA015);
            byte[] bArr = new byte[iA016];
            c51406Osd.readFully(bArr);
            A0F(new PdD(bArr), iA015, i);
        }
    }

    public static void A0L(C54098Qox c54098Qox, Object obj, AbstractMap abstractMap) {
        abstractMap.put(obj, C53994QlB.A01(c54098Qox.A09, new long[]{0}));
    }

    public static void A0M(C54098Qox c54098Qox, String str) {
        if (c54098Qox.A0W(str) == null) {
            c54098Qox.A0I[0].put(str, C53994QlB.A01(c54098Qox.A09, new long[]{0}));
        }
    }

    public static void A0N(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x015b, code lost:
    
        if (r1 == 14) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x015d, code lost:
    
        r6 = new p000X.C51406Osd(r2, java.nio.ByteOrder.BIG_ENDIAN);
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0168, code lost:
    
        if (r2.markSupported() == false) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x016a, code lost:
    
        r6.A04.mark(Integer.MAX_VALUE);
        r1 = r18.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0176, code lost:
    
        if (r1 != 12) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0178, code lost:
    
        A0H(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x017b, code lost:
    
        r6.A01(r18.A01);
        A0E(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0187, code lost:
    
        if (r1 != 7) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0189, code lost:
    
        A0I(r6);
        r0 = A05("MakerNote", r5[1]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0195, code lost:
    
        if (r0 == null) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0197, code lost:
    
        r8 = new p000X.C51406Osd(r0.A03);
        r8.A04.mark(Integer.MAX_VALUE);
        r8.A02 = r18.A09;
        r10 = p000X.C54098Qox.A0S;
        r9 = new byte[6];
        r8.readFully(r9);
        r8.A01(0);
        r4 = p000X.C54098Qox.A0T;
        r1 = new byte[10];
        r8.readFully(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01c1, code lost:
    
        if (java.util.Arrays.equals(r9, r10) == false) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01c3, code lost:
    
        r0 = 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01ca, code lost:
    
        if (java.util.Arrays.equals(r1, r4) == false) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x01cc, code lost:
    
        r0 = 12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x01ce, code lost:
    
        r8.A01(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x01d1, code lost:
    
        A0J(r8, 6);
        r8 = r5[7].get("PreviewImageStart");
        r4 = r5[7].get("PreviewImageLength");
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x01e5, code lost:
    
        if (r8 == null) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x01e7, code lost:
    
        if (r4 == null) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x01e9, code lost:
    
        r5[5].put("JPEGInterchangeFormat", r8);
        r5[5].put("JPEGInterchangeFormatLength", r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x01f8, code lost:
    
        r1 = A05("AspectFrame", r5[8]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0202, code lost:
    
        if (r1 == null) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0204, code lost:
    
        r9 = (int[]) r1.A04(r18.A09);
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x020c, code lost:
    
        if (r9 == null) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0210, code lost:
    
        if (r9.length != 4) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0212, code lost:
    
        r8 = r9[2];
        r4 = r9[0];
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0217, code lost:
    
        if (r8 <= r4) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0219, code lost:
    
        r2 = r9[3];
        r1 = r9[1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x021e, code lost:
    
        if (r2 <= r1) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0220, code lost:
    
        r0 = (r8 - r4) + 1;
        r2 = (r2 - r1) + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0226, code lost:
    
        if (r0 >= r2) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0228, code lost:
    
        r0 = r0 + r2;
        r2 = r0 - r2;
        r0 = r0 - r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x022c, code lost:
    
        r4 = p000X.C53994QlB.A00(r18.A09, new int[]{r0});
        r2 = p000X.C53994QlB.A00(r18.A09, new int[]{r2});
        r5[0].put("ImageWidth", r4);
        r5[0].put("ImageLength", r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0250, code lost:
    
        android.util.Log.w("ExifInterface", p000X.AbstractC10760Rg.A0Z("Invalid aspect frame values. frame=", java.util.Arrays.toString(r9)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0263, code lost:
    
        if (r1 != 10) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0265, code lost:
    
        A0I(r6);
        r1 = A05("JpgFromRaw", r5[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0270, code lost:
    
        if (r1 == null) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0272, code lost:
    
        A0F(new p000X.PdD(r1.A03), (int) r1.A02, 5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0280, code lost:
    
        r4 = r5[0].get("ISO");
        r0 = r5[1].get("PhotographicSensitivity");
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0291, code lost:
    
        if (r4 == null) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0293, code lost:
    
        if (r0 != null) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0295, code lost:
    
        r5[1].put("PhotographicSensitivity", r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x029c, code lost:
    
        A0I(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x02a9, code lost:
    
        r9 = java.nio.ByteOrder.BIG_ENDIAN;
        r6 = new p000X.PdD(r2, r9);
        r1 = r18.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x02b3, code lost:
    
        if (r1 != 4) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x02b5, code lost:
    
        A0F(r6, 0, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x02bc, code lost:
    
        if (r1 != 13) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x02be, code lost:
    
        r6.A02 = r9;
        r6.A00(8);
        r9 = 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x02c7, code lost:
    
        r2 = r6.readInt();
        r1 = new byte[4];
        r6.readFully(r1);
        r9 = (r9 + 4) + 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x02d7, code lost:
    
        if (r9 != 16) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x02df, code lost:
    
        if (java.util.Arrays.equals(r1, p000X.C54098Qox.A0W) != false) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x02ee, code lost:
    
        if (java.util.Arrays.equals(r1, p000X.C54098Qox.A0V) != false) goto L244;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x02f6, code lost:
    
        if (java.util.Arrays.equals(r1, p000X.C54098Qox.A0U) == false) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x02f8, code lost:
    
        r8 = new byte[r2];
        r6.readFully(r8);
        r5 = r6.readInt();
        r4 = new java.util.zip.CRC32();
        r4.update(r1);
        r4.update(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0311, code lost:
    
        if (((int) r4.getValue()) != r5) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0313, code lost:
    
        r18.A01 = r9;
        A0T(r8, 0);
        A0A();
        A0E(new p000X.PdD(r8));
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0325, code lost:
    
        r0 = r2 + 4;
        r6.A00(r0);
        r9 = r9 + r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x032c, code lost:
    
        r2 = p000X.AnonymousClass001.A0k();
        r2.append("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: ");
        r2.append(r5);
        r2.append(", calculated CRC value: ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0349, code lost:
    
        throw p000X.AnonymousClass001.A0H(p000X.AbstractC50863Ofy.A0u(r2, r4.getValue()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0354, code lost:
    
        if (r1 != 9) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0356, code lost:
    
        r6.A00(84);
        r0 = new byte[4];
        r1 = new byte[4];
        r2 = new byte[4];
        r6.readFully(r0);
        r6.readFully(r1);
        r6.readFully(r2);
        r8 = java.nio.ByteBuffer.wrap(r0).getInt();
        r1 = java.nio.ByteBuffer.wrap(r1).getInt();
        r4 = java.nio.ByteBuffer.wrap(r2).getInt();
        r2 = new byte[r1];
        r6.A00(r8 - r6.A01);
        r6.readFully(r2);
        A0F(new p000X.PdD(r2), r8, 5);
        r6.A00(r4 - r6.A01);
        r6.A02 = r9;
        r8 = r6.readInt();
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x03a5, code lost:
    
        if (r4 >= r8) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x03a7, code lost:
    
        r2 = r6.readUnsignedShort();
        r1 = r6.readUnsignedShort();
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x03b1, code lost:
    
        if (r2 != 273) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x03b3, code lost:
    
        r0 = r6.readShort();
        r2 = r6.readShort();
        r4 = p000X.C53994QlB.A00(r18.A09, new int[]{r0});
        r2 = p000X.C53994QlB.A00(r18.A09, new int[]{r2});
        r5[0].put("ImageLength", r4);
        r5[0].put("ImageWidth", r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x03de, code lost:
    
        r6.A00(r1);
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x03e6, code lost:
    
        if (r1 != 14) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x03e8, code lost:
    
        r6.A02 = java.nio.ByteOrder.LITTLE_ENDIAN;
        r6.A00(4);
        r5 = r6.readInt() + 8;
        r6.A00(4);
        r2 = 12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x03fb, code lost:
    
        r1 = new byte[4];
        r6.readFully(r1);
        r4 = r6.readInt();
        r2 = (r2 + 4) + 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x040e, code lost:
    
        if (java.util.Arrays.equals(p000X.C54098Qox.A0a, r1) == false) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0410, code lost:
    
        r1 = new byte[r4];
        r6.readFully(r1);
        r18.A01 = r2;
        A0T(r1, 0);
        A0E(new p000X.PdD(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0426, code lost:
    
        if ((r4 % 2) != 1) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0428, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x042c, code lost:
    
        if ((r2 + r4) == r5) goto L250;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0430, code lost:
    
        if ((r2 + r4) > r5) goto L251;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0432, code lost:
    
        r6.A00(r4);
        r2 = r2 + r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x043d, code lost:
    
        throw p000X.AnonymousClass001.A0H("Encountered WebP file with invalid chunk size");
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:?, code lost:
    
        throw p000X.AnonymousClass001.A0H("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:?, code lost:
    
        throw p000X.AnonymousClass001.A0L("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:?, code lost:
    
        throw p000X.AnonymousClass001.A0H("Encountered corrupt PNG file.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:?, code lost:
    
        throw p000X.AnonymousClass001.A0H("Encountered corrupt WebP file.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x014c, code lost:
    
        r18.A00 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x014f, code lost:
    
        if (r1 == 4) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0153, code lost:
    
        if (r1 == 9) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0157, code lost:
    
        if (r1 == 13) goto L149;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0O(InputStream inputStream) throws Throwable {
        int i;
        PdD pdD;
        long j;
        int i2 = 0;
        do {
            try {
                try {
                    HashMap[] mapArr = this.A0I;
                    mapArr[i2] = AnonymousClass001.A0w();
                    i2++;
                } catch (IOException | UnsupportedOperationException e) {
                    boolean z = A0u;
                    if (z) {
                        Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                    }
                    A08();
                }
            } finally {
                A08();
                if (A0u) {
                    A09();
                }
            }
        } while (i2 < 10);
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        int i3 = 0;
        while (true) {
            byte[] bArr2 = A0R;
            if (i3 >= 3) {
                i = 4;
                break;
            }
            if (bArr[i3] != bArr2[i3]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                int i4 = 0;
                while (true) {
                    if (i4 >= bytes.length) {
                        i = 9;
                        break;
                    }
                    if (bArr[i4] != bytes[i4]) {
                        try {
                            try {
                                PdD pdD2 = new PdD(bArr);
                                try {
                                    long j2 = pdD2.readInt();
                                    byte[] bArr3 = new byte[4];
                                    pdD2.readFully(bArr3);
                                    if (Arrays.equals(bArr3, A0P)) {
                                        if (j2 == 1) {
                                            j2 = pdD2.readLong();
                                            j = 16;
                                            if (j2 < 16) {
                                            }
                                        } else {
                                            j = 8;
                                        }
                                        if (j2 > LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT) {
                                            j2 = LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT;
                                        }
                                        long j3 = j2 - j;
                                        if (j3 >= 8) {
                                            byte[] bArr4 = new byte[4];
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            for (long j4 = 0; j4 < j3 / 4; j4++) {
                                                pdD2.readFully(bArr4);
                                                if (j4 != 1) {
                                                    if (Arrays.equals(bArr4, A0O)) {
                                                        z2 = true;
                                                    } else {
                                                        if (Arrays.equals(bArr4, A0N)) {
                                                            z3 = true;
                                                        }
                                                        if (!z2) {
                                                            continue;
                                                        }
                                                    }
                                                    if (z3) {
                                                        pdD2.close();
                                                        i = 12;
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    pdD2.close();
                                } catch (EOFException | Exception unused) {
                                    pdD2.close();
                                } catch (Throwable th) {
                                    pdD2.close();
                                    throw th;
                                }
                            } catch (Exception unused2) {
                            }
                            boolean z4 = false;
                            try {
                                pdD = new PdD(bArr);
                            } catch (Exception unused3) {
                            }
                            try {
                                try {
                                    ByteOrder byteOrderA07 = A07(pdD);
                                    this.A09 = byteOrderA07;
                                    pdD.A02 = byteOrderA07;
                                    short s = pdD.readShort();
                                    if (s == 20306 || s == 21330) {
                                        z4 = true;
                                    }
                                } catch (Exception unused4) {
                                }
                                pdD.close();
                                if (!z4) {
                                    boolean z5 = false;
                                    try {
                                        pdD = new PdD(bArr);
                                        try {
                                            ByteOrder byteOrderA072 = A07(pdD);
                                            this.A09 = byteOrderA072;
                                            pdD.A02 = byteOrderA072;
                                            if (pdD.readShort() == 85) {
                                                z5 = true;
                                            }
                                        } catch (Exception unused5) {
                                        }
                                        pdD.close();
                                    } catch (Exception unused6) {
                                    }
                                    if (!z5) {
                                        int i5 = 0;
                                        while (true) {
                                            byte[] bArr5 = A0X;
                                            if (i5 >= 8) {
                                                i = 13;
                                                break;
                                            }
                                            byte b = bArr[i5];
                                            byte b2 = bArr5[i5];
                                            i5++;
                                            if (b != b2) {
                                                int i6 = 0;
                                                while (true) {
                                                    byte[] bArr6 = A0e;
                                                    if (i6 >= 4) {
                                                        int i7 = 0;
                                                        while (true) {
                                                            byte[] bArr7 = A0f;
                                                            if (i7 >= 4) {
                                                                i = 14;
                                                                break;
                                                            } else if (bArr[i7 + 4 + 4] != bArr7[i7]) {
                                                                break;
                                                            } else {
                                                                i7++;
                                                            }
                                                        }
                                                    } else if (bArr[i6] != bArr6[i6]) {
                                                        break;
                                                    } else {
                                                        i6++;
                                                    }
                                                }
                                                i = 0;
                                            }
                                        }
                                    } else {
                                        i = 10;
                                    }
                                } else {
                                    i = 7;
                                }
                            } catch (Throwable th2) {
                                pdD.close();
                                throw th2;
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    } else {
                        i4++;
                    }
                }
            } else {
                i3++;
            }
        }
    }

    public static void A0P(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i);
            }
        }
    }

    public static void A0Q(InputStream inputStream, OutputStream outputStream, int i) throws IOException {
        byte[] bArr = new byte[Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED];
        while (i > 0) {
            int iMin = Math.min(i, Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
            int i2 = inputStream.read(bArr, 0, iMin);
            if (i2 != iMin) {
                throw AnonymousClass001.A0H("Failed to copy the given amount of bytes from the inputstream to the output stream.");
            }
            i -= i2;
            outputStream.write(bArr, 0, i2);
        }
    }

    public static void A0R(Object obj, AbstractMap abstractMap, C53685QWs[] c53685QWsArr, int i) {
        abstractMap.put(Integer.valueOf(c53685QWsArr[i].A00), obj);
    }

    private void A0S(String str) {
        int i = 0;
        do {
            this.A0I[i].remove(str);
            i++;
        } while (i < 10);
    }

    private void A0T(byte[] bArr, int i) throws IOException {
        C51406Osd c51406Osd = new C51406Osd(bArr);
        c51406Osd.A04.mark(Integer.MAX_VALUE);
        A0D(c51406Osd);
        A0J(c51406Osd, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0098 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private byte[] A0U() throws Throwable {
        FileDescriptor fileDescriptorDup;
        InputStream fileInputStream;
        InputStream inputStream = null;
        if (!this.A0C) {
            return null;
        }
        byte[] bArr = this.A0F;
        if (bArr != null) {
            return bArr;
        }
        try {
            fileInputStream = this.A06;
            if (fileInputStream != null) {
                try {
                    if (!fileInputStream.markSupported()) {
                        A0N(fileInputStream);
                        return null;
                    }
                    fileInputStream.reset();
                    fileDescriptorDup = null;
                } catch (Exception unused) {
                    fileDescriptorDup = null;
                    A0N(fileInputStream);
                    if (fileDescriptorDup == null) {
                        return null;
                    }
                    try {
                        Os.close(fileDescriptorDup);
                        return null;
                    } catch (Exception unused2) {
                        Log.e("ExifInterfaceUtils", "Error closing fd.");
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileDescriptorDup = null;
                    inputStream = fileInputStream;
                    A0N(inputStream);
                    if (fileDescriptorDup != null) {
                        try {
                            Os.close(fileDescriptorDup);
                            throw th;
                        } catch (Exception unused3) {
                            Log.e("ExifInterfaceUtils", "Error closing fd.");
                            throw th;
                        }
                    }
                    throw th;
                }
            } else {
                String str = this.A08;
                if (str != null) {
                    fileInputStream = new FileInputStream(str);
                    fileDescriptorDup = null;
                } else {
                    fileDescriptorDup = Os.dup(this.A07);
                    try {
                        Os.lseek(fileDescriptorDup, 0L, OsConstants.SEEK_SET);
                        fileInputStream = new FileInputStream(fileDescriptorDup);
                    } catch (Exception unused4) {
                        fileInputStream = null;
                        A0N(fileInputStream);
                        if (fileDescriptorDup == null) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        A0N(inputStream);
                        if (fileDescriptorDup != null) {
                        }
                        throw th;
                    }
                }
            }
        } catch (Exception unused5) {
            fileInputStream = null;
            fileDescriptorDup = null;
        } catch (Throwable th3) {
            th = th3;
            fileDescriptorDup = null;
        }
        try {
            PdD pdD = new PdD(fileInputStream, ByteOrder.BIG_ENDIAN);
            pdD.A00(this.A05 + this.A01);
            byte[] bArr2 = new byte[this.A04];
            pdD.readFully(bArr2);
            this.A0F = bArr2;
            A0N(fileInputStream);
            if (fileDescriptorDup == null) {
                return bArr2;
            }
            try {
                Os.close(fileDescriptorDup);
                return bArr2;
            } catch (Exception unused6) {
                Log.e("ExifInterfaceUtils", "Error closing fd.");
                return bArr2;
            }
        } catch (Exception unused7) {
            A0N(fileInputStream);
            if (fileDescriptorDup == null) {
            }
        } catch (Throwable th4) {
            th = th4;
            inputStream = fileInputStream;
            A0N(inputStream);
            if (fileDescriptorDup != null) {
            }
            throw th;
        }
    }

    public int A0V(String str, int i) {
        if ("ISOSpeedRatings".equals(str)) {
            str = "PhotographicSensitivity";
        }
        int i2 = 0;
        do {
            C53994QlB c53994QlBA05 = A05(str, this.A0I[i2]);
            if (c53994QlBA05 != null) {
                try {
                    i = c53994QlBA05.A03(this.A09);
                    return i;
                } catch (NumberFormatException unused) {
                    return i;
                }
            }
            i2++;
        } while (i2 < 10);
        return i;
    }

    public String A0W(String str) {
        C53994QlB c53994QlBA05;
        double d;
        StringBuilder sbA0k;
        String str2 = str;
        if ("ISOSpeedRatings".equals(str)) {
            str2 = "PhotographicSensitivity";
        }
        int i = 0;
        while (true) {
            if (i >= 10) {
                c53994QlBA05 = null;
                break;
            }
            c53994QlBA05 = A05(str2, this.A0I[i]);
            if (c53994QlBA05 != null) {
                break;
            }
            i++;
        }
        if (c53994QlBA05 != null) {
            if (!A0n.contains(str)) {
                return c53994QlBA05.A05(this.A09);
            }
            if (str.equals("GPSTimeStamp")) {
                int i2 = c53994QlBA05.A00;
                if (i2 == 5 || i2 == 10) {
                    QN7[] qn7Arr = (QN7[]) c53994QlBA05.A04(this.A09);
                    if (qn7Arr != null && qn7Arr.length == 3) {
                        QN7 qn7 = qn7Arr[0];
                        Integer numValueOf = Integer.valueOf((int) (qn7.A01 / qn7.A00));
                        QN7 qn72 = qn7Arr[1];
                        Integer numValueOf2 = Integer.valueOf((int) (qn72.A01 / qn72.A00));
                        QN7 qn73 = qn7Arr[2];
                        return String.format("%02d:%02d:%02d", C18O.A1a(numValueOf, numValueOf2, (int) (qn73.A01 / qn73.A00)));
                    }
                    sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Invalid GPS Timestamp array. array=");
                    sbA0k.append(Arrays.toString(qn7Arr));
                } else {
                    sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("GPS Timestamp format is not rational. format=");
                    sbA0k.append(i2);
                }
                Log.w("ExifInterface", sbA0k.toString());
                return null;
            }
            try {
                Object objA04 = c53994QlBA05.A04(this.A09);
                if (objA04 == null) {
                    throw AbstractC50863Ofy.A0k("NULL can't be converted to a double value");
                }
                if (objA04 instanceof String) {
                    d = Double.parseDouble((String) objA04);
                } else if (objA04 instanceof long[]) {
                    long[] jArr = (long[]) objA04;
                    if (jArr.length != 1) {
                        throw AbstractC50863Ofy.A0k("There are more than one component");
                    }
                    d = jArr[0];
                } else if (objA04 instanceof int[]) {
                    int[] iArr = (int[]) objA04;
                    if (iArr.length != 1) {
                        throw AbstractC50863Ofy.A0k("There are more than one component");
                    }
                    d = iArr[0];
                } else if (objA04 instanceof double[]) {
                    double[] dArr = (double[]) objA04;
                    if (dArr.length != 1) {
                        throw AbstractC50863Ofy.A0k("There are more than one component");
                    }
                    d = dArr[0];
                } else {
                    if (!(objA04 instanceof QN7[])) {
                        throw AbstractC50863Ofy.A0k("Couldn't find a double value");
                    }
                    QN7[] qn7Arr2 = (QN7[]) objA04;
                    if (qn7Arr2.length != 1) {
                        throw AbstractC50863Ofy.A0k("There are more than one component");
                    }
                    QN7 qn74 = qn7Arr2[0];
                    d = qn74.A01 / qn74.A00;
                }
                return Double.toString(d);
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:219:0x0478 A[Catch: all -> 0x0490, Exception -> 0x0494, TRY_ENTER, TryCatch #21 {Exception -> 0x0494, all -> 0x0490, blocks: (B:219:0x0478, B:221:0x048a, B:220:0x0485), top: B:296:0x0476 }] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0485 A[Catch: all -> 0x0490, Exception -> 0x0494, TryCatch #21 {Exception -> 0x0494, all -> 0x0490, blocks: (B:219:0x0478, B:221:0x048a, B:220:0x0485), top: B:296:0x0476 }] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x04d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0X() {
        FileOutputStream fileOutputStreamA0b;
        InputStream fileInputStream;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        InputStream fileInputStream2;
        FileOutputStream fileOutputStream3;
        InputStream fileInputStream3;
        BufferedOutputStream bufferedOutputStream;
        boolean z;
        int i;
        int i2;
        byte[] bArr;
        PdD pdD;
        PcX pcX;
        ByteArrayOutputStream byteArrayOutputStream;
        int i3 = this.A00;
        if (i3 != 4 && i3 != 13 && i3 != 14) {
            throw AnonymousClass001.A0H("ExifInterface only supports saving attributes for JPEG, PNG, and WebP formats.");
        }
        FileDescriptor fileDescriptor = this.A07;
        if (fileDescriptor == null && this.A08 == null) {
            throw AnonymousClass001.A0H("ExifInterface does not support saving attributes for the current input.");
        }
        if (this.A0C && this.A0D && !this.A0B) {
            throw AnonymousClass001.A0H("ExifInterface does not support saving attributes when the image file has non-consecutive thumbnail strips");
        }
        int i4 = this.A03;
        this.A0F = (i4 == 6 || i4 == 7) ? A0U() : null;
        InputStream inputStream = null;
        try {
            File fileCreateTempFile = File.createTempFile("temp", "tmp");
            String str = this.A08;
            if (str != null) {
                fileInputStream = new FileInputStream(str);
            } else {
                Os.lseek(fileDescriptor, 0L, OsConstants.SEEK_SET);
                fileInputStream = new FileInputStream(fileDescriptor);
            }
            try {
                fileOutputStreamA0b = AbstractC44810L6p.A0b(fileCreateTempFile);
                try {
                    A0P(fileInputStream, fileOutputStreamA0b);
                    A0N(fileInputStream);
                    A0N(fileOutputStreamA0b);
                    try {
                        try {
                            try {
                                fileInputStream3 = new FileInputStream(fileCreateTempFile);
                            } catch (Throwable th) {
                                th = th;
                                fileOutputStreamA0b = null;
                                A0N(inputStream);
                                A0N(fileOutputStreamA0b);
                                if (0 == 0) {
                                    fileCreateTempFile.delete();
                                }
                                throw th;
                            }
                        } catch (Exception e) {
                            e = e;
                            fileOutputStream = null;
                        }
                        try {
                            if (str != null) {
                                fileOutputStream2 = new FileOutputStream(str);
                            } else {
                                Os.lseek(fileDescriptor, 0L, OsConstants.SEEK_SET);
                                fileOutputStream2 = new FileOutputStream(fileDescriptor);
                            }
                            try {
                                InputStream bufferedInputStream = new BufferedInputStream(fileInputStream3);
                                try {
                                    bufferedOutputStream = new BufferedOutputStream(fileOutputStream2);
                                } catch (Exception e2) {
                                    e = e2;
                                } catch (Throwable th2) {
                                    th = th2;
                                    fileOutputStreamA0b = null;
                                    inputStream = bufferedInputStream;
                                    A0N(inputStream);
                                    A0N(fileOutputStreamA0b);
                                    if (0 == 0) {
                                    }
                                    throw th;
                                }
                                try {
                                    int i5 = this.A00;
                                    if (i5 == 4) {
                                        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
                                        pdD = new PdD(bufferedInputStream, byteOrder);
                                        pcX = new PcX(bufferedOutputStream, byteOrder);
                                        if (pdD.readByte() != -1) {
                                            throw AnonymousClass001.A0H("Invalid marker");
                                        }
                                        OutputStream outputStream = pcX.A01;
                                        outputStream.write(-1);
                                        if (pdD.readByte() != -40) {
                                            throw AnonymousClass001.A0H("Invalid marker");
                                        }
                                        outputStream.write(-40);
                                        Object objRemove = (A0W("Xmp") == null || !this.A0E) ? null : this.A0I[0].remove("Xmp");
                                        outputStream.write(-1);
                                        outputStream.write(-31);
                                        A0G(pcX);
                                        if (objRemove != null) {
                                            this.A0I[0].put("Xmp", objRemove);
                                        }
                                        byte[] bArr2 = new byte[4096];
                                        while (pdD.readByte() == -1) {
                                            byte b = pdD.readByte();
                                            if (b == -39 || b == -38) {
                                                outputStream.write(-1);
                                                outputStream.write(b);
                                            } else if (b != -31) {
                                                outputStream.write(-1);
                                                outputStream.write(b);
                                                int unsignedShort = pdD.readUnsignedShort();
                                                pcX.A01(unsignedShort);
                                                int i6 = unsignedShort - 2;
                                                if (i6 < 0) {
                                                    throw AnonymousClass001.A0H("Invalid length");
                                                }
                                                while (i6 > 0) {
                                                    int i7 = pdD.read(bArr2, 0, Math.min(i6, 4096));
                                                    if (i7 >= 0) {
                                                        pcX.write(bArr2, 0, i7);
                                                        i6 -= i7;
                                                    }
                                                }
                                            } else {
                                                int unsignedShort2 = pdD.readUnsignedShort() - 2;
                                                if (unsignedShort2 < 0) {
                                                    throw AnonymousClass001.A0H("Invalid length");
                                                }
                                                byte[] bArr3 = new byte[6];
                                                if (unsignedShort2 >= 6) {
                                                    pdD.readFully(bArr3);
                                                    if (Arrays.equals(bArr3, A0Q)) {
                                                        pdD.A00(unsignedShort2 - 6);
                                                    }
                                                }
                                                outputStream.write(-1);
                                                outputStream.write(-31);
                                                pcX.A01(unsignedShort2 + 2);
                                                if (unsignedShort2 >= 6) {
                                                    unsignedShort2 -= 6;
                                                    pcX.write(bArr3);
                                                }
                                                while (unsignedShort2 > 0) {
                                                    int i8 = pdD.read(bArr2, 0, Math.min(unsignedShort2, 4096));
                                                    if (i8 >= 0) {
                                                        pcX.write(bArr2, 0, i8);
                                                        unsignedShort2 -= i8;
                                                    }
                                                }
                                            }
                                        }
                                        throw AnonymousClass001.A0H("Invalid marker");
                                    }
                                    if (i5 != 13) {
                                        if (i5 == 14) {
                                            ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
                                            PdD pdD2 = new PdD(bufferedInputStream, byteOrder2);
                                            PcX pcX2 = new PcX(bufferedOutputStream, byteOrder2);
                                            A0Q(pdD2, pcX2, 4);
                                            byte[] bArr4 = A0f;
                                            pdD2.A00(8);
                                            ByteArrayOutputStream byteArrayOutputStream2 = null;
                                            try {
                                                try {
                                                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                                                    try {
                                                        PcX pcX3 = new PcX(byteArrayOutputStream3, byteOrder2);
                                                        int i9 = this.A01;
                                                        if (i9 != 0) {
                                                            A0Q(pdD2, pcX3, ((i9 - 12) - 4) - 4);
                                                            pdD2.A00(4);
                                                            int i10 = pdD2.readInt();
                                                            if (i10 % 2 != 0) {
                                                                i10++;
                                                            }
                                                            pdD2.A00(i10);
                                                        } else {
                                                            byte[] bArr5 = new byte[4];
                                                            pdD2.readFully(bArr5);
                                                            byte[] bArr6 = A0d;
                                                            if (Arrays.equals(bArr5, bArr6)) {
                                                                int i11 = pdD2.readInt();
                                                                int i12 = i11;
                                                                if (i11 % 2 == 1) {
                                                                    i12 = i11 + 1;
                                                                }
                                                                byte[] bArr7 = new byte[i12];
                                                                pdD2.readFully(bArr7);
                                                                byte b2 = (byte) (bArr7[0] | 8);
                                                                bArr7[0] = b2;
                                                                i = ((b2 >> 1) & 1) == 1 ? 1 : 0;
                                                                pcX3.write(bArr6);
                                                                pcX3.A00(i11);
                                                                pcX3.write(bArr7);
                                                                if (i == 0) {
                                                                    byte[] bArr8 = A0b;
                                                                    byte[] bArr9 = A0c;
                                                                    while (true) {
                                                                        byte[] bArr10 = new byte[4];
                                                                        pdD2.readFully(bArr10);
                                                                        int i13 = pdD2.readInt();
                                                                        pcX3.write(bArr10);
                                                                        pcX3.A00(i13);
                                                                        if (i13 % 2 == 1) {
                                                                            i13++;
                                                                        }
                                                                        A0Q(pdD2, pcX3, i13);
                                                                        if (Arrays.equals(bArr10, bArr8) || (bArr9 != null && Arrays.equals(bArr10, bArr9))) {
                                                                            break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    byte[] bArr11 = A0Y;
                                                                    do {
                                                                        bArr = new byte[4];
                                                                        pdD2.readFully(bArr);
                                                                        int i14 = pdD2.readInt();
                                                                        pcX3.write(bArr);
                                                                        pcX3.A00(i14);
                                                                        if (i14 % 2 == 1) {
                                                                            i14++;
                                                                        }
                                                                        A0Q(pdD2, pcX3, i14);
                                                                    } while (!Arrays.equals(bArr, bArr11));
                                                                    while (true) {
                                                                        byte[] bArr12 = new byte[4];
                                                                        try {
                                                                            pdD2.readFully(bArr12);
                                                                            if (!Arrays.equals(bArr12, A0Z)) {
                                                                                break;
                                                                            }
                                                                            int i15 = pdD2.readInt();
                                                                            pcX3.write(bArr12);
                                                                            pcX3.A00(i15);
                                                                            if (i15 % 2 == 1) {
                                                                                i15++;
                                                                            }
                                                                            A0Q(pdD2, pcX3, i15);
                                                                        } catch (EOFException unused) {
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                byte[] bArr13 = A0b;
                                                                if (Arrays.equals(bArr5, bArr13) || Arrays.equals(bArr5, A0c)) {
                                                                    int i16 = pdD2.readInt();
                                                                    int i17 = i16;
                                                                    if (i16 % 2 == 1) {
                                                                        i17 = i16 + 1;
                                                                    }
                                                                    byte[] bArr14 = new byte[3];
                                                                    if (Arrays.equals(bArr5, bArr13)) {
                                                                        pdD2.readFully(bArr14);
                                                                        byte[] bArr15 = new byte[3];
                                                                        pdD2.readFully(bArr15);
                                                                        if (!Arrays.equals(A0g, bArr15)) {
                                                                            throw AnonymousClass001.A0H("Error checking VP8 signature");
                                                                        }
                                                                        i = pdD2.readInt();
                                                                        i = (i << 18) >> 18;
                                                                        i2 = (i << 2) >> 18;
                                                                        i17 -= 10;
                                                                        z = false;
                                                                    } else if (!Arrays.equals(bArr5, A0c)) {
                                                                        z = false;
                                                                        i = 0;
                                                                        i2 = 0;
                                                                    } else {
                                                                        if (pdD2.readByte() != 47) {
                                                                            throw AnonymousClass001.A0H("Error checking VP8L signature");
                                                                        }
                                                                        i = pdD2.readInt();
                                                                        i = (i & DataXConnectionTransportProvider.MAX_BYTES_PER_DATAX_BUFFER) + 1;
                                                                        i2 = ((268419072 & i) >>> 14) + 1;
                                                                        z = (268435456 & i) != 0;
                                                                        i17 -= 5;
                                                                    }
                                                                    pcX3.write(bArr6);
                                                                    pcX3.A00(10);
                                                                    byte[] bArr16 = new byte[10];
                                                                    if (z) {
                                                                        bArr16[0] = (byte) (bArr16[0] | 16);
                                                                    }
                                                                    bArr16[0] = (byte) (bArr16[0] | 8);
                                                                    int i18 = i - 1;
                                                                    int i19 = i2 - 1;
                                                                    bArr16[4] = (byte) i18;
                                                                    bArr16[5] = (byte) (i18 >> 8);
                                                                    bArr16[6] = (byte) (i18 >> 16);
                                                                    bArr16[7] = (byte) i19;
                                                                    bArr16[8] = (byte) (i19 >> 8);
                                                                    bArr16[9] = (byte) (i19 >> 16);
                                                                    pcX3.write(bArr16);
                                                                    pcX3.write(bArr5);
                                                                    pcX3.A00(i16);
                                                                    if (Arrays.equals(bArr5, bArr13)) {
                                                                        pcX3.write(bArr14);
                                                                        pcX3.write(A0g);
                                                                    } else {
                                                                        if (Arrays.equals(bArr5, A0c)) {
                                                                            pcX3.write(47);
                                                                        }
                                                                        A0Q(pdD2, pcX3, i17);
                                                                    }
                                                                    pcX3.A00(i);
                                                                    A0Q(pdD2, pcX3, i17);
                                                                }
                                                                A0P(pdD2, pcX3);
                                                                pcX2.A00(byteArrayOutputStream3.size() + 4);
                                                                pcX2.write(bArr4);
                                                                byteArrayOutputStream3.writeTo(pcX2);
                                                                A0N(byteArrayOutputStream3);
                                                            }
                                                        }
                                                        A0G(pcX3);
                                                        A0P(pdD2, pcX3);
                                                        pcX2.A00(byteArrayOutputStream3.size() + 4);
                                                        pcX2.write(bArr4);
                                                        byteArrayOutputStream3.writeTo(pcX2);
                                                        A0N(byteArrayOutputStream3);
                                                    } catch (Exception e3) {
                                                        e = e3;
                                                        byteArrayOutputStream2 = byteArrayOutputStream3;
                                                        throw new IOException("Failed to save WebP file", e);
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        byteArrayOutputStream2 = byteArrayOutputStream3;
                                                        A0N(byteArrayOutputStream2);
                                                        throw th;
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                }
                                            } catch (Exception e4) {
                                                e = e4;
                                            }
                                        }
                                        A0N(bufferedInputStream);
                                        A0N(bufferedOutputStream);
                                        fileCreateTempFile.delete();
                                        this.A0F = null;
                                    }
                                    ByteOrder byteOrder3 = ByteOrder.BIG_ENDIAN;
                                    pdD = new PdD(bufferedInputStream, byteOrder3);
                                    pcX = new PcX(bufferedOutputStream, byteOrder3);
                                    A0Q(pdD, pcX, 8);
                                    int i20 = this.A01;
                                    if (i20 == 0) {
                                        int i21 = pdD.readInt();
                                        pcX.A00(i21);
                                        A0Q(pdD, pcX, i21 + 4 + 4);
                                    } else {
                                        A0Q(pdD, pcX, ((i20 - 8) - 4) - 4);
                                        pdD.A00(pdD.readInt() + 4 + 4);
                                    }
                                    ByteArrayOutputStream byteArrayOutputStream4 = null;
                                    try {
                                        byteArrayOutputStream = new ByteArrayOutputStream();
                                    } catch (Throwable th5) {
                                        th = th5;
                                    }
                                    try {
                                        PcX pcX4 = new PcX(byteArrayOutputStream, byteOrder3);
                                        A0G(pcX4);
                                        byte[] byteArray = ((ByteArrayOutputStream) pcX4.A01).toByteArray();
                                        pcX.write(byteArray);
                                        CRC32 crc32 = new CRC32();
                                        crc32.update(byteArray, 4, byteArray.length - 4);
                                        pcX.A00((int) crc32.getValue());
                                        A0N(byteArrayOutputStream);
                                    } catch (Throwable th6) {
                                        th = th6;
                                        byteArrayOutputStream4 = byteArrayOutputStream;
                                        A0N(byteArrayOutputStream4);
                                        throw th;
                                    }
                                    A0P(pdD, pcX);
                                    A0N(bufferedInputStream);
                                    A0N(bufferedOutputStream);
                                    fileCreateTempFile.delete();
                                    this.A0F = null;
                                } catch (Exception e5) {
                                    e = e5;
                                    inputStream = fileInputStream3;
                                    try {
                                        fileInputStream2 = new FileInputStream(fileCreateTempFile);
                                        try {
                                            if (str != null) {
                                            }
                                            fileOutputStream2 = fileOutputStream3;
                                            A0P(fileInputStream2, fileOutputStream3);
                                            A0N(fileInputStream2);
                                            A0N(fileOutputStream3);
                                            throw new IOException("Failed to save new file", e);
                                        } catch (Exception e6) {
                                            e = e6;
                                            try {
                                                throw new IOException(AbstractC10760Rg.A0Z("Failed to save new file. Original file is stored in ", fileCreateTempFile.getAbsolutePath()), e);
                                            } catch (Throwable th7) {
                                                th = th7;
                                                inputStream = fileInputStream2;
                                                A0N(inputStream);
                                                A0N(fileOutputStream2);
                                            }
                                        } catch (Throwable th8) {
                                            th = th8;
                                            inputStream = fileInputStream2;
                                            A0N(inputStream);
                                            A0N(fileOutputStream2);
                                        }
                                    } catch (Exception e7) {
                                        e = e7;
                                        fileInputStream2 = inputStream;
                                    } catch (Throwable th9) {
                                        th = th9;
                                    }
                                }
                            } catch (Exception e8) {
                                e = e8;
                                inputStream = fileInputStream3;
                            }
                        } catch (Exception e9) {
                            e = e9;
                            fileOutputStream = null;
                            inputStream = fileInputStream3;
                            fileOutputStream2 = fileOutputStream;
                            fileInputStream2 = new FileInputStream(fileCreateTempFile);
                            if (str != null) {
                                Os.lseek(fileDescriptor, 0L, OsConstants.SEEK_SET);
                                fileOutputStream3 = new FileOutputStream(fileDescriptor);
                            } else {
                                fileOutputStream3 = new FileOutputStream(str);
                            }
                            fileOutputStream2 = fileOutputStream3;
                            A0P(fileInputStream2, fileOutputStream3);
                            A0N(fileInputStream2);
                            A0N(fileOutputStream3);
                            throw new IOException("Failed to save new file", e);
                        }
                    } catch (Throwable th10) {
                        th = th10;
                    }
                } catch (Exception e10) {
                    e = e10;
                    inputStream = fileInputStream;
                    try {
                        throw new IOException("Failed to copy original file to temp file", e);
                    } catch (Throwable th11) {
                        th = th11;
                        A0N(inputStream);
                        A0N(fileOutputStreamA0b);
                        throw th;
                    }
                } catch (Throwable th12) {
                    th = th12;
                    inputStream = fileInputStream;
                    A0N(inputStream);
                    A0N(fileOutputStreamA0b);
                    throw th;
                }
            } catch (Exception e11) {
                e = e11;
                fileOutputStreamA0b = null;
            } catch (Throwable th13) {
                th = th13;
                fileOutputStreamA0b = null;
            }
        } catch (Exception e12) {
            e = e12;
            fileOutputStreamA0b = null;
        } catch (Throwable th14) {
            th = th14;
            fileOutputStreamA0b = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0042, code lost:
    
        if (r2 == false) goto L13;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:53:0x011e. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0055 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0096 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0Y(String str, String str2) {
        StringBuilder sbA0k;
        int i;
        C53685QWs c53685QWs;
        HashMap map;
        C53994QlB c53994QlB;
        int length;
        int i2;
        ByteBuffer byteBufferWrap;
        int iA06;
        String str3 = str;
        String strReplaceAll = str2;
        if (("DateTime".equals(str3) || "DateTimeOriginal".equals(str3) || "DateTimeDigitized".equals(str3)) && str2 != null) {
            boolean zFind = A0q.matcher(strReplaceAll).find();
            boolean zFind2 = A0r.matcher(strReplaceAll).find();
            if (strReplaceAll.length() == 19) {
                if (zFind) {
                    if (zFind2) {
                    }
                    if ("ISOSpeedRatings".equals(str3)) {
                        str3 = "PhotographicSensitivity";
                    }
                    if (strReplaceAll != null && A0n.contains(str3)) {
                        if (str3.equals("GPSTimeStamp")) {
                            try {
                                strReplaceAll = new QN7((long) (Double.parseDouble(strReplaceAll) * 10000.0d), 10000L).toString();
                            } catch (NumberFormatException unused) {
                                Log.w("ExifInterface", AbstractC10760Rg.A0x("Invalid value for ", str3, " : ", strReplaceAll));
                                return;
                            }
                        } else {
                            Matcher matcher = A0s.matcher(strReplaceAll);
                            if (matcher.find()) {
                                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                sbA0k2.append(AbstractC50864Ofz.A0H(matcher, 1));
                                sbA0k2.append("/1,");
                                sbA0k2.append(AbstractC50864Ofz.A0H(matcher, 2));
                                sbA0k2.append("/1,");
                                sbA0k2.append(AbstractC50864Ofz.A0H(matcher, 3));
                                strReplaceAll = AnonymousClass001.A0e("/1", sbA0k2);
                            } else {
                                sbA0k = AnonymousClass001.A0k();
                                AnonymousClass001.A1F("Invalid value for ", str3, " : ", sbA0k);
                                sbA0k.append(strReplaceAll);
                            }
                        }
                    }
                    i = 0;
                    while (true) {
                        c53685QWs = (C53685QWs) A17[i].get(str3);
                        if (c53685QWs != null) {
                            if (strReplaceAll == null) {
                                this.A0I[i].remove(str3);
                            } else {
                                Pair pairA02 = A02(strReplaceAll);
                                int i3 = c53685QWs.A01;
                                int iA07 = AbstractC50864Ofz.A07(pairA02);
                                if (i3 == iA07 || i3 == (iA06 = AbstractC50864Ofz.A06(pairA02)) || ((i3 = c53685QWs.A02) != -1 && (i3 == iA07 || i3 == iA06))) {
                                    switch (i3) {
                                        case 1:
                                            map = this.A0I[i];
                                            if (strReplaceAll.length() != 1 || strReplaceAll.charAt(0) < '0' || strReplaceAll.charAt(0) > '1') {
                                                byte[] bytes = strReplaceAll.getBytes(A0L);
                                                c53994QlB = new C53994QlB(bytes, 1, bytes.length);
                                            } else {
                                                c53994QlB = new C53994QlB(new byte[]{(byte) (strReplaceAll.charAt(0) - '0')}, 1, 1);
                                            }
                                            map.put(str3, c53994QlB);
                                            break;
                                        case 2:
                                        case 7:
                                            map = this.A0I[i];
                                            byte[] bytes2 = AbstractC10760Rg.A0M(strReplaceAll, (char) 0).getBytes(A0L);
                                            c53994QlB = new C53994QlB(bytes2, 2, bytes2.length);
                                            map.put(str3, c53994QlB);
                                            break;
                                        case 3:
                                            String[] strArrSplit = strReplaceAll.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, -1);
                                            int length2 = strArrSplit.length;
                                            int[] iArr = new int[length2];
                                            for (int i4 = 0; i4 < length2; i4++) {
                                                iArr[i4] = AbstractC93734aB.A01(i4, strArrSplit);
                                            }
                                            map = this.A0I[i];
                                            c53994QlB = C53994QlB.A00(this.A09, iArr);
                                            map.put(str3, c53994QlB);
                                            break;
                                        case 4:
                                            String[] strArrSplit2 = strReplaceAll.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, -1);
                                            int length3 = strArrSplit2.length;
                                            long[] jArr = new long[length3];
                                            for (int i5 = 0; i5 < length3; i5++) {
                                                jArr[i5] = C18N.A0C(strArrSplit2, i5);
                                            }
                                            map = this.A0I[i];
                                            c53994QlB = C53994QlB.A01(this.A09, jArr);
                                            map.put(str3, c53994QlB);
                                            break;
                                        case 5:
                                            String[] strArrSplit3 = strReplaceAll.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, -1);
                                            int length4 = strArrSplit3.length;
                                            QN7[] qn7Arr = new QN7[length4];
                                            for (int i6 = 0; i6 < length4; i6++) {
                                                String[] strArrSplit4 = strArrSplit3[i6].split("/", -1);
                                                qn7Arr[i6] = new QN7((long) Double.parseDouble(strArrSplit4[0]), (long) Double.parseDouble(strArrSplit4[1]));
                                            }
                                            map = this.A0I[i];
                                            c53994QlB = C53994QlB.A02(this.A09, qn7Arr);
                                            map.put(str3, c53994QlB);
                                            break;
                                        case 9:
                                            String[] strArrSplit5 = strReplaceAll.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, -1);
                                            length = strArrSplit5.length;
                                            int[] iArr2 = new int[length];
                                            for (int i7 = 0; i7 < length; i7++) {
                                                iArr2[i7] = AbstractC93734aB.A01(i7, strArrSplit5);
                                            }
                                            map = this.A0I[i];
                                            ByteOrder byteOrder = this.A09;
                                            i2 = 9;
                                            byteBufferWrap = ByteBuffer.wrap(new byte[A0j[9] * length]);
                                            byteBufferWrap.order(byteOrder);
                                            for (int i8 = 0; i8 < length; i8++) {
                                                byteBufferWrap.putInt(iArr2[i8]);
                                            }
                                            c53994QlB = new C53994QlB(byteBufferWrap.array(), i2, length);
                                            map.put(str3, c53994QlB);
                                            break;
                                        case 10:
                                            String[] strArrSplit6 = strReplaceAll.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, -1);
                                            length = strArrSplit6.length;
                                            QN7[] qn7Arr2 = new QN7[length];
                                            for (int i9 = 0; i9 < length; i9++) {
                                                String[] strArrSplit7 = strArrSplit6[i9].split("/", -1);
                                                qn7Arr2[i9] = new QN7((long) Double.parseDouble(strArrSplit7[0]), (long) Double.parseDouble(strArrSplit7[1]));
                                            }
                                            map = this.A0I[i];
                                            ByteOrder byteOrder2 = this.A09;
                                            i2 = 10;
                                            byteBufferWrap = ByteBuffer.wrap(new byte[A0j[10] * length]);
                                            byteBufferWrap.order(byteOrder2);
                                            for (int i10 = 0; i10 < length; i10++) {
                                                QN7 qn7 = qn7Arr2[i10];
                                                byteBufferWrap.putInt((int) qn7.A01);
                                                byteBufferWrap.putInt((int) qn7.A00);
                                            }
                                            c53994QlB = new C53994QlB(byteBufferWrap.array(), i2, length);
                                            map.put(str3, c53994QlB);
                                            break;
                                    }
                                } else if (i3 == 1 || i3 == 7 || i3 == 2) {
                                    i3 = i3;
                                    switch (i3) {
                                    }
                                }
                            }
                        }
                        do {
                            i++;
                            if (i >= 10) {
                                return;
                            } else {
                                if (i == 4) {
                                }
                            }
                        } while (!this.A0C);
                    }
                }
                strReplaceAll = strReplaceAll.replaceAll("-", ":");
                if ("ISOSpeedRatings".equals(str3)) {
                }
                if (strReplaceAll != null) {
                    if (str3.equals("GPSTimeStamp")) {
                    }
                }
                i = 0;
                while (true) {
                    c53685QWs = (C53685QWs) A17[i].get(str3);
                    if (c53685QWs != null) {
                    }
                    do {
                        i++;
                        if (i >= 10) {
                        }
                    } while (!this.A0C);
                }
            }
            sbA0k = AnonymousClass001.A0k();
            AnonymousClass001.A1F("Invalid value for ", str3, " : ", sbA0k);
            sbA0k.append(strReplaceAll);
        } else {
            if ("ISOSpeedRatings".equals(str3)) {
            }
            if (strReplaceAll != null) {
            }
            i = 0;
            while (true) {
                c53685QWs = (C53685QWs) A17[i].get(str3);
                if (c53685QWs != null) {
                }
                do {
                    i++;
                    if (i >= 10) {
                    }
                } while (!this.A0C);
            }
        }
        Log.w("ExifInterface", sbA0k.toString());
    }

    public double[] A0Z() {
        String strA0W = A0W("GPSLatitude");
        String strA0W2 = A0W("GPSLatitudeRef");
        String strA0W3 = A0W("GPSLongitude");
        String strA0W4 = A0W("GPSLongitudeRef");
        if (strA0W == null || strA0W2 == null || strA0W3 == null || strA0W4 == null) {
            return null;
        }
        try {
            return new double[]{A00(strA0W, strA0W2), A00(strA0W3, strA0W4)};
        } catch (IllegalArgumentException unused) {
            Log.w("ExifInterface", AbstractC10760Rg.A0Z("Latitude/longitude values are not parsable. ", String.format("latValue=%s, latRef=%s, lngValue=%s, lngRef=%s", strA0W, strA0W2, strA0W3, strA0W4)));
            return null;
        }
    }

    public C54098Qox(String str) throws Throwable {
        this.A0I = new HashMap[10];
        this.A0A = new HashSet(10);
        this.A09 = ByteOrder.BIG_ENDIAN;
        if (str != null) {
            FileInputStream fileInputStream = null;
            this.A06 = null;
            this.A08 = str;
            try {
                FileInputStream fileInputStream2 = new FileInputStream(str);
                try {
                    try {
                        Os.lseek(fileInputStream2.getFD(), 0L, OsConstants.SEEK_CUR);
                        this.A07 = fileInputStream2.getFD();
                    } catch (Exception unused) {
                        this.A07 = null;
                    }
                    A0O(fileInputStream2);
                    A0N(fileInputStream2);
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStream2;
                    A0N(fileInputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            throw AnonymousClass001.A0R("filename cannot be null");
        }
    }
}
