package p000X;

import android.content.res.TypedArray;
import android.database.SQLException;
import android.database.sqlite.SQLiteStatement;
import android.graphics.Rect;
import android.os.BaseBundle;
import android.text.Layout;
import android.widget.EdgeEffect;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.cameracore.mediapipeline.dataproviders.worldtracker.config.DeviceConfigCache;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.DalvikConstants;
import com.facebook.common.json.FbJsonField;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.polling.datamodels.PollingDraftOption;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.facebook.video.common.livestreaming.protocol.VideoBroadcastInitResponse;
import com.google.common.base.Joiner;
import com.google.common.base.Joiner.C04002;
import com.google.common.base.Preconditions;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.RyY */
/* loaded from: classes11.dex */
public abstract class AbstractC56225RyY {
    public static float A00(Integer num) {
        C24750yX.A0G(num, 0);
        return C58900Teg.A00.DAz(num);
    }

    public static float A01(Function0 function0) {
        return ((Number) function0.invoke()).floatValue();
    }

    public static float A02(int[] iArr, float f, int i) {
        return Math.abs(f - iArr[i]);
    }

    public static int A03(float f) {
        return Math.round((float) Math.ceil(f));
    }

    public static int A04(float f) {
        return (int) Math.ceil(f);
    }

    public static int A05(int i) {
        if (i != 0) {
            return EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
        }
        return 1024;
    }

    public static int A06(int i) {
        return i != 0 ? Constants.LOAD_RESULT_NEED_REOPTIMIZATION : Constants.LOAD_RESULT_WITH_VDEX_ODEX;
    }

    public static int A07(int i) {
        if (i != 0) {
            return Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION;
        }
        return 268435456;
    }

    public static int A08(int i) {
        return i != 0 ? 131072 : 65536;
    }

    public static int A09(int i) {
        return i != 0 ? 67108864 : 33554432;
    }

    public static int A0A(int i) {
        return i != 0 ? Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET : Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
    }

    public static int A0B(int i) {
        return (int) (((i + 7) / 8) * 8);
    }

    public static int A0C(int i) {
        return i != 0 ? 4 : 2;
    }

    public static int A0D(int i) {
        return i != 0 ? 32 : 16;
    }

    public static int A0E(int i) {
        if (i != 0) {
            return DalvikConstants.FB4A_LINEAR_ALLOC_BUFFER_SIZE;
        }
        return 4194304;
    }

    public static int A0F(int i, int i2) {
        return i > 32 ? i - ((i - 1) & (-32)) : i2;
    }

    public static int A0G(int i, int[] iArr) {
        return iArr[i + 1] & Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
    }

    public static int A0H(Layout layout) {
        return layout.getText().length();
    }

    public static int A0I(InterfaceC10960Sg interfaceC10960Sg, float f) {
        return interfaceC10960Sg.AEd(f) ? 256 : 128;
    }

    public static int A0J(C11000Sk c11000Sk) {
        long j = c11000Sk.A03;
        return (int) (j ^ (j >>> 32));
    }

    public static int A0K(Object obj, int i) {
        return obj != null ? (i * 31) + obj.hashCode() : i;
    }

    public static int A0L(String str, int i) {
        return str != null ? (i * 31) + str.hashCode() : i;
    }

    public static int A0M(AbstractC18270lw abstractC18270lw) {
        return (abstractC18270lw.size() - 1) & (-32);
    }

    public static int A0N(byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        return Arrays.hashCode(bArr);
    }

