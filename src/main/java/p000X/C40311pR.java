package p000X;

import android.app.NotificationChannel;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.media.AudioManager;
import android.net.Uri;
import android.preference.Preference;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.NotificationSetting;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R$layout.C01932;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.1pR */
/* loaded from: classes2.dex */
public final class C40311pR {
    public DialogInterfaceC37358Hog A00;
    public C4EB A01;
    public C33807Fw3 A02;
    public C4GU A03;
    public C4GU A04;
    public C4GU A05;
    public String A06;
    public final Context A07;
    public final AudioManager A08;
    public final FbUserSession A09;
    public final C49Y A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C273418w A0M;
    public final C273418w A0N;
    public final C273418w A0O;
    public final C273418w A0P;
    public final C273418w A0Q;
    public final C273418w A0R;
    public final C273418w A0S;
    public final C273418w A0T;
    public final C273418w A0U;
    public final C273418w A0V;
    public final C273418w A0W;
    public final C273418w A0X;
    public final C273418w A0Y;
    public final C273418w A0Z;
    public final C273418w A0a;
    public final C273418w A0b;
    public final C273418w A0c;
    public final C273418w A0d;
    public final C273418w A0e;
    public final C273418w A0f;
    public final C34331dm A0g;
    public final C40381pY A0h;
    public final ThreadKey A0i;
    public final C40321pS A0j;
    public final InterfaceC09450Kv A0k;
    public final InterfaceC09450Kv A0l;
    public final Map A0m;
    public final C40371pX A0n;
    public final C273418w A0o;
    public final C40361pW A0p;
    public final C4HN A0q;
    public final C40331pT A0r;

    public C40311pR(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        String string;
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A07 = context;
        this.A09 = fbUserSession;
        this.A0i = threadKey;
        this.A0l = new C63632uO(this, 2);
        this.A0k = new C63632uO(this, 1);
        this.A0G = C273518x.A00(65663);
        this.A0j = (C40321pS) AbstractC272018e.A08(context, null, 16689);
        this.A0r = (C40331pT) AbstractC272018e.A08(context, null, 67053);
        this.A0X = C273518x.A00(66066);
        this.A0Y = C273518x.A00(100672);
        this.A0q = (C4HN) AbstractC272018e.A08(context, null, 66318);
        this.A08 = (AudioManager) C28231Dh.A01(context, 131211);
        this.A0p = (C40361pW) AbstractC272018e.A05(100656);
        this.A0S = C273518x.A00(66069);
        this.A0A = (C49Y) C28231Dh.A01(context, 65620);
        this.A0U = C273518x.A00(68117);
        this.A0H = C273518x.A00(66942);
        this.A0M = C273518x.A00(100661);
        this.A0P = C273518x.A00(98435);
        this.A0B = C273518x.A00(16709);
        this.A0I = C273518x.A00(66220);
        this.A0g = (C34331dm) C272118f.A01(67365);
        this.A0n = (C40371pX) C272118f.A01(131187);
        this.A0D = C273318u.A00(68495);
        this.A0O = C273318u.A00(100515);
        this.A0N = C273318u.A00(99379);
        this.A0L = C273318u.A00(67996);
        this.A0c = C273518x.A00(3);
        this.A0a = C273318u.A01(context, 101369);
        this.A0Z = C273318u.A00(99644);
        this.A0K = C273318u.A00(66265);
        this.A0b = C273318u.A01(context, 99498);
        this.A0C = C273318u.A00(67833);
        this.A0o = C273318u.A00(99591);
        this.A0W = C273318u.A00(101362);
        this.A0R = C273318u.A00(101361);
        this.A0E = C273318u.A00(101360);
        this.A0d = C273318u.A00(148177);
        this.A0V = C273318u.A00(100518);
        this.A0T = C273318u.A01(context, 101366);
        this.A0F = C273518x.A00(101211);
        this.A0Q = C273518x.A00(67656);
        this.A0f = C273318u.A00(148143);
        this.A0J = C273518x.A00(101358);
        this.A0m = new HashMap();
        this.A0h = new C40381pY();
        this.A0e = C273518x.A00(16398);
        this.A06 = "";
        User user = (User) AbstractC272018e.A05(66265);
        if (user != null) {
            Name name = user.A0a;
            String str = name.firstName;
            String str2 = name.lastName;
            if (str != null) {
                if (!AbstractC18130li.A0Q(str) && str2 != null && !AbstractC18130li.A0Q(str2)) {
                    string = AbstractC10760Rg.A0n("", str, str2, ' ');
                } else if (!AbstractC18130li.A0Q(str)) {
                    this.A06 = str;
                    return;
                }
            }
            if (str2 != null && !AbstractC18130li.A0Q(str2)) {
                this.A06 = str2;
                return;
            }
            string = context.getString(2132030680);
        } else {
            string = context.getString(2132030680);
        }
        this.A06 = string;
    }

    public static Preference A00(Object obj, Map map) {
        return (Preference) map.get(obj);
    }

    public static final C27642CzD A01(C40311pR c40311pR) {
        return (C27642CzD) C273418w.A0D(c40311pR.A0o);
    }

