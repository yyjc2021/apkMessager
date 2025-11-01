package p000X;

import android.content.Context;
import android.content.Intent;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.util.LruCache;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.json.FbJsonField;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.threadview.params.HighlightRange;
import com.facebook.msys.mci.TaskTracker;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.HTTPRequestError;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.xapp.messaging.matchedmessage.MessageMatchRange;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.nio.ByteBuffer;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import redex.C$StoreFenceHelper;

/* renamed from: X.18Q */
/* loaded from: classes2.dex */
public abstract class C18Q {
    public static int A00(int i, int i2) {
        return AbstractC52893PvH.A00(i * 32, i2 * 25);
    }

    @NeverInline
    public static int A01(long j, int i, int i2) {
        return ((Long.numberOfTrailingZeros(j) >> 3) + i) & i2;
    }

    public static int A02(C58972lH c58972lH, byte[] bArr) {
        c58972lH.A00(bArr, 4);
        return (bArr[3] & 255) | ((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8);
    }

    public static int A03(Number number, String str) {
        return str.hashCode() + number.intValue();
    }

    @NeverInline
    public static long A04(Object obj, String str) {
        return ((C056302e) obj).A00(AbstractC10760Rg.A0Z("dbl_local_auth_", str)).getLong("persisted_ts", Long.MAX_VALUE);
    }

    public static long A05(long[] jArr, int i) {
        int i2 = i >> 3;
        int i3 = (i & 7) << 3;
        long j = (jArr[i2] & ((255 << i3) ^ (-1))) | (254 << i3);
        jArr[i2] = j;
        return j;
    }

    public static long A06(long[] jArr, int i) {
        int i2 = i >> 3;
        int i3 = (i & 7) << 3;
        return ((jArr[i2 + 1] << (64 - i3)) & ((-i3) >> 63)) | (jArr[i2] >>> i3);
    }

    public static Intent A07(String str) {
        LruCache lruCache = C0C4.A00;
        return new Intent("android.intent.action.VIEW", Uri.parse(str));
    }

    public static Path A08(Path.Direction direction, RectF rectF, float f, float f2, float f3) {
        double radians = Math.toRadians(f);
        rectF.offset(((float) Math.cos(radians)) * f2, ((float) Math.sin(radians)) * f2);
        float f4 = -f3;
        rectF.inset(f4, f4);
        Path path = new Path();
        path.addOval(rectF, direction);
        path.close();
        return path;
    }

    @NeverInline
    public static InterfaceC90234Iy A09() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A00(), null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        return interfaceC90234Iy;
    }

    public static FbJsonField A0A(Class cls, String str) {
        return FbJsonField.jsonField(cls.getDeclaredField(str), (Class) null, (AbstractC64452vz) null);
    }

    public static C41799Jnm A0B(C0K4 c0k4) {
        return (C41799Jnm) c0k4.getValue();
    }

    public static C48c A0C(FbSharedPreferences fbSharedPreferences) {
        C48c c48cEdit = fbSharedPreferences.edit();
        C24750yX.A0G(c48cEdit, 1);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c48cEdit;
    }

    public static HTTPRequestError.ProxygenError A0D(String str, int i) {
        return new HTTPRequestError.ProxygenError(str, i);
    }

    public static IllegalArgumentException A0E(AbstractC78133k5 abstractC78133k5, String str, StringBuilder sb) {
        sb.append(str);
        sb.append(abstractC78133k5.A1h());
        return new IllegalArgumentException(sb.toString());
    }

    public static Integer A0F(InterfaceC09780Mr interfaceC09780Mr) {
        return Integer.valueOf(interfaceC09780Mr.BLs());
    }

    @NeverInline
    public static String A0G(C0n4 c0n4) {
        StringWriter stringWriter = new StringWriter();
        c0n4.A0A(C06U.A00());
        c0n4.A0B(stringWriter);
        c0n4.A02();
        return stringWriter.toString();
    }

    public static String A0H(String str, Object obj) {
        String strValueOf = String.valueOf(obj);
        return strValueOf.length() != 0 ? str.concat(strValueOf) : new String(str);
    }

