package p000X;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.location.platform.api.Location;
import com.facebook.messaging.attribution.ChatHeadsReplyFlowHandlerActivity;
import com.facebook.messaging.attribution.InlineReplyFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import dalvik.annotation.optimization.NeverInline;
import java.nio.charset.Charset;
import java.util.List;
import java.util.ListIterator;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;

/* renamed from: X.6Zv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C136146Zv {
    public static final String A0F;
    public InterfaceC36276HMc A00;
    public final Context A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C111455Kn A05;
    public final C1Ae A06;
    public final C136166Zx A07;
    public final C136196a0 A08;
    public final C136156Zw A09 = new C136156Zw(this);
    public final C136176Zy A0A;
    public final C136186Zz A0B;
    public final C51W A0C;
    public final C06I A0D;
    public final C5VN A0E;

    static {
        String string = C136146Zv.class.toString();
        C24750yX.A0C(string);
        A0F = string;
    }

    public C136146Zv(C1Ae c1Ae) {
        this.A06 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A02 = C273318u.A03(interfaceC76673fl, 100765);
        this.A05 = (C111455Kn) AbstractC272018e.A09(interfaceC76673fl, 67683);
        this.A03 = C273318u.A03(interfaceC76673fl, 100992);
        this.A0E = (C5VN) C272118f.A01(49287);
        this.A07 = (C136166Zx) C272118f.A01(131861);
        this.A0C = (C51W) C272118f.A01(68102);
        this.A04 = C273318u.A03(interfaceC76673fl, 131863);
        this.A0A = (C136176Zy) AbstractC272018e.A09(interfaceC76673fl, 131864);
        this.A0B = (C136186Zz) C272118f.A01(131865);
        this.A01 = (Context) AbstractC272018e.A09(interfaceC76673fl, 66026);
        this.A0D = (C06I) C272118f.A01(3);
        this.A08 = (C136196a0) AbstractC272018e.A09(interfaceC76673fl, 131862);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0023 A[PHI: r4
      0x0023: PHI (r4v5 java.lang.String) = (r4v3 java.lang.String), (r4v9 java.lang.String) binds: [B:20:0x0083, B:5:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Intent A00(FbUserSession fbUserSession, C136146Zv c136146Zv, ThreadKey threadKey, Integer num, String str, String str2, String str3, String str4) {
        Intent intentA00;
        Bundle bundle;
        NFK nfk;
        String str5;
        if (C51W.A00(20150314)) {
            PackageManager packageManager = c136146Zv.A0B.A00.getPackageManager();
            Intent intentA05 = AbstractC93764aE.A05(str2);
            String str6 = "com.facebook.orca.category.PLATFORM_THREAD_20150314";
            intentA05.addCategory("com.facebook.orca.category.PLATFORM_THREAD_20150314");
            if (packageManager.resolveActivity(intentA05, 65536) == null) {
                if (C51W.A00(20150311)) {
                    PackageManager packageManager2 = c136146Zv.A0B.A00.getPackageManager();
                    Intent intentA052 = AbstractC93764aE.A05(str2);
                    str6 = "com.facebook.orca.category.PLATFORM_THREAD_20150311";
                    intentA052.addCategory("com.facebook.orca.category.PLATFORM_THREAD_20150311");
                    if (packageManager2.resolveActivity(intentA052, 65536) != null) {
                    }
                }
                if (C51W.A00(20141218)) {
                    PackageManager packageManager3 = c136146Zv.A0B.A00.getPackageManager();
                    Intent intentA053 = AbstractC93764aE.A05(str2);
                    intentA053.addCategory("com.facebook.orca.category.PLATFORM_REPLY_20141218");
                    if (packageManager3.resolveActivity(intentA053, 65536) != null) {
                        C136176Zy c136176Zy = c136146Zv.A0A;
                        intentA00 = C136176Zy.A00(str2, str3, str4);
                        intentA00.addCategory("com.facebook.orca.category.PLATFORM_REPLY_20141218");
                        Bundle bundleExtra = intentA00.getBundleExtra("al_applink_data");
                        if (bundleExtra != null) {
                            bundle = bundleExtra.getBundle(Location.EXTRAS);
                            if (bundle != null) {
                                bundle.putBoolean("com.facebook.orca.extra.IS_REPLY", true);
                            }
                        } else {
                            bundle = null;
                        }
                        nfk = (NFK) AbstractC93754aD.A0m(c136176Zy.A01, fbUserSession, 131866);
                        if (bundle != null) {
                            str5 = "com.facebook.orca.extra.REPLY_TOKEN";
                            bundle.putString(str5, nfk.A01(threadKey, str, str2));
                        }
                    }
                }
                Intent launchIntentForPackage = c136146Zv.A0A.A00.getPackageManager().getLaunchIntentForPackage(str2);
                if (launchIntentForPackage == null) {
                    return null;
                }
                launchIntentForPackage.addCategory(AnonymousClass000.A00(110));
                return launchIntentForPackage;
            }
            C136176Zy c136176Zy2 = c136146Zv.A0A;
            C24750yX.A0G(num, 1);
            intentA00 = C136176Zy.A00(str2, str3, str4);
            intentA00.addCategory(str6);
            Bundle bundleExtra2 = intentA00.getBundleExtra("al_applink_data");
            if (bundleExtra2 != null) {
                bundle = bundleExtra2.getBundle(Location.EXTRAS);
                if (bundle != null) {
                    bundle.putBoolean("com.facebook.orca.extra.IS_REPLY", true);
                }
            } else {
                bundle = null;
            }
            nfk = (NFK) AbstractC93754aD.A0m(c136176Zy2.A01, fbUserSession, 131866);
            if (bundle != null) {
                str5 = "com.facebook.orca.extra.THREAD_TOKEN";
                bundle.putString(str5, nfk.A01(threadKey, str, str2));
            }
        }
        return intentA00;
    }

    public static final void A01(Intent intent, Fragment fragment, C136146Zv c136146Zv, ThreadKey threadKey) {
        try {
            if (intent.hasCategory(AnonymousClass000.A00(110))) {
                c136146Zv.A0D.A00().A0B(c136146Zv.A01, intent);
                return;
            }
            Context context = c136146Zv.A01;
            if (!AbstractC31971Xk.A00(context)) {
                c136146Zv.A0D.A00().A0D(intent, fragment, 1003);
                return;
            }
            C070909i c070909iA06 = c136146Zv.A0D.A06();
            if (!AbstractC31971Xk.A00(context)) {
                throw C18N.A0k();
            }
            Intent intentA0E = C18N.A0E(context, ChatHeadsReplyFlowHandlerActivity.class);
            intentA0E.putExtra(AbstractC76793hO.A00(151), intent);
            intentA0E.putExtra("thread_key", threadKey);
            c070909iA06.A0B(context, intentA0E);
        } catch (ActivityNotFoundException unused) {
            C18960nH.A0N(A0F, "Activity not found for %s", intent);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A02(Intent intent, Fragment fragment, FbUserSession fbUserSession, ThreadKey threadKey) {
        String str;
        String str2;
        String str3;
        List listA0x;
        List listA0t;
        String[] strArrA1b;
        ThreadKey threadKeyA0Q;
        String str4;
        Object[] objArrA1Z;
        String str5;
        C24750yX.A0G(fbUserSession, 0);
        if (intent != null) {
            if (intent.hasExtra("com.facebook.orca.extra.PROTOCOL_VERSION")) {
                int intExtra = intent.getIntExtra("com.facebook.orca.extra.PROTOCOL_VERSION", -1);
                if (intExtra == 20141218) {
                    str = "com.facebook.orca.extra.REPLY_TOKEN";
                } else {
                    if (intExtra != 20150311 && intExtra != 20150314) {
                        str4 = A0F;
                        objArrA1Z = AnonymousClass001.A1Z(intExtra);
                        str5 = "Unsupported protocol version %d";
                        C18960nH.A0N(str4, str5, objArrA1Z);
                        return;
                    }
                    str = "com.facebook.orca.extra.THREAD_TOKEN";
                }
                String stringExtra = intent.getStringExtra(str);
                NFK nfk = (NFK) AbstractC93754aD.A0m(this.A06, fbUserSession, 131866);
                String stringExtra2 = intent.getStringExtra("com.facebook.orca.extra.APPLICATION_ID");
                if (stringExtra == null || stringExtra2 == null) {
                    str2 = A0F;
                    str3 = "Failed to verify reply token";
                } else {
                    try {
                        byte[] bArrDoFinal = NFK.A00(nfk, 2).doFinal(Base64.decode(stringExtra, 0));
                        C24750yX.A0F(bArrDoFinal);
                        Charset charsetForName = Charset.forName("UTF-8");
                        C24750yX.A0C(charsetForName);
                        listA0x = AbstractC93744aC.A0x(new String(bArrDoFinal, charsetForName), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
                    } catch (BadPaddingException | IllegalBlockSizeException unused) {
                    } catch (Throwable th) {
                        C18960nH.A0J(NFK.A06, "Unexpected throwable decrypting reply token", th);
                    }
                    if (listA0x.isEmpty()) {
                        listA0t = C17700kr.A00;
                        strArrA1b = C18N.A1b(listA0t, 0);
                        if (strArrA1b.length != 5) {
                            str2 = A0F;
                            str3 = "Failed to verify reply token";
                        }
                    } else {
                        ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA0x);
                        while (listIteratorA0z.hasPrevious()) {
                            if (C18P.A09(listIteratorA0z) != 0) {
                                listA0t = C18P.A0t(listA0x, listIteratorA0z);
                                break;
                            }
                        }
                        listA0t = C17700kr.A00;
                        strArrA1b = C18N.A1b(listA0t, 0);
                        if (strArrA1b.length != 5 && (threadKeyA0Q = ThreadKey.A0Q(strArrA1b[0], true)) != null) {
                            String str6 = strArrA1b[1];
                            String str7 = strArrA1b[2];
                            C24750yX.A0G(str6, 2);
                            C24750yX.A0G(str7, 3);
                            if (C24750yX.areEqual(threadKey, threadKeyA0Q) && stringExtra2.equals(str6)) {
                                if (1 == AbstractC93734aB.A01(4, strArrA1b)) {
                                    Uri data = intent.getData() != null ? intent.getData() : (Uri) intent.getParcelableExtra(AnonymousClass000.A00(1));
                                    if (data != null) {
                                        String type = intent.getType();
                                        if (type == null && this.A0E.A0B(data) == null) {
                                            str4 = A0F;
                                            objArrA1Z = new Object[]{data};
                                            str5 = "Could not get mimeType for %s";
                                            C18960nH.A0N(str4, str5, objArrA1Z);
                                            return;
                                        }
                                        MediaResource mediaResourceA0p = AbstractC93734aB.A0p(((C32994Fgt) C273418w.A0D(this.A03)).A00(data, (Uri) intent.getParcelableExtra(ECE.A00(460)), type));
                                        InlineReplyFragment inlineReplyFragment = new InlineReplyFragment();
                                        Bundle bundleA0G = C18N.A0G();
                                        bundleA0G.putParcelable("media_resource", mediaResourceA0p);
                                        bundleA0G.putString("app_id", str6);
                                        bundleA0G.putString("app_package", str7);
                                        bundleA0G.putParcelable("reply_intent", intent);
                                        bundleA0G.putParcelable("thread_key", threadKey);
                                        bundleA0G.putBoolean("is_platform_instance", true);
                                        inlineReplyFragment.setArguments(bundleA0G);
                                        C0X0 c0x0 = fragment.mFragmentManager;
                                        if (c0x0 == null) {
                                            throw AnonymousClass001.A0O();
                                        }
                                        C0A7 c0a7 = new C0A7(c0x0);
                                        c0a7.A0R(inlineReplyFragment, "inline_reply_fragment");
                                        c0a7.A07();
                                        C136156Zw c136156Zw = this.A09;
                                        C24750yX.A0G(c136156Zw, 0);
                                        inlineReplyFragment.A04 = c136156Zw;
                                        C136166Zx.A00(this.A07, "view_inline_reply_dialog", str6);
                                        return;
                                    }
                                    str2 = A0F;
                                    str3 = "Missing or malformed uri on reply intent";
                                }
                            }
                        }
                    }
                }
            } else {
                str2 = A0F;
                str3 = "Couldn't find protocol version in reply intent";
            }
            C18960nH.A0E(str2, str3);
        }
    }

    @NeverInline
    public final void A03(Fragment fragment) {
        C0X0 c0x0 = fragment.mFragmentManager;
        if (c0x0 == null) {
            throw AnonymousClass001.A0O();
        }
        InlineReplyFragment inlineReplyFragment = (InlineReplyFragment) c0x0.A0a("inline_reply_fragment");
        if (inlineReplyFragment != null) {
            C136156Zw c136156Zw = this.A09;
            C24750yX.A0G(c136156Zw, 0);
            inlineReplyFragment.A04 = c136156Zw;
        }
    }

    public final void A04(String str, String str2) {
        C24750yX.A0I(str, str2);
        this.A05.A06(this.A01, str2);
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC93744aC.A0f(this.A06, 65552));
        C136196a0 c136196a0 = this.A08;
        C24750yX.A0G(fbUserSessionA08, 0);
        long jNow = c136196a0.A00.now();
        FbSharedPreferences fbSharedPreferences = c136196a0.A01;
        C28051Cd c28051Cd = C136196a0.A03;
        int iAtr = fbSharedPreferences.Atr(C18O.A0K(c28051Cd.A06(str).A06("/install_launch/"), "count"), 0);
        C48c c48cEdit = fbSharedPreferences.edit();
        c48cEdit.Ck8(C18O.A0K(c28051Cd.A06(str).A06("/install_launch/"), "count"), iAtr + 1);
        c48cEdit.CkB(C18O.A0K(c28051Cd.A06(str).A06("/install_launch/"), "timestamp"), jNow);
        c48cEdit.CkB(C136196a0.A02, jNow);
        c48cEdit.commit();
    }
}
