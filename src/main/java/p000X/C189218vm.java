package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.device.DeviceConditionHelper;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: X.8vm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C189218vm {
    public final PlayerOrigin A05;
    public final EnumC51004OiO A06;
    public final C88d A07;
    public final C9HY A08;
    public final EnumC189278vs A09;
    public final Integer A0A;
    public final FbUserSession A0B;
    public final C273418w A04 = C273318u.A00(66216);
    public String A00 = "";
    public String A01 = "";
    public final C273418w A02 = C273518x.A00(16422);
    public final C273418w A03 = C273518x.A00(147566);

    public C189218vm(FbUserSession fbUserSession, PlayerOrigin playerOrigin, EnumC51004OiO enumC51004OiO, C88d c88d, EnumC189278vs enumC189278vs) {
        Integer num;
        String str;
        this.A0B = fbUserSession;
        this.A07 = c88d;
        this.A05 = playerOrigin;
        this.A09 = enumC189278vs;
        this.A06 = enumC51004OiO;
        switch (enumC189278vs.ordinal()) {
            case 18:
            case 20:
            case 23:
            case 64:
                num = C0RG.A01;
                break;
            case 25:
            case 27:
            case 28:
            case 29:
                num = C0RG.A00;
                break;
            default:
                num = C0RG.A0N;
                break;
        }
        this.A0A = num;
        C88d c88d2 = C88d.A0F;
        if (c88d != c88d2) {
            String str2 = c88d.key;
            switch (str2.hashCode()) {
                case -1719950800:
                    str = "fb_shorts_tab";
                    break;
                case -1616443363:
                    str = "playback_default";
                    break;
                case -850939508:
                    str = "msgr_thread_view";
                    break;
                case -600668373:
                    str = "vod_vdd_player_first_video";
                    break;
                case -396308137:
                    str = "explore_surface_tab";
                    break;
                case -380670334:
                    str = "story_tray_autoplay";
                    break;
                case -141929596:
                    str = "marketplace_browse_feed_unit";
                    break;
                case -126532179:
                    str = "search_results_bloks";
                    break;
                case -102212738:
                    str = "stories_viewer";
                    break;
                case -96863429:
                    str = "msgr_media_viewer";
                    break;
                case 100921712:
                    str = "reels_viewer_first_reel";
                    break;
                case 126690153:
                    str = "reels_viewer_ads";
                    break;
                case 303040605:
                    str = "reels_native_watch_in_feed_unit";
                    break;
                case 684886306:
                    str = "newsfeed_feed_story";
                    break;
                case 874051448:
                    str = "reels_viewer";
                    break;
                case 1216827326:
                    str = "vod_vdd_player";
                    break;
                case 1272317037:
                    str = "reels_native_in_feed_unit";
                    break;
            }
            if (str2.equals(str)) {
                C9HY c9hyA02 = A02(enumC189278vs, str2, playerOrigin.A00);
                this.A08 = c9hyA02;
                if (c9hyA02.A0B && C18N.A1X(AbstractC165637oT.A0e(this.A03), 2342153904017835712L)) {
                    if (C18N.A1X(AbstractC165637oT.A0e(this.A03), 36310894804076223L)) {
                        C273418w.A0E(this.A02).execute(new RunnableC21549AQz(this));
                        return;
                    } else {
                        A03(this);
                        return;
                    }
                }
                return;
            }
        }
        this.A08 = A02(enumC189278vs, c88d2.key, playerOrigin.A00);
    }

    public static IFJ A00() {
        return new IFJ(false, 0, 3, (DefaultConstructorMarker) null, 3);
    }

    public static C9HY A01(EnumC189288vt enumC189288vt, String str) {
        return new C9HY(new IFJ(false, 0, 3, (DefaultConstructorMarker) null, 3), EnumC139366fm.Back, enumC189288vt, str, null, null, 0.0f, 0.0f, false, false, false, false, true, false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:176:0x040e. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x05b5 A[PHI: r2 r4 r6 r11
      0x05b5: PHI (r2v21 int) = (r2v7 int), (r2v22 int) binds: [B:229:0x05b3, B:162:0x03be] A[DONT_GENERATE, DONT_INLINE]
      0x05b5: PHI (r4v5 java.lang.String) = (r4v1 java.lang.String), (r4v8 java.lang.String) binds: [B:229:0x05b3, B:162:0x03be] A[DONT_GENERATE, DONT_INLINE]
      0x05b5: PHI (r6v5 int) = (r6v4 int), (r6v6 int) binds: [B:229:0x05b3, B:162:0x03be] A[DONT_GENERATE, DONT_INLINE]
      0x05b5: PHI (r11v17 X.8vt) = (r11v6 X.8vt), (r11v21 X.8vt) binds: [B:229:0x05b3, B:162:0x03be] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009a A[PHI: r0
      0x009a: PHI (r0v119 long) = 
      (r0v106 long)
      (r0v106 long)
      (r0v106 long)
      (r0v106 long)
      (r0v106 long)
      (r0v106 long)
      (r0v106 long)
      (r0v106 long)
      (r0v122 long)
     binds: [B:43:0x0132, B:45:0x0138, B:47:0x013e, B:49:0x0144, B:51:0x014a, B:53:0x0150, B:55:0x0156, B:57:0x015c, B:23:0x0098] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x067f  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x06b4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C9HY A02(EnumC189278vs enumC189278vs, String str, String str2) {
        boolean z;
        EnumC189288vt enumC189288vt;
        String str3;
        int iOrdinal;
        int iOrdinal2;
        EnumC189288vt enumC189288vt2;
        float f;
        float fAp8;
        EnumC189288vt enumC189288vt3;
        boolean zA1X;
        long j;
        EnumC139366fm enumC139366fm;
        EnumC189288vt enumC189288vt4;
        boolean z2;
        boolean z3;
        IFJ ifj;
        long jA0B;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        EnumC189288vt enumC189288vt5;
        float fAp82;
        float fAp83;
        long jA0B2;
        EnumC189288vt enumC189288vt6;
        IFJ ifj2;
        switch (str.hashCode()) {
            case -1719950800:
                if (str.equals("fb_shorts_tab")) {
                    C24750yX.A0G(str2, 0);
                    C1BN.A0A();
                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                    mobileConfigUnsafeContext.Ac4(36310894802437811L);
                    boolean zAc4 = mobileConfigUnsafeContext.Ac4(36310894803683003L);
                    boolean zAc42 = mobileConfigUnsafeContext.Ac4(36310894803486394L);
                    List listA1H = AbstractC16250gj.A1H(EnumC189278vs.A0J, EnumC189278vs.A0L, EnumC189278vs.A0O, EnumC189278vs.A0W, EnumC189278vs.A0X, EnumC189278vs.A0Y);
                    MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) C1CO.A03();
                    if (mobileConfigUnsafeContext2.Ac4(72339313840882342L)) {
                        z = listA1H.contains(enumC189278vs);
                    }
                    IFJ ifj3 = new IFJ(false, 0, 3, (DefaultConstructorMarker) null, 3);
                    if (enumC189278vs == EnumC189278vs.A0P) {
                        ifj3 = new IFJ((int) mobileConfigUnsafeContext2.AxI(72622124540101580L), mobileConfigUnsafeContext2.Ac4(72340649563199138L), 3);
                    }
                    switch (enumC189278vs.ordinal()) {
                        case 20:
                            if (!zAc4) {
                                if (!zAc42) {
                                    enumC189288vt = EnumC189288vt.A04;
                                    break;
                                } else {
                                    enumC189288vt = EnumC189288vt.A09;
                                    break;
                                }
                            } else {
                                enumC189288vt = EnumC189288vt.A07;
                                break;
                            }
                        case 21:
                            MobileConfigUnsafeContext mobileConfigUnsafeContext3 = (MobileConfigUnsafeContext) C1CO.A03();
                            if (!mobileConfigUnsafeContext3.Ac4(72340649562871457L)) {
                                long jAxI = mobileConfigUnsafeContext3.AxI(72622124539708363L);
                                if (0 <= jAxI && jAxI < 9) {
                                    enumC189288vt = (EnumC189288vt) EnumC189288vt.A00.get((int) jAxI);
                                    break;
                                } else {
                                    enumC189288vt = EnumC189288vt.A04;
                                    break;
                                }
                            } else {
                                enumC189288vt = EnumC189288vt.A05;
                                break;
                            }
                    }
                    return new C9HY(ifj3, EnumC139366fm.Back, enumC189288vt, "fb_shorts_tab", null, "reels_tab", 0.0f, 0.0f, true, false, false, z, true, false);
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
            case -1616443363:
                if (str.equals("playback_default")) {
                    C24750yX.A0G(str2, 0);
                    return A01(EnumC189288vt.A04, "playback_default");
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
            case -850939508:
                if (str.equals("msgr_thread_view")) {
                    C24750yX.A0G(str2, 0);
                    return new C9HY(A00(), EnumC139366fm.Back, enumC189278vs.ordinal() == 72 ? EnumC189288vt.A07 : EnumC189288vt.A04, "msgr_thread_view", null, null, 0.0f, 0.0f, false, false, false, true, true, false);
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
            case -600668373:
                str3 = "vod_vdd_player_first_video";
                if (str.equals("vod_vdd_player_first_video")) {
                    C24750yX.A0G(str2, 0);
                    iOrdinal = 64;
                    C1BN.A0A();
                    InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                    iOrdinal2 = enumC189278vs.ordinal();
                    enumC189288vt2 = iOrdinal2 != 64 ? EnumC189288vt.A04 : EnumC189288vt.A07;
                    if (C18N.A1X(interfaceC90164IoA08, 36310894805911241L)) {
                        if (iOrdinal == iOrdinal2) {
                            enumC139366fm = EnumC139366fm.Urgent_front_wth_h3_p0;
                        }
                        return new C9HY(A00(), enumC139366fm, enumC189288vt2, str3, null, null, 0.0f, 0.0f, false, false, false, false, true, false);
                    }
                    enumC139366fm = EnumC139366fm.Back;
                    return new C9HY(A00(), enumC139366fm, enumC189288vt2, str3, null, null, 0.0f, 0.0f, false, false, false, false, true, false);
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
            case -396308137:
                if (str.equals("explore_surface_tab")) {
                    C24750yX.A0G(str2, 0);
                    C1BN.A0A();
                    float f2 = 0.0f;
                    if (C18N.A1X(C1CO.A03(), 2378183448341517486L)) {
                        InterfaceC056402f interfaceC056402fA00 = new C056102c(C18N.A0D()).A00().A00("video_playback_metadata");
                        f = interfaceC056402fA00.getFloat("video_prefetch_explore_subtab_viewport_height", 0.0f);
                        f2 = interfaceC056402fA00.getFloat("video_prefetch_explore_subtab_viewport_width", 0.0f);
                    } else {
                        f = 0.0f;
                    }
                    return new C9HY(A00(), EnumC139366fm.Back, EnumC189288vt.A04, "explore_surface_tab", "ExploreSubtabsPrefetch", null, f, f2, false, false, false, false, false, false);
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
            case -380670334:
                if (str.equals("story_tray_autoplay")) {
                    C24750yX.A0G(str2, 0);
                    return new C9HY(A00(), EnumC139366fm.Back, EnumC189288vt.A04, "story_tray_autoplay", null, null, 0.0f, 0.0f, false, false, false, false, true, false);
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
            case -141929596:
                if (str.equals("marketplace_browse_feed_unit")) {
                    C24750yX.A0G(str2, 0);
                    return new C9HY(A00(), EnumC139366fm.Back, EnumC189288vt.A04, "marketplace_browse_feed_unit", null, null, 0.0f, 0.0f, false, false, false, false, true, false);
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
            case -126532179:
                if (str.equals("search_results_bloks")) {
                    C24750yX.A0G(str2, 0);
                    FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
                    C1BN.A0A();
                    float fAp84 = 0.0f;
                    if (C18N.A1X(C1CO.A03(), 2378184019558537545L)) {
                        C28061Ce c28061Ce = AbstractC28041Cc.A08;
                        fAp8 = fbSharedPreferencesA0W.Ap8(c28061Ce.A06("video_prefetch_serp_grid_viewport_height"), 0.0f);
                        fAp84 = fbSharedPreferencesA0W.Ap8(c28061Ce.A06("video_prefetch_serp_grid_viewport_width"), 0.0f);
                    } else {
                        fAp8 = 0.0f;
                    }
                    return new C9HY(A00(), EnumC139366fm.Back, EnumC189288vt.A04, "search_results_bloks", "SearchGridPrefetch", null, fAp8, fAp84, false, false, false, false, true, false);
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
            case -102212738:
                if (str.equals("stories_viewer")) {
                    InterfaceC90164Io interfaceC90164IoA0B = C1CO.A0B(str2, 0);
                    C1BN.A0A();
                    int iOrdinal3 = enumC189278vs.ordinal();
                    switch (iOrdinal3) {
                        case 46:
                        case 54:
                        case 55:
                        case 57:
                            enumC189288vt3 = EnumC189288vt.A03;
                            if (iOrdinal3 != 50) {
                                j = 36310894803879612L;
                            } else if (iOrdinal3 != 52) {
                                if (iOrdinal3 == 34) {
                                    j = 36310894804010686L;
                                }
                                zA1X = false;
                                break;
                            } else {
                                j = 36310894803945149L;
                            }
                            zA1X = C18N.A1X(interfaceC90164IoA0B, j);
                            break;
                        case 47:
                        case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                        case 49:
                        case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                        case 52:
                        case C0251MC.android_payment.__CONFIG__ /* 56 */:
                        default:
                            enumC189288vt3 = EnumC189288vt.A04;
                            if (iOrdinal3 != 50) {
                            }
                            zA1X = C18N.A1X(interfaceC90164IoA0B, j);
                            break;
                        case 51:
                            long jA0B3 = C18N.A0B(C1CO.A03(), 72622124542329808L);
                            enumC189288vt3 = (0 > jA0B3 || jA0B3 >= 9) ? EnumC189288vt.A04 : (EnumC189288vt) EnumC189288vt.A00.get((int) jA0B3);
                            zA1X = false;
                            break;
                        case 53:
                            enumC189288vt3 = EnumC189288vt.A02;
                            zA1X = false;
                            break;
                    }
                    return new C9HY(A00(), EnumC139366fm.Back, enumC189288vt3, "stories_viewer", null, null, 0.0f, 0.0f, false, false, zA1X, false, true, false);
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
            case -96863429:
                if (str.equals("msgr_media_viewer")) {
                    C24750yX.A0G(str2, 0);
                    return new C9HY(A00(), EnumC139366fm.Back, enumC189278vs.ordinal() == 73 ? EnumC189288vt.A07 : EnumC189288vt.A04, "msgr_media_viewer", null, null, 0.0f, 0.0f, false, false, false, true, true, false);
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
            case 100921712:
                str3 = "reels_viewer_first_reel";
                if (str.equals("reels_viewer_first_reel")) {
                    C24750yX.A0G(str2, 0);
                    C1BN.A0A();
                    InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
                    iOrdinal = enumC189278vs.ordinal();
                    iOrdinal2 = 65;
                    enumC189288vt2 = (iOrdinal == 64 || iOrdinal == 65) ? EnumC189288vt.A07 : EnumC189288vt.A04;
                    if (C18N.A1X(interfaceC90164IoA082, 36310894805845704L)) {
                        if (iOrdinal != 64) {
                        }
                        enumC139366fm = EnumC139366fm.Urgent_front_wth_h3_p0;
                        return new C9HY(A00(), enumC139366fm, enumC189288vt2, str3, null, null, 0.0f, 0.0f, false, false, false, false, true, false);
                    }
                    enumC139366fm = EnumC139366fm.Back;
                    return new C9HY(A00(), enumC139366fm, enumC189288vt2, str3, null, null, 0.0f, 0.0f, false, false, false, false, true, false);
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
            case 126690153:
                if (str.equals("reels_viewer_ads")) {
                    C24750yX.A0G(str2, 0);
                    C1BN.A0A();
                    MobileConfigUnsafeContext mobileConfigUnsafeContext4 = (MobileConfigUnsafeContext) C1CO.A08();
                    return new C9HY(A00(), EnumC139366fm.Back, ((mobileConfigUnsafeContext4.Ac4(36320536970215909L) && enumC189278vs == EnumC189278vs.A0E) || (mobileConfigUnsafeContext4.Ac4(36320536970281446L) && enumC189278vs == EnumC189278vs.A0F)) ? EnumC189288vt.A07 : EnumC189288vt.A04, "reels_viewer_ads", null, "reels_tab", 0.0f, 0.0f, false, false, false, false, true, false);
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
            case 303040605:
                if (str.equals("reels_native_watch_in_feed_unit")) {
                    C24750yX.A0G(str2, 0);
                    return A01(EnumC189288vt.A04, "reels_native_watch_in_feed_unit");
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
            case 684886306:
                if (str.equals("newsfeed_feed_story")) {
                    C24750yX.A0G(str2, 0);
                    FbUserSession fbUserSessionA02 = C1BN.A02();
                    InterfaceC90164Io interfaceC90164IoA083 = C1CO.A08();
                    if (enumC189278vs.ordinal() == 45) {
                        long jA0B4 = C18N.A0B(C1CO.A03(), 72622124541150157L);
                        enumC189288vt4 = (0 > jA0B4 || jA0B4 >= 9) ? EnumC189288vt.A04 : (EnumC189288vt) EnumC189288vt.A00.get((int) jA0B4);
                    }
                    boolean zA1W = C18O.A1W(enumC189278vs, EnumC189278vs.A0f);
                    boolean zA1W2 = C18O.A1W(enumC189278vs, EnumC189278vs.A0p);
                    AbstractC165617oR.A19(AbstractC204809ni.A00, fbUserSessionA02, 0);
                    boolean z8 = (zA1W && C18N.A1X(C1CO.A03(), 72339494235211334L)) || (zA1W2 && C18N.A1X(C1CO.A03(), 72340649564509860L));
                    MobileConfigUnsafeContext mobileConfigUnsafeContext5 = (MobileConfigUnsafeContext) interfaceC90164IoA083;
                    if (mobileConfigUnsafeContext5.Ac4(36310894804600513L)) {
                        String strA0k = C18O.A0k(C1CO.A08(), 36873844757954787L);
                        if (strA0k.length() != 0) {
                            z2 = AbstractC116675e3.A02(EnumC116775eD.A0Q, strA0k, "none", true) > 0;
                        }
                    }
                    if (zA1W2) {
                        z3 = C18N.A1X(C1CO.A03(), 72340649565034154L);
                    }
                    if (z2) {
                        jA0B = mobileConfigUnsafeContext5.AxI(36592369781048114L);
                    } else {
                        if (!z3) {
                            ifj = new IFJ(false, 0, 3, (DefaultConstructorMarker) null, 3);
                            if (!zA1W2) {
                                z4 = C18N.A1X(C1CO.A03(), 72340649564968617L);
                            }
                            if (!mobileConfigUnsafeContext5.Ac4(36310894804666050L)) {
                                String strA0k2 = C18O.A0k(C1CO.A08(), 36873844757954787L);
                                if (strA0k2.length() != 0) {
                                    z5 = AbstractC116675e3.A02(EnumC116775eD.A0Q, strA0k2, "none", true) > 0;
                                }
                            }
                            if (z4) {
                                z6 = z5;
                            }
                            InterfaceC44587Kz7 interfaceC44587Kz7 = (InterfaceC44587Kz7) C272118f.A01(114774);
                            if (!mobileConfigUnsafeContext5.Ac4(36310894806238923L)) {
                                z7 = interfaceC44587Kz7.BbM() ? false : true;
                            }
                            return new C9HY(ifj, EnumC139366fm.Back, enumC189288vt4, "newsfeed_feed_story", null, null, 0.0f, 0.0f, false, z7, z6, z8, true, false);
                        }
                        jA0B = C18N.A0B(C1CO.A03(), 72622124541805518L);
                    }
                    ifj = new IFJ((int) jA0B, true, 3);
                    if (!zA1W2) {
                    }
                    if (!mobileConfigUnsafeContext5.Ac4(36310894804666050L)) {
                    }
                    if (z4) {
                    }
                    InterfaceC44587Kz7 interfaceC44587Kz72 = (InterfaceC44587Kz7) C272118f.A01(114774);
                    if (!mobileConfigUnsafeContext5.Ac4(36310894806238923L)) {
                    }
                    return new C9HY(ifj, EnumC139366fm.Back, enumC189288vt4, "newsfeed_feed_story", null, null, 0.0f, 0.0f, false, z7, z6, z8, true, false);
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
            case 874051448:
                if (str.equals("reels_viewer")) {
                    C24750yX.A0G(str2, 0);
                    C1BN.A0A();
                    if (enumC189278vs.ordinal() == 17) {
                        long jA0B5 = C18N.A0B(C1CO.A03(), 72622124542133199L);
                        enumC189288vt5 = (0 > jA0B5 || jA0B5 >= 9) ? EnumC189288vt.A04 : (EnumC189288vt) EnumC189288vt.A00.get((int) jA0B5);
                    }
                    return A01(enumC189288vt5, "reels_viewer");
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
            case 1216827326:
                if (str.equals("vod_vdd_player")) {
                    C24750yX.A0G(str2, 0);
                    C1BN.A0A();
                    return A01(enumC189278vs.ordinal() != 64 ? EnumC189288vt.A04 : EnumC189288vt.A07, "vod_vdd_player");
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
            case 1272317037:
                if (str.equals("reels_native_in_feed_unit")) {
                    C24750yX.A0G(str2, 0);
                    C1BN.A0A();
                    InterfaceC90164Io interfaceC90164IoA084 = C1CO.A08();
                    C115145bL c115145bL = (C115145bL) C272118f.A01(147565);
                    FbSharedPreferences fbSharedPreferencesA0W2 = C18P.A0W();
                    MobileConfigUnsafeContext mobileConfigUnsafeContext6 = (MobileConfigUnsafeContext) interfaceC90164IoA084;
                    boolean z9 = false;
                    if (mobileConfigUnsafeContext6.Ac4(36310894806107850L) && enumC189278vs != EnumC189278vs.A0Q) {
                        z9 = true;
                    }
                    if (C18N.A1X(C1CO.A03(), 2378186089728058883L)) {
                        C28061Ce c28061Ce2 = AbstractC28041Cc.A08;
                        fAp82 = fbSharedPreferencesA0W2.Ap8(c28061Ce2.A06("video_prefetch_ifu_viewport_height"), 0.0f);
                        fAp83 = fbSharedPreferencesA0W2.Ap8(c28061Ce2.A06("video_prefetch_ifu_viewport_width"), 0.0f);
                    } else {
                        fAp82 = 0.0f;
                        fAp83 = 0.0f;
                    }
                    int iOrdinal4 = enumC189278vs.ordinal();
                    if (iOrdinal4 != 18) {
                        if (iOrdinal4 == 22) {
                            jA0B2 = C18N.A0B(C1CO.A03(), 72621536136069878L);
                            if (0 <= jA0B2 && jA0B2 < 9) {
                                enumC189288vt6 = (EnumC189288vt) EnumC189288vt.A00.get((int) jA0B2);
                            }
                        }
                        enumC189288vt6 = EnumC189288vt.A04;
                    } else {
                        jA0B2 = C18N.A0B(C1CO.A03(), 72621536134169331L);
                        if (jA0B2 != 0 && jA0B2 != 1 && jA0B2 != 2 && jA0B2 != 3 && jA0B2 != 4 && jA0B2 != 5 && jA0B2 != 6 && jA0B2 != 7) {
                            enumC189288vt6 = EnumC189288vt.A04;
                        }
                    }
                    DeviceConditionHelper deviceConditionHelper = c115145bL.A00;
                    if (deviceConditionHelper.A02(false) || !mobileConfigUnsafeContext6.Ac4(36310894805518021L)) {
                        ifj2 = new IFJ(false, 0, 3, (DefaultConstructorMarker) null, 3);
                    } else {
                        mobileConfigUnsafeContext6.AxI(36592369782686518L);
                        ifj2 = new IFJ((int) mobileConfigUnsafeContext6.AxI(36592369782293300L), true, 3);
                    }
                    boolean zA1X2 = iOrdinal4 == 18 ? C18N.A1X(C1CO.A03(), 72340061158969470L) : false;
                    boolean z10 = false;
                    if (!deviceConditionHelper.A02(false) && mobileConfigUnsafeContext6.Ac4(36310894805649094L)) {
                        mobileConfigUnsafeContext6.AxI(36592369782686518L);
                        z10 = true;
                    }
                    return new C9HY(ifj2, EnumC139366fm.Back, enumC189288vt6, "reels_native_in_feed_unit", "IfuPrefetch", null, fAp82, fAp83, false, false, z10, zA1X2, true, z9);
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
            default:
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
        }
    }

    public static final void A03(C189218vm c189218vm) {
        PlayerOrigin playerOrigin = c189218vm.A05;
        String str = playerOrigin.A01;
        if (str == null) {
            StringBuilder sbA0n = AnonymousClass001.A0n("PlayerOrigin: [");
            sbA0n.append(playerOrigin);
            c189218vm.A00 = AnonymousClass001.A0e("] subOrigin cannot be null. ", sbA0n);
            c189218vm.A01 = "PrefetchProductNullSuborigin";
        }
        C88d c88d = c189218vm.A07;
        String[] strArr = c88d.entryPoints;
        ArrayList arrayListA0u = AnonymousClass001.A0u(strArr.length);
        for (String str2 : strArr) {
            arrayListA0u.add(C24750yX.A04(str2));
        }
        String str3 = playerOrigin.A00;
        if (!arrayListA0u.contains(C24750yX.A04(str3))) {
            c189218vm.A00 = AbstractC10760Rg.A0x(c189218vm.A00, "PlayerOrigin: [", str3, "] does not match any product entrypoint in ProductRegistry.kt. ");
            c189218vm.A01 = "PrefetchProductNoMatchingEntryPoint";
        }
        if (!AbstractC18140lj.A0c(c88d.subOrigin, str, true)) {
            c189218vm.A00 = AbstractC10760Rg.A0x(c189218vm.A00, "Player subOrigin: [", str, "] does not match registered subOrigin in ProductRegistry.kt. ");
            c189218vm.A01 = "PrefetchProductNoMatchingSuborigin";
        }
        if (c189218vm.A00.length() > 0) {
            if (C18N.A1V(C1DO.A0A, C1CO.A08(), 36322005848377846L)) {
                C18960nH.A0E("VideoPrefetchProfileConfig", c189218vm.A00);
                InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) C273418w.A0D(c189218vm.A04)).ACl("android_video_playback_fatal_error", 817894363);
                interfaceC09250JqACl.CxF(AnonymousClass001.A0L(c189218vm.A00));
                interfaceC09250JqACl.A8c("errorDomain", "VideoPrefetchProfileConfig");
                interfaceC09250JqACl.A8c("productKey", c88d.key);
                interfaceC09250JqACl.A8c("playerOrigin", playerOrigin.toString());
                interfaceC09250JqACl.A8c("prefetchTag", c189218vm.A09.name());
                interfaceC09250JqACl.A8c("reason", c189218vm.A01);
                interfaceC09250JqACl.report();
            }
        }
    }
}