    @NeverInline
    public static Throwable A0I(Throwable th) {
        Throwable cause = th.getCause();
        return !(cause instanceof RuntimeException) ? new RuntimeException(th.getMessage(), th) : cause;
    }

    public static void A0J(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        C24750yX.A0G(obj, i);
        C24750yX.A0G(obj2, 2);
        C24750yX.A0G(obj3, 3);
        C24750yX.A0G(obj4, 4);
    }

    @NeverInline
    public static void A0K(Context context, Intent intent) {
        ((C49Y) C28231Dh.A01(context, 65619)).Cur(intent);
    }

    public static void A0L(Context context, View view, int i) {
        view.setBackground(new ColorDrawable(context.getColor(i)));
    }

    public static void A0M(Intent intent, C45611zV c45611zV, C8VQ c8vq, String str) {
        if (c8vq.A00()) {
            intent.putExtra("ap_plus_id", str);
            C45611zV.A01(c45611zV).A00("DeepLinkLauncher", AbstractC10760Rg.A0Z("checkAndLaunchFromAccountManager isViewProfileEnabled: apPlusId: ", str));
        }
    }

    public static void A0N(C62112rg c62112rg, RankingLoggingItem rankingLoggingItem) {
        String str;
        if (rankingLoggingItem == null || (str = rankingLoggingItem.A03) == null) {
            return;
        }
        C30598ETz c30598ETz = new C30598ETz();
        c30598ETz.A07(TraceFieldType.RequestID, str);
        c30598ETz.A04("final_score", Double.valueOf(rankingLoggingItem.A00));
        c62112rg.A7h(c30598ETz, "mnet_request");
    }

