package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Parcel;
import android.widget.TextView;
import com.facebook.common.dextricks.DalvikInternals;
import com.facebook.common.json.FbJsonField;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.inject.FbInjector;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.cards.MontageStickerOverlayBounds;
import com.facebook.messaging.threadview.attachment.image.ThreadViewImageAttachmentView;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.SingletonImmutableSet;
import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public abstract class ECK {
    public static int A00() {
        return Arrays.hashCode(new Object[0]);
    }

    public static int A01(int i, int i2) {
        if ((i & 4) != 0) {
            return 0;
        }
        return i2;
    }

    public static int A02(Parcel parcel, Enum r2) {
        if (r2 == null) {
            return 0;
        }
        parcel.writeInt(1);
        return r2.ordinal();
    }

    public static int A03(ThreadViewImageAttachmentView threadViewImageAttachmentView) {
        ImmutableList immutableList = threadViewImageAttachmentView.A0F;
        C24750yX.A0F(immutableList);
        return immutableList.size();
    }

    public static int A04(Object obj) {
        return Arrays.deepHashCode(new Object[]{obj});
    }

    public static int A05(Object obj, Object obj2) {
        return Arrays.deepHashCode(new Object[]{obj, obj2});
    }

    public static int A06(Object obj, Object obj2, Object obj3) {
        return Arrays.deepHashCode(new Object[]{obj, obj2, obj3});
    }

    public static int A07(Object obj, Object obj2, Object obj3, Object obj4) {
        return Arrays.deepHashCode(new Object[]{obj, obj2, obj3, obj4});
    }

    public static int A08(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return Arrays.deepHashCode(new Object[]{obj, obj2, obj3, obj4, obj5});
    }

    public static int A09(Object obj, AbstractCollection abstractCollection, int i) {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        abstractCollection.add(obj);
        return i + 1;
    }

    public static int A0A(ByteBuffer byteBuffer, int i, int i2) {
        int i3 = i + i2;
        return i3 + byteBuffer.getInt(i3);
    }

    public static long A0B(QuickPromotionDefinition.ContextualFilter contextualFilter) {
        return Long.parseLong(contextualFilter._value) * 1000;
    }

    public static Resources A0C(C0M4 c0m4) {
        return ((Context) c0m4.get()).getResources();
    }

    public static Point A0D(ThreadViewImageAttachmentView threadViewImageAttachmentView, int i) {
        Point[] pointArr = threadViewImageAttachmentView.A0I;
        C24750yX.A0F(pointArr);
        Point point = pointArr[i];
        C24750yX.A0F(point);
        return point;
    }

    public static Bundle A0E(String str, ArrayList arrayList) {
        Bundle bundle = new Bundle();
        bundle.putString("KEY_URL", str);
        bundle.putStringArrayList("KEY_STRING_ARRAY", arrayList);
        return bundle;
    }

    public static InterfaceC12540aG A0F(Object obj) {
        C24750yX.A0G(obj, 0);
        return AbstractC187008qz.A01();
    }

    public static C29931Lm A0G(AnonymousClass473 anonymousClass473) {
        return new C29931Lm(anonymousClass473, 49185);
    }

    public static C29931Lm A0H(AnonymousClass473 anonymousClass473) {
        return new C29931Lm(anonymousClass473, 100319);
    }

    public static C29931Lm A0I(AnonymousClass473 anonymousClass473) {
        return new C29931Lm(anonymousClass473, 100344);
    }

    public static C29931Lm A0J(AnonymousClass473 anonymousClass473, int i) {
        return new C29931Lm(FbInjector.A00(), anonymousClass473, i);
    }

    public static FbJsonField A0K(Class cls, String str, Class[] clsArr) {
        return FbJsonField.jsonField(cls.getDeclaredMethod(str, clsArr), (Class) null, (AbstractC64452vz) null);
    }

    public static C864740u A0L(C864640t c864640t, String str, List list) {
        c864640t.A0F = str;
        c864640t.A06 = C0RG.A01;
        c864640t.A0J = list;
        return c864640t.A01();
    }

    public static C864640t A0M(Object obj, AbstractCollection abstractCollection) {
        abstractCollection.add(obj);
        return new C864640t();
    }

    public static C271818c A0N() {
        return new C271818c(16398);
    }

    public static C271818c A0O() {
        return new C271818c(100749);
    }

    public static C271918d A0P() {
        return new C271918d(65947);
    }

    public static C271918d A0Q() {
        return new C271918d(100418);
    }

    public static InterstitialTriggerContext A0R(InterstitialTrigger interstitialTrigger, Object obj) {
        C24750yX.A0G(obj, 1);
        if (interstitialTrigger != null) {
            return interstitialTrigger.A01;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ImageAttachmentData A0S(ThreadViewImageAttachmentView threadViewImageAttachmentView, int i) {
        ImmutableList immutableList = threadViewImageAttachmentView.A0F;
        C24750yX.A0F(immutableList);
        return (ImageAttachmentData) immutableList.get(i);
    }

    public static C1OF A0T() {
        return (C1OF) C272118f.A01(16587);
    }

    public static GQd A0U(AnonymousClass473 anonymousClass473) {
        return (GQd) C1C7.A04(anonymousClass473, 100317);
    }

    public static C101144ns A0V(AnonymousClass473 anonymousClass473) {
        return (C101144ns) C1C7.A04(anonymousClass473, 100319);
    }

    public static C101054ni A0W(AnonymousClass473 anonymousClass473) {
        return (C101054ni) C1C7.A04(anonymousClass473, 49185);
    }

    public static C100654n3 A0X(AnonymousClass473 anonymousClass473) {
        return (C100654n3) C1C7.A04(anonymousClass473, 49382);
    }

    public static ThreadSummary A0Y(C0M4 c0m4, ThreadKey threadKey) {
        return ((C101054ni) c0m4.get()).A0D(threadKey);
    }

    public static MontageStickerOverlayBounds A0Z() {
        return new MontageStickerOverlayBounds.MontageStickerOverlayBoundsBuilder().A00();
    }

    public static C45E A0a(C273418w c273418w) {
        return C126235wo.A00((C126235wo) c273418w.A00.get());
    }

    public static C34129G8g A0b() {
        return (C34129G8g) C272118f.A01(99828);
    }

    public static C34589Gc0 A0c(AnonymousClass473 anonymousClass473) {
        return (C34589Gc0) C1C7.A04(anonymousClass473, 100344);
    }

    public static GQV A0d() {
        return (GQV) C272118f.A01(100749);
    }

    public static DAl A0e(String str) {
        DAl dAl = new DAl();
        dAl.A00 = str.hashCode();
        return dAl;
    }

    public static C93834aM A0f(Context context) {
        return (C93834aM) C273318u.A05(context, 67082);
    }

    public static AbstractC18500mL A0g(C14000cq c14000cq, String str) {
        c14000cq.A04(str);
        AbstractC18500mL abstractC18500mLA00 = c14000cq.A00();
        C24750yX.A0C(abstractC18500mLA00);
        return abstractC18500mLA00;
    }

    public static C1281561t A0h(C1279360w c1279360w, C152567Br c152567Br, long j) {
        c152567Br.A05 = new C53582a8(j);
        return C1281561t.A01(c1279360w, C139956go.A01(c1279360w, c152567Br));
    }

    public static C58942lE A0i() {
        return new C58942lE("participants", (byte) 15, (short) 1014);
    }

    public static C58942lE A0j() {
        return new C58942lE("fbid", (byte) 10, (short) 1);
    }

    public static C58942lE A0k() {
        return new C58942lE("messageId", (byte) 11, (short) 2);
    }

    public static C58942lE A0l() {
        return new C58942lE("threadKey", (byte) 12, (short) 1);
    }

    public static C58942lE A0m() {
        return new C58942lE("tqSeqId", (byte) 10, (short) 1017);
    }

    public static C58942lE A0n() {
        return new C58942lE("randomNonce", (byte) 8, (short) 1013);
    }

    public static C58942lE A0o() {
        return new C58942lE("irisTags", (byte) 15, (short) 1015);
    }

    public static C58942lE A0p() {
        return new C58942lE("metaTags", (byte) 15, (short) 1016);
    }

    public static C58942lE A0q() {
        return new C58942lE("irisSeqId", (byte) 10, (short) 1000);
    }

    public static C58942lE A0r() {
        return new C58942lE("requestContext", DalvikInternals.IOPRIO_CLASS_SHIFT, (short) 1012);
    }

    public static C58942lE A0s() {
        return new C58942lE("randomNonce", (byte) 8, (short) 1013);
    }

    public static C58942lE A0t() {
        return new C58942lE("messageMetadata", (byte) 12, (short) 1);
    }

    public static C58942lE A0u(String str) {
        return new C58942lE(str, (byte) 2, (short) 2);
    }

    public static C58942lE A0v(String str, byte b) {
        return new C58942lE(str, b, (short) 2);
    }

    public static C58942lE A0w(String str, byte b) {
        return new C58942lE(str, b, (short) 3);
    }

    public static C58942lE A0x(String str, byte b) {
        return new C58942lE(str, b, (short) 8);
    }

    public static C58942lE A0y(String str, byte b) {
        return new C58942lE(str, b, (short) 14);
    }

    public static C58942lE A0z(String str, byte b) {
        return new C58942lE(str, b, (short) 16);
    }

    public static C58942lE A10(String str, byte b) {
        return new C58942lE(str, b, (short) 17);
    }

    public static C58942lE A11(String str, Map map, byte b) {
        return new C58942lE(str, map, b, (short) 2);
    }

    public static C58942lE A12(String str, Map map, byte b) {
        return new C58942lE(str, map, b, (short) 3);
    }

    public static ImmutableList A13(C1YE c1ye) {
        c1ye.A05("messaging.threadsettings.row.RowInterfaceSpec", "getRows");
        c1ye.A00();
        return null;
    }

    public static SingletonImmutableSet A14(H5E h5e, GQV gqv) {
        return new SingletonImmutableSet(gqv.A01(h5e.threadKey));
    }

    public static SingletonImmutableSet A15(C35827H3r c35827H3r, GQV gqv) {
        return new SingletonImmutableSet(gqv.A01(c35827H3r));
    }

    public static C4GG A16(Parcel parcel, ImmutableCollection immutableCollection) {
        parcel.writeInt(1);
        parcel.writeInt(immutableCollection.size());
        return immutableCollection.iterator();
    }

    public static PrintWriter A17(File file) {
        return new PrintWriter(new FileOutputStream(file));
    }

    public static Serializable A18(Object obj, Map map) {
        if (map != null) {
            return (Serializable) map.get(obj);
        }
        return null;
    }

    public static Long A19(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        return (Long) AbstractC39481nm.A03(abstractC78133k5, c4mv, Long.class);
    }

    public static Object A1A(BaseBundle baseBundle, String str) {
        String upperCase = str.toUpperCase(Locale.ROOT);
        C24750yX.A0C(upperCase);
        return baseBundle.get(upperCase);
    }

    public static String A1B(Context context) {
        return context.getResources().getString(2132018603);
    }

    public static String A1C(AbstractC09640Lv abstractC09640Lv) {
        abstractC09640Lv.A06("id", 128950834329188L);
        return "id";
    }

    public static StringBuilder A1D(C4N1 c4n1) {
        StringBuilder sb = new StringBuilder();
        sb.append(c4n1.A03);
        return sb;
    }

    public static StringBuilder A1E(String str, String str2, char c) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(c);
        sb.append(str2);
        return sb;
    }

    public static ArrayList A1F(int i) {
        return new ArrayList(Math.max(0, i));
    }

    public static ArrayList A1G(int i) {
        return new ArrayList(Math.max(0, i));
    }

    public static HashMap A1H(int i) {
        return new HashMap(Math.max(0, i));
    }

    public static HashMap A1I(int i) {
        return new HashMap(Math.max(0, i * 2));
    }

    public static C2WO A1J(String str, C44E c44e, int i) {
        C2WO c2wo = new C2WO(str, c44e, i);
        c2wo.A00("id");
        return c2wo;
    }

    public static void A1K(Context context, Intent intent, C0M4 c0m4) {
        ((C06I) c0m4.get()).A03().A0B(context, intent);
    }

    public static void A1L(Context context, TextView textView, int i) {
        String string = context.getString(i);
        C24750yX.A0C(string);
        textView.setText(StringLocaleUtil.A00(string, new Object[0]));
    }

    public static void A1M(Parcel parcel, MontageStickerOverlayBounds montageStickerOverlayBounds, int i) {
        if (montageStickerOverlayBounds == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            montageStickerOverlayBounds.writeToParcel(parcel, i);
        }
    }

    public static void A1N(Parcel parcel, String str) {
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }

    public static void A1O(Parcel parcel, Iterator it, int i) {
        parcel.writeParcelable((User) it.next(), i);
    }

    public static void A1P(AnonymousClass088 anonymousClass088, AbstractC09640Lv abstractC09640Lv, EnumC143056mU enumC143056mU) {
        abstractC09640Lv.A01(anonymousClass088, "minor_surface");
        abstractC09640Lv.A01(enumC143056mU.A00(), "entry_point");
    }

    public static void A1Q(AbstractC09640Lv abstractC09640Lv, Long l, String str, long j) {
        abstractC09640Lv.A07(str, String.valueOf(j));
        abstractC09640Lv.A06("relative_position", l);
    }

    public static void A1R(C62112rg c62112rg, long j) {
        c62112rg.A6X("absolute_position", Long.valueOf(j));
        c62112rg.A0H("entry_point");
    }

    public static void A1S(N3P n3p, C52W c52w, FN1 fn1) {
        n3p.A01(fn1);
        c52w.A0C(new NE8(n3p));
    }

    public static void A1T(C0M4 c0m4, ThreadSummary threadSummary) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ((C101144ns) c0m4.get()).A03.A0c(threadSummary);
    }

    public static void A1U(C57B c57b, UBW ubw, DAl dAl, ImmutableList.Builder builder) {
        dAl.A06(c57b.A00(ubw, null));
        InterfaceC163557ke interfaceC163557keA05 = dAl.A05();
        C24750yX.A0C(interfaceC163557keA05);
        builder.add((Object) interfaceC163557keA05);
    }

    public static void A1V(AbstractC30253EFc abstractC30253EFc, Iterator it) {
        ((H5F) it.next()).DM3(abstractC30253EFc);
    }

    public static void A1W(C4MK c4mk, String str, int i) {
        c4mk.A16(str);
        c4mk.A0q(i);
        c4mk.A0j();
    }

    public static void A1X(C4MK c4mk, String str, long j) {
        c4mk.A16(str);
        c4mk.A0u(j);
        c4mk.A0j();
    }

    public static boolean A1Y() {
        return !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342153590447604348L);
    }

    public static boolean A1Z(InterstitialTriggerContext interstitialTriggerContext, String str) {
        return Boolean.parseBoolean(interstitialTriggerContext.A00(str));
    }

    public static boolean A1a(C180958fI c180958fI) {
        return ((MobileConfigUnsafeContext) C180958fI.A00(c180958fI)).AcD(C1DO.A0A, 36317470360875583L);
    }

    public static boolean A1b(Class cls, Object obj) {
        return cls.isAssignableFrom(obj.getClass());
    }
}
