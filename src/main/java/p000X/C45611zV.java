package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageItemInfo;
import android.net.Uri;
import android.util.LruCache;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.1zV */
/* loaded from: classes2.dex */
public final class C45611zV {
    public static final ImmutableList A0A;
    public static final ImmutableList A0B;
    public final C273418w A05 = C273318u.A00(49457);
    public final C273418w A04 = C273518x.A00(100027);
    public final C273418w A07 = C273318u.A00(101207);
    public final C273418w A02 = C273518x.A00(101211);
    public final C273418w A00 = C273518x.A00(16709);
    public final C273418w A03 = C273318u.A00(147807);
    public final C273418w A01 = C273318u.A00(101213);
    public final C273418w A08 = C273518x.A00(101210);
    public final C273418w A09 = C273518x.A00(99887);
    public final C273418w A06 = C273518x.A00(67777);

    static {
        ImmutableList immutableListM415of = ImmutableList.m415of((Object) "com.facebook.katana", (Object) "com.facebook.wakizashi", (Object) "com.facebook.work", (Object) "com.facebook.workdev", (Object) "com.facebook.auth.login");
        C24750yX.A0C(immutableListM415of);
        A0B = immutableListM415of;
        ImmutableList immutableListM416of = ImmutableList.m416of((Object) "com.facebook.katana", (Object) "com.facebook.wakizashi", (Object) "com.facebook.lite", (Object) "com.facebook.work", (Object) "com.facebook.workdev", (Object) "com.facebook.auth.login");
        C24750yX.A0C(immutableListM416of);
        A0A = immutableListM416of;
    }

    public static final C45651zZ A00(C45611zV c45611zV) {
        return (C45651zZ) C273418w.A0D(c45611zV.A06);
    }

    public static final G9P A01(C45611zV c45611zV) {
        return (G9P) C273418w.A0D(c45611zV.A09);
    }

    public static final C62162rm A02(C45611zV c45611zV) {
        return (C62162rm) C273418w.A0D(c45611zV.A08);
    }

    public static final C62172rn A03(C45611zV c45611zV) {
        return (C62172rn) C273418w.A0D(c45611zV.A07);
    }

    public static final C2AH A04(FbUserSession fbUserSession, InterfaceC30073E7k interfaceC30073E7k, C45611zV c45611zV) {
        return C2AA.A01(new C62552sP((Function1) new C22554AnZ(interfaceC30073E7k, 8), 6), ((C56S) C273418w.A0D(c45611zV.A05)).A03(fbUserSession, false, false));
    }

