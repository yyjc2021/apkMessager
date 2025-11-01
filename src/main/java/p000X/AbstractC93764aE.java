package p000X;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Parcel;
import android.util.Base64;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.DalvikConstants;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.business.ads.plugins.whatsappnumbersharing.topsheetcontainer.WhatsAppNumberSharingTopSheetContainerImplementation;
import com.facebook.messaging.business.ads.whatsapp.model.WhatsAppNumberSharingTopSheetOpenParams;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.stickers.keyboardopenparams.StickerLSKeyboardOpenParams;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mcf.MsysError;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.stickers.model.Sticker;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.widget.text.BetterTextView;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;
import java.io.ByteArrayInputStream;
import java.nio.ByteBuffer;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* renamed from: X.4aE */
/* loaded from: classes4.dex */
public abstract class AbstractC93764aE {
    @NeverInline
    public static float A00(float f, float f2) {
        return (float) (f + ((1.0d - C7C0.A00) * f2));
    }

    public static int A01(int i) {
        switch (i) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 16;
            case 5:
                return 32;
            case 6:
                return 64;
            case 7:
                return 128;
            case 8:
                return 256;
            case 9:
                return 512;
            case 10:
                return 1024;
            case 11:
                return EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
            case 12:
                return 4096;
            case 13:
                return Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
            case 14:
                return Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
            case 15:
                return Constants.LOAD_RESULT_PGO;
            case 16:
                return 65536;
            case 17:
                return 131072;
            case 18:
                return Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED;
            case 19:
                return Constants.LOAD_RESULT_WITH_VDEX_ODEX;
            case 20:
                return Constants.LOAD_RESULT_NEED_REOPTIMIZATION;
            case 21:
                return 2097152;
            case 22:
                return 4194304;
            case 23:
                return DalvikConstants.FB4A_LINEAR_ALLOC_BUFFER_SIZE;
            default:
                return -1;
        }
    }

    public static int A02(AbstractC187648sH abstractC187648sH) {
        Preconditions.checkNotNull(abstractC187648sH);
        C24750yX.A0C(abstractC187648sH);
        return abstractC187648sH.A0B("__typename").hashCode();
    }

    public static int A03(Iterable iterable) {
        int iA00 = C03S.A00(AnonymousClass177.A1Q(iterable, 10));
        if (iA00 < 16) {
            return 16;
        }
        return iA00;
    }

    public static int A04(C132756Mc[] c132756McArr, float f) {
        C132756Mc c132756Mc = c132756McArr[0];
        return (int) (f / Math.max(1.0f, c132756Mc.A0Q / c132756Mc.A0D));
    }

    public static Intent A05(String str) {
        Intent intent = new Intent("android.intent.action.PICK", (Uri) null);
        intent.addCategory("android.intent.category.DEFAULT");
        intent.setPackage(str);
        return intent;
    }

    public static SQLiteDatabase A06(AnonymousClass473 anonymousClass473) {
        return ((C44A) C1C7.A04(anonymousClass473, 32933)).A00.AVx();
    }

    public static Uri.Builder A07(String str, String str2) {
        LruCache lruCache = C0C4.A00;
        Uri.Builder builderBuildUpon = Uri.parse("fb-messenger://community").buildUpon();
        builderBuildUpon.appendQueryParameter("group_id", str);
        builderBuildUpon.appendQueryParameter("community_id", str2);
        return builderBuildUpon;
    }

    @NeverInline
    public static FbUserSession A08(Context context) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        return C1BN.A06(interfaceC90234Iy);
    }

    public static FbUserSession A09(C41681s6 c41681s6) {
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        return C1BN.A06(interfaceC90234Iy);
    }

    public static FbUserSession A0A(Object obj) {
        FbUserSession fbUserSession = (FbUserSession) obj;
        C24750yX.A0G(fbUserSession, 1);
        return fbUserSession;
    }

    public static C0CW A0B(C0CW c0cw, int i) {
        return c0cw.A00(new C42723KIv(i));
    }

    public static AbstractC1519679d A0C(FbUserSession fbUserSession, C84793wt c84793wt) {
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        c84793wt.A07 = new C53582a8(313698419837672L);
        return (AbstractC1519679d) c1obA02.A03(c84793wt).get();
    }

    public static C1Ae A0D(C45U c45u) {
        return new C1Ae(c45u, new int[0]);
    }

    public static C273418w A0E() {
        return C273518x.A00(98390);
    }

    public static C273418w A0F() {
        return C273318u.A00(100472);
    }

    @NeverInline
    public static C186228pe A0G(Context context) {
        return new C186228pe(context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190023), 2);
    }

    public static C7A9 A0H(AbstractC187648sH abstractC187648sH, Class cls, String str) {
        AbstractC187648sH abstractC187648sHA02 = abstractC187648sH.A02(cls, str);
        if (abstractC187648sHA02 != null) {
            return new C7A9(abstractC187648sHA02.A00);
        }
        return null;
    }

    public static ParticipantInfo A0I(Cursor cursor, C100664n4 c100664n4, int i) {
        String string = cursor.getString(i);
        if (string == null) {
            return null;
        }
        return C100664n4.A00(c100664n4, c100664n4.A00.A01(string));
    }

    public static C181488gO A0J(InterfaceC21954AdD interfaceC21954AdD, C8YU c8yu, C181488gO c181488gO) {
        C8YV c8yvA00 = AbstractC202619jI.A00(c8yu);
        c8yvA00.A01(interfaceC21954AdD);
        C8YU c8yuA00 = c8yvA00.A00();
        C8Z6 c8z6 = new C8Z6(c181488gO);
        c8z6.A04 = c8yuA00;
        return new C181488gO(c8z6);
    }

    public static InterfaceC90164Io A0K() {
        C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A00(), 65552));
        return C1CO.A08();
    }

    public static MsysError A0L() {
        return new MsysError("FileManagerInitializationError", 0, null);
    }

    public static C1ZI A0M() {
        return ((C1ZH) new C271818c(16645).get()).A00("notification_instance");
    }

    @NeverInline
    public static AbstractC30253EFc A0N(C58952lF c58952lF, byte[] bArr, int i, int i2) {
        return c58952lF.B82(new C58972lH(new ByteArrayInputStream(bArr, i, i2)));
    }

    public static User A0O(UserKey userKey, AnonymousClass473 anonymousClass473) {
        return ((C48332Ba) C1C7.A05(anonymousClass473, 65744)).A00(userKey);
    }

    public static BetterTextView A0P(View view, int i) {
        return (BetterTextView) AbstractC07540Bh.A02(view, i);
    }

    public static ParcelableSecondaryData A0Q(C27797D4s c27797D4s, Integer num) {
        C2N6.A07(num, "openTab");
        c27797D4s.A02(new StickerLSKeyboardOpenParams(num));
        return c27797D4s.A01();
    }

    public static ImmutableList A0R(HT4 ht4, int i) {
        ImmutableList immutableListA0Z = ht4.A0Z(i);
        C24750yX.A0C(immutableListA0Z);
        return immutableListA0Z;
    }

    public static ImmutableList A0S(Collection collection) {
        return collection != null ? ImmutableList.copyOf(collection) : ImmutableList.m410of();
    }

    public static C96274f8 A0T(AbstractC50920Oh2 abstractC50920Oh2, Object obj) {
        C24750yX.A0G(obj, 0);
        return abstractC50920Oh2.A00;
    }

    @NeverInline
    public static Enum A0U(Enum r1, String str, JSONObject jSONObject) {
        if (jSONObject.isNull(str)) {
            return null;
        }
        return EnumHelper.A00(jSONObject.optString(str), r1);
    }

    public static Integer A0V(Sticker sticker) {
        return C24750yX.areEqual(sticker.A0F, "1107390527603029") ? C0RG.A0C : AbstractC184588mE.A00(sticker) ? C0RG.A01 : C0RG.A00;
    }

    public static String A0W(AbstractC187648sH abstractC187648sH) {
        return ((C0C9) C272118f.A01(284)).A04(Long.valueOf(abstractC187648sH.A00.optLong("expiration_timestamp_ms")), abstractC187648sH.A0A("url"), abstractC187648sH.A0A("url_fallback"), false);
    }

    @NeverInline
    public static String A0X(AbstractC187648sH abstractC187648sH, Object obj) {
        return ((C0C9) obj).A04(Long.valueOf(abstractC187648sH.A00.optLong("expiration_timestamp_ms")), abstractC187648sH.A0A("url"), abstractC187648sH.A0A("url_fallback"), false);
    }

    public static String A0Y(MJX mjx, Map map) {
        return (String) map.remove(mjx.value);
    }

    public static String A0Z(AbstractC38141kx abstractC38141kx, String str) {
        if (abstractC38141kx.A0d(str)) {
            return abstractC38141kx.A0G(str).A0K();
        }
        return null;
    }

    public static String A0a(Object obj, Map map) {
        return map.containsKey(obj) ? (String) map.get(obj) : "";
    }

    public static String A0b(String str, String str2) {
        return AbstractC10760Rg.A0a(str, str2, ')');
    }

    @NeverInline
    public static String A0c(String str, JSONObject jSONObject) {
        if (jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.optString(str);
    }

    public static String A0d(Map map) {
        String str = (String) map.remove(MJX.A0U.value);
        return str == null ? "" : str;
    }

    @NeverInline
    public static HashSet A0e(Object obj, AbstractCollection abstractCollection, HashSet hashSet) {
        if (abstractCollection.contains(obj)) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(abstractCollection);
        hashSet2.add(obj);
        return hashSet2;
    }

    public static short A0f(int i) {
        if (i == 11) {
            return (short) 2;
        }
        if (i == 20) {
            return (short) 4;
        }
        if (i == 21) {
            return (short) 8;
        }
        if (i == 30) {
            return (short) 16;
        }
        if (i == 31) {
            return (short) 32;
        }
        if (i == 40) {
            return (short) 64;
        }
        if (i == 41) {
            return (short) 128;
        }
        if (i == 50) {
            return (short) 256;
        }
        if (i == 51) {
            return (short) 512;
        }
        switch (i) {
            case 60:
                return (short) 2048;
            case 61:
                return (short) 4096;
            case 62:
                return (short) 8192;
            default:
                return (short) -1;
        }
    }

    public static void A0g() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A00(), 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
    }

    public static void A0h() {
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552));
    }

    public static void A0i() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A00(), 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
    }

    public static void A0j(int i, Object obj, Object obj2, Object obj3) {
        C24750yX.A0G(obj, i);
        C24750yX.A0G(obj2, 2);
        C24750yX.A0G(obj3, 3);
    }

    public static void A0k(int i, Object obj, Object obj2, Object obj3) {
        C24750yX.A0G(obj, i);
        C24750yX.A0G(obj2, 3);
        C24750yX.A0G(obj3, 4);
    }

    public static void A0l(int i, Object obj, Object obj2, Object obj3) {
        C24750yX.A0G(obj, i);
        C24750yX.A0G(obj2, 16);
        C24750yX.A0G(obj3, 17);
    }

    public static void A0m(Context context, View view, ViewGroup viewGroup) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        int iA00 = C0CS.A00(context, 50.0f);
        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = iA00;
        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = iA00;
        layoutParams.gravity = 81;
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = C0CS.A00(context, 4.0f);
        viewGroup.addView(view, layoutParams);
    }

    public static void A0n(Uri.Builder builder, String str, String str2, String str3) {
        builder.appendQueryParameter(str, str2);
        if (str3.isEmpty()) {
            return;
        }
        builder.appendQueryParameter(Property.SYMBOL_Z_ORDER_SOURCE, str3);
    }

    public static void A0o(Parcel parcel, Boolean bool) {
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }

    public static void A0p(Fragment fragment, C0M4 c0m4) {
        ((InputMethodManager) c0m4.get()).hideSoftInputFromWindow(fragment.mView.getWindowToken(), 0);
    }

    public static void A0q(C2R7 c2r7, String str, String str2, int i, int i2) {
        c2r7.A0E(str, str2);
        c2r7.A0B("video_time_position", i / 1000.0f);
        c2r7.A0B("video_last_start_time_position", i2 / 1000.0f);
    }

    @NeverInline
    public static void A0r(AbstractC09640Lv abstractC09640Lv, ThreadKey threadKey) {
        abstractC09640Lv.A07("id", String.valueOf(threadKey.A0w()));
        abstractC09640Lv.A07("key", threadKey.A0z());
        abstractC09640Lv.A01(AbstractC77253iK.A00(threadKey), "type");
    }

    public static void A0s(AbstractC09640Lv abstractC09640Lv, ThreadKey threadKey, String str) {
        abstractC09640Lv.A07("id", str);
        abstractC09640Lv.A07("key", threadKey.A0z());
    }

    public static void A0t(C62112rg c62112rg) {
        String str = MKL.ANDROID.mValue;
        C24750yX.A0C(str);
        c62112rg.A7f("platform", str);
        c62112rg.A6X("actual_event_time", Long.valueOf(System.currentTimeMillis()));
        c62112rg.Beo();
    }

    public static void A0u(C62112rg c62112rg) {
        c62112rg.A7u("feature_tags", EEY.A03());
        c62112rg.A7f("carrier_id", ((AbstractC90794Lp) C272118f.A01(114734)).A0E());
    }

    @NeverInline
    public static void A0v(C62112rg c62112rg, ThreadKey threadKey) {
        c62112rg.A7f("reaction", "NULL");
        c62112rg.A7f("reaction_prior", "NULL");
        c62112rg.A6X("threadid", Long.valueOf(threadKey.A0x()));
    }

    public static void A0w(C62112rg c62112rg, String str, String str2, String str3) {
        c62112rg.A7f("type", str);
        c62112rg.A7f("debug_info", str2);
        c62112rg.A7f(Property.SYMBOL_Z_ORDER_SOURCE, str3);
        c62112rg.Beo();
    }

    @NeverInline
    public static void A0x(WhatsAppNumberSharingTopSheetContainerImplementation whatsAppNumberSharingTopSheetContainerImplementation, Object obj) {
        WhatsAppNumberSharingTopSheetOpenParams whatsAppNumberSharingTopSheetOpenParams = (WhatsAppNumberSharingTopSheetOpenParams) obj;
        FbUserSession fbUserSession = whatsAppNumberSharingTopSheetContainerImplementation.A01;
        String strA00 = whatsAppNumberSharingTopSheetOpenParams.A00();
        C24750yX.A0C(strA00);
        String strA02 = whatsAppNumberSharingTopSheetOpenParams.A02();
        C24750yX.A0C(strA02);
        WhatsAppNumberSharingTopSheetContainerImplementation.A00(whatsAppNumberSharingTopSheetOpenParams.A00, fbUserSession, whatsAppNumberSharingTopSheetContainerImplementation, strA00, strA02);
    }

    public static void A0y(MarkerEditor markerEditor, Iterator it) {
        Map.Entry entry = (Map.Entry) it.next();
        markerEditor.annotate((String) entry.getKey(), ((Boolean) entry.getValue()).booleanValue());
    }

    @NeverInline
    public static void A0z(C137236bs c137236bs, AnonymousClass813 anonymousClass813, String str) {
        anonymousClass813.A01(str.hashCode());
        anonymousClass813.A02(AbstractC18180ln.A0g(str));
        AbstractC167517se.A02(c137236bs, new C1513872m(anonymousClass813));
    }

    @NeverInline
    public static void A10(C137236bs c137236bs, AnonymousClass813 anonymousClass813, String str) {
        anonymousClass813.A01(str.hashCode());
        AbstractC167517se.A02(c137236bs, new C1513872m(anonymousClass813));
    }

    public static void A11(C2L6 c2l6, Iterator it) {
        Map.Entry entry = (Map.Entry) it.next();
        c2l6.A0r((String) entry.getKey(), (String) entry.getValue());
    }

    public static void A12(Object obj, Object obj2) {
        Class<?> cls = obj.getClass();
        Map map = C08O.A03;
        C24750yX.A0G(cls, 1);
        C24750yX.A0G(obj2.getClass(), 1);
    }

    public static void A13(Object obj, Object obj2, Object obj3) {
        C24750yX.A0G(obj, 0);
        C24750yX.A0G(obj2, 1);
        C24750yX.A0G(obj3, 2);
    }

    @NeverInline
    public static void A14(Object obj, Object obj2, Object obj3) {
        C24750yX.A0G(obj, 5);
        C24750yX.A0G(obj2, 6);
        C24750yX.A0G(obj3, 7);
    }

    public static void A15(Object obj, Object obj2, Object obj3) {
        C24750yX.A0G(obj, 10);
        C24750yX.A0G(obj2, 11);
        C24750yX.A0G(obj3, 12);
    }

    public static void A16(Object obj, String str, StringBuilder sb) {
        sb.append(str);
        sb.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
        sb.append(obj.toString());
    }

    @NeverInline
    public static void A17(String str, String str2, StringBuilder sb) {
        sb.append(AbstractC10760Rg.A0Z(str, str2));
    }

    public static void A18(String str, StringBuilder sb, int i) {
        sb.append(AbstractC10760Rg.A0V(str, i));
    }

    public static void A19(String str, StringBuilder sb, long j) {
        sb.append(AbstractC10760Rg.A0W(str, j));
    }

    public static void A1A(String str, StringBuilder sb, boolean z) {
        sb.append(AbstractC10760Rg.A1D(str, z));
    }

    public static void A1B(String str, AbstractMap abstractMap) {
        abstractMap.put("url_chunk_hash", Long.valueOf(ByteBuffer.wrap(Base64.decode(str, 0)).getLong()));
    }

    public static void A1C(StringBuilder sb, Object obj) {
        sb.append(obj);
        sb.append(", super=");
    }

    public static void A1D(float[] fArr, float f, float f2, float f3, float f4) {
        fArr[1] = f;
        fArr[2] = f2;
        fArr[3] = f2;
        fArr[4] = f3;
        fArr[5] = f3;
        fArr[6] = f4;
        fArr[7] = f4;
    }

    public static boolean A1E() {
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342162309230640304L);
    }

    public static boolean A1F() {
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36319300017011889L);
    }

    @NeverInline
    public static boolean A1G() {
        return ((C1YA) C272118f.A01(67656)).A00();
    }

    public static boolean A1H(Cursor cursor, int i) {
        return cursor.getInt(i) != 0;
    }

    public static boolean A1I(C4H2 c4h2, C1YE c1ye, AtomicInteger atomicInteger) {
        int i;
        Boolean boolBZU = c4h2.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch");
        return (boolBZU == null && (boolBZU = C5TB.A00((i = C1Y5.A00))) == null) ? C5TB.A01(c1ye, atomicInteger, i) : boolBZU.booleanValue();
    }

    public static boolean A1J(String str, int i) {
        return C24750yX.A00(str.charAt(i), 32) <= 0;
    }

    public static boolean A1K(String str, int i) {
        return C24750yX.A00(str.charAt(i), 32) <= 0;
    }

    public static Object[] A1L(int i, int i2, int i3, int i4) {
        return new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)};
    }

    @NeverInline
    public static String[] A1M(CharSequence charSequence, String str, int i) {
        return (String[]) new C03L(str).A04(charSequence, i).toArray(new String[i]);
    }
}