    @NeverInline
    public static void A0O(AbstractC88894Cm abstractC88894Cm) {
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            abstractC88894Cm.A0D();
        }
    }

    public static void A0P(C1YE c1ye) {
        c1ye.A05("messaging.navigation.home.tabs.tabtoolbarbutton.TabToolbarButtonInterfaceSpec", "onClick");
        c1ye.A00();
    }

    public static void A0Q(C1YE c1ye) {
        c1ye.A05("messaging.navigation.home.tabs.tabtoolbarbutton.TabToolbarButtonInterfaceSpec", "onVisible");
        c1ye.A00();
    }

    public static void A0R(C1YE c1ye) {
        c1ye.A05("messaging.navigation.home.tabs.tabtoolbarbutton.TabToolbarButtonInterfaceSpec", "onInvisible");
        c1ye.A00();
    }

    public static void A0S(C1YE c1ye) {
        c1ye.A05("messaging.navigation.home.tabs.tabtoolbarbutton.TabToolbarButtonInterfaceSpec", "onLongClick");
        c1ye.A00();
    }

    public static void A0T(AbstractC30253EFc abstractC30253EFc, Number number) {
        abstractC30253EFc.A0x(number.longValue());
    }

    public static void A0U(ECQ ecq, ByteBuffer byteBuffer, int i, int i2) {
        int i3 = i + i2;
        ecq.A00 = i3 + byteBuffer.getInt(i3);
        ecq.A01 = byteBuffer;
    }

    public static void A0V(Writer writer, String str, int i, int i2) throws IOException {
        writer.write(AbstractC10760Rg.A0Z(AbstractC10760Rg.A0W(str, TaskTracker.nativeGetLong(i, i2)), "\n"));
    }

    public static void A0W(Object obj, Object obj2, Object obj3) {
        C24750yX.A0G(obj, 1);
        C24750yX.A0G(obj2, 2);
        C24750yX.A0G(obj3, 3);
    }

    public static void A0X(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        C24750yX.A0G(obj, 3);
        C24750yX.A0G(obj2, 17);
        C24750yX.A0G(obj3, 18);
        C24750yX.A0G(obj4, 19);
        C24750yX.A0G(obj5, 20);
    }

    public static void A0Y(Object obj, Object obj2, Object obj3, Map map, int i) {
        if (i != 0) {
            if (obj instanceof List) {
                ((List) obj).add(obj2);
                map.put(obj3, obj);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(obj);
                arrayList.add(obj2);
                map.put(obj3, arrayList);
            }
        }
    }

    @NeverInline
    public static void A0Z(AbstractCollection abstractCollection, Iterator it) {
        HighlightRange highlightRange = (HighlightRange) it.next();
        abstractCollection.add(new MessageMatchRange(highlightRange.A00, highlightRange.A01));
    }

    public static void A0a(AbstractCollection abstractCollection, Matcher matcher, int i, int i2) {
        abstractCollection.add(new C79563mq(i2 + matcher.start(i), i2 + matcher.end(i)));
    }

    public static void A0b(float[] fArr, float f) {
        fArr[0] = f;
        fArr[1] = f;
        fArr[2] = f;
        fArr[3] = f;
        fArr[4] = f;
        fArr[5] = f;
        fArr[6] = f;
        fArr[7] = f;
    }

    public static void A0c(long[] jArr, int i, int i2, long j) {
        jArr[(((i - 7) & i2) + (i2 & 7)) >> 3] = j;
    }

    public static boolean A0d(C4H2 c4h2, C1YE c1ye, String str, AtomicInteger atomicInteger) {
        int i;
        Boolean boolBZU = c4h2.BZU(str);
        return (boolBZU == null && (boolBZU = AbstractC37031io.A00((i = C1Y5.A00))) == null) ? AbstractC37031io.A01(c1ye, atomicInteger, i) : boolBZU.booleanValue();
    }

    public static boolean A0e(C4H2 c4h2, C1YE c1ye, AtomicInteger atomicInteger) {
        int i;
        Boolean boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.channellist.CommunitymessagingChannellistKillSwitch");
        return (boolBZU == null && (boolBZU = C2ZO.A00((i = C1Y5.A00))) == null) ? C2ZO.A01(c1ye, atomicInteger, i) : boolBZU.booleanValue();
    }

    public static boolean A0f(C4H2 c4h2, C1YE c1ye, AtomicInteger atomicInteger) {
        int i;
        Boolean boolBZU = c4h2.BZU("com.facebook.messaging.wellbeing.selfremediation.plugins.groupprotections.WellbeingSelfremediationGroupprotectionsKillSwitch");
        return (boolBZU == null && (boolBZU = AbstractC54042au.A00((i = C1Y5.A00))) == null) ? AbstractC54042au.A01(c1ye, atomicInteger, i) : boolBZU.booleanValue();
    }

    public static boolean A0g(C4H2 c4h2, C1YE c1ye, AtomicInteger atomicInteger) {
        int i;
        Boolean boolBZU = c4h2.BZU("com.facebook.messaging.threadlist.plugins.messengerui.ThreadlistMessengeruiKillSwitch");
        return (boolBZU == null && (boolBZU = C2QX.A00((i = C1Y5.A00))) == null) ? C2QX.A01(c1ye, atomicInteger, i) : boolBZU.booleanValue();
    }

    public static boolean A0h(C4H2 c4h2, C1YE c1ye, AtomicInteger atomicInteger) {
        int i;
        Boolean boolBZU = c4h2.BZU("com.facebook.messaging.msys.threadlist.plugins.core.CoreKillSwitch");
        return (boolBZU != null || (AbstractC37021im.A00 == (i = C1Y5.A00) && (boolBZU = AbstractC37021im.A01) != null)) ? boolBZU.booleanValue() : AbstractC37021im.A00(c1ye, atomicInteger, i);
    }

    public static boolean A0i(C4H2 c4h2, C1YE c1ye, AtomicInteger atomicInteger) {
        int i;
        Boolean boolBZU = c4h2.BZU("com.facebook.messaging.notify.plugins.mute.NotifyMuteKillSwitch");
        return (boolBZU == null && (boolBZU = C2US.A00((i = C1Y5.A00))) == null) ? C2US.A01(c1ye, atomicInteger, i) : boolBZU.booleanValue();
    }
}