    public static final ListenableFuture A05(Context context, Intent intent, Uri uri, Uri uri2, FbUserSession fbUserSession, C45611zV c45611zV, Integer num, String str) {
        ListenableFuture listenableFutureA04;
        G9P g9pA01;
        StringBuilder sbA0k;
        String str2;
        String str3 = str;
        C24750yX.A0G(num, 0);
        C18O.A1O(uri, 2, fbUserSession);
        String strA00 = C7Zk.A00(intent);
        C45651zZ c45651zZA00 = A00(c45611zV);
        Integer num2 = C0RG.A0j;
        C45651zZ.A02(c45651zZA00, num, num2, strA00, "from_deeplink_launcher", c45651zZA00.A02);
        long jA00 = C62162rm.A00(A01(c45611zV), c45611zV, num, AbstractC10760Rg.A0Z("Start launchSameKeyActivity. deepLinkLauncherSource: ", AbstractC34255GEz.A01(num)));
        if (str == null || str3.length() == 0) {
            str3 = ((FbUserSessionImpl) fbUserSession).A00;
        }
        A00(c45611zV).A09(num2);
        C08060Dl c08060DlA00 = GI2.A00(intent, context.getApplicationInfo(), context.getPackageManager());
        boolean z = !c08060DlA00.isEmpty();
        boolean zA1P = AnonymousClass001.A1P(c08060DlA00.size(), 1);
        A07(context, intent);
        C34226GDj c34226GDjA00 = ((C34162G9z) C273418w.A0D(c45611zV.A02)).A00(str3);
        String strA0k = C18O.A0k(C1CO.A08(), 36875803226866297L);
        if (c34226GDjA00.A00.asBoolean(false)) {
            C62162rm.A06(c45611zV, num, jA00);
        }
        C18Q.A0M(intent, c45611zV, C8VP.A00, strA0k);
        intent.putExtra("deepLink_launcher_source", AbstractC34255GEz.A00(num));
        boolean z2 = c34226GDjA00.A05;
        String strA03 = C62162rm.A03(C62172rn.A00(c45611zV, jA00, z2, z), c45611zV, num, z2, z);
        C4A5 c4a5A03 = C1CO.A03();
        Intent intent2 = C18N.A1X(((C32652FTm) C1C7.A01(null, null, fbUserSession, 101209)).A00, 72342504988549966L) ? intent : null;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5A03;
        mobileConfigUnsafeContext.Ac4(72342947371492643L);
        if (z2 && z && mobileConfigUnsafeContext.Ac4(72340434814309379L)) {
            if (mobileConfigUnsafeContext.Ac4(72340434814374916L)) {
                if (c45611zV.A0H()) {
                    A00(c45611zV).A09(num2);
                    intent.setPackage(strA03);
                    g9pA01 = C62162rm.A01(c45611zV, num);
                    sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("launchSameKeyActivity: openApp: ");
                    sbA0k.append(strA03);
                    str2 = ", deepLinkIntent:";
                }
                listenableFutureA04 = A04(fbUserSession, new C35179Glt(context, intent, uri, uri2, fbUserSession, c45611zV, num, str3, jA00, zA1P), c45611zV);
            } else {
                g9pA01 = C62162rm.A01(c45611zV, num);
                sbA0k = AnonymousClass001.A0k();
                str2 = "launchSameKeyActivity. deepLinkIntent:";
            }
            sbA0k.append(str2);
            sbA0k.append(intent2);
            sbA0k.append(", intentUri: ");
            g9pA01.A00("DeepLinkLauncher", AnonymousClass001.A0e(intent2 != null ? intent2.getDataString() : null, sbA0k));
            C45651zZ.A01(context, intent, c45611zV, num);
            listenableFutureA04 = C45651zZ.A00(c45611zV, jA00);
        } else {
            listenableFutureA04 = A04(fbUserSession, new C35179Glt(context, intent, uri, uri2, fbUserSession, c45611zV, num, str3, jA00, zA1P), c45611zV);
        }
        C1E6.A0D(new C3VF(1, jA00, fbUserSession, c45611zV, num), listenableFutureA04);
        return listenableFutureA04;
    }

    public static final void A06(Context context) {
        C24750yX.A0G(context, 1);
        Intent intentA08 = AnonymousClass001.A08("android.intent.action.VIEW");
        LruCache lruCache = C0C4.A00;
        intentA08.setData(Uri.parse("http://www.facebook.com/lite"));
        AbstractC10200Or.A0B(context, intentA08);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A07(Context context, Intent intent) {
        String str;
        if (C18N.A1X(C1CO.A03(), 72342947373131056L)) {
            String action = intent.getAction();
            intent.setAction("android.intent.action.fb.samekey.VIEW");
            C08060Dl c08060DlA00 = GI2.A00(intent, context.getApplicationInfo(), context.getPackageManager());
            if (c08060DlA00.size() != 1 || (str = ((ActivityInfo) c08060DlA00.get(0)).permission) == null || !str.endsWith("FB_APP_COMMUNICATION")) {
                intent.setAction(action);
                return;
            }
            ActivityInfo activityInfo = (ActivityInfo) c08060DlA00.get(0);
            intent.setComponent(new ComponentName(((PackageItemInfo) activityInfo).packageName, ((PackageItemInfo) activityInfo).name));
            if (activityInfo.launchMode != 0) {
                intent.addFlags(67108864);
            }
            intent.addFlags(268435456);
        }
    }

    public static final boolean A08(Context context, long j) {
        C24750yX.A0G(context, 0);
        return AbstractC064005y.A03(context) <= j * 1048576;
    }

    public static final boolean A09(Context context, C45611zV c45611zV, String str) {
        A00(c45611zV);
        boolean zA0Q = C24750yX.A0Q(0, C0RG.A0O, C0RG.A0j);
        A00(c45611zV).A09(C0RG.A0Y);
        C111455Kn c111455Kn = (C111455Kn) AbstractC272018e.A05(67683);
        if (!c111455Kn.A08() || !c111455Kn.A09()) {
            A00(c45611zV).A06();
            return false;
        }
        c111455Kn.A06(context, str);
        A00(c45611zV).A08();
        return zA0Q;
    }

    public static final boolean A0A(C45611zV c45611zV) {
        return ((AbstractC18840mw) C273418w.A0D(c45611zV.A00)).A01("com.facebook.wakizashi", 0) != null;
    }

    public static final boolean A0B(String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            FirstPartySsoSessionInfo firstPartySsoSessionInfo = (FirstPartySsoSessionInfo) it.next();
            if (A0A.contains(firstPartySsoSessionInfo.A04.A03)) {
                return C24750yX.areEqual(str, firstPartySsoSessionInfo.A08);
            }
        }
        return false;
    }

