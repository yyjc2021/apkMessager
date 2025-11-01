package p000X;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.facebook.fury.context.ReqContext;
import com.facebook.iabeventlogging.model.IABEvent;
import com.facebook.messaging.location.picker.NearbyPlacesView;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.papaya.store.Property;
import com.facebook.photos.creativeediting.model.RelativeImageOverlayParams;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.react.bridge.UnexpectedNativeTypeException;
import com.facebook.videocodec.effects.persistence.common.PersistedGLRenderer;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.facebookpay.offsite.models.message.PaymentDetailChangeTypes$Companion;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.location.CompassListener;
import com.mapbox.mapboxsdk.location.LocationComponent;
import com.mapbox.mapboxsdk.location.OnCameraMoveInvalidateListener;
import com.mapbox.mapboxsdk.location.OnCameraTrackingChangedListener;
import com.mapbox.mapboxsdk.location.OnLocationStaleListener;
import com.mapbox.mapboxsdk.location.OnRenderModeChangedListener;
import com.mapbox.mapboxsdk.maps.MapKeyListener;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import com.mapbox.mapboxsdk.maps.MapboxMapOptions;
import com.mapbox.mapboxsdk.maps.UiSettings;
import com.mapbox.mapboxsdk.style.expressions.Expression;
import java.lang.reflect.Executable;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.UUID;
import java.util.regex.Matcher;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC50865Og0;
import p000X.AnonymousClass001;

/* renamed from: X.Og2 */
/* loaded from: classes10.dex */
public abstract class AbstractC50867Og2 {
    public static byte A00(int i, long j) {
        return (byte) ((i >>> ((int) ((j & 3) << 3))) & 255);
    }

    public static char A01(IABEvent iABEvent, StringBuilder sb) {
        sb.append(", iabSessionId='");
        sb.append(iABEvent.A03);
        sb.append('\'');
        sb.append(", eventTs=");
        return '\'';
    }

    public static float A02(int i) {
        if (i != 0) {
            return i != 1 ? 0.92f : 0.5f;
        }
        return 0.08f;
    }

