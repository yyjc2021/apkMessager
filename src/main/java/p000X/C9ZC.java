package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.prefs.shared.FbSharedPreferences;
import kotlin.enums.EnumEntries;

/* renamed from: X.9ZC */
/* loaded from: classes5.dex */
public final class C9ZC extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C9ZC[] A01;
    public static final C9ZC A06;
    public final int ctaResId;
    public final C28061Ce prefKey;
    public final int subtitleResId;
    public final int titleResId;
    public final C28061Ce tsPrefKey;
    public static final C9ZC A05 = new C9ZC("AVATAR_HOT_LIKE_OPT_IN_WITH_AVATAR", 0, 2132018981, 2132018980, 2132018984);
    public static final C9ZC A04 = new C9ZC("AVATAR_HOT_LIKE_OPT_IN_WITHOUT_AVATAR", 1, 2132018983, 2132018982, 2132018984);
    public static final C9ZC A07 = new C9ZC("TAP_TO_CREATE_AVATAR", 2, 2132018949, 2132018948, 2132018947);
    public static final C9ZC A08 = new C9ZC("TAP_TO_EDIT_AVATAR", 3, 2132018969, 2132018968, 2132018967);
    public static final C9ZC A03 = new C9ZC("AVATAR_EDITOR_EXIT_PROMO_AVATAR_STICKERS", 4, 2132018972, 2132018971, 2132018970);
    public static final C9ZC A09 = new C9ZC("TAP_TO_TRY_AVATAR", 5, 2132034700, 0, 0);
    public static final C9ZC A0A = new C9ZC("TAP_TO_TRY_AVATAR_STUDIO", 6, 0, 0, 0);
    public static final C9ZC A02 = new C9ZC("AVATAR_AUDIO_MESSAGE_MIMICRY", 7, 0, 0, 0);

    static {
        C9ZC c9zc = new C9ZC("AVATAR_STYLE_2_NUX", 8, 0, 0, 0);
        A06 = c9zc;
        C9ZC[] c9zcArr = {A05, A04, A07, A08, A03, A09, A0A, A02, c9zc};
        A01 = c9zcArr;
        A00 = AbstractC269016z.A00(c9zcArr);
    }

    public C9ZC(String str, int i, int i2, int i3, int i4) {
        super(str, i);
        this.titleResId = i2;
        this.subtitleResId = i3;
        this.ctaResId = i4;
        C28061Ce c28061Ce = AbstractC28041Cc.A0B;
        C28061Ce c28061CeA02 = C28081Cg.A02(c28061Ce, "avatar_mimicry_nux_shown_count/");
        String strName = name();
        this.prefKey = c28061CeA02.A06(strName);
        this.tsPrefKey = C28081Cg.A02(c28061Ce, "avatar_mimicry_nux_shown_timestamp/").A06(strName);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C9ZC c9zc, ThreadKey threadKey, FbSharedPreferences fbSharedPreferences, long j) {
        C24750yX.A0G(fbSharedPreferences, 0);
        if (threadKey != null) {
            if (c9zc == A07) {
                C1BN.A0A();
                if (!C18N.A1X(C1CO.A08(), 36318441023879021L)) {
                    if (c9zc == A04) {
                        C1BN.A0A();
                        if (!C18N.A1X(C1CO.A08(), 36317113879506984L)) {
                            if (c9zc == A02 || c9zc == A06) {
                                C48c c48cEdit = fbSharedPreferences.edit();
                                c48cEdit.CkB(c9zc.prefKey.A06(C24750yX.A03(threadKey)), c9zc.A02(threadKey, fbSharedPreferences) + 1);
                                c48cEdit.CkB(c9zc.tsPrefKey.A06(C24750yX.A03(threadKey)), j);
                                c48cEdit.commit();
                            }
                        }
                    }
                }
            }
        }
        C48c c48cEdit2 = fbSharedPreferences.edit();
        C28061Ce c28061Ce = c9zc.prefKey;
        c48cEdit2.CkB(c28061Ce, C18O.A06(fbSharedPreferences, c28061Ce) + 1);
        c48cEdit2.CkB(c9zc.tsPrefKey, j);
        c48cEdit2.commit();
    }

    public static C9ZC valueOf(String str) {
        return (C9ZC) Enum.valueOf(C9ZC.class, str);
    }

    public static C9ZC[] values() {
        return (C9ZC[]) A01.clone();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long A01(ThreadKey threadKey, FbSharedPreferences fbSharedPreferences) {
        C28061Ce c28061CeA06;
        C24750yX.A0G(fbSharedPreferences, 1);
        if (threadKey == null) {
            c28061CeA06 = this.tsPrefKey;
        } else if (this == A07) {
            C1BN.A0A();
            if (!C18N.A1V(C1DO.A0A, C1CO.A08(), 36318441023879021L)) {
                if (this == A04) {
                    C1BN.A0A();
                    if (!C18N.A1V(C1DO.A0A, C1CO.A08(), 36317113879506984L)) {
                        if (this == A02) {
                        }
                    }
                }
            }
            c28061CeA06 = this.tsPrefKey.A06(C24750yX.A03(threadKey));
        }
        return fbSharedPreferences.AxM(c28061CeA06, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long A02(ThreadKey threadKey, FbSharedPreferences fbSharedPreferences) {
        C28061Ce c28061CeA06;
        C24750yX.A0G(fbSharedPreferences, 0);
        if (threadKey == null) {
            c28061CeA06 = this.prefKey;
        } else if (this == A07) {
            C1BN.A0A();
            if (!C18N.A1X(C1CO.A08(), 36318441023879021L)) {
                if (this == A04) {
                    C1BN.A0A();
                    if (!C18N.A1X(C1CO.A08(), 36317113879506984L)) {
                        if (this == A06) {
                        }
                    }
                }
            }
            c28061CeA06 = this.prefKey.A06(C24750yX.A03(threadKey));
        }
        return fbSharedPreferences.AxM(c28061CeA06, 0L);
    }
}