    public static final FbSharedPreferences A02(C40311pR c40311pR) {
        return C273418w.A0B(c40311pR.A0G);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C28051Cd A03(C40311pR c40311pR) {
        boolean z;
        C28051Cd c28051Cd = C1DM.A3Q;
        C28051Cd c28051Cd2 = C1DM.A0H;
        AudioManager audioManager = c40311pR.A08;
        boolean z2 = audioManager.getRingerMode() > 1 && audioManager.getStreamVolume(5) > 0;
        C273418w c273418w = c40311pR.A0G;
        C48c c48cEdit = C273418w.A0B(c273418w).edit();
        if (z2) {
            z = C273418w.A0B(c273418w).Ac7(c28051Cd2, true);
        }
        C18N.A1I(c48cEdit, c28051Cd, z);
        return c28051Cd;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C28051Cd A04(C40311pR c40311pR) {
        boolean z;
        C28051Cd c28051Cd = C1DM.A3R;
        C28051Cd c28051Cd2 = C1DM.A0I;
        boolean zA1T = C18O.A1T(c40311pR.A08.getRingerMode());
        C273418w c273418w = c40311pR.A0G;
        C48c c48cEdit = C273418w.A0B(c273418w).edit();
        if (zA1T) {
            z = C273418w.A0B(c273418w).Ac7(c28051Cd2, true);
        }
        C18N.A1I(c48cEdit, c28051Cd, z);
        return c28051Cd;
    }

    private final C46455M2k A05(Preference.OnPreferenceChangeListener onPreferenceChangeListener, Preference.OnPreferenceClickListener onPreferenceClickListener, C28051Cd c28051Cd, C28051Cd c28051Cd2, int i, int i2, boolean z) {
        C24750yX.A0G(c28051Cd, 0);
        C46455M2k c46455M2k = new C46455M2k(this.A07);
        c46455M2k.setDefaultValue(Boolean.valueOf(A0M(c28051Cd, c28051Cd2, z)));
        c46455M2k.A01(c28051Cd);
        c46455M2k.setTitle(i);
        c46455M2k.setLayoutResource(C01932._name_removed__res_0x7f1e059b);
        c46455M2k.setOrder(Integer.MAX_VALUE);
        if (i2 != 0) {
            c46455M2k.setSummary(i2);
        }
        c46455M2k.setPersistent(C273418w.A0B(this.A0G).BRj(c28051Cd));
        AbstractC29061Hl.A06(this.A09, 101048);
        c46455M2k.setOnPreferenceChangeListener(new GZu(onPreferenceChangeListener, this));
        if (onPreferenceClickListener != null) {
            c46455M2k.setOnPreferenceClickListener(onPreferenceClickListener);
        }
        return c46455M2k;
    }

    private final C46455M2k A06(C28051Cd c28051Cd, C28051Cd c28051Cd2, int i) {
        return A05(null, null, c28051Cd, c28051Cd2, i, 0, true);
    }

    private final C46455M2k A07(C28051Cd c28051Cd, C28051Cd c28051Cd2, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        C24750yX.A0G(c28051Cd, 0);
        C46455M2k c46455M2k = new C46455M2k(this.A07);
        c46455M2k.setDefaultValue(Boolean.valueOf(A0M(c28051Cd, c28051Cd2, z)));
        c46455M2k.A01(c28051Cd);
        c46455M2k.setTitle(charSequence);
        c46455M2k.setLayoutResource(C01932._name_removed__res_0x7f1e059b);
        c46455M2k.setOrder(Integer.MAX_VALUE);
        c46455M2k.setSummary(charSequence2);
        c46455M2k.setPersistent(C273418w.A0B(this.A0G).BRj(c28051Cd));
        AbstractC29061Hl.A06(this.A09, 101048);
        c46455M2k.setOnPreferenceChangeListener(new GZv(this, 0));
        return c46455M2k;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A08() {
        C28051Cd c28051Cd;
        if (A1A() && (!A0z() || !A12())) {
            c28051Cd = C1DM.A3A;
            if (C273418w.A0B(this.A0G).Ac7(c28051Cd, true)) {
            }
        } else {
            if (!A0z() || this.A0g.A02() != 1) {
                return;
            }
            c28051Cd = C1DM.A3A;
            if (C273418w.A0B(this.A0G).Ac7(c28051Cd, true)) {
                return;
            }
        }
        A0A(A0d(), this, c28051Cd, true);
        A0F(this);
    }

    private final void A09(Preference preference) {
        C40321pS c40321pS = this.A0j;
        boolean zAc7 = C273418w.A0B(this.A0G).Ac7(C1DM.A3A, true);
        preference.setSummary(C18O.A0f(c40321pS.A01, ((User) C18O.A0d(c40321pS.A00, 66265)).A0a.A00(), zAc7 ? 2132030826 : 2132030825));
    }

    @NeverInline
    public static final void A0A(Preference preference, C40311pR c40311pR, C28051Cd c28051Cd, boolean z) {
        C18N.A1I(C273418w.A0B(c40311pR.A0G).edit(), c28051Cd, z);
        A0C(preference, z);
    }

    public static void A0B(Preference preference, C40311pR c40311pR, Object obj, Map map, int i) {
        preference.setOnPreferenceClickListener(new GZw(c40311pR, i));
        map.put(obj, preference);
    }

    public static final void A0C(Preference preference, boolean z) {
        if (preference != null) {
            Preference.OnPreferenceClickListener onPreferenceClickListener = preference.getOnPreferenceClickListener();
            if (onPreferenceClickListener != null) {
                onPreferenceClickListener.onPreferenceClick(preference);
            }
            Preference.OnPreferenceChangeListener onPreferenceChangeListener = preference.getOnPreferenceChangeListener();
            if (onPreferenceChangeListener != null) {
                onPreferenceChangeListener.onPreferenceChange(preference, Boolean.valueOf(z));
            }
        }
    }

    public static final void A0D(final C40311pR c40311pR) {
        if (c40311pR.A1A()) {
            C40321pS c40321pS = c40311pR.A0j;
            final long jA06 = C18O.A06(C18N.A0Q(c40321pS.A03), C1DM.A3P);
            ListenableFuture listenableFutureA0u = c40311pR.A0u();
            C273418w.A0J(c40311pR.A0e, new C4LW() { // from class: X.3V9
                @Override // p000X.C4LW
                public void onFailure(Throwable th) {
                    throw AnonymousClass001.A0P("should not reached");
                }

                @Override // p000X.C4LW
                public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                    Number number = (Number) obj;
                    C40311pR c40311pR2 = this.A01;
                    long j = jA06;
                    if (number != null) {
                        long jLongValue = number.longValue();
                        if (jLongValue != j) {
                            C48c c48cEdit = C273418w.A0B(c40311pR2.A0G).edit();
                            c48cEdit.CkB(C1DM.A3P, jLongValue);
                            c48cEdit.commit();
                        }
                        long jLongValue2 = number.longValue();
                        if ((jLongValue2 != 0 || j == 0) && (jLongValue2 == 0 || j != 0)) {
                            return;
                        }
                        C40311pR.A0F(c40311pR2);
                    }
                }
            }, listenableFutureA0u);
        }
    }

    public static final void A0E(C40311pR c40311pR) {
        C4GU c35693Gyr = c40311pR.A05;
        if (c35693Gyr == null) {
            c35693Gyr = new C35693Gyr(c40311pR.A0n(), c40311pR);
            c40311pR.A05 = c35693Gyr;
        }
        C28051Cd c28051Cd = C1DM.A3c;
        C24750yX.A0F(c35693Gyr);
        C273418w.A0B(c40311pR.A0G).CmX(c35693Gyr, c28051Cd);
    }

    @NeverInline
    public static final void A0F(C40311pR c40311pR) {
        C33807Fw3 c33807Fw3 = c40311pR.A02;
        if (c33807Fw3 != null) {
            c33807Fw3.A00.A1d();
        }
    }

    public static final void A0G(C40311pR c40311pR, String str) {
        c40311pR.A0n.A00(str, C0RG.A0j);
    }

    public static final void A0H(final C40311pR c40311pR, boolean z) {
        C4HN c4hn = c40311pR.A0q;
        Context context = c40311pR.A07;
        C40301pQ c40301pQ = (C40301pQ) c4hn;
        GRc gRc = (GRc) c40301pQ.A01.get();
        FbUserSession fbUserSession = c40301pQ.A00;
        String strA0e = C18O.A0e();
        C24750yX.A0H(fbUserSession, 0, strA0e);
        DialogInterfaceC37358Hog dialogInterfaceC37358HogA00 = GRc.A00(context, fbUserSession, null, null, null, null, new G4I(fbUserSession, FL9.A0B, z ? EnumC32452FKu.A02 : EnumC32452FKu.A03, gRc, strA0e), gRc, null, null, null, null, null, 2132030802, -1);
        c40311pR.A00 = dialogInterfaceC37358HogA00;
        C24750yX.A0F(dialogInterfaceC37358HogA00);
        dialogInterfaceC37358HogA00.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.3Mv
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                C40311pR.A0G(this.A00, "Cancel on mute dialog");
            }
        });
        DialogInterfaceC37358Hog dialogInterfaceC37358Hog = c40311pR.A00;
        C24750yX.A0F(dialogInterfaceC37358Hog);
        dialogInterfaceC37358Hog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: X.3N2
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                C40311pR.A0F(this.A00);
            }
        });
        DialogInterfaceC37358Hog dialogInterfaceC37358Hog2 = c40311pR.A00;
        C24750yX.A0F(dialogInterfaceC37358Hog2);
        dialogInterfaceC37358Hog2.show();
    }

    public static final void A0I(C40311pR c40311pR, boolean z) {
        A0A(c40311pR.A0i(), c40311pR, C1DM.A3N, z);
        A0F(c40311pR);
    }

    public static final boolean A0J(C40311pR c40311pR) {
        C0M4 c0m4 = c40311pR.A0Z.A00;
        return C273418w.A0B(((C34319GHz) c0m4.get()).A00).Ac7(C34319GHz.A01, false) && C273418w.A0B(((C34319GHz) c0m4.get()).A00).Ac7(C34319GHz.A05, false);
    }

    public static final boolean A0K(C40311pR c40311pR) {
        return c40311pR.A0j.A00().A01() == C0RG.A0C;
    }

    public static final boolean A0L(C40311pR c40311pR) {
        NotificationChannel notificationChannelA00;
        if (!((C40351pV) C273418w.A0D(c40311pR.A0U)).A03()) {
            return false;
        }
        C40341pU c40341pU = (C40341pU) C273418w.A0D(c40311pR.A0S);
        if (!((C40351pV) C273418w.A0D(c40341pU.A07)).A03() || C40341pU.A04(c40341pU).A04.isEmpty() || (notificationChannelA00 = AbstractC78763lJ.A00((NotificationChannel) C40341pU.A04(c40341pU).A04.get(AbstractC76793hO.A00(37)))) == null) {
            return false;
        }
        String id = notificationChannelA00.getId();
        C24750yX.A0F(id);
        NotificationChannel notificationChannelA0E = c40341pU.A0E(id);
        if (notificationChannelA0E != null) {
            id = notificationChannelA0E.getId();
        }
        return id != null;
    }

    private final boolean A0M(C28051Cd c28051Cd, C28051Cd c28051Cd2, boolean z) {
        C28051Cd c28051Cd3 = C1DM.A4D;
        return c28051Cd.equals(C18P.A1O() ? C1DM.A3O : C1DM.A3I) ? A0z() : c28051Cd.equals(C1DM.A3P) ? A12() : c28051Cd2 == null || C273418w.A0B(this.A0G).Ac7(c28051Cd2, z);
    }

    public final Preference A0N() {
        Map map = this.A0m;
        Preference preferenceA00 = A00("advanced_notifications", map);
        if (preferenceA00 != null) {
            return preferenceA00;
        }
        Context context = this.A07;
        Preference preference = new Preference(context);
        preference.setTitle(context.getString(2132030740));
        preference.setSummary(context.getString(2132030739));
        preference.setLayoutResource(C01932._name_removed__res_0x7f1e059b);
        A0B(preference, this, "advanced_notifications", map, 0);
        return preference;
    }

    public final Preference A0O() {
        Map map = this.A0m;
        Preference preferenceA00 = A00("android_auto_groups", map);
        if (preferenceA00 != null) {
            return preferenceA00;
        }
        C28051Cd c28051Cd = C1DM.A2z;
        C46455M2k c46455M2kA06 = A06(c28051Cd, c28051Cd, 2132030785);
        map.put("android_auto_groups", c46455M2kA06);
        return c46455M2kA06;
    }

    public final Preference A0P() {
        Map map = this.A0m;
        Preference preferenceA00 = A00("advanced_notifications", map);
        if (preferenceA00 != null) {
            return preferenceA00;
        }
        Context context = this.A07;
        Preference preference = new Preference(context);
        preference.setTitle(context.getString(2132030801));
        preference.setSummary(context.getString(2132030800));
        preference.setLayoutResource(C01932._name_removed__res_0x7f1e059b);
        A0B(preference, this, "advanced_notifications", map, 1);
        return preference;
    }

    public final Preference A0Q() {
        Map map = this.A0m;
        Preference preferenceA00 = A00("notification_background_account", map);
        C28061Ce c28061CeA03 = C28061Ce.A01.A03(C1DM.A5N.A06("setting"), ((FbUserSessionImpl) this.A09).A00);
        if (preferenceA00 != null) {
            return preferenceA00;
        }
        Context context = this.A07;
        C46455M2k c46455M2kA07 = A07(c28061CeA03, c28061CeA03, C18N.A0t(context, 2132030678), C18O.A0f(context, this.A06, 2132030679), false);
        map.put("notification_background_account", c46455M2kA07);
        return c46455M2kA07;
    }

    public final Preference A0R() {
        Map map = this.A0m;
        Preference preferenceA00 = A00("notification_broadcast_channel", map);
        if (preferenceA00 != null) {
            return preferenceA00;
        }
        C28051Cd c28051Cd = C1DM.A30;
        C46455M2k c46455M2kA06 = A06(c28051Cd, c28051Cd, 2132030786);
        map.put("notification_broadcast_channel", c46455M2kA06);
        return c46455M2kA06;
    }

    public final Preference A0S() {
        Map map = this.A0m;
        Preference preferenceA00 = A00("notification_channel_invitations", map);
        int i = C18N.A1X(C273418w.A09(this.A0U), 36321726673602632L) ? 2132030798 : 2132030795;
        if (preferenceA00 != null) {
            return preferenceA00;
        }
        C28051Cd c28051Cd = C1DM.A35;
        C46455M2k c46455M2kA06 = A06(c28051Cd, c28051Cd, i);
        map.put("notification_channel_invitations", c46455M2kA06);
        return c46455M2kA06;
    }

    public final Preference A0T() {
        GZw gZw = new GZw(this, 2);
        Map map = this.A0m;
        Preference preferenceA00 = A00("notificat_chat_heads", map);
        if (preferenceA00 == null) {
            C28051Cd c28051Cd = C24N.A09;
            preferenceA00 = A05(null, gZw, c28051Cd, c28051Cd, 2132030794, 0, false);
        }
        map.put("notificat_chat_heads", preferenceA00);
        return preferenceA00;
    }

    public final Preference A0U() {
        Map map = this.A0m;
        Preference preferenceA00 = A00("notification_community_chat", map);
        if (preferenceA00 != null) {
            return preferenceA00;
        }
        C28051Cd c28051Cd = C1DM.A38;
        C46455M2k c46455M2kA06 = A06(c28051Cd, c28051Cd, 2132030797);
        map.put("notification_community_chat", c46455M2kA06);
        return c46455M2kA06;
    }

    public final Preference A0V() {
        Map map = this.A0m;
        Preference preferenceA00 = A00("disable_custom_thread_notification", map);
        if (preferenceA00 != null) {
            return preferenceA00;
        }
        C28051Cd c28051Cd = C1DM.A39;
        C46455M2k c46455M2kA05 = A05(null, null, c28051Cd, c28051Cd, 2132030712, 2132030711, false);
        map.put("disable_custom_thread_notification", c46455M2kA05);
        return c46455M2kA05;
    }

    public final Preference A0W() {
        Map map = this.A0m;
        Preference preferenceA00 = A00("in_app_sounds", map);
        if (preferenceA00 != null) {
            return preferenceA00;
        }
        C46455M2k c46455M2kA06 = A06(C1DM.A3D, null, 2132030814);
        map.put("in_app_sounds", c46455M2kA06);
        return c46455M2kA06;
    }

    public final Preference A0X() {
        Map map = this.A0m;
        Preference preferenceA00 = A00("led", map);
        if (preferenceA00 != null) {
            return preferenceA00;
        }
        C28051Cd c28051Cd = C1DM.A3E;
        C46455M2k c46455M2kA05 = A05(new GZv(this, 1), null, c28051Cd, c28051Cd, 2132030815, 0, true);
        map.put("led", c46455M2kA05);
        return c46455M2kA05;
    }

    public final Preference A0Y() {
        Map map = this.A0m;
        Preference preferenceA00 = A00("meeting_reminder", map);
        if (preferenceA00 != null) {
            return preferenceA00;
        }
        C28051Cd c28051Cd = C1DM.A3F;
        C46455M2k c46455M2kA05 = A05(null, null, c28051Cd, c28051Cd, 2132030817, 2132030816, true);
        map.put("meeting_reminder", c46455M2kA05);
        return c46455M2kA05;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Preference A0Z() {
        int i;
        C5JT.A04((C5JT) C273418w.A0D(this.A0O), "setting_impression", null, null, null, null, null, null, null, null, null);
        Map map = this.A0m;
        Preference preferenceA00 = A00("notification_reminder", map);
        if (preferenceA00 != null) {
            return preferenceA00;
        }
        C0M4 c0m4 = this.A0M.A00;
        if (!C18N.A1V(AbstractC62132rj.A04(AbstractC62132rj.A02()), C1CO.A04(c0m4), 72342560823190410L)) {
            if (!C18N.A1V(AbstractC62132rj.A04(AbstractC62132rj.A02()), C1CO.A08(), 36326751785213135L)) {
                i = C18N.A1V(AbstractC62132rj.A04(AbstractC62132rj.A02()), C1073052h.A00((C1073052h) c0m4.get()), 36323367352357053L) ? 2132030829 : 2132030828;
            }
        }
        C46455M2k c46455M2kA05 = A05(new GZv(this, 2), null, C1DM.A3H, null, 2132030830, i, true);
        map.put("notification_reminder", c46455M2kA05);
        return c46455M2kA05;
    }

    public final Preference A0a() {
        Map map = this.A0m;
        Preference preferenceA00 = A00("montage_notification", map);
        if (preferenceA00 != null) {
            return preferenceA00;
        }
        C46455M2k c46455M2k = new C46455M2k(this.A07);
        c46455M2k.setLayoutResource(C01932._name_removed__res_0x7f1e059b);
        c46455M2k.setTitle(2132030864);
        c46455M2k.setChecked(C40361pW.A00(this.A09));
        c46455M2k.setOrder(Integer.MAX_VALUE);
        c46455M2k.setOnPreferenceChangeListener(new GZv(this, 3));
        map.put("montage_notification", c46455M2k);
        return c46455M2k;
    }

    public final Preference A0b() {
        Map map = this.A0m;
        Preference preferenceA00 = A00("notification_new_and_popular_channels", map);
        int i = C18N.A1X(C273418w.A09(this.A0U), 36321726673602632L) ? 2132030799 : 2132030796;
        if (preferenceA00 != null) {
            return preferenceA00;
        }
        C28051Cd c28051Cd = C1DM.A3J;
        C46455M2k c46455M2kA06 = A06(c28051Cd, c28051Cd, i);
        map.put("notification_new_and_popular_channels", c46455M2kA06);
        return c46455M2kA06;
    }

    public final Preference A0c() {
        Map map = this.A0m;
        Preference preferenceA00 = A00("notification_notes", map);
        if (preferenceA00 != null) {
            return preferenceA00;
        }
        C28051Cd c28051Cd = C1DM.A3M;
        C46455M2k c46455M2kA05 = A05(null, null, c28051Cd, c28051Cd, 2132030824, 0, false);
        map.put("notification_notes", c46455M2kA05);
        return c46455M2kA05;
    }

    public final Preference A0d() {
        Map map = this.A0m;
        Preference preferenceA00 = A00("notification_dot", map);
        if (preferenceA00 != null) {
            A09(preferenceA00);
            return preferenceA00;
        }
        C28051Cd c28051Cd = C1DM.A3A;
        C46455M2k c46455M2kA06 = A06(c28051Cd, c28051Cd, 2132030827);
        A09(c46455M2kA06);
        map.put("notification_dot", c46455M2kA06);
        return c46455M2kA06;
    }

    public final Preference A0e() {
        Map map = this.A0m;
        Preference preferenceA00 = A00("notification_memories", map);
        if (preferenceA00 != null) {
            return preferenceA00;
        }
        Context context = this.A07;
        Preference preference = new Preference(context);
        preference.setTitle(context.getString(2132030818));
        preference.setLayoutResource(C01932._name_removed__res_0x7f1e059b);
        A0B(preference, this, "notification_memories", map, 3);
        return preference;
    }

    public final Preference A0f() {
        Map map = this.A0m;
        Preference preferenceA00 = A00("notification_new_friend_bump", map);
        if (preferenceA00 != null) {
            return preferenceA00;
        }
        C28051Cd c28051Cd = C1DM.A3K;
        C46455M2k c46455M2kA05 = A05(null, null, c28051Cd, c28051Cd, 2132030743, 2132030744, true);
        map.put("notification_new_friend_bump", c46455M2kA05);
        return c46455M2kA05;
    }

    public final Preference A0g() {
        Map map = this.A0m;
        Preference preferenceA00 = A00("notification_new_friend_request", map);
        if (preferenceA00 != null) {
            return preferenceA00;
        }
        C28051Cd c28051Cd = C1DM.A3L;
        C46455M2k c46455M2kA06 = A06(c28051Cd, c28051Cd, 2132030745);
        map.put("notification_new_friend_request", c46455M2kA06);
        return c46455M2kA06;
    }

    public final Preference A0h() {
        Map map = this.A0m;
        Preference preferenceA00 = A00("notification_previews", map);
        if (preferenceA00 != null) {
            return preferenceA00;
        }
        C28051Cd c28051Cd = C1DM.A3T;
        C46455M2k c46455M2kA05 = A05(null, null, c28051Cd, c28051Cd, 2132030746, 2132030747, true);
        map.put("notification_previews", c46455M2kA05);
        return c46455M2kA05;
    }

    @NeverInline
    public final Preference A0i() {
        Map map = this.A0m;
        Preference preferenceA00 = A00("page_account_message_reminder", map);
        if (preferenceA00 != null) {
            return preferenceA00;
        }
        C28051Cd c28051Cd = C1DM.A3N;
        C46455M2k c46455M2kA05 = A05(null, null, c28051Cd, c28051Cd, 2132030834, 2132030833, true);
        map.put("page_account_message_reminder", c46455M2kA05);
        return c46455M2kA05;
    }

    public final Preference A0j() {
        Map map = this.A0m;
        Preference preferenceA00 = A00("page_rtc_calls", map);
        if (preferenceA00 != null) {
            preferenceA00.setTitle(A12() ? 2132030838 : 2132030837);
            return preferenceA00;
        }
        C28051Cd c28051Cd = C1DM.A3P;
        C46455M2k c46455M2kA05 = A05(null, null, c28051Cd, c28051Cd, A12() ? 2132030838 : 2132030837, 0, A0z());
        C40321pS c40321pS = this.A0j;
        c46455M2kA05.setSummary(C18O.A0f(c40321pS.A01, ((User) AbstractC272018e.A08(null, c40321pS.A00, 66265)).A0a.A00(), 2132030836));
        map.put("page_rtc_calls", c46455M2kA05);
        return c46455M2kA05;
    }

    public final Preference A0k() {
        String strA00 = AbstractC93724aA.A00(435);
        Map map = this.A0m;
        Preference preferenceA00 = A00(strA00, map);
        if (preferenceA00 != null) {
            preferenceA00.setTitle(A0z() ? 2132030841 : 2132030840);
            return preferenceA00;
        }
        C28051Cd c28051Cd = C1DM.A4D;
        C46455M2k c46455M2kA05 = A05(null, null, C18P.A1P(98344) ? C1DM.A3O : C1DM.A3I, C18P.A1P(98344) ? C1DM.A3O : C1DM.A3I, A0z() ? 2132030841 : 2132030840, 0, A0z());
        C40321pS c40321pS = this.A0j;
        c46455M2kA05.setSummary(C18O.A0f(c40321pS.A01, ((User) AbstractC272018e.A08(null, c40321pS.A00, 66265)).A0a.A00(), 2132030839));
        map.put(strA00, c46455M2kA05);
        return c46455M2kA05;
    }

    public final Preference A0l() {
        Map map = this.A0m;
        Preference preferenceA00 = A00("notification_quicksnap", map);
        if (preferenceA00 != null) {
            return preferenceA00;
        }
        C28051Cd c28051Cd = C1DM.A3V;
        C46455M2k c46455M2kA05 = A05(null, null, c28051Cd, c28051Cd, 2132030852, 0, false);
        map.put("notification_quicksnap", c46455M2kA05);
        return c46455M2kA05;
    }

    public final Preference A0m() {
        Map map = this.A0m;
        Preference preferenceA00 = A00("sound", map);
        if (preferenceA00 != null) {
            return preferenceA00;
        }
        C28051Cd c28051CdA03 = A03(this);
        C46455M2k c46455M2kA05 = A05(null, new GZw(this, 5), c28051CdA03, c28051CdA03, 2132030855, 0, true);
        map.put("sound", c46455M2kA05);
        return c46455M2kA05;
    }

    public final Preference A0n() {
        if (C18N.A1V(C1DO.A0A, C1CO.A03(), 72342290240119354L)) {
            C5JT.A04((C5JT) C273418w.A0D(this.A0O), "setting_impression", null, null, null, null, null, "unopened", null, null, null);
        }
        Map map = this.A0m;
        Preference preferenceA00 = A00("notification_unwatched_content_reminder", map);
        if (preferenceA00 != null) {
            return preferenceA00;
        }
        C46455M2k c46455M2kA05 = A05(new GZv(this, 5), null, C1DM.A3c, null, 2132030832, 2132030831, true);
        map.put("notification_unwatched_content_reminder", c46455M2kA05);
        return c46455M2kA05;
    }

    public final Preference A0o() {
        Map map = this.A0m;
        Preference preferenceA00 = A00("vibrate", map);
        if (preferenceA00 != null) {
            return preferenceA00;
        }
        C28051Cd c28051CdA04 = A04(this);
        C46455M2k c46455M2kA05 = A05(null, new GZw(this, 6), c28051CdA04, c28051CdA04, 2132030865, 0, true);
        map.put("vibrate", c46455M2kA05);
        return c46455M2kA05;
    }

    public final Preference A0p() {
        Map map = this.A0m;
        Preference preferenceA00 = A00("voip_vibrate", map);
        if (preferenceA00 != null) {
            return preferenceA00;
        }
        C28051Cd c28051Cd = AbstractC103204s7.A0G;
        C46455M2k c46455M2kA06 = A06(c28051Cd, c28051Cd, 2132030867);
        map.put("voip_vibrate", c46455M2kA06);
        return c46455M2kA06;
    }

    /* JADX WARN: Finally extract failed */
    public final AnonymousClass345 A0q() {
        ThreadKey threadKey = this.A0i;
        String strA0Z = threadKey != null ? AbstractC10760Rg.A0Z("notification_ringtone", Uri.encode(threadKey.toString())) : "notification_ringtone";
        Map map = this.A0m;
        AnonymousClass345 anonymousClass345 = (AnonymousClass345) A00(strA0Z, map);
        if (anonymousClass345 != null) {
            return anonymousClass345;
        }
        C4MP c4mp = (C4MP) AbstractC272018e.A05(547);
        FbUserSession fbUserSession = this.A09;
        Context context = this.A07;
        AbstractC272018e.A0F(c4mp);
        try {
            AnonymousClass345 anonymousClass3452 = new AnonymousClass345(context, C18P.A0O(), threadKey, (GFL) AbstractC272018e.A05(101370), (C114775aW) C272118f.A01(68226), C18P.A0W());
            anonymousClass3452.A00 = fbUserSession;
            C78823lP c78823lP = (C78823lP) C272118f.A01(32836);
            AbstractC272018e.A05(68802);
            String strA00 = AbstractC76793hO.A00(83);
            String strA01 = c78823lP.A01(context);
            if (strA01 == null) {
                C18960nH.A0D(AnonymousClass345.class, "Unable to load sound! (%s)", strA00);
                strA01 = null;
            }
            anonymousClass3452.A01 = strA01;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            anonymousClass3452.setTitle(2132030780);
            anonymousClass3452.setLayoutResource(C01932._name_removed__res_0x7f1e059b);
            anonymousClass3452.setOrder(Integer.MAX_VALUE);
            A0B(anonymousClass3452, this, strA0Z, map, 4);
            return anonymousClass3452;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    /* JADX WARN: Finally extract failed */
    public final C32161F0w A0r() {
        ThreadKey threadKey = this.A0i;
        String strA0Z = threadKey != null ? AbstractC10760Rg.A0Z("voip_ringtone", Uri.encode(threadKey.toString())) : "voip_ringtone";
        Map map = this.A0m;
        C32161F0w c32161F0w = (C32161F0w) A00(strA0Z, map);
        if (c32161F0w != null) {
            return c32161F0w;
        }
        C4MP c4mp = (C4MP) AbstractC272018e.A05(548);
        Context context = this.A07;
        AbstractC272018e.A0F(c4mp);
        try {
            C32161F0w c32161F0w2 = new C32161F0w(context, C18P.A0O(), threadKey, (GFL) AbstractC272018e.A05(101370), (C114775aW) C272118f.A01(68226), C18P.A0W());
            C8o0 c8o0 = (C8o0) AbstractC272018e.A05(66518);
            Resources resourcesA0F = C18N.A0F(context);
            C24750yX.A0G(c8o0, 2);
            C200989gB c200989gB = new C200989gB();
            c200989gB.A00 = resourcesA0F;
            c200989gB.A01 = c8o0;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c32161F0w2.A00 = c200989gB;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            c32161F0w2.setTitle(2132030866);
            c32161F0w2.setLayoutResource(C01932._name_removed__res_0x7f1e059b);
            c32161F0w2.setOrder(Integer.MAX_VALUE);
            A0B(c32161F0w2, this, strA0Z, map, 7);
            return c32161F0w2;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    public final C46455M2k A0s() {
        String strA0f;
        C28051Cd c28051Cd = C1DM.A3B;
        Context context = this.A07;
        String strA0t = C18N.A0t(context, 2132030804);
        if (A0K(this)) {
            C40321pS c40321pS = this.A0j;
            strA0f = C18O.A0f(context, c40321pS.A03(c40321pS.A00().A00), 2132030821);
        } else {
            strA0f = null;
        }
        return A07(c28051Cd, null, strA0t, strA0f, A0K(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final LIP A0t() {
        boolean z;
        int i;
        Map map = this.A0m;
        LIP lip = (LIP) A00("notification_primary_app_selector", map);
        if (lip != null) {
            return lip;
        }
        Context context = this.A07;
        LIP lip2 = new LIP(context);
        if (C40351pV.A02(this.A09, (C40351pV) C273418w.A0D(this.A0U))) {
            z = true;
            i = 2132030752;
            if (!C18N.A1V(AbstractC62132rj.A04(AbstractC62132rj.A02()), C1CO.A08(), 36318024411919659L)) {
                z = false;
                i = 2132030753;
            }
        }
        lip2.setTitle(context.getString(i));
        lip2.setSummary(context.getString(z ? 2132030748 : 2132030749));
        CharSequence[] charSequenceArr = {context.getString(2132030750), context.getString(2132030751)};
        CharSequence[] charSequenceArr2 = {ConstantsKt.CAMERA_ID_BACK, "2"};
        lip2.setEntries(charSequenceArr);
        lip2.setEntryValues(charSequenceArr2);
        lip2.setOnPreferenceChangeListener(new GZv(this, 4));
        map.put("notification_primary_app_selector", lip2);
        return lip2;
    }

    public final ListenableFuture A0u() {
        if (!((Boolean) AbstractC272018e.A05(98344)).booleanValue()) {
            ListenableFuture listenableFuture = C1FJ.A01;
            C24750yX.A0C(listenableFuture);
            return listenableFuture;
        }
        C273418w.A0G(this.A0a);
        FbUserSession fbUserSession = this.A09;
        SettableFuture settableFutureA0f = C18N.A0f();
        ((CBP) C1C7.A05(fbUserSession, 82437)).A00(new C62232rt(settableFutureA0f, 14));
        return settableFutureA0f;
    }

    public final void A0v(boolean z) {
        try {
            ((C2Vc) C1C7.A05(this.A09, 66676)).A04("montage_notifications_enabled", z);
        } catch (Exception e) {
            C18960nH.A0Q("MontageNotificationsDataManager", e, "Failed to save montage notification pref to Omnistore.");
        }
    }

    public final void A0w(boolean z) {
        A0G(this, AbstractC10760Rg.A1D("Click on NotificationEnabledSwitch, after clicked status: ", z));
        if (!z) {
            if (this.A0r.A03()) {
                A0H(this, false);
            }
        } else {
            if (!A10()) {
                ((HRV) AbstractC272018e.A05(98526)).DJD(this.A09, 0L);
            }
            A08();
            this.A0r.A01();
            C273418w.A0G(this.A0X);
            A0F(this);
        }
    }

    public final void A0x(boolean z) {
        C27642CzD c27642CzDA01 = A01(this);
        FbUserSession fbUserSession = this.A09;
        MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A05(fbUserSession, 81924);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C56242Ryr(3, mailboxFeature, mailboxFutureImplA04, !z), false);
        mailboxFutureImplA04.addResultCallback(new C22366AkS(c27642CzDA01, 17));
        boolean zA1X = C18N.A1X(C1CO.A08(), 36326464022404210L);
        C27642CzD c27642CzDA012 = A01(this);
        if (zA1X) {
            c27642CzDA012.A01(fbUserSession, new C29965E3g(this, 17));
        } else {
            A0I(this, c27642CzDA012.A03(fbUserSession));
        }
    }

    public final void A0y(boolean z) {
        if (!z) {
            A0H(this, true);
            return;
        }
        C28051Cd c28051Cd = C1DM.A3P;
        C48c c48cEdit = C273418w.A0B(this.A0G).edit();
        c48cEdit.CkB(c28051Cd, NotificationSetting.A06.A00());
        c48cEdit.commit();
        A08();
        A0F(this);
    }

    public final boolean A0z() {
        return this.A0j.A00().A02() && this.A0r.A03();
    }

    public final boolean A10() {
        return ((C126505xV) C273418w.A0D(this.A0J)).A01(this.A07, this.A09, null);
    }

    public final boolean A11() {
        return C273418w.A0B(((G2I) C273418w.A0D(this.A0W)).A00).Ac7(C1DM.A3T, true);
    }

    public final boolean A12() {
        C40321pS c40321pS = this.A0j;
        C28051Cd c28051Cd = C1DM.A3P;
        C0M4 c0m4 = c40321pS.A03;
        return C2MM.A00(C18N.A0Q(c0m4).AxM(c28051Cd, C2MM.A00(C18O.A06(C18N.A0Q(c0m4), AnonymousClass001.A1U(C18O.A0d(c40321pS.A00, 98344)) ? C1DM.A3O : C1DM.A3I)).A00)).A02();
    }

    public final boolean A13() {
        return ((C1A9) C273418w.A0D(this.A0I)).A06(4, false) && ((AbstractC18840mw) C273418w.A0D(this.A0B)).A02("com.google.android.projection.gearhead", 0) != null;
    }

    public final boolean A14() {
        return C18N.A1X(C273418w.A09(this.A0f), 36322654386408693L) && C18N.A1X(C1CO.A08(), 36322654386539767L);
    }

    public final boolean A15() {
        if (((C1YA) C273418w.A0D(this.A0Q)).A00()) {
            return false;
        }
        return ((C34331dm) C273418w.A0D(((C53381QEs) C273418w.A0D(this.A0d)).A00)).A03(this.A09, 69);
    }

    public final boolean A16() {
        if (((C1YA) C273418w.A0D(this.A0Q)).A00()) {
            return false;
        }
        C273418w.A0G(this.A0H);
        return C18N.A1X(C1CO.A03(), 72341048994568651L);
    }

    public final boolean A17() {
        return this.A0g.A02() == 1 && C18N.A1X(C273418w.A09(A01(this).A01), 36316499698265265L);
    }

    public final boolean A18() {
        if (A0J(this)) {
            return true;
        }
        C273418w.A0G(this.A0C);
        C1BN.A0C();
        return C18N.A1X(C1CO.A08(), 36313570533252467L);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A19() {
        C31733ErY c31733ErY;
        if (!((C34162G9z) C273418w.A0D(this.A0F)).A00(((User) C273418w.A0D(this.A0K)).A17).A05) {
            C0M4 c0m4 = this.A0U.A00;
            c0m4.get();
            FbUserSession fbUserSession = this.A09;
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            C1DO c1doA02 = AbstractC62132rj.A02();
            c1doA02.A05 = true;
            C1DO c1doA01 = C1DO.A01(c1doA02);
            ((AbstractC62132rj) c1doA01).A00 = true;
            if (!C18N.A1V(c1doA01, interfaceC90164IoA08, 36318243456759433L)) {
                C0M4 c0m42 = this.A0Y.A00;
                c0m42.get();
                String strA00 = ECE.A00(309);
                Map mapA12 = C18N.A12(((FbUserSessionImpl) C18P.A0K()).A00, AbstractC33528Fr7.A00);
                boolean z = (mapA12 == null || (c31733ErY = (C31733ErY) mapA12.get(strA00)) == null) ? false : c31733ErY.A05;
                if (!z) {
                    C40351pV c40351pV = (C40351pV) c0m4.get();
                    long jA0A = C18N.A0A(AbstractC62132rj.A04(AbstractC62132rj.A02()), C1CO.A08(), 36599718432478318L);
                    if (jA0A > 0 && TimeUnit.MILLISECONDS.toSeconds(C273418w.A00(c40351pV.A00)) > jA0A) {
                        InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
                        C1DO c1doA012 = C1DO.A01(AbstractC62132rj.A04(AbstractC62132rj.A02()));
                        ((AbstractC62132rj) c1doA012).A00 = true;
                        if (!C18N.A1V(c1doA012, interfaceC90164IoA082, 36318024411723048L)) {
                            InterfaceC90164Io interfaceC90164IoA083 = C1CO.A08();
                            C1DO c1doA013 = C1DO.A01(AbstractC62132rj.A04(AbstractC62132rj.A02()));
                            ((AbstractC62132rj) c1doA013).A00 = true;
                            if (C18N.A1V(c1doA013, interfaceC90164IoA083, 36318024412116269L)) {
                                C273418w.A0J(this.A0e, new C62602sU(this, 1), GIF.A00(fbUserSession, (GIF) c0m42.get()));
                            }
                        }
                    }
                }
                if (!z) {
                    return false;
                }
            }
        }
        C40351pV c40351pV2 = (C40351pV) C273418w.A0D(this.A0U);
        FbUserSession fbUserSession2 = this.A09;
        return C40351pV.A02(fbUserSession2, c40351pV2) && C40351pV.A00(fbUserSession2);
    }

    public final boolean A1A() {
        C40321pS c40321pS = this.A0j;
        return AnonymousClass001.A1U(C18O.A0d(c40321pS.A00, 98344)) && C18N.A1X(C1CO.A09(c40321pS.A04), 36316143216044614L);
    }
}
