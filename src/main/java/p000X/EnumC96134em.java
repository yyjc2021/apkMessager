package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import java.util.List;
import kotlin.enums.EnumEntries;

/* renamed from: X.4em */
/* loaded from: classes4.dex */
public final class EnumC96134em extends Enum {
    public static final C28051Cd A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC96134em[] A02;
    public static final EnumC96134em A03;
    public static final EnumC96134em A04;
    public static final EnumC96134em A05;
    public static final EnumC96134em A06;
    public static final EnumC96134em A07;
    public static final EnumC96134em A08;
    public static final EnumC96134em A09;
    public static final EnumC96134em A0A;
    public static final EnumC96134em A0B;
    public static final EnumC96134em A0C;
    public static final EnumC96134em A0D;
    public static final EnumC96134em A0E;
    public static final EnumC96134em A0F;
    public static final EnumC96134em A0G;
    public static final EnumC96134em A0H;
    public static final EnumC96134em A0I;
    public static final EnumC96134em A0J;
    public static final EnumC96134em A0K;
    public static final EnumC96134em A0L;
    public static final EnumC96134em A0M;
    public static final EnumC96134em A0N;
    public static final EnumC96134em A0O;
    public static final EnumC96134em A0P;
    public static final EnumC96134em A0Q;
    public static final EnumC96134em A0R;
    public static final EnumC96134em A0S;
    public static final EnumC96134em A0T;
    public static final EnumC96134em A0U;
    public static final EnumC96134em A0V;
    public static final EnumC96134em A0W;
    public static final EnumC96134em A0X;
    public static final EnumC96134em A0Y;
    public boolean disableSessionedUserScopedKey;
    public final String graphName;
    public List jewelCountNotifications = AnonymousClass001.A0t();
    public final String prefKey;
    public final int styleIndex;

    static {
        EnumC96134em enumC96134em = new EnumC96134em(0, 0, "MESSENGER", "inbox");
        A0O = enumC96134em;
        EnumC96134em enumC96134em2 = new EnumC96134em(1, 1, "FRIEND_REQUESTS", "friendrequests");
        A0G = enumC96134em2;
        EnumC96134em enumC96134em3 = new EnumC96134em(2, 2, "NOTIFICATIONS", "notifications");
        A0Q = enumC96134em3;
        EnumC96134em enumC96134em4 = new EnumC96134em(3, 3, "EVENTS", "events");
        A0B = enumC96134em4;
        EnumC96134em enumC96134em5 = new EnumC96134em(4, 4, "FEED", "feed");
        A0E = enumC96134em5;
        EnumC96134em enumC96134em6 = new EnumC96134em(5, 5, "VIDEO_HOME", "videohome");
        A0Y = enumC96134em6;
        EnumC96134em enumC96134em7 = new EnumC96134em(6, 7, "MARKETPLACE", "marketplace");
        A0M = enumC96134em7;
        EnumC96134em enumC96134em8 = new EnumC96134em(7, 8, "TARGETED_GROUPS_TAB", "targetedgroupstab");
        A0W = enumC96134em8;
        EnumC96134em enumC96134em9 = new EnumC96134em(8, 9, "INSTAGRAM", "instagram");
        A0J = enumC96134em9;
        EnumC96134em enumC96134em10 = new EnumC96134em(9, 11, "PAGES", "pages");
        A0S = enumC96134em10;
        EnumC96134em enumC96134em11 = new EnumC96134em(10, 12, "FOX", "fox");
        A0F = enumC96134em11;
        EnumC96134em enumC96134em12 = new EnumC96134em(11, 13, "BOOKMARK", "bookmark");
        A04 = enumC96134em12;
        EnumC96134em enumC96134em13 = new EnumC96134em(12, 14, "CREATOR", "creator");
        A08 = enumC96134em13;
        EnumC96134em enumC96134em14 = new EnumC96134em(13, 15, "DITTO", "ditto");
        A09 = enumC96134em14;
        EnumC96134em enumC96134em15 = new EnumC96134em(14, 16, "DITTO_PROMOTION", "ditto_promotion");
        A0A = enumC96134em15;
        EnumC96134em enumC96134em16 = new EnumC96134em(15, 17, "GAMES", "games");
        A0H = enumC96134em16;
        EnumC96134em enumC96134em17 = new EnumC96134em(16, 18, "TIMELINE", "timeline");
        A0X = enumC96134em17;
        EnumC96134em enumC96134em18 = new EnumC96134em(17, 20, "GEMSTONE", "gemstone");
        A0I = enumC96134em18;
        EnumC96134em enumC96134em19 = new EnumC96134em(18, 21, "JOBS", "jobs");
        A0K = enumC96134em19;
        EnumC96134em enumC96134em20 = new EnumC96134em(19, 22, "NOTIFICATIONS_APP_BADGE", "notifications_app_badge");
        A0R = enumC96134em20;
        EnumC96134em enumC96134em21 = new EnumC96134em(20, 23, "NEWS", "news");
        A0P = enumC96134em21;
        EnumC96134em enumC96134em22 = new EnumC96134em(21, 24, "SOCAL", "socal");
        A0V = enumC96134em22;
        EnumC96134em enumC96134em23 = new EnumC96134em(22, 25, "MEMORIES", "memories");
        A0N = enumC96134em23;
        EnumC96134em enumC96134em24 = new EnumC96134em(23, 26, "CORONAVIRUS_HUB", "coronavirushub");
        A07 = enumC96134em24;
        EnumC96134em enumC96134em25 = new EnumC96134em(24, 27, "CAMPUS", "campus");
        A05 = enumC96134em25;
        EnumC96134em enumC96134em26 = new EnumC96134em(25, 28, "LOCO", "loco");
        A0L = enumC96134em26;
        EnumC96134em enumC96134em27 = new EnumC96134em(26, 29, "SHOP", "shop");
        A0U = enumC96134em27;
        EnumC96134em enumC96134em28 = new EnumC96134em(27, 30, "FB_SHORTS", "fbshorts");
        A0D = enumC96134em28;
        EnumC96134em enumC96134em29 = new EnumC96134em(28, 31, "APP_BADGE", "app_badge");
        A03 = enumC96134em29;
        EnumC96134em enumC96134em30 = new EnumC96134em(29, 32, "COMMUNITY_PANEL", "community_panel");
        A06 = enumC96134em30;
        EnumC96134em enumC96134em31 = new EnumC96134em(30, 33, "PROFESSIONAL_DASHBOARD", "professional_dashboard");
        A0T = enumC96134em31;
        EnumC96134em enumC96134em32 = new EnumC96134em(31, 34, "FB_EXPLORE", "fbexplore");
        A0C = enumC96134em32;
        EnumC96134em[] enumC96134emArr = new EnumC96134em[33];
        System.arraycopy(new EnumC96134em[]{enumC96134em28, enumC96134em29, enumC96134em30, enumC96134em31, enumC96134em32, new EnumC96134em(32, 35, "LOCAL_HUB", "local_hub")}, C18O.A1X(new EnumC96134em[]{enumC96134em, enumC96134em2, enumC96134em3, enumC96134em4, enumC96134em5, enumC96134em6, enumC96134em7, enumC96134em8, enumC96134em9, enumC96134em10, enumC96134em11, enumC96134em12, enumC96134em13, enumC96134em14, enumC96134em15, enumC96134em16, enumC96134em17, enumC96134em18, enumC96134em19, enumC96134em20, enumC96134em21, enumC96134em22, enumC96134em23, enumC96134em24, enumC96134em25, enumC96134em26, enumC96134em27}, enumC96134emArr) ? 1 : 0, enumC96134emArr, 27, 6);
        A02 = enumC96134emArr;
        A01 = AbstractC269016z.A00(enumC96134emArr);
        A00 = C18O.A0K(AbstractC28041Cc.A04, "jewels/");
    }

