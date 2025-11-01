package p000X;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.media.MediaCodec;
import android.net.Uri;
import android.opengl.GLES20;
import android.opengl.GLException;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.text.SpannableString;
import android.view.View;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.TypedParameterMap;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.transformmatrix.model.TransformMatrixParams;
import com.facebook.fbshorts.analytics.AnalyticsConstants$UpstreamPlayerSource;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.gson.stream.JsonReader;
import com.mapbox.mapboxsdk.Mapbox;
import com.mapbox.mapboxsdk.camera.CameraPosition;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import com.mapbox.mapboxsdk.style.expressions.Expression;
import com.mapbox.mapboxsdk.style.layers.Layer;
import com.mapbox.mapboxsdk.style.layers.LayoutPropertyValue;
import com.mapbox.mapboxsdk.style.layers.PaintPropertyValue;
import com.mapbox.mapboxsdk.style.layers.PropertyValue;
import com.mapbox.mapboxsdk.utils.ThreadUtils;
import java.io.File;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReadWriteLock;
import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;
import p000X.AbstractC50865Og0;
import p000X.C24750yX;
import p000X.Px5;
import redex.C$StoreFenceHelper;

/* renamed from: X.Og0 */
/* loaded from: classes10.dex */
public abstract class AbstractC50865Og0 {
    public static float A00(float[] fArr, float f, float f2, int i) {
        return f2 + (fArr[i] * f);
    }

    public static int A01(float f) {
        return Float.floatToIntBits(f) + 31;
    }

