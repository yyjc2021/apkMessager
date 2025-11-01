package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Base64;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.dialtone.whitelist.DialtoneWhitelistRegexes;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.zero.zerobalance.ping.ZeroBalancePingController;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONArray;
import redex.C$StoreFenceHelper;

/* renamed from: X.1sJ */
/* loaded from: classes2.dex */
public final class C41801sJ extends AbstractC90794Lp {
    public Optional A00;
    public List A01;
    public InterfaceC76143eZ[] A02;
    public C78043jt A03;
    public final Context A04;
    public final Resources A05;
    public final C41831sN A06;
    public final C41821sL A07;
    public final C0M4 A08;
    public final C0M4 A09;
    public final C0M4 A0A;
    public final C0M4 A0B;
    public final C0M4 A0C;
    public final C0M4 A0D;
    public final C0M4 A0E;
    public final C0M4 A0F;
    public final C0M4 A0G;
    public final C0M4 A0H;
    public final C0M4 A0I;
    public final C0M4 A0J;
    public final C0M4 A0K;
    public final C0M4 A0L;
    public final C0M4 A0M;
    public final C0M4 A0N;
    public final C0M4 A0O;
    public final C0M4 A0P;
    public final InterfaceC12750aj A0Q;
    public final C0M4 A0R;
    public final C0M4 A0S;
    public final C0M4 A0T;
    public final C0M4 A0U;
    public final C0M4 A0V;
    public final Set A0W;
    public static final List A0Y = Arrays.asList("com.facebook.katana.activity.media.ViewVideoActivity", "com.facebook.photos.albums.video.VideoAlbumLaunchPlayerActivity", "com.facebook.photos.taggablegallery.ProductionVideoGalleryActivity");
    public static final Set A0X = new HashSet(Arrays.asList("upgrade_to_paid_from_story_nt_upgrade_dialog", "dialtone_settings_screen", AbstractC41811sK.A00(C0RG.A0R), AbstractC41811sK.A00(C0RG.A0Q), AbstractC41811sK.A00(C0RG.A05), AbstractC41811sK.A00(C0RG.A07), AbstractC41811sK.A00(C0RG.A0B), AbstractC41811sK.A00(C0RG.A06), AbstractC41811sK.A00(C0RG.A0g), AbstractC41811sK.A00(C0RG.A0A), AbstractC41811sK.A00(C0RG.A0i), AbstractC41811sK.A00(C0RG.A0h)));

