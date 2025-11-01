package p000X;

import android.app.Notification;
import android.app.NotificationChannel;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.media.AudioAttributes;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.litho.LithoView;
import com.facebook.messaging.messengerprefs.RingtoneInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;
import java.util.BitSet;
import java.util.Iterator;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F4T extends AbstractC25831CFz implements InterfaceC36323HNy, CallerContextable {
    public static final String __redex_internal_original_name = "MessengerRingtoneSelectFragment";
    public Uri A00;
    public FbUserSession A01;
    public C34423GQp A02;
    public C1288265b A03;
    public int A04;
    public G85 A05;
    public ThreadKey A06;
    public InterfaceC30151EAl A07;
    public String A08;
    public String A09;
    public String A0A;
    public boolean A0B;
    public final C273418w A0E = C18N.A0L();
    public final C273418w A0D = AbstractC165607oQ.A0O();
    public final C114775aW A0H = (C114775aW) C272118f.A01(68226);
    public final C273418w A0C = C273318u.A00(101370);
    public final C273418w A0F = C273518x.A00(66069);
    public final C273418w A0G = ECG.A0K();

    /* JADX WARN: Removed duplicated region for block: B:13:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Ex9 A01(C41681s6 c41681s6) {
        ImmutableList immutableListM410of;
        boolean z;
        Ex9 ex9 = new Ex9();
        C31818Ett c31818Ett = new C31818Ett(ex9, c41681s6, 0, 0);
        c31818Ett.A03 = new String[]{"appDefaultRingtoneEntry", "colorScheme", "fbUserSession", "isContactSetting", "isDefaultContactSoundSelected", "listener", "ringtones", "selectedUri"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(8);
        c31818Ett.A02 = bitSetA1D;
        c31818Ett.A01 = ex9;
        c31818Ett.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FbUserSession fbUserSession = this.A01;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ex9.A00 = fbUserSession;
        bitSetA1D.set(2);
        MigColorScheme migColorSchemeA1a = A1a();
        Ex9 ex92 = c31818Ett.A01;
        ex92.A03 = migColorSchemeA1a;
        BitSet bitSet = c31818Ett.A02;
        bitSet.set(1);
        ex92.A01 = new C33808Fw4(this);
        bitSet.set(5);
        C34423GQp c34423GQp = this.A02;
        C24750yX.A0F(c34423GQp);
        C34164GAe c34164GAe = c34423GQp.A00;
        if (c34164GAe != null) {
            immutableListM410of = C18N.A0d(c34164GAe.A01);
        } else {
            immutableListM410of = ImmutableList.m410of();
            C24750yX.A0F(immutableListM410of);
        }
        c31818Ett.A01.A04 = immutableListM410of;
        c31818Ett.A02.set(6);
        C34423GQp c34423GQp2 = this.A02;
        C24750yX.A0F(c34423GQp2);
        c31818Ett.A01.A05 = c34423GQp2.A02();
        c31818Ett.A02.set(7);
        C34423GQp c34423GQp3 = this.A02;
        C24750yX.A0F(c34423GQp3);
        c31818Ett.A01.A06 = c34423GQp3.A06();
        c31818Ett.A02.set(3);
        C34423GQp c34423GQp4 = this.A02;
        C24750yX.A0F(c34423GQp4);
        if (this.A01 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String strBGH = c34423GQp4.A07.BGH(c34423GQp4.A08);
        if (c34423GQp4.A06()) {
            z = strBGH == null;
        }
        c31818Ett.A01.A07 = z;
        c31818Ett.A02.set(4);
        C34423GQp c34423GQp5 = this.A02;
        C24750yX.A0F(c34423GQp5);
        if (this.A01 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c31818Ett.A01.A02 = c34423GQp5.A01();
        BitSet bitSet2 = c31818Ett.A02;
        bitSet2.set(0);
        AbstractC88894Cm.A05(bitSet2, c31818Ett.A03, 8);
        c31818Ett.A0D();
        Ex9 ex93 = c31818Ett.A01;
        C24750yX.A0C(ex93);
        return ex93;
    }

    public static final void A02(Uri uri, F4T f4t) {
        float fA00;
        C1288265b c1288265bA04;
        C1288265b c1288265b = f4t.A03;
        if (c1288265b != null) {
            c1288265b.A06();
            f4t.A03 = null;
        }
        int i = f4t.A04;
        C114775aW c114775aW = f4t.A0H;
        if (i == 1) {
            c1288265bA04 = L8G.A04(c114775aW, uri);
            c1288265bA04.A02 = true;
            fA00 = 1.0f;
        } else {
            if (f4t.A01 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            Context context = f4t.getContext();
            if (context == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            fA00 = C114775aW.A00(context, uri, c114775aW);
            if (!C114775aW.A03(c114775aW)) {
                c1288265bA04 = null;
                f4t.A03 = c1288265bA04;
            }
            c1288265bA04 = L8G.A04(c114775aW, uri);
        }
        c1288265bA04.A08(uri, fA00, 1);
        f4t.A03 = c1288265bA04;
    }

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A01 = C18P.A0L(this);
        Bundle bundleRequireArguments = requireArguments();
        String string = bundleRequireArguments.getString("RINGTONE_PREF_KEY");
        C24750yX.A0F(string);
        C28051Cd c28051Cd = new C28051Cd(string);
        this.A04 = bundleRequireArguments.getInt("RINGTONE_TYPE");
        String string2 = bundleRequireArguments.getString("FB_RINGTONE_URI");
        this.A06 = AbstractC22352AkD.A0a(bundleRequireArguments, "THREAD_KEY");
        Context contextA09 = ECF.A09(this);
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(this.A0E);
        C0NH c0nhA06 = C273418w.A06(this.A0D);
        C0M4 c0m4 = this.A0C.A00;
        C34423GQp c34423GQp = new C34423GQp(contextA09, c0nhA06, this.A06, (GFL) c0m4.get(), this.A0H, fbSharedPreferencesA0B, c28051Cd, this.A04);
        this.A02 = c34423GQp;
        c34423GQp.A01 = string2;
        FbUserSession fbUserSession = this.A01;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A08 = c34423GQp.A03(fbUserSession);
        String string3 = bundleRequireArguments.getString("RINGTONE_FRAGMENT_TITLE");
        this.A0B = c28051Cd.equals(C1DM.A3Z);
        C34423GQp c34423GQp2 = this.A02;
        C24750yX.A0F(c34423GQp2);
        this.A09 = c34423GQp2.A02();
        if (string3 == null) {
            string3 = C18N.A0t(ECF.A09(this), c28051Cd.A03(C1DM.A3S) ? 2132030780 : 2132031840);
        }
        this.A0A = string3;
        G85 g85 = new G85();
        this.A05 = g85;
        g85.A00 = new C33809Fw5(this);
        c0m4.get();
        if (this.A01 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ThreadKey threadKey = this.A06;
        int i = this.A04;
        C30591ETs c30591ETs = new C30591ETs();
        if (threadKey != null) {
            String strA0g = C18O.A0g(threadKey);
            EnumC77263iL enumC77263iL = ThreadKey.A0q(threadKey) ? EnumC77263iL.A0G : EnumC77263iL.A0C;
            AbstractC93764aE.A0s(c30591ETs, threadKey, strA0g);
            AbstractC22352AkD.A1A(enumC77263iL, c30591ETs);
        }
        C30590ETr c30590ETr = new C30590ETr();
        int i2 = threadKey == null ? 4 : 1;
        int i3 = i != 1 ? 2 : 1;
        AbstractC165607oQ.A1I(c30590ETr, "surface", i2);
        AbstractC165607oQ.A1I(c30590ETr, "type", i3);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1938));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7h(c30591ETs, "thread");
            c62112rgA0A.A7h(c30590ETr, "notif");
            c62112rgA0A.Beo();
        }
        A1d();
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x013b  */
    @Override // p000X.AbstractC25831CFz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1d() {
        Cursor cursor;
        Context context;
        Uri uriA01;
        C34164GAe c34164GAe;
        LithoView lithoView = ((AbstractC25831CFz) this).A01;
        if (lithoView == null || getContext() == null) {
            return;
        }
        A1c();
        C34423GQp c34423GQp = this.A02;
        C24750yX.A0F(c34423GQp);
        if (c34423GQp.A00 == null) {
            C34423GQp c34423GQp2 = this.A02;
            C24750yX.A0F(c34423GQp2);
            FbUserSession fbUserSession = this.A01;
            if (fbUserSession == null) {
                throw AnonymousClass001.A0O();
            }
            c34423GQp2.A00 = new C34164GAe(fbUserSession, c34423GQp2);
            String strA02 = c34423GQp2.A02();
            if (strA02 != null && (c34164GAe = c34423GQp2.A00) != null && !c34164GAe.A02.containsKey(strA02)) {
                C34164GAe c34164GAe2 = c34423GQp2.A00;
                C24750yX.A0F(c34164GAe2);
                C34423GQp c34423GQp3 = c34164GAe2.A03;
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04(strA02);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                c34164GAe2.A00(C34423GQp.A00(uriA04, c34423GQp3), strA02, "custom");
            }
            C34164GAe c34164GAe3 = c34423GQp2.A00;
            C24750yX.A0F(c34164GAe3);
            String str = c34423GQp2.A09;
            String str2 = c34423GQp2.A01;
            if (str2 == null) {
                throw AnonymousClass001.A0O();
            }
            c34164GAe3.A00(str, str2, "messenger_default");
            int i = c34423GQp2.A02;
            if (i == 1) {
                C34164GAe c34164GAe4 = c34423GQp2.A00;
                C24750yX.A0F(c34164GAe4);
                c34164GAe4.A00(c34423GQp2.A0A, C34423GQp.A0D, "none");
            }
            if (i == 2 && c34423GQp2.A00 != null) {
                ImmutableList immutableList = AbstractC114765aV.A00;
                C24750yX.A0C(immutableList);
                Iterator<E> it = immutableList.iterator();
                while (it.hasNext()) {
                    C78833lS c78833lSA0B = c34423GQp2.A06.A0B(AnonymousClass001.A0h(it));
                    if (c78833lSA0B != null && (uriA01 = c78833lSA0B.A01((context = c34423GQp2.A03))) != null) {
                        C34164GAe c34164GAe5 = c34423GQp2.A00;
                        C24750yX.A0F(c34164GAe5);
                        int i2 = c78833lSA0B.A00;
                        c34164GAe5.A00(i2 == 0 ? "" : AbstractC93744aC.A0k(context.getResources(), i2), C24750yX.A03(uriA01), "system");
                    }
                }
            }
            RingtoneManager ringtoneManager = new RingtoneManager(c34423GQp2.A03);
            ringtoneManager.setType(i);
            try {
                cursor = ringtoneManager.getCursor();
                while (cursor.moveToNext()) {
                    try {
                        String string = cursor.getString(1);
                        String strA0P = AbstractC10760Rg.A0P(cursor.getString(2), '/', cursor.getInt(0));
                        C34164GAe c34164GAe6 = c34423GQp2.A00;
                        if (c34164GAe6 != null && string != null) {
                            c34164GAe6.A00(string, strA0P, "system");
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            c34423GQp2.A04.softReport("RingtoneListDialogHelper_initRingtoneList", "initRingtoneList failed", th);
                            if (cursor != null) {
                                cursor.close();
                            }
                            C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(ECF.A09(this));
                            C27605CyS c27605CyS = new C27605CyS();
                            c27605CyS.A04 = this.A0A;
                            lithoView.A10(this.A07 != null ? A1Z(A01(c41681s6A0L), new C41681s6(c41681s6A0L, c41681s6A0L.A07), c27605CyS.A00()) : A01(c41681s6A0L));
                        } finally {
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                cursor = null;
            }
            cursor.close();
        }
        C41681s6 c41681s6A0L2 = AbstractC22352AkD.A0L(ECF.A09(this));
        C27605CyS c27605CyS2 = new C27605CyS();
        c27605CyS2.A04 = this.A0A;
        lithoView.A10(this.A07 != null ? A1Z(A01(c41681s6A0L2), new C41681s6(c41681s6A0L2, c41681s6A0L2.A07), c27605CyS2.A00()) : A01(c41681s6A0L2));
    }

    @Override // p000X.InterfaceC36323HNy
    public void Cvx(InterfaceC30151EAl interfaceC30151EAl) {
        C24750yX.A0G(interfaceC30151EAl, 0);
        this.A07 = interfaceC30151EAl;
    }

    @Override // p000X.LT4, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        G85 g85 = this.A05;
        C24750yX.A0F(g85);
        if (g85.A00(intent, i, i2)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -499771604);
        LithoView lithoViewA1Y = A1Y(layoutInflater, viewGroup);
        C0DX.A08(-497175579, iA05);
        return lithoViewA1Y;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(1218259612);
        super.onPause();
        C1288265b c1288265b = this.A03;
        if (c1288265b != null) {
            c1288265b.A06();
            this.A03 = null;
        }
        C0DX.A08(-1035753843, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(-340725102);
        super.onStart();
        InterfaceC30151EAl interfaceC30151EAl = this.A07;
        if (interfaceC30151EAl != null) {
            interfaceC30151EAl.CrA(this.A0A);
        }
        C0DX.A08(-85485851, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007e  */
    @Override // p000X.LT4, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onStop() throws IllegalAccessException, JSONException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        Uri sound;
        int iA02 = C0DX.A02(469041320);
        super.onStop();
        String str = this.A08;
        C34423GQp c34423GQp = this.A02;
        C24750yX.A0F(c34423GQp);
        FbUserSession fbUserSession = this.A01;
        if (fbUserSession == null) {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = 1896852023;
        } else if (C24750yX.areEqual(str, c34423GQp.A03(fbUserSession))) {
            C273418w.A0G(this.A0C);
            if (this.A01 != null) {
                ThreadKey threadKey = this.A06;
                int i2 = this.A04;
                EQD eqd = new EQD();
                if (threadKey != null) {
                    String strA0g = C18O.A0g(threadKey);
                    EnumC77263iL enumC77263iL = ThreadKey.A0q(threadKey) ? EnumC77263iL.A0G : EnumC77263iL.A0C;
                    AbstractC93764aE.A0s(eqd, threadKey, strA0g);
                    AbstractC22352AkD.A1A(enumC77263iL, eqd);
                }
                EQC eqc = new EQC();
                int i3 = threadKey == null ? 4 : 1;
                int i4 = i2 != 1 ? 2 : 1;
                AbstractC165607oQ.A1I(eqc, "surface", i3);
                AbstractC165607oQ.A1I(eqc, "type", i4);
                C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1124));
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7h(eqc, "notif");
                    AbstractC93744aC.A19(eqd, c62112rgA0A);
                }
                if (this.A00 != null) {
                    String str2 = this.A09;
                    C06D.A02(str2);
                    if (str2.equals(this.A00)) {
                        boolean zA1Q = ECJ.A1Q(this.A0G);
                        if (this.A0B && zA1Q) {
                            C40341pU c40341pU = (C40341pU) C273418w.A0D(this.A0F);
                            FbUserSession fbUserSession2 = this.A01;
                            if (fbUserSession2 != null) {
                                Uri uri = this.A00;
                                AudioAttributes audioAttributes = Notification.AUDIO_ATTRIBUTES_DEFAULT;
                                C06D.A02(audioAttributes);
                                C24750yX.A0C(audioAttributes);
                                String strA00 = AbstractC76793hO.A00(37);
                                NotificationChannel notificationChannelA04 = C40341pU.A04(c40341pU).A04(strA00);
                                NotificationChannel notificationChannelA0E = c40341pU.A0E(strA00);
                                if (notificationChannelA0E != null && ((sound = notificationChannelA0E.getSound()) == null ? uri != null : !sound.equals(uri)) && notificationChannelA04 != null) {
                                    C3E4.A00(notificationChannelA04, notificationChannelA0E);
                                    notificationChannelA04.setSound(uri, audioAttributes);
                                    C40341pU.A08(notificationChannelA04, fbUserSession2, c40341pU, "Updating channel sound");
                                }
                            } else {
                                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                i = 430092973;
                            }
                        }
                    }
                }
                C0DX.A08(1172812602, iA02);
                return;
            }
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = -452056148;
        } else {
            C34423GQp c34423GQp2 = this.A02;
            C24750yX.A0F(c34423GQp2);
            if (this.A01 != null) {
                RingtoneInfo ringtoneInfoA01 = c34423GQp2.A01();
                C273418w.A0G(this.A0C);
                if (this.A01 != null) {
                    ThreadKey threadKey2 = this.A06;
                    int i5 = this.A04;
                    String str3 = this.A08;
                    C34423GQp c34423GQp3 = this.A02;
                    C24750yX.A0F(c34423GQp3);
                    FbUserSession fbUserSession3 = this.A01;
                    if (fbUserSession3 != null) {
                        String strA03 = c34423GQp3.A03(fbUserSession3);
                        String str4 = ringtoneInfoA01 != null ? ringtoneInfoA01.A00 : null;
                        EU8 eu8 = new EU8();
                        if (threadKey2 != null) {
                            String strA0g2 = C18O.A0g(threadKey2);
                            EnumC77263iL enumC77263iL2 = ThreadKey.A0q(threadKey2) ? EnumC77263iL.A0G : EnumC77263iL.A0C;
                            AbstractC93764aE.A0s(eu8, threadKey2, strA0g2);
                            AbstractC22352AkD.A1A(enumC77263iL2, eu8);
                        }
                        EU7 eu7 = new EU7();
                        int i6 = threadKey2 == null ? 4 : 1;
                        int i7 = i5 != 1 ? 2 : 1;
                        AbstractC165607oQ.A1I(eu7, "surface", i6);
                        AbstractC165607oQ.A1I(eu7, "type", i7);
                        eu7.A07("previous_sound", str3);
                        eu7.A07("current_sound", strA03);
                        eu7.A07("default_sound", str4);
                        C62112rg c62112rgA0A2 = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(2204));
                        if (c62112rgA0A2.isSampled()) {
                            c62112rgA0A2.A7h(eu7, "notif");
                            AbstractC93744aC.A19(eu8, c62112rgA0A2);
                        }
                        if (this.A00 != null) {
                        }
                        C0DX.A08(1172812602, iA02);
                        return;
                    }
                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                    i = 180519078;
                } else {
                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                    i = 941935314;
                }
            } else {
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = 1742462066;
            }
        }
        C0DX.A08(i, iA02);
        throw illegalStateExceptionA0P;
    }
}