    public static int A02(int i) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i2 = iArr[0];
        GLES20.glBindTexture(i, i2);
        GLES20.glTexParameterf(i, 10241, 9729.0f);
        GLES20.glTexParameterf(i, 10240, 9729.0f);
        GLES20.glTexParameterf(i, 10242, 33071.0f);
        GLES20.glTexParameterf(i, 10243, 33071.0f);
        return i2;
    }

    public static int A03(int i, int i2) {
        return Color.argb(i2, Color.red(i), Color.green(i), Color.blue(i));
    }

    public static int A04(int i, int i2, int i3) {
        return ((i & 7) << 18) | ((i2 & 63) << 12) | ((i3 & 63) << 6);
    }

    public static int A05(int i, int i2, int i3, int i4) {
        int i5 = (i - i2) - 1;
        return (((i3 >> i5) & 1) << 1) + ((i4 >> i5) & 1);
    }

    public static int A06(View view, AbstractC44221ww abstractC44221ww) {
        return (abstractC44221ww.A0B(view) + (abstractC44221ww.A09(view) / 2)) - (abstractC44221ww.A06() + (abstractC44221ww.A07() / 2));
    }

    public static int A07(C133336Oj c133336Oj, int i) {
        return c133336Oj.A03(i) + 1;
    }

    public static int A08(C133336Oj c133336Oj, int i, int i2) {
        c133336Oj.A07(i);
        return c133336Oj.A03(i2);
    }

    public static int A09(C6OJ c6oj, int i) {
        c6oj.A0X(i);
        return c6oj.A0B();
    }

    public static int A0A(C6OJ c6oj, int i) {
        c6oj.A0X(i);
        return c6oj.A0E();
    }

    public static int A0B(C6OJ c6oj, int i) {
        c6oj.A0Y(i);
        return c6oj.A06();
    }

    public static int A0C(C6OJ c6oj, int i) {
        c6oj.A0X(i);
        return c6oj.A06();
    }

    public static int A0D(C53393QFe c53393QFe, AbstractC53883Qhv abstractC53883Qhv) {
        Object objA05 = abstractC53883Qhv.A05(c53393QFe);
        C06D.A02(objA05);
        return ((Number) objA05).intValue();
    }

    public static int A0E(List list, int i) {
        int iIntValue = ((Number) list.get(i)).intValue();
        return (iIntValue >> 31) ^ (iIntValue << 1);
    }

    public static int A0F(byte[] bArr, int i) {
        return i + Arrays.hashCode(bArr);
    }

    public static long A0G(int i, long j) {
        return (j ^ (i << 56)) ^ 71499008037633920L;
    }

    public static long A0H(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public static long A0I(List list, int i) {
        return Double.doubleToRawLongBits(((Number) list.get(i)).doubleValue());
    }

    public static long A0J(List list, int i) {
        long jLongValue = ((Number) list.get(i)).longValue();
        return (jLongValue >> 63) ^ (jLongValue << 1);
    }

    public static long A0K(byte[] bArr, int i) {
        return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    public static ValueAnimator A0L(Object obj, Object obj2) {
        return ValueAnimator.ofObject(new ArgbEvaluator(), obj, obj2);
    }

    public static Context A0M() {
        Mapbox.validateMapbox();
        return Mapbox.INSTANCE.context;
    }

    public static GLException A0N(String str, int i, int i2) {
        return new GLException(i2, AbstractC10760Rg.A0Z(str, Integer.toHexString(i)));
    }

    public static Bundle A0O(int i) {
        Bundle bundleA00 = AbstractC071909t.A00((C03R[]) Arrays.copyOf(new C03R[i], i));
        C24750yX.A0G(bundleA00, i);
        return bundleA00;
    }

    public static C6OJ A0P(byte[] bArr) {
        return new C6OJ(bArr);
    }

    public static TypedParameterMap A0Q() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
        ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap();
        ConcurrentHashMap concurrentHashMap4 = new ConcurrentHashMap();
        ConcurrentHashMap concurrentHashMap5 = new ConcurrentHashMap();
        ConcurrentHashMap concurrentHashMap6 = new ConcurrentHashMap();
        ConcurrentHashMap concurrentHashMap7 = new ConcurrentHashMap();
        ConcurrentHashMap concurrentHashMap8 = new ConcurrentHashMap();
        ConcurrentHashMap concurrentHashMap9 = new ConcurrentHashMap();
        ConcurrentHashMap concurrentHashMap10 = new ConcurrentHashMap();
        TypedParameterMap typedParameterMap = new TypedParameterMap();
        typedParameterMap.A04 = concurrentHashMap;
        typedParameterMap.A03 = concurrentHashMap2;
        typedParameterMap.A06 = concurrentHashMap3;
        typedParameterMap.A00 = concurrentHashMap4;
        typedParameterMap.A08 = concurrentHashMap5;
        typedParameterMap.A09 = concurrentHashMap6;
        typedParameterMap.A01 = concurrentHashMap7;
        typedParameterMap.A05 = concurrentHashMap8;
        typedParameterMap.A02 = concurrentHashMap9;
        typedParameterMap.A07 = concurrentHashMap10;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return typedParameterMap;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.facebook.fbshorts.analytics.AnalyticsConstants$UpstreamPlayerSource] */
    public static AnalyticsConstants$UpstreamPlayerSource A0R(final String str, final int i) {
        return new Enum(str, i) { // from class: com.facebook.fbshorts.analytics.AnalyticsConstants$UpstreamPlayerSource
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ AnalyticsConstants$UpstreamPlayerSource[] $VALUES;
            public static final Px5 Companion;
            public static final AnalyticsConstants$UpstreamPlayerSource DO_NOT_USE_NULL = AbstractC50865Og0.A0R("DO_NOT_USE_NULL", 0);
            public static final AnalyticsConstants$UpstreamPlayerSource EVENTS = AbstractC50865Og0.A0R("EVENTS", 1);
            public static final AnalyticsConstants$UpstreamPlayerSource EXTERNAL_DEEPLINK = AbstractC50865Og0.A0R("EXTERNAL_DEEPLINK", 2);
            public static final AnalyticsConstants$UpstreamPlayerSource FAN_HUB = AbstractC50865Og0.A0R("FAN_HUB", 3);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS = AbstractC50865Og0.A0R("FB_SHORTS", 4);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_CONTEXTUAL_CHAINING_ENTRYPOINT = AbstractC50865Og0.A0R("FB_SHORTS_CONTEXTUAL_CHAINING_ENTRYPOINT", 5);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_COPY_LINK = AbstractC50865Og0.A0R("FB_SHORTS_COPY_LINK", 6);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_CREATION_FEED_UNIT = AbstractC50865Og0.A0R("FB_SHORTS_CREATION_FEED_UNIT", 7);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_CREATOR_PLAYLIST = AbstractC50865Og0.A0R("FB_SHORTS_CREATOR_PLAYLIST", 8);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_EXTERNAL_LINK = AbstractC50865Og0.A0R("FB_SHORTS_EXTERNAL_LINK", 9);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_FOLLOWING_TAB = AbstractC50865Og0.A0R("FB_SHORTS_FOLLOWING_TAB", 10);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_GLOBAL_SERP = AbstractC50865Og0.A0R("FB_SHORTS_GLOBAL_SERP", 11);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_REELS_GLOBAL_SERP = AbstractC50865Og0.A0R("FB_SHORTS_REELS_GLOBAL_SERP", 12);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_VOD_GLOBAL_SERP = AbstractC50865Og0.A0R("FB_SHORTS_VOD_GLOBAL_SERP", 13);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_IFR_SINGLE_VIDEO_END_CARD = AbstractC50865Og0.A0R("FB_SHORTS_IFR_SINGLE_VIDEO_END_CARD", 14);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_IFR_SINGLE_VIDEO_FEED_UNIT = AbstractC50865Og0.A0R("FB_SHORTS_IFR_SINGLE_VIDEO_FEED_UNIT", 15);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_LIVE_TAB = AbstractC50865Og0.A0R("FB_SHORTS_LIVE_TAB", 16);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_LONG_FORM_VIDEO_TAB = AbstractC50865Og0.A0R("FB_SHORTS_LONG_FORM_VIDEO_TAB", 17);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_MESSENGER = AbstractC50865Og0.A0R("FB_SHORTS_MESSENGER", 18);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_MULTIADS = AbstractC50865Og0.A0R("FB_SHORTS_MULTIADS", 19);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_SIMILAR_ADS = AbstractC50865Og0.A0R("FB_SHORTS_SIMILAR_ADS", 20);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_NATIVE_IN_FEED_UNIT = AbstractC50865Og0.A0R("FB_SHORTS_NATIVE_IN_FEED_UNIT", 21);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_NATIVE_IN_FEED_UNIT_AD = AbstractC50865Og0.A0R("FB_SHORTS_NATIVE_IN_FEED_UNIT_AD", 22);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_NATIVE_WATCH_IN_FEED_UNIT = AbstractC50865Og0.A0R("FB_SHORTS_NATIVE_WATCH_IN_FEED_UNIT", 23);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_PROFILE_VIEWER = AbstractC50865Og0.A0R("FB_SHORTS_PROFILE_VIEWER", 24);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_RESHARE_FEED_UNIT = AbstractC50865Og0.A0R("FB_SHORTS_RESHARE_FEED_UNIT", 25);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_SAVE_TAB = AbstractC50865Og0.A0R("FB_SHORTS_SAVE_TAB", 26);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_SINGLE_VIDEO_END_CARD = AbstractC50865Og0.A0R("FB_SHORTS_SINGLE_VIDEO_END_CARD", 27);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_SMS = AbstractC50865Og0.A0R("FB_SHORTS_SMS", 28);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_SOCIAL_SUB_TAB = AbstractC50865Og0.A0R("FB_SHORTS_SOCIAL_SUB_TAB", 29);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_STORIES = AbstractC50865Og0.A0R("FB_SHORTS_STORIES", 30);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_TAB = AbstractC50865Og0.A0R("FB_SHORTS_TAB", 31);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_VIDEO_SCOPED_SERP = AbstractC50865Og0.A0R("FB_SHORTS_VIDEO_SCOPED_SERP", 32);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_REELS_VIDEO_SCOPED_SERP_GRID_VIEW_SEARCH_BAR = AbstractC50865Og0.A0R("FB_SHORTS_REELS_VIDEO_SCOPED_SERP_GRID_VIEW_SEARCH_BAR", 33);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_REELS_VIDEO_SCOPED_SERP_FEED_VIEW_SEARCH_BAR = AbstractC50865Og0.A0R("FB_SHORTS_REELS_VIDEO_SCOPED_SERP_FEED_VIEW_SEARCH_BAR", 34);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_VOD_VIDEO_SCOPED_SERP_FEED_VIEW_SEARCH_BAR = AbstractC50865Og0.A0R("FB_SHORTS_VOD_VIDEO_SCOPED_SERP_FEED_VIEW_SEARCH_BAR", 35);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_REELS_VIDEO_SCOPED_SERP_FEED_VIEW_SEARCH_PIVOT = AbstractC50865Og0.A0R("FB_SHORTS_REELS_VIDEO_SCOPED_SERP_FEED_VIEW_SEARCH_PIVOT", 36);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_VOD_VIDEO_SCOPED_SERP_FEED_VIEW_SEARCH_PIVOT = AbstractC50865Og0.A0R("FB_SHORTS_VOD_VIDEO_SCOPED_SERP_FEED_VIEW_SEARCH_PIVOT", 37);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_VOD_VIDEO_SCOPED_SERP_GRID_VIEW_SEARCH_BAR = AbstractC50865Og0.A0R("FB_SHORTS_VOD_VIDEO_SCOPED_SERP_GRID_VIEW_SEARCH_BAR", 38);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_REELS_VIDEO_SCOPED_SERP_GRID_VIEW_SEARCH_PIVOT = AbstractC50865Og0.A0R("FB_SHORTS_REELS_VIDEO_SCOPED_SERP_GRID_VIEW_SEARCH_PIVOT", 39);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_VOD_VIDEO_SCOPED_SERP_GRID_VIEW_SEARCH_PIVOT = AbstractC50865Og0.A0R("FB_SHORTS_VOD_VIDEO_SCOPED_SERP_GRID_VIEW_SEARCH_PIVOT", 40);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_REELS_FEED_ANSWERSHEET = AbstractC50865Og0.A0R("FB_SHORTS_REELS_FEED_ANSWERSHEET", 41);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_REELS_VIDEO_SCOPED_SERP = AbstractC50865Og0.A0R("FB_SHORTS_REELS_VIDEO_SCOPED_SERP", 42);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_VOD_VIDEO_SCOPED_SERP = AbstractC50865Og0.A0R("FB_SHORTS_VOD_VIDEO_SCOPED_SERP", 43);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_VIEWER = AbstractC50865Og0.A0R("FB_SHORTS_VIEWER", 44);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_VOD_BOOKMARK = AbstractC50865Og0.A0R("FB_SHORTS_VOD_BOOKMARK", 45);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_VOD_DEEPLINK_UNIT = AbstractC50865Og0.A0R("FB_SHORTS_VOD_DEEPLINK_UNIT", 46);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_VOD_FEED_ANSWERSHEET = AbstractC50865Og0.A0R("FB_SHORTS_VOD_FEED_ANSWERSHEET", 47);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_VOD_GROUP_UNT = AbstractC50865Og0.A0R("FB_SHORTS_VOD_GROUP_UNT", 48);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_VOD_LONG_FORM_VIDEO_CHAINING = AbstractC50865Og0.A0R("FB_SHORTS_VOD_LONG_FORM_VIDEO_CHAINING", 49);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_VOD_NATIVE_TEMPLATES = AbstractC50865Og0.A0R("FB_SHORTS_VOD_NATIVE_TEMPLATES", 50);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_VOD_NEWSFEED_UNIT = AbstractC50865Og0.A0R("FB_SHORTS_VOD_NEWSFEED_UNIT", 51);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_VOD_NEWSFEED_UNIT_END_CARD_WATCH_AGAIN = AbstractC50865Og0.A0R("FB_SHORTS_VOD_NEWSFEED_UNIT_END_CARD_WATCH_AGAIN", 52);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_VOD_NEWSFEED_UNIT_END_CARD_WATCH_MORE = AbstractC50865Og0.A0R("FB_SHORTS_VOD_NEWSFEED_UNIT_END_CARD_WATCH_MORE", 53);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_VOD_NEWSFEED_FF_UGC_UNIT = AbstractC50865Og0.A0R("FB_SHORTS_VOD_NEWSFEED_FF_UGC_UNIT", 54);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_VOD_NEWSFEED_FF_UGC_UNIT_END_CARD_WATCH_AGAIN = AbstractC50865Og0.A0R("FB_SHORTS_VOD_NEWSFEED_FF_UGC_UNIT_END_CARD_WATCH_AGAIN", 55);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_VOD_NEWSFEED_FF_UGC_UNIT_END_CARD_WATCH_MORE = AbstractC50865Og0.A0R("FB_SHORTS_VOD_NEWSFEED_FF_UGC_UNIT_END_CARD_WATCH_MORE", 56);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_VOD_NEWSFEED_OTHER = AbstractC50865Og0.A0R("FB_SHORTS_VOD_NEWSFEED_OTHER", 57);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_VOD_NEWSFEED_OTHER_END_CARD_WATCH_AGAIN = AbstractC50865Og0.A0R("FB_SHORTS_VOD_NEWSFEED_OTHER_END_CARD_WATCH_AGAIN", 58);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_VOD_NEWSFEED_OTHER_END_CARD_WATCH_MORE = AbstractC50865Og0.A0R("FB_SHORTS_VOD_NEWSFEED_OTHER_END_CARD_WATCH_MORE", 59);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_VOD_PERMALINK_UNIT = AbstractC50865Og0.A0R("FB_SHORTS_VOD_PERMALINK_UNIT", 60);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_VOD_PROFILE_PLAYLIST = AbstractC50865Og0.A0R("FB_SHORTS_VOD_PROFILE_PLAYLIST", 61);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_VOD_SEARCH_UNIT = AbstractC50865Og0.A0R("FB_SHORTS_VOD_SEARCH_UNIT", 62);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_VOD_TIMELINE_MULTIMEDIA_POST = AbstractC50865Og0.A0R("FB_SHORTS_VOD_TIMELINE_MULTIMEDIA_POST", 63);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_VOD_FEED_MULTIMEDIA_POST = AbstractC50865Og0.A0R("FB_SHORTS_VOD_FEED_MULTIMEDIA_POST", 64);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_VOD_GROUP_MULTIMEDIA_POST = AbstractC50865Og0.A0R("FB_SHORTS_VOD_GROUP_MULTIMEDIA_POST", 65);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_VOD_PERMALINK_MULTIMEDIA_POST = AbstractC50865Og0.A0R("FB_SHORTS_VOD_PERMALINK_MULTIMEDIA_POST", 66);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_VOD_TIMELINE_UNIT = AbstractC50865Og0.A0R("FB_SHORTS_VOD_TIMELINE_UNIT", 67);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_VOD_WATCHFEED_SAVED = AbstractC50865Og0.A0R("FB_SHORTS_VOD_WATCHFEED_SAVED", 68);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_VOD_WATCHFEED_UNIT = AbstractC50865Og0.A0R("FB_SHORTS_VOD_WATCHFEED_UNIT", 69);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_VOD_WATCHFEED_OTHER = AbstractC50865Og0.A0R("FB_SHORTS_VOD_WATCHFEED_OTHER", 70);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_VOD_OTHER = AbstractC50865Og0.A0R("FB_SHORTS_VOD_OTHER", 71);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_WATCH_PILL = AbstractC50865Og0.A0R("FB_SHORTS_WATCH_PILL", 72);
            public static final AnalyticsConstants$UpstreamPlayerSource FB_SHORTS_WHATSAPP = AbstractC50865Og0.A0R("FB_SHORTS_WHATSAPP", 73);
            public static final AnalyticsConstants$UpstreamPlayerSource TAB_PROMO_IFU_SWIPE_FOR_MORE = AbstractC50865Og0.A0R("TAB_PROMO_IFU_SWIPE_FOR_MORE", 74);
            public static final AnalyticsConstants$UpstreamPlayerSource TAB_PROMO_IFU_HEADER = AbstractC50865Og0.A0R("TAB_PROMO_IFU_HEADER", 75);
            public static final AnalyticsConstants$UpstreamPlayerSource TAB_PROMO_IFU_GO_TO_REELS = AbstractC50865Og0.A0R("TAB_PROMO_IFU_GO_TO_REELS", 76);
            public static final AnalyticsConstants$UpstreamPlayerSource TAB_PROMO_IFU_TILE = AbstractC50865Og0.A0R("TAB_PROMO_IFU_TILE", 77);
            public static final AnalyticsConstants$UpstreamPlayerSource FEED_INLINE_VIDEO_TAPPED = AbstractC50865Og0.A0R("FEED_INLINE_VIDEO_TAPPED", 78);
            public static final AnalyticsConstants$UpstreamPlayerSource FRIENDLY_FEED = AbstractC50865Og0.A0R("FRIENDLY_FEED", 79);
            public static final AnalyticsConstants$UpstreamPlayerSource GROUP = AbstractC50865Og0.A0R("GROUP", 80);
            public static final AnalyticsConstants$UpstreamPlayerSource IN_CONTENT_VDD = AbstractC50865Og0.A0R("IN_CONTENT_VDD", 81);
            public static final AnalyticsConstants$UpstreamPlayerSource NEWSFEED = AbstractC50865Og0.A0R("NEWSFEED", 82);
            public static final AnalyticsConstants$UpstreamPlayerSource NOTIFICATIONS = AbstractC50865Og0.A0R("NOTIFICATIONS", 83);
            public static final AnalyticsConstants$UpstreamPlayerSource PAGE_TIMELINE = AbstractC50865Og0.A0R("PAGE_TIMELINE", 84);
            public static final AnalyticsConstants$UpstreamPlayerSource PERMALINK = AbstractC50865Og0.A0R("PERMALINK", 85);
            public static final AnalyticsConstants$UpstreamPlayerSource PROFILE_POSTS_TAB = AbstractC50865Og0.A0R("PROFILE_POSTS_TAB", 86);
            public static final AnalyticsConstants$UpstreamPlayerSource PROFILE_REELS_LIKED_TAB = AbstractC50865Og0.A0R("PROFILE_REELS_LIKED_TAB", 87);
            public static final AnalyticsConstants$UpstreamPlayerSource PROFILE_REELS_SAVED_TAB = AbstractC50865Og0.A0R("PROFILE_REELS_SAVED_TAB", 88);
            public static final AnalyticsConstants$UpstreamPlayerSource PROFILE_REELS_TAB = AbstractC50865Og0.A0R("PROFILE_REELS_TAB", 89);
            public static final AnalyticsConstants$UpstreamPlayerSource REELS_SEARCH_EXPLORE = AbstractC50865Og0.A0R("REELS_SEARCH_EXPLORE", 90);
            public static final AnalyticsConstants$UpstreamPlayerSource SEARCH = AbstractC50865Og0.A0R("SEARCH", 91);
            public static final AnalyticsConstants$UpstreamPlayerSource UNIFIED_TOFU = AbstractC50865Og0.A0R("UNIFIED_TOFU", 92);
            public static final AnalyticsConstants$UpstreamPlayerSource USER_TIMELINE = AbstractC50865Og0.A0R("USER_TIMELINE", 93);
            public static final AnalyticsConstants$UpstreamPlayerSource VIDEO_HOME = AbstractC50865Og0.A0R("VIDEO_HOME", 94);
            public static final AnalyticsConstants$UpstreamPlayerSource WATCH_SEARCH_EXPLORE = AbstractC50865Og0.A0R("WATCH_SEARCH_EXPLORE", 95);
            public static final AnalyticsConstants$UpstreamPlayerSource WATCH_SERP = AbstractC50865Og0.A0R("WATCH_SERP", 96);
            public static final AnalyticsConstants$UpstreamPlayerSource WATCH_TRENDING_CONTENT_VERTICALS_QP = AbstractC50865Og0.A0R("WATCH_TRENDING_CONTENT_VERTICALS_QP", 97);
            public static final AnalyticsConstants$UpstreamPlayerSource WATCH_TOPIC_PILLS_CLICK = AbstractC50865Og0.A0R("WATCH_TOPIC_PILLS_CLICK", 98);
            public static final AnalyticsConstants$UpstreamPlayerSource EXPLORE_SUBTAB = AbstractC50865Og0.A0R("EXPLORE_SUBTAB", 99);
            public static final AnalyticsConstants$UpstreamPlayerSource FEED_VIDEO_ADS = AbstractC50865Og0.A0R("FEED_VIDEO_ADS", 100);
            public static final AnalyticsConstants$UpstreamPlayerSource FEED_VIDEO_ADS_WNB = AbstractC50865Og0.A0R("FEED_VIDEO_ADS_WNB", 101);
            public static final AnalyticsConstants$UpstreamPlayerSource UNKNOWN = AbstractC50865Og0.A0R(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 102);
            public static final AnalyticsConstants$UpstreamPlayerSource WATCH_HISTORY = AbstractC50865Og0.A0R("WATCH_HISTORY", 103);
            public static final AnalyticsConstants$UpstreamPlayerSource EXPLORE_PAGE = AbstractC50865Og0.A0R("EXPLORE_PAGE", EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
            public static final AnalyticsConstants$UpstreamPlayerSource FEED = AbstractC50865Og0.A0R("FEED", 105);
            public static final AnalyticsConstants$UpstreamPlayerSource FEED_STORY = AbstractC50865Og0.A0R("FEED_STORY", 106);
            public static final AnalyticsConstants$UpstreamPlayerSource NATIVE_TEMPLATES = AbstractC50865Og0.A0R("NATIVE_TEMPLATES", 107);
            public static final AnalyticsConstants$UpstreamPlayerSource COMMENT = AbstractC50865Og0.A0R("COMMENT", MinidumpReader.MODULE_FULL_SIZE);
            public static final AnalyticsConstants$UpstreamPlayerSource NOTIFICATIONS_WATCH_FOLLOWER_VIDEO = AbstractC50865Og0.A0R("NOTIFICATIONS_WATCH_FOLLOWER_VIDEO", 109);
            public static final AnalyticsConstants$UpstreamPlayerSource NOTIFICATIONS_WATCH_FOLLOWER_VIDEO_EXPLICIT = AbstractC50865Og0.A0R("NOTIFICATIONS_WATCH_FOLLOWER_VIDEO_EXPLICIT", 110);
            public static final AnalyticsConstants$UpstreamPlayerSource NOTIFICATIONS_WATCH_SAVED_VIDEO_NOTIFICATION = AbstractC50865Og0.A0R("NOTIFICATIONS_WATCH_SAVED_VIDEO_NOTIFICATION", 111);
            public static final AnalyticsConstants$UpstreamPlayerSource NOTIFICATIONS_COMMENT_MENTION = AbstractC50865Og0.A0R("NOTIFICATIONS_COMMENT_MENTION", 112);

            public static final /* synthetic */ AnalyticsConstants$UpstreamPlayerSource[] $values() {
                AnalyticsConstants$UpstreamPlayerSource[] analyticsConstants$UpstreamPlayerSourceArr = new AnalyticsConstants$UpstreamPlayerSource[113];
                System.arraycopy(new AnalyticsConstants$UpstreamPlayerSource[]{DO_NOT_USE_NULL, EVENTS, EXTERNAL_DEEPLINK, FAN_HUB, FB_SHORTS, FB_SHORTS_CONTEXTUAL_CHAINING_ENTRYPOINT, FB_SHORTS_COPY_LINK, FB_SHORTS_CREATION_FEED_UNIT, FB_SHORTS_CREATOR_PLAYLIST, FB_SHORTS_EXTERNAL_LINK, FB_SHORTS_FOLLOWING_TAB, FB_SHORTS_GLOBAL_SERP, FB_SHORTS_REELS_GLOBAL_SERP, FB_SHORTS_VOD_GLOBAL_SERP, FB_SHORTS_IFR_SINGLE_VIDEO_END_CARD, FB_SHORTS_IFR_SINGLE_VIDEO_FEED_UNIT, FB_SHORTS_LIVE_TAB, FB_SHORTS_LONG_FORM_VIDEO_TAB, FB_SHORTS_MESSENGER, FB_SHORTS_MULTIADS, FB_SHORTS_SIMILAR_ADS, FB_SHORTS_NATIVE_IN_FEED_UNIT, FB_SHORTS_NATIVE_IN_FEED_UNIT_AD, FB_SHORTS_NATIVE_WATCH_IN_FEED_UNIT, FB_SHORTS_PROFILE_VIEWER, FB_SHORTS_RESHARE_FEED_UNIT, FB_SHORTS_SAVE_TAB}, 0, analyticsConstants$UpstreamPlayerSourceArr, 0, 27);
                System.arraycopy(new AnalyticsConstants$UpstreamPlayerSource[]{FB_SHORTS_SINGLE_VIDEO_END_CARD, FB_SHORTS_SMS, FB_SHORTS_SOCIAL_SUB_TAB, FB_SHORTS_STORIES, FB_SHORTS_TAB, FB_SHORTS_VIDEO_SCOPED_SERP, FB_SHORTS_REELS_VIDEO_SCOPED_SERP_GRID_VIEW_SEARCH_BAR, FB_SHORTS_REELS_VIDEO_SCOPED_SERP_FEED_VIEW_SEARCH_BAR, FB_SHORTS_VOD_VIDEO_SCOPED_SERP_FEED_VIEW_SEARCH_BAR, FB_SHORTS_REELS_VIDEO_SCOPED_SERP_FEED_VIEW_SEARCH_PIVOT, FB_SHORTS_VOD_VIDEO_SCOPED_SERP_FEED_VIEW_SEARCH_PIVOT, FB_SHORTS_VOD_VIDEO_SCOPED_SERP_GRID_VIEW_SEARCH_BAR, FB_SHORTS_REELS_VIDEO_SCOPED_SERP_GRID_VIEW_SEARCH_PIVOT, FB_SHORTS_VOD_VIDEO_SCOPED_SERP_GRID_VIEW_SEARCH_PIVOT, FB_SHORTS_REELS_FEED_ANSWERSHEET, FB_SHORTS_REELS_VIDEO_SCOPED_SERP, FB_SHORTS_VOD_VIDEO_SCOPED_SERP, FB_SHORTS_VIEWER, FB_SHORTS_VOD_BOOKMARK, FB_SHORTS_VOD_DEEPLINK_UNIT, FB_SHORTS_VOD_FEED_ANSWERSHEET, FB_SHORTS_VOD_GROUP_UNT, FB_SHORTS_VOD_LONG_FORM_VIDEO_CHAINING, FB_SHORTS_VOD_NATIVE_TEMPLATES, FB_SHORTS_VOD_NEWSFEED_UNIT, FB_SHORTS_VOD_NEWSFEED_UNIT_END_CARD_WATCH_AGAIN, FB_SHORTS_VOD_NEWSFEED_UNIT_END_CARD_WATCH_MORE}, 0, analyticsConstants$UpstreamPlayerSourceArr, 27, 27);
                System.arraycopy(new AnalyticsConstants$UpstreamPlayerSource[]{FB_SHORTS_VOD_NEWSFEED_FF_UGC_UNIT, FB_SHORTS_VOD_NEWSFEED_FF_UGC_UNIT_END_CARD_WATCH_AGAIN, FB_SHORTS_VOD_NEWSFEED_FF_UGC_UNIT_END_CARD_WATCH_MORE, FB_SHORTS_VOD_NEWSFEED_OTHER, FB_SHORTS_VOD_NEWSFEED_OTHER_END_CARD_WATCH_AGAIN, FB_SHORTS_VOD_NEWSFEED_OTHER_END_CARD_WATCH_MORE, FB_SHORTS_VOD_PERMALINK_UNIT, FB_SHORTS_VOD_PROFILE_PLAYLIST, FB_SHORTS_VOD_SEARCH_UNIT, FB_SHORTS_VOD_TIMELINE_MULTIMEDIA_POST, FB_SHORTS_VOD_FEED_MULTIMEDIA_POST, FB_SHORTS_VOD_GROUP_MULTIMEDIA_POST, FB_SHORTS_VOD_PERMALINK_MULTIMEDIA_POST, FB_SHORTS_VOD_TIMELINE_UNIT, FB_SHORTS_VOD_WATCHFEED_SAVED, FB_SHORTS_VOD_WATCHFEED_UNIT, FB_SHORTS_VOD_WATCHFEED_OTHER, FB_SHORTS_VOD_OTHER, FB_SHORTS_WATCH_PILL, FB_SHORTS_WHATSAPP, TAB_PROMO_IFU_SWIPE_FOR_MORE, TAB_PROMO_IFU_HEADER, TAB_PROMO_IFU_GO_TO_REELS, TAB_PROMO_IFU_TILE, FEED_INLINE_VIDEO_TAPPED, FRIENDLY_FEED, GROUP}, 0, analyticsConstants$UpstreamPlayerSourceArr, 54, 27);
                System.arraycopy(new AnalyticsConstants$UpstreamPlayerSource[]{IN_CONTENT_VDD, NEWSFEED, NOTIFICATIONS, PAGE_TIMELINE, PERMALINK, PROFILE_POSTS_TAB, PROFILE_REELS_LIKED_TAB, PROFILE_REELS_SAVED_TAB, PROFILE_REELS_TAB, REELS_SEARCH_EXPLORE, SEARCH, UNIFIED_TOFU, USER_TIMELINE, VIDEO_HOME, WATCH_SEARCH_EXPLORE, WATCH_SERP, WATCH_TRENDING_CONTENT_VERTICALS_QP, WATCH_TOPIC_PILLS_CLICK, EXPLORE_SUBTAB, FEED_VIDEO_ADS, FEED_VIDEO_ADS_WNB, UNKNOWN, WATCH_HISTORY, EXPLORE_PAGE, FEED, FEED_STORY, NATIVE_TEMPLATES}, 0, analyticsConstants$UpstreamPlayerSourceArr, 81, 27);
                System.arraycopy(new AnalyticsConstants$UpstreamPlayerSource[]{COMMENT, NOTIFICATIONS_WATCH_FOLLOWER_VIDEO, NOTIFICATIONS_WATCH_FOLLOWER_VIDEO_EXPLICIT, NOTIFICATIONS_WATCH_SAVED_VIDEO_NOTIFICATION, NOTIFICATIONS_COMMENT_MENTION}, 0, analyticsConstants$UpstreamPlayerSourceArr, MinidumpReader.MODULE_FULL_SIZE, 5);
                return analyticsConstants$UpstreamPlayerSourceArr;
            }

            static {
                AnalyticsConstants$UpstreamPlayerSource[] analyticsConstants$UpstreamPlayerSourceArr$values = $values();
                $VALUES = analyticsConstants$UpstreamPlayerSourceArr$values;
                $ENTRIES = AbstractC269016z.A00(analyticsConstants$UpstreamPlayerSourceArr$values);
                Companion = new Px5();
            }

            public static EnumEntries getEntries() {
                return $ENTRIES;
            }

            public static AnalyticsConstants$UpstreamPlayerSource valueOf(String str2) {
                return (AnalyticsConstants$UpstreamPlayerSource) Enum.valueOf(AnalyticsConstants$UpstreamPlayerSource.class, str2);
            }

            public static AnalyticsConstants$UpstreamPlayerSource[] values() {
                return (AnalyticsConstants$UpstreamPlayerSource[]) $VALUES.clone();
            }

            @Override // java.lang.Enum
            public String toString() {
                return C24750yX.A04(super.toString());
            }
        };
    }

    public static C8DB A0S() {
        C8DB c8db = new C8DB(4);
        c8db.A00 = 5;
        return c8db;
    }

    public static C8DC A0T(C8DB c8db, float[] fArr) {
        c8db.A00(new C8DA(fArr), "aTextureCoord");
        return new C8DC(c8db);
    }

    public static C58577TWh A0U(int i) {
        return new C58577TWh(i);
    }

    public static C54578RBn A0V(Iterator it) {
        Map.Entry entry = (Map.Entry) it.next();
        ((Number) entry.getKey()).intValue();
        return (C54578RBn) entry.getValue();
    }

    public static ImmutableList A0W(Parcel parcel, Class cls) {
        ArrayList arrayList = parcel.readArrayList(cls.getClassLoader());
        return arrayList == null ? ImmutableList.m410of() : ImmutableList.copyOf((Collection) arrayList);
    }

    public static ImmutableList A0X(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        return AbstractC39481nm.A01(abstractC78133k5, c4mv, String.class);
    }

    public static CameraPosition A0Y(MapboxMap mapboxMap) {
        return mapboxMap.transform.getCameraPosition();
    }

    public static Expression.ExpressionLiteral A0Z(Object obj) {
        return new Expression.ExpressionLiteral(obj);
    }

    public static Expression A0a(String str, Expression[] expressionArr) {
        return new Expression(str, expressionArr);
    }

    public static LayoutPropertyValue A0b(Object obj, String str) {
        return new LayoutPropertyValue(str, obj);
    }

    public static PaintPropertyValue A0c(Object obj, String str) {
        return new PaintPropertyValue(str, obj);
    }

    public static PropertyValue A0d(Object obj, String str) {
        return new PropertyValue(str, obj);
    }

    public static IOException A0e(Object obj, String str, StringBuilder sb) {
        sb.append(str);
        sb.append(obj);
        return new IOException(sb.toString());
    }

    public static ArrayIndexOutOfBoundsException A0f(char c, int i) {
        return new ArrayIndexOutOfBoundsException(AbstractC10760Rg.A0f("Failed writing ", " at index ", c, i));
    }

    public static Byte A0g() {
        return (byte) 1;
    }

    public static Double A0h(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        return (Double) AbstractC39481nm.A03(abstractC78133k5, c4mv, Double.class);
    }

    public static IllegalArgumentException A0i(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append("Length too large: ");
        sb.append(i);
        sb.append(i);
        return new IllegalArgumentException(sb.toString());
    }

    public static IllegalStateException A0j() {
        return new IllegalStateException("closed");
    }

    public static IndexOutOfBoundsException A0k(int i) {
        return new IndexOutOfBoundsException(AbstractC10760Rg.A0i("Beginning index: ", " < 0", i));
    }

    public static Integer A0l(int i) {
        return (i & 1) != 0 ? C0RG.A00 : (i & 4) == 4 ? C0RG.A0C : C0RG.A01;
    }

    public static NullPointerException A0m() {
        return new NullPointerException(L7z.__redex_internal_original_name);
    }

    public static Object A0n(String str) {
        return Class.forName(str).getDeclaredMethod("getInstance", null).invoke(null, null);
    }

    public static RuntimeException A0o(Class cls, String str, Object[] objArr) {
        return new RuntimeException(AbstractC10760Rg.A13("Field ", str, " for ", cls.getName(), " not found. Known fields are ", Arrays.toString(objArr)));
    }

    public static RuntimeException A0p(Object obj, String str, Throwable th) {
        return new RuntimeException(AbstractC10760Rg.A12("Serializing ", obj.getClass().getName(), " to a ", str, " threw an IOException (should never happen)."), th);
    }

    public static RuntimeException A0q(String str, int i) {
        return new RuntimeException(AbstractC10760Rg.A0Z(str, Integer.toHexString(i)));
    }

    public static String A0r(Object obj) {
        Class<?> cls = obj.getClass();
        Map map = C08O.A03;
        C24750yX.A0G(cls, 1);
        return AbstractC069208n.A01(cls);
    }

    public static String A0s(Object obj) {
        return obj instanceof MediaCodec.CodecException ? AbstractC54086QoK.A02((MediaCodec.CodecException) obj) : StrictModeDI.empty;
    }

    public static String A0t(Object obj, int i) {
        return AbstractC10760Rg.A0Z("CodedOutputStream was writing to a flat byte array and ran out of space.: ", String.format("Pos: %d, limit: %d, len: %d", obj, Integer.valueOf(i), 1));
    }

    public static String A0u(Object obj, String str, StringBuilder sb) {
        sb.append(str);
        sb.append(obj);
        sb.append(".");
        return sb.toString();
    }

    public static String A0v(String str, Object[] objArr) {
        byte[] bArr = AbstractC54088QoN.A07;
        return String.format(Locale.US, str, objArr);
    }

    public static String A0w(Charset charset, byte[] bArr, int i, int i2) {
        return new String(bArr, i2, i - i2, charset);
    }

    public static String A0x(TimeUnit timeUnit, int i, long j) {
        return AbstractC10760Rg.A0K(timeUnit.toMicros(j / i), " us");
    }

    public static String A0y(byte[] bArr, int i, int i2) {
        return new String(bArr, i, i2, StandardCharsets.ISO_8859_1);
    }

    public static String A0z(String[] strArr, int i) {
        return strArr[i].trim();
    }

    public static ByteBuffer A10(int i, int i2) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i);
        byteBufferAllocate.putInt(i2);
        return byteBufferAllocate;
    }

    public static FloatBuffer A11(float[] fArr, int i) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer = byteBufferAllocateDirect.asFloatBuffer();
        floatBufferAsFloatBuffer.put(fArr);
        return floatBufferAsFloatBuffer;
    }

    public static GeneralSecurityException A12(PjK pjK) {
        return new GeneralSecurityException(AbstractC10760Rg.A0V("Unable to parse OutputPrefixType: ", pjK.A01()));
    }

    public static GeneralSecurityException A13(Object obj, String str, StringBuilder sb) {
        sb.append(str);
        sb.append(obj);
        sb.append(" available");
        return new GeneralSecurityException(sb.toString());
    }

    public static GeneralSecurityException A14(Object obj, String str, StringBuilder sb) {
        sb.append(str);
        sb.append(obj);
        return new GeneralSecurityException(sb.toString());
    }

    public static HashSet A15() {
        return AbstractC23750vr.A05("ANTI_VALENTINES", "AVATAR_ANGER", "AVATAR_CRY", "AVATAR_LAUGH", "AVATAR_LOVE", "CELEBRATION", "FIRE", "GIFT_WRAP", "HALLOWEEN", "LOVE", "NEW_YEARS", "NOM_NOM_DASH", "NONE", "VALENTINES_DAY");
    }

    public static HashSet A16(Object obj, Object[] objArr, int i, int i2, int i3) {
        System.arraycopy(obj, i, objArr, i2, i3);
        return AbstractC23750vr.A05(objArr);
    }

    public static Map A17(InterfaceC56158Rwx interfaceC56158Rwx, long j) {
        Map mapA3s = interfaceC56158Rwx.A3s();
        mapA3s.put("timestamp", String.valueOf(j));
        return mapA3s;
    }

    public static CancellationException A18() {
        return new CancellationException("Invalid camera session");
    }

    public static C0MK A19(Object obj) {
        return new C0MK(obj, obj, obj);
    }

    public static C53918Qir A1A(String str, String str2) {
        C111865Md c111865Md = C53918Qir.A03;
        return new C53918Qir(C111865Md.A03(str), C111865Md.A03(str2));
    }

    public static short A1B(short[] sArr, int i, int i2, int i3, int i4) {
        return (short) (((sArr[i] * (i2 - i3)) + (sArr[i4] * i3)) / i2);
    }

    public static void A1C() {
        GLES20.glTexParameterf(36197, 10241, 9728.0f);
        GLES20.glTexParameterf(36197, 10240, 9729.0f);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
    }

    public static void A1D() {
        ThreadUtils.checkThread(Layer.TAG);
    }

    public static void A1E() {
        ThreadUtils.checkThread("Mbgl-Source");
    }

    public static void A1F(int i) {
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glBindTexture(i, 0);
    }

    public static void A1G(int i, int i2, char[] cArr, int i3) {
        int i4 = i | i2;
        cArr[i3] = (char) ((i4 >>> 10) + 55232);
        cArr[i3 + 1] = (char) ((i4 & 1023) + 56320);
    }

    public static void A1H(int i, byte[] bArr) {
        bArr[3] = (byte) (((i >> 11) & 3) | (bArr[3] & 252));
        bArr[4] = (byte) ((i >> 3) & 255);
        bArr[5] = (byte) (((i & 7) << 5) | 31);
    }

    public static void A1I(MediaCodec.BufferInfo bufferInfo, Buffer buffer) {
        buffer.position(bufferInfo.offset);
        buffer.limit(bufferInfo.offset + bufferInfo.size);
    }

    public static void A1J(MediaCodec.CodecException codecException, AbstractMap abstractMap) {
        abstractMap.put("codec_error_code", String.valueOf(codecException.getErrorCode()));
        abstractMap.put("isRecoverable", String.valueOf(codecException.isRecoverable()));
        abstractMap.put("isTransient", String.valueOf(codecException.isTransient()));
    }

    public static void A1K(Uri uri, StringBuilder sb, boolean z) {
        sb.append(z);
        sb.append(" path is: ");
        sb.append(uri.getPath());
        sb.append(" is readable: ");
        sb.append(new File(uri.getPath()).canRead());
        sb.append(" is writable: ");
        sb.append(new File(uri.getPath()).canWrite());
        sb.append(" file size in bytes: ");
    }

    public static void A1L(Handler handler) {
        handler.removeMessages(2);
        handler.sendEmptyMessageDelayed(2, 200L);
    }

    public static void A1M(Handler handler, Runnable runnable) {
        handler.postDelayed(runnable, TimeUnit.SECONDS.toMillis(4L));
    }

    public static void A1N(SpannableString spannableString, Object obj) {
        spannableString.setSpan(obj, 0, spannableString.length(), 33);
    }

    public static void A1O(TransformMatrixParams transformMatrixParams, TransformMatrixParams transformMatrixParams2, float f) {
        transformMatrixParams.A09 = f;
        transformMatrixParams.A00 = transformMatrixParams2.A00;
        transformMatrixParams.A0F = transformMatrixParams2.A0F;
        transformMatrixParams.A0G = transformMatrixParams2.A0G;
        transformMatrixParams.A03 = transformMatrixParams2.A03;
        transformMatrixParams.A02 = transformMatrixParams2.A02;
        transformMatrixParams.A04 = transformMatrixParams2.A04;
        transformMatrixParams.A05 = transformMatrixParams2.A05;
        transformMatrixParams.A01 = transformMatrixParams2.A01;
    }

    public static void A1P(ImmutableMap.Builder builder, Object obj, long j) {
        builder.put(Long.valueOf(j), obj);
    }

    public static void A1Q(C51991PRg c51991PRg) {
        int i = c51991PRg.A00;
        if (i > 0) {
            int[] iArr = c51991PRg.A01;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    public static void A1R(JsonReader jsonReader) {
        jsonReader.A03 = 0;
        int[] iArr = jsonReader.A09;
        int i = jsonReader.A06 - 1;
        iArr[i] = iArr[i] + 1;
    }

    public static void A1S(Class cls) throws ClassNotFoundException {
        Class.forName(cls.getName(), true, cls.getClassLoader());
    }

    public static void A1T(Object obj, String str, StringBuilder sb) {
        sb.append(str);
        sb.append(new C08O(obj.getClass()));
    }

    public static void A1U(String str, int i, String str2) {
        AbstractC116545dq.A04(str2, AbstractC10760Rg.A0V(str, i));
    }

    public static void A1V(String str, String str2, String str3) {
        AbstractC116545dq.A04(str3, AbstractC10760Rg.A0Z(str, str2));
    }

    public static void A1W(StringBuilder sb) {
        sb.append("uniform sampler2D y_tex;\n");
        sb.append("uniform sampler2D u_tex;\n");
        sb.append("uniform sampler2D v_tex;\n");
        sb.append("vec4 sample(vec2 p) {\n");
        sb.append("  float y = texture2D(y_tex, p).r * 1.16438;\n");
        sb.append("  float u = texture2D(u_tex, p).r;\n");
        sb.append("  float v = texture2D(v_tex, p).r;\n");
        sb.append("  return vec4(y + 1.59603 * v - 0.874202,\n");
        sb.append("    y - 0.391762 * u - 0.812968 * v + 0.531668,\n");
        sb.append("    y + 2.01723 * u - 1.08563, 1);\n");
        sb.append("}\n");
    }

    public static void A1X(ReadWriteLock readWriteLock) {
        readWriteLock.writeLock().unlock();
    }

    public static boolean A1Y(Parcel parcel, Object obj) {
        obj.getClass().getClassLoader();
        return parcel.readInt() == 1;
    }

    public static boolean A1Z(C133336Oj c133336Oj, int i) {
        c133336Oj.A07(i);
        return c133336Oj.A0C();
    }

    public static boolean A1a(C53393QFe c53393QFe, AbstractC53883Qhv abstractC53883Qhv) {
        Object objA05 = abstractC53883Qhv.A05(c53393QFe);
        C06D.A02(objA05);
        return ((Boolean) objA05).booleanValue();
    }

    public static boolean A1b(C52378PmG c52378PmG, C53719QZa c53719QZa) {
        Object objA00 = c53719QZa.A00(c52378PmG);
        C06D.A02(objA00);
        return ((Boolean) objA00).booleanValue();
    }
}