    @NeverInline
    public final ListenableFuture A0C(Context context, Uri uri, Uri uri2, FbUserSession fbUserSession, Integer num) {
        C24750yX.A0G(fbUserSession, 0);
        C18Q.A0W(num, context, uri);
        return A05(context, new Intent("android.intent.action.VIEW", uri), uri, uri2, fbUserSession, this, num, null);
    }

    public final ListenableFuture A0D(Context context, final FbUserSession fbUserSession) {
        return (C0Nt.A04(context.getPackageManager(), "com.facebook.katana") || (((AbstractC18840mw) C273418w.A0D(this.A00)).A01("com.facebook.lite", 0) != null && C18N.A1X(C1CO.A03(), 72340434814637064L))) ? A04(fbUserSession, new InterfaceC30073E7k() { // from class: X.3Rl
            @Override // p000X.InterfaceC30073E7k
            public boolean CVg(List list) {
                C24750yX.A0G(list, 0);
                return !C45611zV.A0B(((FbUserSessionImpl) fbUserSession).A00, list);
            }
        }, this) : new C1FJ(Boolean.valueOf(C24750yX.A0Q(0, fbUserSession, context)));
    }

    public final void A0E(Context context, Uri uri, Uri uri2, FbUserSession fbUserSession, Integer num) {
        C24750yX.A0G(num, 0);
        A05(context, new Intent("android.intent.action.VIEW", uri), uri, uri2, fbUserSession, this, num, null);
    }

    public final void A0F(Context context, Uri uri, FbUserSession fbUserSession, Integer num) {
        C24750yX.A0G(num, 4);
        A00(this).A09(C0RG.A0C);
        A01(this).A00("DeepLinkLauncher", AnonymousClass001.A0Z(uri, "Start launchUriInIAB fallbackUri: ", AnonymousClass001.A0k()));
        if (uri == null) {
            C273418w.A0G(this.A03);
            LruCache lruCache = C0C4.A00;
            uri = Uri.parse("https://m.facebook.com");
        }
        ((C140926iV) C273418w.A0D(this.A04)).A0L(context, uri, fbUserSession, num == C0RG.A0Y ? EnumC93794aH.A0H : EnumC93794aH.A1V);
    }

    public final void A0G(Context context, Uri uri, FbUserSession fbUserSession, Integer num, String str) {
        C24750yX.A0I(num, context);
        A05(context, new Intent("android.intent.action.VIEW", uri), uri, null, fbUserSession, this, num, str);
    }

    public final boolean A0H() {
        C0M4 c0m4 = this.A00.A00;
        return (((AbstractC18840mw) c0m4.get()).A01("com.facebook.katana", 0) == null && ((AbstractC18840mw) c0m4.get()).A01("com.facebook.wakizashi", 0) == null) ? false : true;
    }

    public final boolean A0I() {
        return ((AbstractC18840mw) this.A00.A00.get()).A01("com.facebook.lite", 0) != null || A0H();
    }

    public final boolean A0J(Context context, FbUserSession fbUserSession) {
        C24750yX.A0I(fbUserSession, context);
        return A09(context, this, "com.facebook.katana");
    }
}