    public C41801sJ(int i) {
        this.A0S = new C27801Bb(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65622);
        this.A0F = new C27801Bb(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65619);
        this.A0M = new C271818c(65723);
        this.A0C = new C271818c(65727);
        this.A0Q = new C271918d(98317);
        this.A0T = new C271818c(65727);
        this.A07 = (C41821sL) C272118f.A01(16706);
        this.A0U = new C271818c(16518);
        this.A0L = new C271818c(65875);
        this.A0K = new C271818c(66013);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A04 = contextA00;
        this.A00 = Absent.INSTANCE;
        this.A06 = (C41831sN) AbstractC272018e.A08(contextA00, null, 16707);
        this.A08 = new C271918d(115192);
        this.A09 = new C271918d(65780);
        this.A0B = new C271818c(16691);
        this.A0A = new C271818c(49602);
        this.A0E = new C271818c(65663);
        this.A0P = new C271918d(65997);
        this.A05 = contextA00.getResources();
        this.A0O = new C271818c(16676);
        this.A0I = new C271818c(67113);
        this.A0J = new C271818c(67303);
        this.A0V = new C271818c(65998);
        this.A0N = new C271818c(49240);
        this.A0D = new C271818c(131140);
        this.A0R = new C271918d(49251);
        this.A02 = new InterfaceC76143eZ[10];
        this.A0W = Collections.newSetFromMap(new WeakHashMap());
        this.A03 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0009  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x000d A[PHI: r1
      0x000d: PHI (r1v3 boolean) = (r1v0 boolean), (r1v4 boolean) binds: [B:20:0x000b, B:18:0x0007] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AnonymousClass368 A00(C36881iW c36881iW, Boolean bool, String str, String str2, boolean z) {
        boolean z2;
        boolean z3;
        C24750yX.A0G(c36881iW, 1);
        if (!z) {
            z2 = false;
            if (str2 != null) {
                z2 = true;
                z3 = str2 == null;
            }
        }
        AnonymousClass368 anonymousClass368 = new AnonymousClass368(str2, z2, z3);
        anonymousClass368.A01();
        anonymousClass368.A02(c36881iW, str);
        if (bool != null) {
            anonymousClass368.A03("switch_to_paid_mode", bool.booleanValue());
        }
        return anonymousClass368;
    }

    private synchronized Set A01() {
        Set set;
        set = this.A0W;
        if (set.isEmpty()) {
            set.addAll(C272118f.A02(81));
            set.addAll((Set) AbstractC272018e.A08(this.A04, null, 16455));
        }
        return set;
    }

    public static void A02(CallerContext callerContext, C41801sJ c41801sJ, Integer num, String str, String str2, boolean z) {
        String str3;
        C2R7 c2r7 = new C2R7("dialtone_whitelisted_impression");
        c2r7.A0E("pigeon_reserved_keyword_module", "dialtone");
        switch (num.intValue()) {
            case 0:
                str3 = TraceFieldType.Uri;
                break;
            case 1:
                str3 = "feature_tag";
                break;
            case 2:
                str3 = "faceweb";
                break;
            case 3:
                str3 = "image_size";
                break;
            default:
                str3 = "flex_plus";
                break;
        }
        c2r7.A0E("whitelist_type", str3);
        c2r7.A0E("whitelisted_element", str);
        if (callerContext != null) {
            c2r7.A0E("whitelisted_callercontext", callerContext.A0G());
        }
        c2r7.A0E("carrier_id", C18N.A0b(c41801sJ.A0P).A09(C1O2.NORMAL));
        if (str2 != null) {
            c2r7.A0E("whitelisted_image_uri", str2);
            c2r7.A0G("dialtone_uri_can_whitelist", z);
        }
        C66322zM.A00((C35291fi) c41801sJ.A0M.get()).A03(c2r7);
    }

    private void A03(InterfaceC76143eZ interfaceC76143eZ, C3I6 c3i6, boolean z) {
        if (interfaceC76143eZ != null) {
            Context contextA0B = A0B() != null ? A0B() : FbInjector.A00();
            if (!(interfaceC76143eZ instanceof C4LV) || c3i6 == null) {
                interfaceC76143eZ.onAfterDialtoneStateChanged(z, contextA0B);
            } else {
                ((C4LV) interfaceC76143eZ).BoW(contextA0B, c3i6, z);
            }
        }
    }

    public static void A04(C41801sJ c41801sJ, String str, long j) {
        c41801sJ.A09(C0RG.A0b);
        if (str == "free_messenger_gif_interstitial") {
            c41801sJ.A01.add(Long.valueOf(j));
            c41801sJ.A0a(null, false);
        }
    }

    public static void A05(InterfaceC44580Kz0 interfaceC44580Kz0, KIL kil, String str, String str2) {
        kil.BiQ(str);
        if (interfaceC44580Kz0 != null) {
            interfaceC44580Kz0.BiQ(str2);
        }
    }

    private void A06(String str, String str2) {
        C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) this.A0U.get(), "zero_mode_switch");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("mode_switch_event", str);
            if (str2 == null) {
                str2 = "";
            }
            C62112rg.A06(c62112rgA0A, str2);
            c62112rgA0A.A7f("carrier_id", A0E());
            c62112rgA0A.A7f("current_mode", A0R() ? "free" : "paid");
            String strA07 = C18N.A0b(this.A0P).A07();
            if (strA07 == null) {
                strA07 = "error";
            }
            c62112rgA0A.A7f("eligibility_hash", strA07);
            c62112rgA0A.Beo();
        }
    }

    private synchronized void A07(boolean z) {
        InterfaceC76143eZ[] interfaceC76143eZArr = (InterfaceC76143eZ[]) A01().toArray(this.A02);
        this.A02 = interfaceC76143eZArr;
        for (InterfaceC76143eZ interfaceC76143eZ : interfaceC76143eZArr) {
            if (interfaceC76143eZ != null) {
                interfaceC76143eZ.onBeforeDialtoneStateChanged(z);
            }
        }
        int i = 0;
        while (true) {
            InterfaceC76143eZ[] interfaceC76143eZArr2 = this.A02;
            if (i < interfaceC76143eZArr2.length) {
                interfaceC76143eZArr2[i] = null;
                i++;
            }
        }
    }

    public static boolean A08(Uri uri) {
        if (uri != null) {
            try {
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                if (uri.getQueryParameter(mobileConfigUnsafeContext.BGE(36873582728577153L, "oh")) != null) {
                    return "z-m".equals(uri.getQueryParameter(mobileConfigUnsafeContext.BGE(36873582728642690L, "_nc_ad")));
                }
            } catch (UnsupportedOperationException unused) {
            }
        }
        return true;
    }

    @Override // p000X.AbstractC90794Lp
    @NeverInline
    public Activity A0B() {
        if (this.A00.isPresent()) {
            return ((C461520y) this.A00.get()).A01;
        }
        return null;
    }

    @Override // p000X.AbstractC90794Lp
    public synchronized C78043jt A0C() {
        C78043jt c78043jt;
        c78043jt = this.A03;
        if (c78043jt == null) {
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(this.A04, null, 65552);
            FbUserSession fbUserSession = C19p.A07;
            FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
            c78043jt = new C78043jt(this, this.A0B, this.A0R);
            C78043jt.A01(fbUserSessionA06, c78043jt);
            this.A03 = c78043jt;
        }
        return c78043jt;
    }

    @Override // p000X.AbstractC90794Lp
    public InterfaceC162197iL A0D(InterfaceC162197iL interfaceC162197iL) {
        C1BN.A0D(this.A04);
        return (A0R() && (interfaceC162197iL instanceof C3Q6) && C18N.A1X(C1CO.A08(), 36310632780530630L)) ? ((C3Q6) interfaceC162197iL).A01 : interfaceC162197iL;
    }

    @Override // p000X.AbstractC90794Lp
    public String A0E() {
        return ((C36881iW) this.A0P.get()).A09(C1O2.NORMAL);
    }

    @Override // p000X.AbstractC90794Lp
    public String A0F() {
        ZeroBalancePingController zeroBalancePingController = (ZeroBalancePingController) this.A0V.get();
        return (zeroBalancePingController.A03 ? zeroBalancePingController.A05() : zeroBalancePingController.A01).logEvent;
    }

    @Override // p000X.AbstractC90794Lp
    public List A0G() {
        ArrayList arrayListA0K;
        C1BN.A0D(this.A04);
        String strBGE = ((MobileConfigUnsafeContext) C1CO.A08()).BGE(36873582727266430L, "FETCH_DID_NOT_RETURN_RESULTS");
        if ("FETCH_DID_NOT_RETURN_RESULTS".equals(strBGE)) {
            arrayListA0K = null;
        } else {
            try {
                arrayListA0K = C0FA.A0K(new JSONArray(strBGE));
            } catch (Exception e) {
                C18N.A0I(this.A0T).softReport("getBlacklistedIntents", e.getMessage(), e);
            }
        }
        return arrayListA0K == null ? A0Y : arrayListA0K;
    }

    @Override // p000X.AbstractC90794Lp
    public void A0H() {
        AnonymousClass498 anonymousClass498 = (AnonymousClass498) AbstractC272018e.A05(69207);
        C0M4 c0m4 = this.A0E;
        FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
        C0K4 c0k4 = anonymousClass498.A0A;
        C18O.A1H(C18P.A0V(c0m4), C18N.A0T(c0k4), C18N.A05(fbSharedPreferencesA0Q, C18N.A0T(c0k4)));
    }

    @Override // p000X.AbstractC90794Lp
    public void A0I() {
        ((C49Y) this.A0S.get()).Cur(AnonymousClass001.A08("com.facebook.zero.ACTION_ZERO_REFRESH_TOKEN").putExtra(AbstractC36434HSp.A00(10), "gatekeeper_changed"));
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0065  */
    @Override // p000X.AbstractC90794Lp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0J(EnumC36520HWx enumC36520HWx) {
        Integer num;
        boolean z;
        if (enumC36520HWx == EnumC36520HWx.PHOTO && ((C40691qE) this.A0B.get()).A05("autoflex_placeholder")) {
            return;
        }
        Activity activityA0B = A0B();
        if (activityA0B == null || !(activityA0B instanceof FragmentActivity)) {
            num = C0RG.A0Y;
        } else {
            C0X0 c0x0BH4 = ((FragmentActivity) activityA0B).BH4();
            if (((InterfaceC76493fQ) this.A0O.get()).D8s()) {
                return;
            }
            C1BN.A0E(activityA0B);
            if (!A0c(enumC36520HWx)) {
                String strA0Z = A0Z(enumC36520HWx);
                C79Y c79y = (C79Y) this.A09.get();
                if (c79y.A08(strA0Z)) {
                    c79y.A0A(c0x0BH4, null, strA0Z);
                    if (enumC36520HWx != EnumC36520HWx.VIDEO) {
                        z = enumC36520HWx == EnumC36520HWx.VIDEO_PREVIEW;
                    }
                    A0b(strA0Z, !z);
                    return;
                }
                return;
            }
            num = C0RG.A0N;
        }
        A09(num);
    }

    @Override // p000X.AbstractC90794Lp
    public synchronized void A0K(InterfaceC76143eZ interfaceC76143eZ) {
        if (interfaceC76143eZ != null) {
            A01().add(interfaceC76143eZ);
        }
    }

    @Override // p000X.AbstractC90794Lp
    public synchronized void A0L(InterfaceC76143eZ interfaceC76143eZ) {
        if (interfaceC76143eZ != null) {
            A01().remove(interfaceC76143eZ);
        }
    }

    @Override // p000X.AbstractC90794Lp
    public void A0M(InterfaceC76723fv interfaceC76723fv, String str) {
        String strA00;
        C1BN.A0E(this.A04);
        C0M4 c0m4 = this.A0E;
        C18N.A1I(C18P.A0V(c0m4), C18N.A0T(C18O.A0N().A0A), false);
        AnonymousClass368 anonymousClass368A00 = !C18N.A1X(C1CO.A08(), 36310632787215378L) ? A00((C36881iW) this.A0P.get(), null, str, null, true) : null;
        if (!A0Q()) {
            if (interfaceC76723fv != null) {
                interfaceC76723fv.BiQ(interfaceC76723fv.Ak1());
            }
            if (anonymousClass368A00 != null) {
                anonymousClass368A00.ARE("dialtone_disabled");
            } else {
                C36881iW c36881iW = (C36881iW) this.A0P.get();
                C24750yX.A0G(c36881iW, 2);
                A00(c36881iW, null, str, null, false).ARE("dialtone_disabled");
            }
            C41831sN c41831sN = this.A06;
            c41831sN.A00 = false;
            C18N.A14(c41831sN.A02).execute(c41831sN.A04);
            return;
        }
        if (anonymousClass368A00 == null) {
            anonymousClass368A00 = A00((C36881iW) this.A0P.get(), null, str, null, true);
        }
        if (A0R()) {
            if (interfaceC76723fv != null) {
                interfaceC76723fv.BiQ(interfaceC76723fv.BMP());
            }
            strA00 = AbstractC36434HSp.A00(133);
        } else {
            A05(interfaceC76723fv, anonymousClass368A00, "notify_listener_before_start", interfaceC76723fv != null ? interfaceC76723fv.B2a() : "");
            A07(true);
            A05(interfaceC76723fv, anonymousClass368A00, "notify_listener_before_end", interfaceC76723fv != null ? interfaceC76723fv.B2Z() : "");
            A06("switch_to_free_mode", str);
            A05(interfaceC76723fv, anonymousClass368A00, "switch_to_free_mode", interfaceC76723fv != null ? interfaceC76723fv.BHS() : "");
            anonymousClass368A00.A03("switch_to_free_mode", true);
            C41831sN c41831sN2 = this.A06;
            c41831sN2.A01();
            this.A0D.get();
            C18N.A1I(C18P.A0V(c0m4), C18N.A0T(C18O.A0N().A0G), true);
            A05(interfaceC76723fv, anonymousClass368A00, "notify_listener_after_start", interfaceC76723fv != null ? interfaceC76723fv.B2Y() : "");
            boolean zA02 = c41831sN2.A02();
            String strAup = anonymousClass368A00.Aup();
            JY7 jy7 = anonymousClass368A00.A00;
            Integer numValueOf = Integer.valueOf(jy7 != null ? jy7.A00 : 0);
            C3I6 c3i6 = new C3I6();
            c3i6.A02 = strAup;
            c3i6.A01 = numValueOf;
            c3i6.A03 = str;
            c3i6.A00 = true;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A0a(c3i6, zA02);
            A05(interfaceC76723fv, anonymousClass368A00, "notify_listener_after_end", interfaceC76723fv != null ? interfaceC76723fv.B2X() : "");
            C0M4 c0m42 = this.A0P;
            anonymousClass368A00.A5J("product_alias_post", C18N.A0b(c0m42).A08());
            String strA07 = C18N.A0b(c0m42).A07();
            anonymousClass368A00.A5J("eligibility_hash_post", strA07 == null ? StrictModeDI.empty : AbstractC41861sQ.A03(strA07));
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
            if (mobileConfigUnsafeContext.Ac4(36310632786887695L)) {
                return;
            }
            boolean zAc4 = mobileConfigUnsafeContext.Ac4(36310632787346452L);
            boolean zAc42 = mobileConfigUnsafeContext.Ac4(36310632787674135L);
            if (zAc4 && zAc42) {
                return;
            } else {
                strA00 = "successfully_switched_mode";
            }
        }
        anonymousClass368A00.ARE(strA00);
    }

    @Override // p000X.AbstractC90794Lp
    public void A0N(InterfaceC76723fv interfaceC76723fv, String str, String str2) {
        String str3;
        C1BN.A0E(this.A04);
        C28051Cd c28051CdA0T = C18N.A0T(((C28991He) AbstractC272018e.A05(69206)).A0X);
        C28051Cd c28051CdA0T2 = C18N.A0T(((C28991He) AbstractC272018e.A05(69206)).A0Y);
        C1BN.A0F(FbInjector.A00(), null);
        boolean zContains = !C18N.A1X(C1CO.A03(), 72341998183194751L) ? false : A0X.contains(str);
        C0M4 c0m4 = this.A0E;
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m4.get();
        if (zContains) {
            C18N.A1I(fbSharedPreferences.edit(), C18N.A0T(((C28991He) AbstractC272018e.A05(69206)).A0A), true);
            C1BN.A0F(FbInjector.A00(), null);
            long jA0B = C18N.A0B(C1CO.A03(), 72623473160029582L);
            if (str2 != null) {
                C3Ib c3IbA00 = C3Ib.A00(C18N.A0Q(c0m4), c28051CdA0T, c28051CdA0T2);
                if (jA0B > 0) {
                    String string = str2.toString();
                    Map map = c3IbA00.A04;
                    C28051Cd c28051Cd = c3IbA00.A03;
                    map.put(String.valueOf(c28051Cd), string);
                    long jCurrentTimeMillis = System.currentTimeMillis() + (1000 * jA0B);
                    C48c c48c = c3IbA00.A00;
                    c48c.CkF(c28051Cd, string);
                    c48c.CkB(c3IbA00.A02, jCurrentTimeMillis);
                    c48c.commit();
                    c3IbA00.A05.schedule(new C3XH(c3IbA00), jA0B, TimeUnit.SECONDS);
                    return;
                }
                return;
            }
            return;
        }
        C3Ib c3IbA002 = C3Ib.A00(fbSharedPreferences, c28051CdA0T, c28051CdA0T2);
        Object obj = c3IbA002.A04.get(String.valueOf(c3IbA002.A03));
        if (obj != null) {
            C3Ib c3IbA003 = C3Ib.A00(C18N.A0Q(c0m4), c28051CdA0T, c28051CdA0T2);
            Map map2 = c3IbA003.A04;
            C28051Cd c28051Cd2 = c3IbA003.A03;
            map2.remove(String.valueOf(c28051Cd2));
            C48c c48c2 = c3IbA003.A00;
            c48c2.Co4(c28051Cd2);
            c48c2.Co4(c3IbA003.A02);
            c48c2.commit();
            str2 = (String) obj;
        }
        AnonymousClass368 anonymousClass368A00 = !C18N.A1X(C1CO.A08(), 36310632787215378L) ? A00((C36881iW) this.A0P.get(), true, str, str2, true) : null;
        C41831sN c41831sN = this.A06;
        if (c41831sN.A02()) {
            if (anonymousClass368A00 == null) {
                anonymousClass368A00 = A00((C36881iW) this.A0P.get(), true, str, str2, true);
            }
            A05(interfaceC76723fv, anonymousClass368A00, "notify_listener_before_start", interfaceC76723fv != null ? interfaceC76723fv.B2a() : "");
            A07(false);
            A05(interfaceC76723fv, anonymousClass368A00, "notify_listener_before_end", interfaceC76723fv != null ? interfaceC76723fv.B2Z() : "");
            A06("switch_to_paid_mode", str);
            A05(interfaceC76723fv, anonymousClass368A00, "switch_to_paid_mode", interfaceC76723fv != null ? interfaceC76723fv.BHT() : "");
            c41831sN.A00 = false;
            C18N.A14(c41831sN.A02).execute(c41831sN.A04);
            this.A0D.get();
            C18N.A1I(C18P.A0V(c0m4), C18N.A0T(C18O.A0N().A0G), false);
            A05(interfaceC76723fv, anonymousClass368A00, "notify_listener_after_start", interfaceC76723fv != null ? interfaceC76723fv.B2Y() : "");
            boolean zA02 = c41831sN.A02();
            String strAup = anonymousClass368A00.Aup();
            JY7 jy7 = anonymousClass368A00.A00;
            Integer numValueOf = Integer.valueOf(jy7 != null ? jy7.A00 : 0);
            C3I6 c3i6 = new C3I6();
            c3i6.A02 = strAup;
            c3i6.A01 = numValueOf;
            c3i6.A03 = str;
            c3i6.A00 = false;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A0a(c3i6, zA02);
            A05(interfaceC76723fv, anonymousClass368A00, "notify_listener_after_end", interfaceC76723fv != null ? interfaceC76723fv.B2X() : "");
            C0M4 c0m42 = this.A0P;
            anonymousClass368A00.A5J("product_alias_post", C18N.A0b(c0m42).A08());
            String strA07 = C18N.A0b(c0m42).A07();
            anonymousClass368A00.A5J("eligibility_hash_post", strA07 == null ? StrictModeDI.empty : AbstractC41861sQ.A03(strA07));
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
            if (mobileConfigUnsafeContext.Ac4(36310632786887695L)) {
                return;
            }
            boolean zAc4 = mobileConfigUnsafeContext.Ac4(36310632787346452L);
            boolean zAc42 = mobileConfigUnsafeContext.Ac4(36310632787674135L);
            if (zAc4 && zAc42) {
                return;
            } else {
                str3 = "successfully_switched_mode";
            }
        } else {
            if (anonymousClass368A00 == null) {
                C36881iW c36881iW = (C36881iW) this.A0P.get();
                C24750yX.A0G(c36881iW, 2);
                anonymousClass368A00 = A00(c36881iW, true, str, str2, AnonymousClass001.A1S(str2));
            }
            str3 = "dialtone_disabled";
        }
        anonymousClass368A00.ARE(str3);
    }

    @Override // p000X.AbstractC90794Lp
    public void A0O(String str) {
        C1BN.A0D(this.A04);
        ((C40691qE) this.A0B.get()).A01(str);
    }

    @Override // p000X.AbstractC90794Lp
    public boolean A0P() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(this.A04, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return A0R() && ((C40691qE) this.A0B.get()).A05("blurred_photos") && C18N.A1X(C1CO.A08(), 36310632778826687L);
    }

    @Override // p000X.AbstractC90794Lp
    public boolean A0Q() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(this.A04, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac5(36314244840497329L, true);
    }

    @Override // p000X.AbstractC90794Lp
    public boolean A0R() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(this.A04, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac5(36314244840497329L, true)) {
            return false;
        }
        C41831sN c41831sN = this.A06;
        if (!c41831sN.A02()) {
            this.A0D.get();
            if (!((FbSharedPreferences) this.A0E.get()).Ac7((C28051Cd) ((C28991He) AbstractC272018e.A05(69206)).A0G.getValue(), false)) {
                if (!((C40691qE) this.A0B.get()).A05("messenger_enable_dialtone_on_cold_start") || !this.A00.isPresent() || !((C461520y) this.A00.get()).A05) {
                    return false;
                }
                c41831sN.A01();
                C2R7 c2r7 = new C2R7("dialtone_explicitly_entered");
                c2r7.A0E("pigeon_reserved_keyword_module", "dialtone");
                c2r7.A0E("ref", "messenger_cold_start");
                c2r7.A0E("carrier_id", C18N.A0b(this.A0P).A09(C1O2.NORMAL));
                C66322zM.A00((C35291fi) this.A0M.get()).A03(c2r7);
                return true;
            }
            c41831sN.A01();
        }
        return true;
    }

    @Override // p000X.AbstractC90794Lp
    public boolean A0S() {
        return ((C40691qE) this.A0B.get()).A06("flex_plus");
    }

    @Override // p000X.AbstractC90794Lp
    public boolean A0T() {
        C0M4 c0m4 = this.A0B;
        return ((C40691qE) c0m4.get()).A05("product_free_messenger") || ((C40691qE) c0m4.get()).A05("product_semi_free_messenger");
    }

    @Override // p000X.AbstractC90794Lp
    public boolean A0U() {
        return ((C40691qE) this.A0B.get()).A06("photo_dialtone");
    }

    @Override // p000X.AbstractC90794Lp
    public boolean A0V(Context context, Intent intent) {
        try {
            try {
                Uri data = intent.getData();
                String host = data != null ? data.getHost() : null;
                this.A0L.get();
                InterfaceC16420iF interfaceC16420iF = (InterfaceC16420iF) this.A0K.get();
                if ((host != null && host.equals("start")) || intent.hasExtra("dialtone://start") || (intent.getStringExtra("key_uri") != null && intent.getStringExtra("key_uri").startsWith("dialtone://start"))) {
                    String stringExtra = intent.getStringExtra("ref");
                    if (!A0R() || (this.A00.isPresent() && ((C461520y) this.A00.get()).A05)) {
                        interfaceC16420iF.Bia("dialtoneOutcome", "paid_mode_or_cold_start");
                        A0M(null, stringExtra);
                        return true;
                    }
                    if (this.A00.isPresent()) {
                        interfaceC16420iF.Bia("dialtoneOutcome", "dialtone_mode_warm_start");
                        return false;
                    }
                    interfaceC16420iF.Bia("dialtoneOutcome", "dialtone_mode_ambiguous_start_temp");
                    C18O.A0M().A0B(context, AnonymousClass001.A08("android.intent.action.VIEW").setData(Uri.parse(C33651cP.A0F)));
                    return true;
                }
                if ((host != null && host.equals("switch_to_dialtone")) || intent.hasExtra("switch_to_dialtone") || (intent.getStringExtra("key_uri") != null && intent.getStringExtra("key_uri").startsWith(AbstractC36434HSp.A00(42)))) {
                    interfaceC16420iF.Bia("dialtoneOutcome", "switch_to_dialtone");
                    A0M(null, intent.getStringExtra("ref"));
                    ((C49Y) this.A0F.get()).Cus("com.facebook.zero.ACTION_ZERO_INTERSTITIAL_REFRESH");
                    return true;
                }
                if ((host == null || !host.equals("open_zb_portal")) && !intent.hasExtra("open_zb_portal") && !"dialtone://open_zb_portal".equals(intent.getStringExtra("key_uri"))) {
                    if ((host == null || !host.equals("switch_to_full_fb")) && !intent.hasExtra("switch_to_full_fb") && !"dialtone://switch_to_full_fb".equals(intent.getStringExtra("key_uri"))) {
                        return false;
                    }
                    interfaceC16420iF.Bia("dialtoneOutcome", "switch_to_full_fb");
                    A0N(null, intent.getStringExtra("ref"), null);
                    return false;
                }
                interfaceC16420iF.Bia("dialtoneOutcome", "zero_balance");
                if (A0B() != null) {
                    A0J(EnumC36520HWx.PHOTO);
                    return true;
                }
                if (!this.A00.isPresent()) {
                    return true;
                }
                ((C461520y) this.A00.get()).A03.add(new InterfaceC75623dM() { // from class: X.3Pm
                    @Override // p000X.InterfaceC75623dM
                    public void Bno() {
                        C41801sJ c41801sJ = this.A00;
                        ((C461520y) c41801sJ.A00.get()).A03.remove(this);
                        c41801sJ.A0J(EnumC36520HWx.PHOTO);
                    }
                });
                return true;
            } catch (Exception unused) {
                C18N.A0I(this.A0C).DBI("dialtone", "Exception during reporting an exception.");
                return false;
            }
        } catch (Exception unused2) {
            C0NH c0nhA0I = C18N.A0I(this.A0C);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("got an exception on handleIntent intent: ");
            sbA0k.append(intent);
            sbA0k.append(", action: ");
            sbA0k.append(intent.getAction());
            sbA0k.append(", type: ");
            sbA0k.append(intent.getType());
            sbA0k.append(", data: ");
            c0nhA0I.DBI("dialtone", AnonymousClass001.A0b(intent.getData(), sbA0k));
            return false;
        }
    }

    @Override // p000X.AbstractC90794Lp
    public boolean A0W(Uri uri, CallerContext callerContext) {
        Object[] objArr;
        String str;
        C1BN.A0E(this.A04);
        C41821sL c41821sL = this.A07;
        if (uri == null) {
            return false;
        }
        if (!C41821sL.A00(uri.toString(), ((DialtoneWhitelistRegexes) c41821sL.A00.get()).A01(EnumC39934IxH.A03))) {
            try {
                String queryParameter = uri.getQueryParameter("efg");
                if (queryParameter == null) {
                    return false;
                }
                try {
                    Object objA0S = ((C47P) c41821sL.A01.get()).A0S(new String(Base64.decode(queryParameter, 0), "UTF-8"), Map.class);
                    Preconditions.checkNotNull(objA0S);
                    if (!((Map) objA0S).containsKey("dtw")) {
                        return false;
                    }
                } catch (IOException e) {
                    objArr = new Object[]{e};
                    str = "Failed JSON parsing of decoded parameter";
                    AbstractC19000nL.A04("DialtoneWhitelist", str, objArr);
                    return false;
                }
            } catch (UnsupportedOperationException e2) {
                objArr = new Object[]{e2};
                str = "Malformed URL causing exception when getting query parameter";
            }
        }
        boolean zA08 = A08(uri);
        if (!zA08) {
            return false;
        }
        A02(callerContext, this, C0RG.A00, uri.toString(), null, zA08);
        return true;
    }

    @Override // p000X.AbstractC90794Lp
    public boolean A0X(Uri uri, CallerContext callerContext, C40150J2o c40150J2o) {
        EnumC36520HWx enumC36520HWx;
        if (A0S() && (enumC36520HWx = c40150J2o.A00) != EnumC36520HWx.VIDEO && enumC36520HWx != EnumC36520HWx.VIDEO_PREVIEW) {
            C1BN.A0D(this.A04);
            boolean zA08 = A08(uri);
            if (zA08) {
                A02(callerContext, this, C0RG.A0Y, "", uri == null ? null : uri.toString(), zA08);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0034  */
    @Override // p000X.AbstractC90794Lp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0Y(Uri uri, CallerContext callerContext, String str) {
        boolean zA08;
        String strA0G = str;
        if (AbstractC29281Ij.A0A(str)) {
            strA0G = callerContext != null ? callerContext.A0G() : "";
        }
        C1BN.A0D(this.A04);
        if (!((C40691qE) this.A0B.get()).A06("zero_whitelist_story_rectangular_thumbnail") || !"native_storiestray".equals(strA0G)) {
            C0M4 c0m4 = this.A07.A00;
            DialtoneWhitelistRegexes dialtoneWhitelistRegexes = (DialtoneWhitelistRegexes) c0m4.get();
            EnumC39934IxH enumC39934IxH = EnumC39934IxH.A02;
            if (C41821sL.A00(strA0G, dialtoneWhitelistRegexes.A01(enumC39934IxH))) {
                zA08 = A08(uri);
                if (zA08) {
                    A02(callerContext, this, C0RG.A01, strA0G, uri == null ? null : uri.toString(), zA08);
                    return true;
                }
            } else if (strA0G.contains(AbstractC93724aA.A00(1412))) {
                Iterator<E> it = ((DialtoneWhitelistRegexes) c0m4.get()).A01(enumC39934IxH).iterator();
                while (it.hasNext()) {
                    if (((Pattern) it.next()).matcher(strA0G).find()) {
                        zA08 = A08(uri);
                        if (zA08) {
                        }
                    }
                }
            }
        }
        return false;
    }

    public String A0Z(EnumC36520HWx enumC36520HWx) {
        if (A0S()) {
            return "flex_plus";
        }
        int iOrdinal = enumC36520HWx.ordinal();
        return (iOrdinal == 2 || iOrdinal == 9) ? "dialtone_video_interstitial" : iOrdinal != 10 ? iOrdinal != 12 ? (iOrdinal == 7 && ((C40691qE) this.A0B.get()).A05("free_messenger_gif_interstitial")) ? "free_messenger_gif_interstitial" : "dialtone_photo_interstitial" : "block_photos_download_from_album" : "messenger_dialtone_location_interstitial";
    }

    public synchronized void A0a(C3I6 c3i6, boolean z) {
        InterfaceC76143eZ[] interfaceC76143eZArr = (InterfaceC76143eZ[]) A01().toArray(this.A02);
        this.A02 = interfaceC76143eZArr;
        int i = 0;
        while (true) {
            if (i >= interfaceC76143eZArr.length) {
                break;
            }
            InterfaceC76143eZ interfaceC76143eZ = interfaceC76143eZArr[i];
            if ((interfaceC76143eZ instanceof C41771sF) || (interfaceC76143eZ instanceof C59350Tmm)) {
                A03(interfaceC76143eZ, c3i6, z);
                interfaceC76143eZArr = this.A02;
                interfaceC76143eZArr[i] = null;
            }
            i++;
        }
        for (InterfaceC76143eZ interfaceC76143eZ2 : interfaceC76143eZArr) {
            A03(interfaceC76143eZ2, c3i6, z);
        }
        int i2 = 0;
        while (true) {
            InterfaceC76143eZ[] interfaceC76143eZArr2 = this.A02;
            if (i2 < interfaceC76143eZArr2.length) {
                interfaceC76143eZArr2[i2] = null;
                i2++;
            }
        }
    }

    public void A0b(String str, boolean z) {
        C2R7 c2r7 = new C2R7("dialtone_upgrade_dialog_impression");
        c2r7.A0E("pigeon_reserved_keyword_module", "dialtone");
        c2r7.A0E(AnonymousClass000.A00(322), str);
        c2r7.A0G("is_photo", z);
        c2r7.A0E("carrier_id", C18N.A0b(this.A0P).A09(C1O2.NORMAL));
        C66322zM.A00((C35291fi) this.A0M.get()).A03(c2r7);
    }

    public boolean A0c(EnumC36520HWx enumC36520HWx) {
        if (((C40925JYe) this.A08.get()).A01()) {
            return true;
        }
        if (enumC36520HWx != EnumC36520HWx.PHOTO || ((C40691qE) this.A0B.get()).A06("dialtone_photo_interstitial")) {
            return (enumC36520HWx == EnumC36520HWx.VIDEO || enumC36520HWx == EnumC36520HWx.VIDEO_PREVIEW) && !((C40691qE) this.A0B.get()).A06("dialtone_video_interstitial");
        }
        return true;
    }

    public C41801sJ() {
        Context contextA00;
        this(0);
        if (FbInjector.A02 == null) {
            contextA00 = FbInjector.A00();
        } else {
            contextA00 = FbInjector.A02;
        }
        this.A0G = new C271918d(contextA00, 114844);
        this.A0H = new C271818c(16780);
        this.A01 = new ArrayList();
    }
}