    public static float A03(int i) {
        if (i == 0) {
            return 0.05f;
        }
        if (i != 1) {
            return i != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.5f;
    }

    public static float A04(int i, float f) {
        return Math.max(0.0f, Math.min(f / i, 0.95f));
    }

    public static int A05(int i, int i2, int i3) {
        int i4 = (i & 3) << 3;
        return ((i3 & 255) << i4) | (i2 & ((255 << i4) ^ (-1)));
    }

    public static int A06(int i, int i2, int i3, int i4) {
        double d = i2;
        double d2 = i3 - 128;
        double d3 = i4 - 128;
        int i5 = (int) (d + (d3 * 1.772d));
        return (((byte) (255 - (i & 255))) << 24) | (Math.max(0, Math.min((int) (d + (d2 * 1.402d)), 255)) << 16) | (Math.max(0, Math.min((int) ((d - (d3 * 0.34414d)) - (d2 * 0.71414d)), 255)) << 8) | Math.max(0, Math.min(i5, 255));
    }

    public static int A07(MediaMetadataRetriever mediaMetadataRetriever, int i) {
        Integer numA03;
        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(i);
        if (strExtractMetadata == null || (numA03 = C1TD.A03(strExtractMetadata)) == null) {
            return 0;
        }
        return numA03.intValue();
    }

    public static int A08(TextPaint textPaint) {
        C24750yX.A0G(textPaint, 0);
        return JD7.A00(QBS.A00, textPaint, " ", -1, 1).getHeight();
    }

    public static int A09(C6OJ c6oj, int i, int i2) {
        int iA0E = c6oj.A0E();
        if (i != 4 || i2 != 0) {
            return iA0E;
        }
        return (((iA0E >> 24) & 255) << 21) | (iA0E & 255) | (((iA0E >> 8) & 255) << 7) | (((iA0E >> 16) & 255) << 14);
    }

    public static int A0A(C6OJ c6oj, ByteBuffer byteBuffer, int i) {
        short sA0T = c6oj.A0T();
        short sA0T2 = c6oj.A0T();
        short sA0T3 = c6oj.A0T();
        short sA0T4 = c6oj.A0T();
        short sA0T5 = c6oj.A0T();
        short sA0T6 = c6oj.A0T();
        short sA0T7 = c6oj.A0T();
        short sA0T8 = c6oj.A0T();
        long jA0L = c6oj.A0L();
        long jA0L2 = c6oj.A0L();
        byteBuffer.position(1);
        byteBuffer.putShort(sA0T5);
        byteBuffer.putShort(sA0T6);
        byteBuffer.putShort(sA0T);
        byteBuffer.putShort(sA0T2);
        byteBuffer.putShort(sA0T3);
        byteBuffer.putShort(sA0T4);
        byteBuffer.putShort(sA0T7);
        byteBuffer.putShort(sA0T8);
        byteBuffer.putShort((short) (jA0L / 10000));
        byteBuffer.putShort((short) (jA0L2 / 10000));
        return i;
    }

    public static int A0B(byte[] bArr) {
        return ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
    }

    public static int A0C(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    public static int A0D(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public static long A0E(long j) {
        return (((j >> 24) & 255) << 21) | (j & 255) | (((j >> 8) & 255) << 7) | (((j >> 16) & 255) << 14);
    }

    public static long A0F(long j, long j2, int i) {
        long j3 = j << i;
        BigInteger bigInteger = C54030Qma.A00;
        long j4 = j3 & KeyPairVersion.UINT32MAX;
        long j5 = j3 >>> 32;
        long j6 = j2 & KeyPairVersion.UINT32MAX;
        long j7 = j2 >>> 32;
        long j8 = j5 * j7;
        long j9 = j7 * j4;
        return j8 + ((((j5 * j6) + ((j4 * j6) >>> 32)) + (KeyPairVersion.UINT32MAX & j9)) >>> 32) + (j9 >>> 32);
    }

    public static long A0G(C133336Oj c133336Oj, long j) {
        c133336Oj.A07(1);
        long jA03 = j | (c133336Oj.A03(15) << 15) | c133336Oj.A03(15);
        c133336Oj.A07(1);
        return jA03;
    }

    public static long A0H(Matcher matcher) {
        return (Long.parseLong(matcher.group(1)) * 60 * 60 * 1000000) + (Long.parseLong(matcher.group(2)) * 60 * 1000000) + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(4)) * 10000);
    }

    public static long A0I(byte[] bArr, int i) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48) | ((bArr[i + 7] & 255) << 56);
    }

    public static long A0J(byte[] bArr, int i) {
        return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    public static long A0K(char[] cArr, int i) {
        return (cArr[i + 7] << 48) | cArr[i + 4] | (cArr[i + 5] << 16) | (cArr[i + 6] << 32);
    }

    public static PointF A0L(MapKeyListener mapKeyListener, UiSettings uiSettings) {
        return new PointF(uiSettings.getWidth() / 2.0f, mapKeyListener.uiSettings.getHeight() / 2.0f);
    }

    public static Rect A0M(C6OJ c6oj) {
        int iA0B = c6oj.A0B();
        int iA0B2 = c6oj.A0B();
        int i = (iA0B << 4) | (iA0B2 >> 4);
        int iA0B3 = ((iA0B2 & 15) << 8) | c6oj.A0B();
        int iA0B4 = c6oj.A0B();
        int iA0B5 = c6oj.A0B();
        return new Rect(i, (iA0B4 << 4) | (iA0B5 >> 4), iA0B3 + 1, (c6oj.A0B() | ((iA0B5 & 15) << 8)) + 1);
    }

    public static MediaFormat A0N(C201689hd c201689hd) {
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", c201689hd.A05, c201689hd.A01);
        mediaFormatCreateAudioFormat.setInteger("aac-profile", 1);
        mediaFormatCreateAudioFormat.setInteger(TraceFieldType.Bitrate, 64000);
        return mediaFormatCreateAudioFormat;
    }

    public static C133136No A0O(C133336Oj c133336Oj, C6OJ c6oj, String str) {
        c133336Oj.A04();
        c6oj.A0X(c133336Oj.A02());
        C133136No c133136No = new C133136No();
        c133136No.A0W = str;
        return c133136No;
    }

    public static InterfaceC55897Rrz A0P(InterfaceC55897Rrz interfaceC55897Rrz) {
        C24750yX.A0G(interfaceC55897Rrz, 0);
        return interfaceC55897Rrz instanceof InterfaceC165187nV ? interfaceC55897Rrz : new R4B(interfaceC55897Rrz);
    }

    public static RelativeImageOverlayParams A0Q(InterfaceC76673fl interfaceC76673fl, PersistedGLRenderer persistedGLRenderer, int i) {
        Context context = (Context) AbstractC272018e.A09(interfaceC76673fl, 66026);
        C24750yX.A0G(context, i);
        C32964Fg8 c32964Fg8 = (C32964Fg8) C28231Dh.A01(context, 99727);
        String str = persistedGLRenderer.A00;
        C24750yX.A0C(str);
        return (RelativeImageOverlayParams) c32964Fg8.A01(str, RelativeImageOverlayParams.class);
    }

    public static UnexpectedNativeTypeException A0R(Class cls, String str, String str2) {
        String strA13 = AbstractC10760Rg.A13("Value for ", str, " cannot be cast from ", str2, " to ", cls.getSimpleName());
        C24750yX.A0G(strA13, 1);
        return new UnexpectedNativeTypeException(strA13);
    }

    public static Expression A0S(Object obj, Object obj2, AbstractMap abstractMap) {
        abstractMap.put(obj, obj2);
        return new Expression("collator", new Expression.ExpressionMap(abstractMap));
    }

    public static IllegalStateException A0T(Object obj, int[] iArr, int i) {
        return new IllegalStateException(AbstractC10760Rg.A0F(iArr[i], "Source subfield ", " is present but null: ", obj.toString()));
    }

    public static Integer A0U(long j) {
        int iA00 = C1TD.A00(((j >> 24) & 255) ^ 255);
        int iA002 = C1TD.A00((j >> 16) & 255);
        return Integer.valueOf(Color.argb(iA00, C1TD.A00(j & 255), C1TD.A00((j >> 8) & 255), iA002));
    }

    public static StringBuilder A0V(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(Character.toLowerCase(str.charAt(0)));
        return sb;
    }

    public static ByteBuffer A0W(ByteBuffer byteBuffer) {
        return byteBuffer == null ? ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN) : byteBuffer;
    }

    public static Charset A0X(C6OJ c6oj, byte[] bArr, int i, int i2) {
        c6oj.A0Z(bArr, i + i2);
        c6oj.A0X(i);
        Charset charsetA0R = c6oj.A0R();
        return charsetA0R == null ? StandardCharsets.UTF_8 : charsetA0R;
    }

    public static HashSet A0Y() {
        return AbstractC23750vr.A05("ARTS", "BARS_AND_NIGHTLIFE", "COFFEE_SHOPS", "EDUCATION", "ENTERTAINMENT", "FITNESS_AND_RECREATION", "HEALTHCARE", "HOME_IMPROVEMENT", "LOCAL_SERVICES", "LODGING", "OUTDOORS", "PARENTING", "PERSONAL_CARE", "PETS", "PROFESSIONAL_SERVICES", "RESTAURANTS", "SHOPPING", "SIGHTS", "SWEETS", "TOURS", "TRANSPORTATION");
    }

    public static HashSet A0Z() {
        return AbstractC23750vr.A05("DATING", "EVENT", "FBM_ROOMS_IN_INBOX", "FRIEND_JOINUPS", "GENERIC", "GROUP", "IG_THREADS_APP_HANGOUTS", "INSTAGRAM", "LIVE_AUDIO", "LIVE_TO_ROOMS", "LIVE_WITH", "MESSENGER", "MESSENGER_V2", "ORIGAMI_RESEARCH", "RECRUITING", "ROBOTICS", "WORKPLACE", "WORKPLACE_GROUP", "WORKPLACE_MEETING", "WORKPLACE_TEAMWORKS");
    }

    public static HashSet A0a() {
        return AbstractC23750vr.A05("CAROUSEL", "DEFAULT", "DROPDOWN_MENU", "DYNAMIC_GRID", "GRID", "HEADER_PILLS", "HORIZONTAL_LIST_OF_VIDEOS", "IG_GRID", "LIST_OF_VIDEOS", "MOVIE_WITH_DETAILS", "PRECALL_DISCOVERY_PREVIEW", "ROW", "SPOTLIGHT", "TRAILER");
    }

    public static HashSet A0b() {
        return AbstractC23750vr.A05("ADDRESS", "ANSWER", "CITY_MENTION", "DEFAULT", PaymentDetailChangeTypes$Companion.EMAIL, "EVENT_CATEGORY", "HUMAN_REVIEW_ENABLED_", "NICKNAME", PaymentDetailChangeTypes$Companion.PHONE_NUMBER, "PHOTO", "PII_LOGGING_ENABLED_", "SHOPPING_ITEM", "TODO", "WEB_LINK", "WORKPLACE_FILE");
    }

    public static HashSet A0c() {
        return AbstractC23750vr.A05("CONNECTED_TO_PARENT_EVENT", "DECLINED", "GOING", "HOST", "INTERESTED", "INVITED", "MAYBED", "NOT_INTERESTED", "POE_FREE_ACCESS_ACCEPTED", "POE_PURCHASED", "PREVIEW", "REMOVED", "SAVER", "SHARED_BUT_NOT_CONNECTED", "TICKET_HOLDER");
    }

    public static HashSet A0d() {
        return AbstractC23750vr.A05("COPY_LINK", "COWATCH_CONNECTED", "COWATCH_UNCONNECTED", "DISCORD", "FACEBOOK", "INSTAGRAM_DIRECT", "KAKAO_TALK", "LINE", "MESSENGER", "NATIVE_SHARESHEET", "PINTEREST", "REDDIT", "SHARE_AFTER_LIVE_WITH_RTJ", "SHARE_NOW", "SHARE_TO_GROUP", "SMS", "SNAPCHAT", "TELEGRAM", "THREADS", "TWITTER", "VIBER", "WHATSAPP", "WRITE_POST");
    }

    public static HashSet A0e() {
        return AbstractC23750vr.A05("BCMP_PROFILE", "CATALOG_PRODUCT_COLLECTION", "CITY", "COUNTRY", "EVENT", "GROUP", "HASHTAG", "HASHTAG_GROUP", "INSTAGRAM_BRANDED_CONTENT_CAN_BE_TAGGED", "INSTAGRAM_BRANDED_CONTENT_CAN_TAG", "INSTAGRAM_PARTNERSHIP_ADS_ELIGIBLE", "PAGE", "PAGE_CATALOG_PRODUCT_ITEM", "PLACE", "STATE_PROVINCE", "USER");
    }

    public static HashSet A0f() {
        return AbstractC23750vr.A05("BUTTON_LINK", "CHECK_BOX", "DEEPLINK", "EMAIL_ADDRESS", "GROUP", "NONE", PaymentDetailChangeTypes$Companion.PHONE_NUMBER, "SELECT", "TEXT", "TEXT_MULTILINE", "TEXT_MULTILINE_CHAR_LIMIT", "TEXT_WITH_CLEARBUTTON", "TEXT_WITH_ENTITIES", "URL", "WHATSAPP_NUMBER");
    }

    public static HashSet A0g() {
        return AbstractC23750vr.A05("ADMISSION", "CHAT_CREATION", "CLASS_ADDITIONAL_DETAILS", "COURSE_ADD_CLASSES", "CREATE_CHAT", "DESCRIPTION", "EVENT_DETAILS", "EVENT_TEMPLATE", "LOCATION", "ONLINE_FORMAT", "PREVIEW", "WORK_EVENT_DETAILS", "WORK_LOCATION", "WORK_SETTINGS");
    }

    public static HashSet A0h() {
        return AbstractC23750vr.A05("ADDRESS", "CITY", "COMPANY_NAME", "COUNTRY", "DATE_TIME", "DEFAULT", "DOB", PaymentDetailChangeTypes$Companion.EMAIL, "FIRST_NAME", "FOCUS_MODE", "FULL_NAME", "JOB_TITLE", "LAST_NAME", "NUMERIC", "SLIDER", "STATE", "ZIP_NUMERIC");
    }

    public static HashSet A0i() {
        return AbstractC23750vr.A05("CITY", "COUNTRY", "COUNTRY_GROUP", "CUSTOM_LOCATION", "ELECTORAL_DISTRICT", "GEO_ENTITY_IDS", "LARGE_GEO_AREA", "LOCATION_CLUSTER_IDS", "MARKET", "MEDIUM_GEO_AREA", "METRO_AREA", "NEIGHBORHOOD", "PLACE", "REGION", "SMALL_GEO_AREA", "SUBCITY", "SUBNEIGHBORHOOD", "ZIP");
    }

    public static HashSet A0j() {
        return AbstractC23750vr.A05("BOOKER", "BOOKING_BUG", "EXTERNAL_LINK", "FACEBOOK_APPOINTMENT", "FRONT_DESK", "FUTURE_PARTNER_REQUEST", "GOOGLE_CALENDAR", "HOME_ADVISOR", "LOCAL_DEV_PLATFORM", "MICROSOFT_BOOKINGS", "MINDBODY", "MYTIME", "REQUEST_TIME", "SETSTER", "SIMPLY_BOOK_ME");
    }

    public static HashSet A0k() {
        return AbstractC23750vr.A05("CALENDAR_POST_TAB", "CALENDAR_TAB_HEADER_CREATE_BUTTON", "CALENDAR_TAB_MOMENTS_VIEW", "COMPLETED", "COMPOSER", "HOME", "INBOX_TAB", "MORE_TOOLS", "NOT_STARTED", "PAGE_TIMELINE", "POSTS_TAB", "PRESENCE_SWITCHER", "THANK_YOU_DISPLAYED", "UPDATES_CARD", "WELCOME_PAGE");
    }

    public static HashSet A0l() {
        return AbstractC23750vr.A05(PaymentDetailChangeTypes$Companion.EMAIL, "EVENT_TICKET", "FIRST_PARTY", "FOLLOW_PAGE", "GROUP", "LEAD_GEN", "MESSENGER", "MOBILE_CENTER", "PHONE_CALL", "SHOP_ON_FACEBOOK", "VIEW_INVENTORY", "VIEW_SHOP", "WEBSITE", "WHATSAPP_MESSAGE");
    }

    public static HashSet A0m() {
        return AbstractC23750vr.A05("GOING", "HIDDEN_REASON", "INELIGIBLE_FOR_EVENT", "INVITABLE", "INVITABLE_FOF", "INVITED", "MAYBE", "NOT_FRIEND", "NOT_GOING", "NOT_GROUP_FRIEND", "NOT_GROUP_MEMBER", "OVER_LIMIT", "REMOVED", "SUBSCRIBED", OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, "VIEWER_SELF");
    }

    public static UUID A0n(byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        return new UUID(byteBufferWrap.getLong(), byteBufferWrap.getLong());
    }

    public static void A0o(Context context, Paint paint, int i) {
        paint.setColor(i);
        paint.setTextAlign(Paint.Align.LEFT);
        paint.setTypeface(Typeface.createFromAsset(context.getAssets(), "fonts/FacebookSans_A_HeIt.ttf"));
    }

    public static void A0p(SpannableStringBuilder spannableStringBuilder, int i) {
        if (spannableStringBuilder.length() <= 0 || spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != i) {
            return;
        }
        spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
    }

    public static void A0q(Fragment fragment, NearbyPlacesView nearbyPlacesView, int i) {
        String string = fragment.getString(i);
        nearbyPlacesView.A01.setVisibility(8);
        nearbyPlacesView.A00.setVisibility(8);
        TextView textView = (TextView) nearbyPlacesView.A06.A01();
        textView.setVisibility(0);
        textView.setText(string);
    }

    public static void A0r(C133336Oj c133336Oj) {
        int iA03 = c133336Oj.A03(4);
        int iA032 = c133336Oj.A03(4);
        c133336Oj.A07(iA03 + 1);
        c133336Oj.A07(iA032 + 1);
    }

    public static void A0s(C6OJ c6oj, int i) {
        c6oj.A0V(7);
        byte[] bArr = c6oj.A02;
        bArr[0] = -84;
        bArr[1] = 64;
        bArr[2] = -1;
        bArr[3] = -1;
        bArr[4] = (byte) ((i >> 16) & 255);
        bArr[5] = (byte) ((i >> 8) & 255);
        bArr[6] = (byte) (i & 255);
    }

    public static void A0t(C6OJ c6oj, long j) {
        byte[] bArr = c6oj.A02;
        int i = c6oj.A00;
        bArr[i - 4] = (byte) (j & 255);
        bArr[i - 3] = (byte) ((j >>> 8) & 255);
        bArr[i - 2] = (byte) ((j >>> 16) & 255);
        bArr[i - 1] = (byte) ((j >>> 24) & 255);
    }

    public static void A0u(C6OJ c6oj, int[] iArr) {
        int iA0B = c6oj.A0B();
        int iA0B2 = c6oj.A0B();
        double d = iA0B2;
        double dA0B = c6oj.A0B() - 128;
        double dA0B2 = c6oj.A0B() - 128;
        iArr[iA0B] = Math.max(0, Math.min((int) (d + (dA0B2 * 1.772d)), 255)) | (Math.max(0, Math.min((int) ((d - (dA0B2 * 0.34414d)) - (dA0B * 0.71414d)), 255)) << 8) | (c6oj.A0B() << 24) | (Math.max(0, Math.min((int) (d + (dA0B * 1.402d)), 255)) << 16);
    }

    public static void A0v(AbstractC09640Lv abstractC09640Lv, C62112rg c62112rg, Double d, double d2) {
        abstractC09640Lv.A04("se_lat", d);
        abstractC09640Lv.A04("se_lng", Double.valueOf(d2));
        c62112rg.A7h(abstractC09640Lv, "bounding_box");
    }

    public static void A0w(AbstractC09640Lv abstractC09640Lv, C184678mN c184678mN) {
        abstractC09640Lv.A06("enter_ts", Long.valueOf(c184678mN.A01));
        abstractC09640Lv.A06("exit_ts", Long.valueOf(c184678mN.A00));
    }

    public static void A0x(C209519xh c209519xh, AbstractMap abstractMap, float f) {
        abstractMap.put("render_audio_frame_size_ms", String.valueOf(Math.round(f)));
        abstractMap.put("render_audio_num_frames", String.valueOf(c209519xh.A0E));
    }

    public static void A0y(ReqContext reqContext, JSONObject jSONObject) throws JSONException {
        jSONObject.put("req_context_flag_current_tid", reqContext.getCurrentTid());
        jSONObject.put("req_context_flag_parent_tid", reqContext.getParentTid());
        jSONObject.put("req_context_flag_current_seq_id", reqContext.getCurrentSeqId());
        jSONObject.put("req_context_flag_parent_seq_id", reqContext.getParentSeqId());
    }

    public static void A0z(ImmutableMap.Builder builder, ImmutableMap.Builder builder2, ImmutableMap.Builder builder3) {
        builder2.put(-10L, new Property(-10L, builder.build(), EnumC52204Pfr.A0A));
        builder2.put(-9L, new Property(-9L, builder3.build(), EnumC52204Pfr.A0C));
    }

    public static void A10(ImmutableMap.Builder builder, ImmutableMap.Builder builder2, ImmutableMap.Builder builder3, ImmutableMap.Builder builder4, ImmutableMap.Builder builder5) {
        builder2.put(-11L, new Property(-11L, builder.build(), EnumC52204Pfr.A0E));
        builder2.put(-14L, new Property(-14L, builder3.build(), EnumC52204Pfr.A0B));
        builder2.put(-13L, new Property(-13L, builder4.build(), EnumC52204Pfr.A0D));
        builder2.put(-15L, new Property(-15L, builder5.build(), EnumC52204Pfr.A0F));
        ImmutableMap immutableMap = AbstractC51808P3q.A00;
    }

    public static void A11(LocationComponent locationComponent) {
        locationComponent.onCameraMoveListener = new MapboxMap.OnCameraMoveListener() { // from class: com.mapbox.mapboxsdk.location.LocationComponent.1
            public C04421() {
            }

            @Override // com.mapbox.mapboxsdk.maps.MapboxMap.OnCameraMoveListener
            public void onCameraMove() {
                LocationComponent.this.updateLayerOffsets(false);
            }
        };
        locationComponent.onCameraIdleListener = new MapboxMap.OnCameraIdleListener() { // from class: com.mapbox.mapboxsdk.location.LocationComponent.2
            public C04442() {
            }

            @Override // com.mapbox.mapboxsdk.maps.MapboxMap.OnCameraIdleListener
            public void onCameraIdle() {
                LocationComponent.this.updateLayerOffsets(false);
            }
        };
        locationComponent.onMapClickListener = new MapboxMap.OnMapClickListener() { // from class: com.mapbox.mapboxsdk.location.LocationComponent.3
            public C04453() {
            }

            @Override // com.mapbox.mapboxsdk.maps.MapboxMap.OnMapClickListener
            public boolean onMapClick(LatLng latLng) {
                if (LocationComponent.this.onLocationClickListeners.isEmpty() || !LocationComponent.this.locationLayerController.onMapClick(latLng)) {
                    return false;
                }
                Iterator it = LocationComponent.this.onLocationClickListeners.iterator();
                while (it.hasNext()) {
                    ((OnLocationClickListener) it.next()).onLocationComponentClick();
                }
                return true;
            }
        };
        locationComponent.onMapLongClickListener = new MapboxMap.OnMapLongClickListener() { // from class: com.mapbox.mapboxsdk.location.LocationComponent.4
            public C04464() {
            }

            @Override // com.mapbox.mapboxsdk.maps.MapboxMap.OnMapLongClickListener
            public boolean onMapLongClick(LatLng latLng) {
                if (LocationComponent.this.onLocationLongClickListeners.isEmpty() || !LocationComponent.this.locationLayerController.onMapClick(latLng)) {
                    return false;
                }
                Iterator it = LocationComponent.this.onLocationLongClickListeners.iterator();
                while (it.hasNext()) {
                    ((OnLocationLongClickListener) it.next()).onLocationComponentLongClick();
                }
                return true;
            }
        };
        locationComponent.onLocationStaleListener = new OnLocationStaleListener() { // from class: com.mapbox.mapboxsdk.location.LocationComponent.5
            public C04475() {
            }

            @Override // com.mapbox.mapboxsdk.location.OnLocationStaleListener
            public void onStaleStateChange(boolean z) {
                LocationComponent.this.locationLayerController.setLocationsStale(z);
                Iterator it = LocationComponent.this.onLocationStaleListeners.iterator();
                while (it.hasNext()) {
                    ((OnLocationStaleListener) it.next()).onStaleStateChange(z);
                }
            }
        };
        locationComponent.onCameraMoveInvalidateListener = new OnCameraMoveInvalidateListener() { // from class: com.mapbox.mapboxsdk.location.LocationComponent.6
            public C04486() {
            }

            @Override // com.mapbox.mapboxsdk.location.OnCameraMoveInvalidateListener
            public void onInvalidateCameraMove() {
                LocationComponent.this.onCameraMoveListener.onCameraMove();
            }
        };
        locationComponent.compassListener = new CompassListener() { // from class: com.mapbox.mapboxsdk.location.LocationComponent.7
            public C04497() {
            }

            @Override // com.mapbox.mapboxsdk.location.CompassListener
            public void onCompassAccuracyChange(int i) {
            }

            @Override // com.mapbox.mapboxsdk.location.CompassListener
            public void onCompassChanged(float f) {
                LocationComponent.this.updateCompassHeading(f);
            }
        };
        locationComponent.cameraTrackingChangedListener = new OnCameraTrackingChangedListener() { // from class: com.mapbox.mapboxsdk.location.LocationComponent.8
            public C04508() {
            }

            @Override // com.mapbox.mapboxsdk.location.OnCameraTrackingChangedListener
            public void onCameraTrackingChanged(int i) {
                LocationComponent.this.locationAnimatorCoordinator.cancelZoomAnimation();
                LocationComponent.this.locationAnimatorCoordinator.cancelTiltAnimation();
                LocationComponent.this.updateAnimatorListenerHolders();
                LocationComponent locationComponent2 = LocationComponent.this;
                locationComponent2.locationAnimatorCoordinator.resetAllCameraAnimations(AbstractC50865Og0.A0Y(locationComponent2.mapboxMap), AnonymousClass001.A1P(LocationComponent.this.locationCameraController.cameraMode, 36));
                Iterator it = LocationComponent.this.onCameraTrackingChangedListeners.iterator();
                while (it.hasNext()) {
                    ((OnCameraTrackingChangedListener) it.next()).onCameraTrackingChanged(i);
                }
            }

            @Override // com.mapbox.mapboxsdk.location.OnCameraTrackingChangedListener
            public void onCameraTrackingDismissed() {
                Iterator it = LocationComponent.this.onCameraTrackingChangedListeners.iterator();
                while (it.hasNext()) {
                    ((OnCameraTrackingChangedListener) it.next()).onCameraTrackingDismissed();
                }
            }
        };
        locationComponent.renderModeChangedListener = new OnRenderModeChangedListener() { // from class: com.mapbox.mapboxsdk.location.LocationComponent.9
            public C04519() {
            }

            @Override // com.mapbox.mapboxsdk.location.OnRenderModeChangedListener
            public void onRenderModeChanged(int i) {
                LocationComponent.this.updateAnimatorListenerHolders();
                Iterator it = LocationComponent.this.onRenderModeChangedListeners.iterator();
                while (it.hasNext()) {
                    ((OnRenderModeChangedListener) it.next()).onRenderModeChanged(i);
                }
            }
        };
    }

    public static void A12(MapboxMapOptions mapboxMapOptions) {
        mapboxMapOptions.compassEnabled = true;
        mapboxMapOptions.fadeCompassFacingNorth = true;
        mapboxMapOptions.compassGravity = 8388661;
        mapboxMapOptions.logoEnabled = true;
        mapboxMapOptions.logoGravity = 8388691;
        mapboxMapOptions.attributionTintColor = -1;
        mapboxMapOptions.attributionEnabled = true;
        mapboxMapOptions.attributionGravity = 8388691;
        mapboxMapOptions.minZoom = 0.0d;
        mapboxMapOptions.maxZoom = 25.5d;
        mapboxMapOptions.rotateGesturesEnabled = true;
        mapboxMapOptions.scrollGesturesEnabled = true;
        mapboxMapOptions.tiltGesturesEnabled = true;
        mapboxMapOptions.zoomGesturesEnabled = true;
        mapboxMapOptions.doubleTapGesturesEnabled = true;
        mapboxMapOptions.quickZoomGesturesEnabled = true;
        mapboxMapOptions.prefetchesTiles = true;
    }

    public static void A13(StringBuilder sb, int i) {
        sb.append('\\');
        sb.append((char) (((i >>> 6) & 3) + 48));
        sb.append((char) (((i >>> 3) & 7) + 48));
    }

    public static void A14(StringBuilder sb, int i, int i2, int i3, int i4) {
        sb.append(": remainingSynchronizationSamples ");
        sb.append(i);
        sb.append(", remainingSamplesAtTimestampDelta ");
        sb.append(i2);
        sb.append(", remainingSamplesInChunk ");
        sb.append(i3);
        sb.append(", remainingTimestampDeltaChanges ");
        sb.append(i4);
        sb.append(", remainingSamplesAtTimestampOffset ");
    }

    public static void A15(Executable executable, AbstractMap abstractMap, AbstractMap abstractMap2) {
        if (executable.getName().startsWith("has")) {
            abstractMap.put(executable.getName(), executable);
        } else if (executable.getName().startsWith("get")) {
            abstractMap2.put(executable.getName(), executable);
        }
    }

    public static void A16(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        byteBuffer.position(0);
        byteBuffer2.position(0);
        byteBuffer.limit(byteBuffer2.limit());
        byteBuffer.put(byteBuffer2);
    }

    public static void A17(AbstractCollection abstractCollection, long j) {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(8).order(ByteOrder.nativeOrder());
        byteBufferOrder.putLong(j);
        abstractCollection.add(byteBufferOrder.array());
    }

    public static void A18(AbstractMap abstractMap, int i) {
        abstractMap.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        abstractMap.put("bg_lime", Integer.valueOf(Color.rgb(i, 255, i)));
        abstractMap.put("bg_cyan", Integer.valueOf(Color.rgb(i, 255, 255)));
        abstractMap.put("bg_red", Integer.valueOf(Color.rgb(255, i, i)));
        abstractMap.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, i)));
        abstractMap.put("bg_magenta", Integer.valueOf(Color.rgb(255, i, 255)));
        abstractMap.put("bg_blue", Integer.valueOf(Color.rgb(i, i, 255)));
        abstractMap.put("bg_black", Integer.valueOf(Color.rgb(i, i, i)));
    }

    public static boolean A19(AbstractC51642Owp abstractC51642Owp) {
        AnonymousClass066.A00(abstractC51642Owp.A03);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36311345737567254L);
    }

    public static boolean A1A(AbstractMap abstractMap) {
        abstractMap.put("white", Integer.valueOf(Color.rgb(255, 255, 255)));
        abstractMap.put("lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        abstractMap.put("cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        abstractMap.put("red", Integer.valueOf(Color.rgb(255, 0, 0)));
        abstractMap.put("yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        abstractMap.put("magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        abstractMap.put("blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        abstractMap.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        return false;
    }

    public static byte[] A1B(C6OJ c6oj, int i, int i2) {
        byte[] bArr = new byte[i + 4];
        bArr[0] = 102;
        bArr[1] = 76;
        bArr[2] = 97;
        bArr[3] = 67;
        c6oj.A0X(i2 + 12);
        return bArr;
    }

    public static byte[] A1C(String str, Charset charset, int i) {
        int i2 = i + 52;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i2);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(i2);
        byteBufferAllocate.putShort((short) 1);
        byteBufferAllocate.putShort((short) 1);
        byteBufferAllocate.putShort((short) (str.length() * 2));
        byteBufferAllocate.put(str.getBytes(charset));
        return byteBufferAllocate.array();
    }

    public static String[] A1D() {
        return new String[]{"ANGER", "COMMENT", "COMMENT_ANGER", "COMMENT_DOWNVOTE", "COMMENT_HAHA", "COMMENT_LIKE", "COMMENT_LOVE", "COMMENT_REACTION", "COMMENT_REPLY", "COMMENT_SORRY", "COMMENT_SUPPORT", "COMMENT_UPVOTE", "COMMENT_WOW", "CONFLICT_ALERT_CONTROVERSIAL_TOPIC", "CONFLICT_ALERT_DEFAULT", "CONFLICT_ALERT_FAST_REPLIES", "CONFLICT_ALERT_HIGH_ANGER_FRACTION", "HAHA", "KEYWORD", "LIKE", "LOVE", "REACTION", "SMART_ALERT", "SORRY", "SUPPORT", "WOW"};
    }

    public static String[] A1E() {
        return new String[]{"AR_EXPERIENCES", "BUSINESS", "EDUCATION", "ENTERTAINMENT", "FAMILY", "FINANCE", "FOOD", "GAMES", "HEALTH", "HELP", "HOME_AUTOMATION", "INTERNET", "LIFESTYLE", "MUSIC", "MUSIC_AND_PODCASTS", "NEWS", "NEWS_AND_WEATHER", "OTHER", "PHOTO", "PRODUCTIVITY", "REFERENCE", "RETAIL", "SHOPPING", "SHORTCUT", "SHOW", "SOCIAL", "SPORTS"};
    }
}
