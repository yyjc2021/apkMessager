package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.opengl.GLES20;
import android.os.Parcel;
import android.widget.ImageView;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.util.Util;
import com.facebook.inspiration.model.InspirationEffectWithSource;
import com.facebook.inspiration.model.movableoverlay.InspirationOverlayParamsHolder;
import com.facebook.inspiration.model.movableoverlay.InspirationStickerParams;
import com.facebook.ipc.inspiration.model.zoomcrop.InspirationZoomCropParams;
import com.facebook.ipc.media.MediaItem;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.maps.FbMapViewDelegate;
import com.facebook.maps.delegate.common.interfaces.MapOptions;
import com.facebook.msys.mci.Execution;
import com.facebook.musicpicker.models.MusicLyricsLineModel;
import com.facebook.photos.creativeediting.model.MusicTrackParams;
import com.facebook.photos.creativeediting.model.VideoTrimParams;
import com.facebook.photos.creativeediting.model.rect.PersistableRect;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.wearable.common.comms.hera.shared.logging.CallLogger;
import com.facebook.wearable.common.comms.rtc.hera.video.core.YuvHelper;
import com.facebook.wearable.mediastream.layouts.StatusIndicator;
import com.fasterxml.jackson.databind.deser.BeanDeserializerBase;
import com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularContiguousSet;
import com.mapbox.mapboxsdk.camera.CameraPosition;
import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.location.AnimatorListenerHolder;
import com.mapbox.mapboxsdk.location.MapboxAnimator;
import com.mapbox.mapboxsdk.maps.Projection;
import com.mapbox.mapboxsdk.style.expressions.Expression;
import com.mapbox.mapboxsdk.style.layers.Layer;
import com.mapbox.mapboxsdk.style.layers.LayoutPropertyValue;
import com.mapbox.mapboxsdk.style.layers.PaintPropertyValue;
import com.mapbox.mapboxsdk.style.layers.PropertyValue;
import com.mapbox.mapboxsdk.utils.ColorUtils;
import java.lang.reflect.Executable;
import java.lang.reflect.Modifier;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.zip.Inflater;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.Og1 */
/* loaded from: classes10.dex */
public abstract class AbstractC50866Og1 {
    public static char A00(String str, StringBuilder sb, int i) {
        char cCharAt = str.charAt(i);
        if (Character.isUpperCase(cCharAt)) {
            sb.append("_");
        }
        return cCharAt;
    }

    public static double A01(double d) {
        return (d * 3.141592653589793d) / 180.0d;
    }

    public static float A02(int i, int i2) {
        return Math.max(i, i2) / Math.min(i, i2);
    }

    public static float A03(Matcher matcher, int i) {
        String strGroup = matcher.group(i);
        AbstractC116205dI.A01(strGroup);
        return Float.parseFloat(strGroup);
    }

    public static int A04(int i) {
        return i != 0 ? 85 : 0;
    }