    public static long A0O(float f, float f2) {
        return (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f2) & KeyPairVersion.UINT32MAX);
    }

    public static long A0P(int i, int i2) {
        return (i << 32) | (i2 & KeyPairVersion.UINT32MAX);
    }

    public static long A0Q(int i, int i2) {
        return (i2 & KeyPairVersion.UINT32MAX) | (i << 32);
    }

    public static long A0R(long j) {
        return j & ((j ^ (-1)) << 6);
    }

    public static long A0S(C59371TnB c59371TnB) throws SQLException {
        SQLiteStatement sQLiteStatementCompileStatement = C59371TnB.A00(c59371TnB).compileStatement("PRAGMA page_count");
        AbstractC058503g.A00(1087689373);
        long jSimpleQueryForLong = sQLiteStatementCompileStatement.simpleQueryForLong();
        AbstractC058503g.A00(-1175832770);
        SQLiteStatement sQLiteStatementCompileStatement2 = C59371TnB.A00(c59371TnB).compileStatement("PRAGMA page_size");
        AbstractC058503g.A00(-1218113153);
        long jSimpleQueryForLong2 = sQLiteStatementCompileStatement2.simpleQueryForLong();
        AbstractC058503g.A00(-1738440242);
        return jSimpleQueryForLong * jSimpleQueryForLong2;
    }

    public static long A0T(Object obj, Map map) {
        return ((Number) map.get(obj)).longValue();
    }

    public static Rect A0U(TNO tno) {
        return new Rect((int) tno.A01, (int) tno.A03, (int) tno.A02, (int) tno.A00);
    }

    public static C59779TxW A0V(C59779TxW c59779TxW) {
        return c59779TxW == null ? new C59779TxW(new AbstractC58722TbZ[16]) : c59779TxW;
    }

    public static AbstractC58722TbZ A0W(C59779TxW c59779TxW, AbstractC58722TbZ abstractC58722TbZ) {
        if (abstractC58722TbZ == null) {
            return abstractC58722TbZ;
        }
        c59779TxW.A0E(abstractC58722TbZ);
        return null;
    }

    public static UCC A0X(UCC ucc, UCC ucc2) {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ucc.DEr(ucc2);
    }

    public static C57329SlT A0Y(List list, int i) {
        return (C57329SlT) list.get(i);
    }

    public static InterfaceC60139UAf A0Z(List list, int i) {
        return (InterfaceC60139UAf) list.get(i);
    }

    public static TSL A0a(List list, int i) {
        return (TSL) list.get(i);
    }

    public static C56474S9m A0b(List list, int i) {
        return (C56474S9m) list.get(i);
    }

    public static C56475S9n A0c(List list, int i) {
        return (C56475S9n) list.get(i);
    }

    public static C56478S9q A0d(List list, int i) {
        return (C56478S9q) list.get(i);
    }

    public static FbJsonField A0e(String str) {
        return FbJsonField.jsonField(VideoBroadcastInitResponse.class.getDeclaredField(str), (Class) null, (AbstractC64452vz) null);
    }

    public static C58900Teg A0f(Object obj) {
        C24750yX.A0G(obj, 0);
        return C58900Teg.A00;
    }

    public static C58904Tek A0g(Object obj) {
        C24750yX.A0G(obj, 0);
        return C58904Tek.A00;
    }

    public static S28 A0h(Object obj) {
        C24750yX.A0G(obj, 0);
        return S28.A00;
    }

    public static C56523SCf A0i(C56523SCf c56523SCf) {
        if (c56523SCf.isValidGraphServicesJNIModel()) {
            return c56523SCf;
        }
        return null;
    }

    public static C56521SCc A0j(C56521SCc c56521SCc) {
        if (c56521SCc.isValidGraphServicesJNIModel()) {
            return c56521SCc;
        }
        return null;
    }

    public static C56524SCg A0k(C56524SCg c56524SCg) {
        if (c56524SCg.isValidGraphServicesJNIModel()) {
            return c56524SCg;
        }
        return null;
    }

    public static C56522SCd A0l(C56522SCd c56522SCd) {
        if (c56522SCd.isValidGraphServicesJNIModel()) {
            return c56522SCd;
        }
        return null;
    }

    public static C56520SCa A0m(C56520SCa c56520SCa) {
        if (c56520SCa.isValidGraphServicesJNIModel()) {
            return c56520SCa;
        }
        return null;
    }

    public static U9Q A0n(Object obj) {
        U9Q u9q = (U9Q) obj;
        C24750yX.A0G(u9q, 0);
        return u9q;
    }

    public static PaymentItemType A0o(String str, String str2, int i) {
        return new PaymentItemType(str, i, str2);
    }

    public static MZI A0p(NMM nmm) {
        TWF.A04(nmm);
        MZI mziA0d = nmm.A0d();
        C24750yX.A0C(mziA0d);
        return mziA0d;
    }

    public static MZI A0q(NMM nmm) {
        MZI mziA0d = nmm.A0d();
        C24750yX.A0C(mziA0d);
        return mziA0d;
    }

    public static EnumC99874lS A0r(C89174Dt c89174Dt) {
        return (EnumC99874lS) c89174Dt.A00.A07();
    }

    public static C32551aE A0s(Class cls) {
        return new C32551aE(cls, new Class[0]);
    }

    public static C32541aD A0t(C32551aE c32551aE, InterfaceC89484Fk interfaceC89484Fk) {
        c32551aE.A01(interfaceC89484Fk);
        return c32551aE.A00();
    }

    public static Object A0u(Object obj, Object obj2, Function2 function2) {
        C24750yX.A0G(function2, 2);
        return function2.invoke(obj, obj2);
    }

    public static String A0v(TypedArray typedArray, int i, int i2) {
        String string = typedArray.getString(i);
        return string == null ? typedArray.getString(i2) : string;
    }

    public static String A0w(C89174Dt c89174Dt) {
        return c89174Dt.A00.A09();
    }

    public static String A0x(C0M4 c0m4) {
        return (String) c0m4.get();
    }

    public static String A0y(SX7 sx7, MZI mzi) {
        return (String) mzi.A00(sx7);
    }

    public static String A0z(Iterable iterable) {
        Joiner joinerM405on = Joiner.m405on(',');
        String strJoin = joinerM405on.new C04002(joinerM405on).join(iterable);
        C24750yX.A0C(strJoin);
        return strJoin;
    }

    public static StringBuilder A10() {
        StringBuilder sb = new StringBuilder();
        sb.append('(');
        return sb;
    }

    public static HashSet A11() {
        return AbstractC23750vr.A05("S_CANCELED", "S_CANCELED_CHARGEBACK", "S_CANCELED_CUSTOMER_SERVICE", "S_CANCELED_DECLINED", "S_CANCELED_EXPIRED", "S_CANCELED_RECIPIENT_RISK", "S_CANCELED_RTS_FAIL", "S_CANCELED_SAME_CARD", "S_CANCELED_SENDER_RISK", "S_CANCELED_SYSTEM_FAIL", "S_CHARGEBACK_REVERSAL", "S_COMPLETED", "S_PENDING", "S_PENDING_MANUAL_REVIEW", "S_PENDING_RTS", "S_PENDING_VERIFICATION", "S_PENDING_VERIFICATION_PROCESSING", "S_SENT");
    }

    public static HashSet A12() {
        return AbstractC23750vr.A05("R_CANCELED", "R_CANCELED_CHARGEBACK", "R_CANCELED_CUSTOMER_SERVICE", "R_CANCELED_DECLINED", "R_CANCELED_EXPIRED", "R_CANCELED_RECIPIENT_RISK", "R_CANCELED_SAME_CARD", "R_CANCELED_SENDER_RISK", "R_CANCELED_SYSTEM_FAIL", "R_COMPLETED", "R_PENDING", "R_PENDING_MANUAL_REVIEW", "R_PENDING_NUX", "R_PENDING_PROCESSING", "R_PENDING_PUSH_FAIL", "R_PENDING_PUSH_FAIL_CARD_EXPIRED", "R_PENDING_VERIFICATION", "R_PENDING_VERIFICATION_PROCESSING");
    }

    public static C09710Mg A13(int i) {
        return AbstractC066207a.A08(AbstractC066207a.A09(0, i), 2);
    }

    public static JSONObject A14(Object obj) {
        AbstractC187648sH abstractC187648sH = (AbstractC187648sH) obj;
        C24750yX.A0G(abstractC187648sH, 0);
        return abstractC187648sH.A00;
    }

    public static void A15(int i) {
        C1RM.A00(Integer.valueOf(i));
    }

    public static void A16(long j) {
        C1RM.A00(Long.valueOf(j));
    }

    public static void A17(long j, StringBuilder sb) {
        sb.append(j);
        sb.append(", threadId=");
    }

    public static void A18(long j, StringBuilder sb) {
        sb.append((Object) TVs.A07(j));
    }

    public static void A19(long j, StringBuilder sb) {
        sb.append((Object) C58567TSv.A02(j));
    }

    public static void A1A(BaseBundle baseBundle, String str, String str2, Throwable th) {
        baseBundle.putString(str, str2);
        baseBundle.putString("failure_message", th.getMessage());
    }

    public static void A1B(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, CharSequence charSequence, int i) {
        accessibilityNodeInfoCompat.A0A(new C0QJ(i, charSequence));
    }

    public static void A1C(AnonymousClass088 anonymousClass088, AnonymousClass088 anonymousClass0882, C0Ma c0Ma, AbstractC09640Lv abstractC09640Lv) {
        abstractC09640Lv.A01(anonymousClass088, "poll_type");
        abstractC09640Lv.A01(anonymousClass0882, "thread_type");
        c0Ma.A09(abstractC09640Lv, "poll");
        c0Ma.Beo();
    }

    public static void A1D(C110835Hq c110835Hq, C110815Ho c110815Ho) {
        c110835Hq.A01 = null;
        c110815Ho.A02.A03(c110815Ho.A00.now(), false);
    }

    public static void A1E(C1YE c1ye) {
        c1ye.A05("messaging.messengerprefs.privacysettings.settingitems.PrivacySettingsItemInterfaceSpec", "logRowImpression");
        c1ye.A00();
    }

    public static void A1F(C32551aE c32551aE, Class cls, int i) {
        c32551aE.A02(new C32631aO(cls, i, 0));
    }

    public static void A1G(CharSequence charSequence) {
        Preconditions.checkArgument(!AbstractC29281Ij.A0A(charSequence), "You must specify a typename when creating this model");
    }

    public static void A1H(Object obj) {
        C11000Sk.A0p((C11000Sk) obj, false);
    }

    public static void A1I(Object obj, String str, AbstractMap abstractMap) {
        abstractMap.put(obj, DeviceConfigCache.class.getMethod(str, null));
    }

    public static void A1J(Object obj, Object[] objArr, Object[] objArr2, int i, int i2) {
        objArr[i] = obj;
        objArr[i + 1] = objArr2[i2 + 1];
    }

    public static void A1K(String str, AbstractCollection abstractCollection) {
        if (str.length() != 0) {
            abstractCollection.add(str);
        }
    }

    public static void A1L(StringBuilder sb, byte[] bArr) {
        sb.append(Arrays.toString(bArr));
    }

    public static void A1M(List list) {
        HashSet hashSet = new HashSet();
        String string = AbstractC066106z.A00().toString();
        C2N6.A07(string, "id");
        list.add(new PollingDraftOption(null, string, "", hashSet, 0, 0, 0L, false, false, false));
    }

    public static void A1N(float[] fArr, int i, float f, float f2, float f3) {
        fArr[i] = f3 + (f * f2);
    }

    public static boolean A1O(EdgeEffect edgeEffect) {
        return !edgeEffect.isFinished();
    }

    public static boolean A1P(InterfaceC10960Sg interfaceC10960Sg, int i, boolean z) {
        return interfaceC10960Sg.D7k(i & 1, z);
    }

    public static boolean A1Q(InterfaceC10960Sg interfaceC10960Sg, Object obj, int i) {
        return i == 0 ? interfaceC10960Sg.AEg(obj) : interfaceC10960Sg.AEi(obj);
    }

    public static boolean A1R(InterfaceC10960Sg interfaceC10960Sg, Object obj, Object obj2) {
        return interfaceC10960Sg.AEg(obj) | interfaceC10960Sg.AEg(obj2);
    }

    public static boolean A1S(InterfaceC10960Sg interfaceC10960Sg, Object obj, boolean z, boolean z2) {
        return z | z2 | interfaceC10960Sg.AEi(obj);
    }

    public static boolean A1T(C1YE c1ye, AtomicInteger atomicInteger) {
        int i = C1Y5.A00;
        Boolean boolA00 = AbstractC48172Ag.A00(i);
        return boolA00 != null ? boolA00.booleanValue() : AbstractC48172Ag.A01(c1ye, atomicInteger, i);
    }

    public static boolean A1U(C1YE c1ye, AtomicInteger atomicInteger) {
        int i = C1Y5.A00;
        Boolean boolA00 = AbstractC136356aK.A00(i);
        return boolA00 != null ? boolA00.booleanValue() : AbstractC136356aK.A01(c1ye, atomicInteger, i);
    }

    public static boolean A1V(Object obj) {
        C24750yX.A0G(obj, 0);
        return !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323629344182632L);
    }

    public static int[] A1W() {
        return new int[3];
    }

    public static int[] A1X() {
        return new int[7];
    }

    public static int[] A1Y() {
        return new int[8];
    }

    public static Object[] A1Z(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        return objArr;
    }

    public static Object[] A1a(Object[] objArr, int i) {
        Object obj = objArr[i];
        C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        return (Object[]) obj;
    }

    public static String[] A1b() {
        return new String[]{"ACTIVE_BEEPER", "BROADCAST_FLOW_NEEDY_CONTACTS", "BROADCAST_FLOW_TOP_CONTACTS", "BROADCAST_FLOW_TOP_CONTACTS_AND_TOP_THREAD_FB_SHARE", "BROADCAST_FLOW_TOP_CONTACTS_EXTERNAL_SHARE", "BROADCAST_FLOW_TOP_CONTACTS_FB_SHARE", "BROADCAST_FLOW_TOP_CONTACTS_MESSENGER_SHARE", "BROADCAST_FLOW_TOP_THREADS_FB_SHARE", "CONTACT_TAB_ACTIVE_NOW", "FB_H_SCROLL_RANKING", "FB_MESSAGING_USER_SEARCH", "FB_MESSAGING_USER_SEARCH_NULLSTATE", "FB_ORIGINAL_PRIVATE_SHARING", "INBOX_ACTIVE_NOW", "INBOX_ACTIVE_NOW_NO_BOOSTING", "INBOX_ACTIVE_NOW_PREFETCH", "INSTAGRAM_DIRECT_SEARCH_NULLSTATE", "MESSENGER_ACTIVE_NOW_TRAY_ACTIVE_CC", "MESSENGER_BCF_FREQUENTS", "MESSENGER_BLENDED_KEYPRESS", "MESSENGER_BLENDED_NULLSTATE", "MESSENGER_BROADCAST_FLOW_TOP_THREADS", "MESSENGER_CARRIER_MESSAGING", "MESSENGER_CLOSE_CONNECTION", "MESSENGER_COMMUNITY_TAB_UNJOINED_COMMUNITIES", "MESSENGER_GAME_SEARCH", "MESSENGER_GROUP_SEARCH"};
    }
}