    public EnumC96134em(int i, int i2, String str, String str2) {
        super(str, i);
        this.graphName = str2;
        this.styleIndex = i2;
        this.prefKey = str2;
        this.jewelCountNotifications = AnonymousClass001.A0t();
    }

    public static EnumC96134em valueOf(String str) {
        return (EnumC96134em) Enum.valueOf(EnumC96134em.class, str);
    }

    public static EnumC96134em[] values() {
        return (EnumC96134em[]) A02.clone();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C28051Cd A00() {
        boolean z;
        if (!this.disableSessionedUserScopedKey) {
            C273418w c273418w = AbstractC96144en.A00;
            FbUserSession fbUserSession = C19p.A07;
            AbstractC93754aD.A1E(AbstractC96144en.A00);
            z = C18N.A1X(C1CO.A08(), 2342160737273131851L);
        }
        this.disableSessionedUserScopedKey = z;
        if (z) {
            C4JC c4jcA06 = A00.A06(Uri.encode(this.prefKey)).A06("/count");
            C24750yX.A0F(c4jcA06);
            return (C28051Cd) c4jcA06;
        }
        C273418w c273418w2 = AbstractC96144en.A00;
        FbInjector.A00();
        return ((C29051Hk) C272118f.A01(131079)).A03(AbstractC28041Cc.A04, AbstractC10760Rg.A0k("jewels/", Uri.encode(this.prefKey), "/count"));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C28051Cd A01() {
        boolean z;
        if (!this.disableSessionedUserScopedKey) {
            C273418w c273418w = AbstractC96144en.A00;
            FbUserSession fbUserSession = C19p.A07;
            AbstractC93754aD.A1E(AbstractC96144en.A00);
            z = C18N.A1X(C1CO.A08(), 2342160737273131851L);
        }
        this.disableSessionedUserScopedKey = z;
        if (z) {
            C4JC c4jcA06 = A00.A06(Uri.encode(this.prefKey)).A06("/prev_count");
            C24750yX.A0F(c4jcA06);
            return (C28051Cd) c4jcA06;
        }
        C273418w c273418w2 = AbstractC96144en.A00;
        FbInjector.A00();
        return ((C29051Hk) C272118f.A01(131079)).A03(AbstractC28041Cc.A04, AbstractC10760Rg.A0k("jewels/", Uri.encode(this.prefKey), "/prev_count"));
    }
}