    public static int A05(int i) {
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, i);
        return 3553;
    }

    public static int A06(int i, float f) {
        if (i != 0) {
            return Float.floatToIntBits(f);
        }
        return 0;
    }

    public static int A07(C6OJ c6oj) {
        c6oj.A0X(8);
        return (c6oj.A06() >> 24) & 255;
    }

    public static int A08(PropertyValue propertyValue) {
        return ColorUtils.rgbaToColor((String) propertyValue.getValue());
    }

    public static int A09(Object obj, String str, int i, int i2) {
        return !str.equals(obj) ? i : i2;
    }

    public static int A0A(Object obj, Map map) {
        return ((Number) map.get(obj)).intValue();
    }

    public static int A0B(String str, JSONObject jSONObject) throws JSONException {
        String string = jSONObject.getString(str);
        C24750yX.A0C(string);
        return Integer.parseInt(string);
    }

    public static int A0C(StringBuilder sb, char[] cArr, int i, int i2) {
        sb.append(cArr, 0, i);
        return i2 - i;
    }

    public static int A0D(List list, int i) {
        return ((MusicLyricsLineModel) list.get(i)).A01;
    }

    public static int A0E(Matcher matcher, int i) {
        String strGroup = matcher.group(i);
        AbstractC116205dI.A01(strGroup);
        return Integer.parseInt(strGroup);
    }

    public static long A0F(int i) {
        return Math.min((i - 1) * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, 5000);
    }

    public static long A0G(long j, long j2) {
        return Math.max(0L, Math.min(j, j2));
    }

    public static long A0H(C6OJ c6oj, int i) {
        return i == 0 ? c6oj.A0L() : c6oj.A0M();
    }

    public static long A0I(C6OJ c6oj, long j) {
        return Util.A0F(RoundingMode.DOWN, c6oj.A0L(), 1000L, j);
    }

    public static long A0J(String str, JSONObject jSONObject) throws JSONException {
        String string = jSONObject.getString(str);
        C24750yX.A0C(string);
        return Long.parseLong(string);
    }

    public static C133136No A0K(String str, int i) {
        C133136No c133136No = new C133136No();
        c133136No.A0W = Integer.toString(i);
        c133136No.A02(str);
        return c133136No;
    }

    public static C133336Oj A0L(C6OJ c6oj) {
        C133336Oj c133336Oj = new C133336Oj();
        c133336Oj.A09(c6oj);
        return c133336Oj;
    }

    public static InspirationEffectWithSource A0M(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        return (InspirationEffectWithSource) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationEffectWithSource.class);
    }

    public static PhT A0N(Parcel parcel) {
        return PhT.values()[parcel.readInt()];
    }

    public static PhT A0O(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        return (PhT) AbstractC39481nm.A03(abstractC78133k5, c4mv, PhT.class);
    }

    public static InspirationStickerParams A0P(Iterator it) {
        return ((InspirationOverlayParamsHolder) it.next()).A00;
    }

    public static QP1 A0Q() {
        return (QP1) C272118f.A01(148335);
    }

    public static InspirationZoomCropParams A0R(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        return (InspirationZoomCropParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationZoomCropParams.class);
    }

    public static MediaItem A0S(QlH qlH) {
        return new MediaItem(new MediaData(qlH));
    }

    public static MediaData A0T(Parcel parcel) {
        return (MediaData) MediaData.CREATOR.createFromParcel(parcel);
    }

    public static MediaData A0U(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        return (MediaData) AbstractC39481nm.A03(abstractC78133k5, c4mv, MediaData.class);
    }

    public static C37736Hvn A0V(FbMapViewDelegate fbMapViewDelegate, MapOptions mapOptions) {
        fbMapViewDelegate.A01 = mapOptions;
        return (C37736Hvn) C28231Dh.A01(fbMapViewDelegate.getContext(), 115413);
    }

    public static PersistableRect A0W() {
        return new PersistableRect(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public static PersistableRect A0X(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        return (PersistableRect) AbstractC39481nm.A03(abstractC78133k5, c4mv, PersistableRect.class);
    }

    public static CallLogger A0Y() {
        return (CallLogger) CallLogger.instance$delegate.getValue();
    }

    public static ImmutableMap A0Z(AbstractC78133k5 abstractC78133k5, C4MV c4mv, AbstractC38111ku abstractC38111ku, Class cls) {
        return (ImmutableMap) AbstractC39481nm.A02(abstractC78133k5, c4mv, C83603uR.A03(abstractC38111ku, C38151ky.A03(cls)));
    }

    public static C4GG A0a(Set set) {
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) set);
        set.clear();
        return immutableListCopyOf.iterator();
    }

    public static InterfaceC55998Ru0 A0b(Object obj) {
        return QYV.A02.A00(obj.getClass());
    }

    public static LatLng A0c(Projection projection, float f, float f2) {
        return projection.nativeMapView.latLngForPixel(new PointF(f, f2));
    }

    public static PaintPropertyValue A0d(String str, int i) {
        return new PaintPropertyValue(str, ColorUtils.colorToRgbaString(i));
    }

    public static ArrayIndexOutOfBoundsException A0e(int i) {
        return new ArrayIndexOutOfBoundsException(AbstractC10760Rg.A0V("Index < 0: ", i));
    }

    public static ArrayIndexOutOfBoundsException A0f(int i, int i2) {
        return new ArrayIndexOutOfBoundsException(AbstractC10760Rg.A0C(i, i2, "Index > length: ", ", "));
    }

    public static ArrayIndexOutOfBoundsException A0g(String str, Object[] objArr) {
        return new ArrayIndexOutOfBoundsException(String.format(str, objArr));
    }

    public static Boolean A0h(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        return (Boolean) AbstractC39481nm.A03(abstractC78133k5, c4mv, Boolean.class);
    }

    public static Comparable A0i(RegularContiguousSet regularContiguousSet) {
        Comparable comparableA02 = regularContiguousSet.range.upperBound.A02();
        comparableA02.getClass();
        return comparableA02;
    }

    public static Double A0j(Parcel parcel) {
        return Double.valueOf(parcel.readDouble());
    }

    public static Float A0k(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        return (Float) AbstractC39481nm.A03(abstractC78133k5, c4mv, Float.class);
    }

    public static Integer A0l(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        return (Integer) AbstractC39481nm.A03(abstractC78133k5, c4mv, Integer.class);
    }

    public static Integer A0m(Object obj) {
        C24750yX.A0G(obj, 0);
        return C0RG.A01;
    }

    public static Object A0n(QH1 qh1, Object obj) {
        C24750yX.A0G(obj, 0);
        return qh1.A00.get(obj);
    }

    public static String A0o(Context context, String str) {
        String packageName = context.getPackageName();
        C24750yX.A0C(packageName);
        return AbstractC18140lj.A0Y(str, "${applicationId}", packageName);
    }

    public static StringBuilder A0p(Object obj) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj.getClass().getSimpleName());
        return sb;
    }

    public static StringBuilder A0q(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(str);
        return sb;
    }

    public static ByteBuffer A0r(ByteBuffer byteBuffer, int i, int i2) {
        byteBuffer.limit(i);
        byteBuffer.position(i2);
        return byteBuffer.slice();
    }

    public static C03R A0s(Object obj, float f) {
        return new C03R(obj, Float.valueOf(f));
    }

    public static RZ5 A0t(Object obj) {
        RZ5 rz5 = (RZ5) obj;
        C24750yX.A0G(rz5, 0);
        return rz5;
    }

    public static void A0u() {
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(770, 771);
    }

    public static void A0v(int i, int i2, Object obj) {
        if (i2 < i - 1) {
            System.arraycopy(obj, i2 + 1, obj, i2, (i - i2) - 1);
        }
    }

    public static void A0w(long j, byte[] bArr, int i, int i2) {
        bArr[i2] = (byte) (((int) (j >> i)) & 255);
    }

    public static void A0x(Canvas canvas, Paint paint, int i, int i2, int i3) {
        canvas.drawRect(i, i2, i + i3, i2 + 1, paint);
    }

    public static void A0y(Parcel parcel, InspirationZoomCropParams inspirationZoomCropParams, int i) {
        if (inspirationZoomCropParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationZoomCropParams.writeToParcel(parcel, i);
        }
    }

    public static void A0z(Parcel parcel, MediaData mediaData, int i) {
        if (mediaData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mediaData.writeToParcel(parcel, i);
        }
    }

    public static void A10(Parcel parcel, MusicTrackParams musicTrackParams, int i) {
        if (musicTrackParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            musicTrackParams.writeToParcel(parcel, i);
        }
    }

    public static void A11(Parcel parcel, VideoTrimParams videoTrimParams, int i) {
        if (videoTrimParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            videoTrimParams.writeToParcel(parcel, i);
        }
    }

    public static void A12(Parcel parcel, PersistableRect persistableRect, int i) {
        if (persistableRect == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            persistableRect.writeToParcel(parcel, i);
        }
    }

    public static void A13(Parcel parcel, Number number) {
        if (number == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeFloat(number.floatValue());
        }
    }

    public static void A14(Parcel parcel, String str) {
        parcel.writeInt(1);
        parcel.writeString(str);
    }

    public static void A15(Parcel parcel, AbstractCollection abstractCollection) {
        abstractCollection.add(Double.valueOf(parcel.readDouble()));
    }

    public static void A16(Parcel parcel, AbstractMap abstractMap) {
        abstractMap.put(parcel.readString(), parcel.readString());
    }

    public static void A17(Parcel parcel, Iterator it) {
        parcel.writeDouble(((Number) it.next()).doubleValue());
    }

    public static void A18(Parcel parcel, Iterator it, int i) {
        ((MediaData) it.next()).writeToParcel(parcel, i);
    }

    public static void A19(Parcel parcel, Iterator it, int i) {
        ((InspirationOverlayParamsHolder) it.next()).writeToParcel(parcel, i);
    }

    public static void A1A(DrmInitData drmInitData, C133136No c133136No, String str, int i, int i2) {
        c133136No.A04 = i;
        c133136No.A0J = i2;
        c133136No.A00(drmInitData);
        c133136No.A0Y = str;
    }

    public static void A1B(DrmInitData drmInitData, DrmInitData.SchemeData[] schemeDataArr) {
        drmInitData.A02 = schemeDataArr;
        drmInitData.A00 = schemeDataArr.length;
        Arrays.sort(schemeDataArr, drmInitData);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static void A1C(C133336Oj c133336Oj, int i) {
        if (c133336Oj.A0C()) {
            c133336Oj.A07(i);
        }
    }

    public static void A1D(C6OJ c6oj, C6OJ c6oj2, Inflater inflater) {
        if (Util.A0U(c6oj, c6oj2, inflater)) {
            c6oj.A0Z(c6oj2.A02, c6oj2.A00);
        }
    }

    public static void A1E(C6OJ c6oj, byte[] bArr, int i, int i2) {
        c6oj.A0Z(bArr, i + i2);
        c6oj.A0X(i2);
    }

    public static void A1F(C62112rg c62112rg, String str, String str2) {
        c62112rg.A7f("trigger", str);
        c62112rg.A7f("carrier_id", str2);
        c62112rg.Beo();
    }

    public static void A1G(AbstractRunnableC50869Og6 abstractRunnableC50869Og6) {
        Execution.executeOnUtilityContext(abstractRunnableC50869Og6, 0, 0L, false);
    }

    public static void A1H(StatusIndicator statusIndicator) {
        ImageView imageView = statusIndicator.A0M;
        imageView.setColorFilter(statusIndicator.A01, PorterDuff.Mode.SRC_IN);
        imageView.setVisibility(0);
    }

    public static void A1I(C4MK c4mk, String str, boolean z) {
        c4mk.A16(str);
        c4mk.A1D(z);
        c4mk.A0j();
    }

    public static void A1J(BeanDeserializerBase beanDeserializerBase, BeanDeserializerBase beanDeserializerBase2) {
        beanDeserializerBase2._delegateDeserializer = beanDeserializerBase._delegateDeserializer;
        beanDeserializerBase2._arrayDelegateDeserializer = beanDeserializerBase._arrayDelegateDeserializer;
        beanDeserializerBase2._propertyBasedCreator = beanDeserializerBase._propertyBasedCreator;
    }

    public static void A1K(BuilderBasedDeserializer builderBasedDeserializer, BuilderBasedDeserializer builderBasedDeserializer2) {
        builderBasedDeserializer2._buildMethod = builderBasedDeserializer._buildMethod;
        builderBasedDeserializer2._targetType = builderBasedDeserializer._targetType;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static void A1L(CameraPosition.Builder builder) {
        builder.bearing = -1.0d;
        builder.target = null;
        builder.tilt = -1.0d;
        builder.zoom = -1.0d;
    }

    public static void A1M(MapboxAnimator.AnimationsValueChangeListener animationsValueChangeListener, AbstractCollection abstractCollection, int i) {
        abstractCollection.add(new AnimatorListenerHolder(i, animationsValueChangeListener));
    }

    public static void A1N(Layer layer, Object obj, String str) {
        layer.setProperties(new LayoutPropertyValue(str, obj));
    }

    public static void A1O(Object obj, Object obj2, Object obj3) {
        YuvHelper.checkNotNull(obj, "srcY");
        YuvHelper.checkNotNull(obj2, "srcU");
        YuvHelper.checkNotNull(obj3, "srcV");
    }

    public static void A1P(String str, StringBuilder sb, char c) {
        sb.append(str);
        sb.append(c);
        sb.append(", navigationId=");
    }

    public static void A1Q(String str, Thread thread) {
        thread.setName(AbstractC10760Rg.A0W(str, thread.getId()));
    }

    public static void A1R(String str, ByteBuffer byteBuffer) {
        byteBuffer.put(str.getBytes(StandardCharsets.UTF_8));
    }

    public static void A1S(String str, AbstractCollection abstractCollection, int i, int i2) {
        abstractCollection.add(Integer.valueOf(Integer.parseInt(str.substring(i, i2))));
    }

    public static void A1T(StringBuilder sb, String str) {
        sb.append(str);
        sb.append('\'');
    }

    public static void A1U(ByteBuffer byteBuffer, UUID uuid) {
        byteBuffer.putLong(uuid.getMostSignificantBits());
        byteBuffer.putLong(uuid.getLeastSignificantBits());
    }

    public static void A1V(AbstractCollection abstractCollection, Iterator it) {
        abstractCollection.add(((C1518478p) it.next()).A01);
    }

    public static void A1W(float[] fArr, float f, float f2, float f3) {
        fArr[4] = f;
        fArr[5] = f2;
        fArr[6] = f3;
    }

    public static void A1X(int[] iArr, int i, int i2, int i3) {
        iArr[i3] = (i & 16777215) | ((i2 * 17) << 24);
    }

    public static boolean A1Y(Executable executable) {
        return Modifier.isPublic(executable.getModifiers());
    }

    public static byte[] A1Z(C6OJ c6oj, int i) {
        byte[] bArr = new byte[i];
        c6oj.A0a(bArr, 0, i);
        return bArr;
    }

    public static byte[] A1a(C6OJ c6oj, int i, int i2) {
        int i3 = i - 12;
        byte[] bArr = new byte[i3];
        c6oj.A0X(i2 + 12);
        c6oj.A0a(bArr, 0, i3);
        return bArr;
    }

    public static Expression[] A1b(Expression expression, Object obj) {
        return new Expression[]{expression, new Expression.ExpressionLiteral(obj)};
    }
}
