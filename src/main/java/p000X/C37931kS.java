package p000X;

import android.app.ActivityOptions;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.protocol.AuthIdentifyUserResult;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browsertonativesso.BrowserToNativeSSOTokens;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.orca.R;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.User;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1kS */
/* loaded from: classes2.dex */
public final class C37931kS {
    public C34820Gfu A00;
    public InterfaceC76673fl A01;
    public final C0M4 A04 = new C271818c(65663);
    public final C0M4 A03 = new C271818c(131160);
    public final C0M4 A05 = new C271918d((InterfaceC76673fl) null, 101391);
    public final C0M4 A08 = new C271918d((InterfaceC76673fl) null, 98627);
    public final C0M4 A06 = new C271918d((InterfaceC76673fl) null, 32884);
    public final C0M4 A0C = new C271818c(16421);
    public final C0M4 A02 = new C271918d((InterfaceC76673fl) null, 132363);
    public final C0M4 A0A = new C271818c(98432);
    public final C0M4 A09 = new C271818c(16683);
    public final C0M4 A07 = new C271918d((InterfaceC76673fl) null, 135);
    public final C0M4 A0B = new C27801Bb((Context) AbstractC272018e.A08(null, null, 66026), 49494);

    public C37931kS(C45U c45u) {
        this.A01 = c45u.BBz();
    }

    public static String A00(String str) {
        return !str.isEmpty() ? str.equals(ConstantsKt.CAMERA_ID_BACK) ? "smartlock_only_" : str.equals("2") ? "oauth_only_" : str.equals("3") ? "smartlock_oauth_" : "" : "";
    }

    public static void A01(Context context, C37931kS c37931kS) {
        C3LI.A00((C3LI) c37931kS.A05.get(), "native_sso_token_fetch_fail", null);
        C34820Gfu c34820Gfu = c37931kS.A00;
        if (c34820Gfu != null) {
            c34820Gfu.DDQ();
        }
        C41804Jnv c41804Jnv = new C41804Jnv(context);
        c41804Jnv.A0A(context.getResources().getString(2132029019));
        c41804Jnv.A08(null, context.getResources().getString(2132029486));
        c41804Jnv.A01();
    }

    private boolean A02() {
        MessengerAccountInfo messengerAccountInfoAX5;
        User user = (User) C18O.A0d(this.A01, 66265);
        String str = user != null ? user.A17 : null;
        return (AbstractC29281Ij.A0A(str) || (messengerAccountInfoAX5 = ((InterfaceC36412HRm) this.A0A.get()).AX5(str)) == null || messengerAccountInfoAX5.A05 == null || ((C37981kX) this.A09.get()).A01(str) == null) ? false : true;
    }

    public void A03() {
        C0M4 c0m4 = this.A04;
        C48c c48cA0V = C18P.A0V(c0m4);
        c48cA0V.Co4(AbstractC37941kT.A04);
        c48cA0V.commit();
        C48c c48cA0V2 = C18P.A0V(c0m4);
        c48cA0V2.Co4(AbstractC37941kT.A06);
        c48cA0V2.commit();
        C48c c48cA0V3 = C18P.A0V(c0m4);
        c48cA0V3.Co4(AbstractC37941kT.A05);
        c48cA0V3.commit();
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A04(Context context, FbUserSession fbUserSession, BrowserToNativeSSOTokens browserToNativeSSOTokens, Integer num, String str, String str2, int i, boolean z, boolean z2) {
        Uri uriA02;
        C0M4 c0m4 = ((C83923vA) AbstractC272018e.A08(null, this.A01, 32884)).A02;
        if (C18N.A1X(C18N.A0N(c0m4), 18309759118759255L) || C18N.A1X(C18N.A0N(c0m4), 18308328891370835L)) {
            HashMap mapA00 = AbstractC48517N8k.A00(context, fbUserSession, C18N.A0Q(this.A04), AbstractC44809L6o.A00(401));
            HashMap mapA0w = AnonymousClass001.A0w();
            Iterator itA10 = AnonymousClass001.A10(mapA00);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                mapA0w.put(entryA13.getKey(), entryA13.getValue().toString());
            }
            mapA0w.put("skip_welcome", "false");
            mapA0w.put("reg_flow_source", "messenger_logged_in_switcher");
            ((LEM) C272118f.A01(131715)).A02(context, fbUserSession, new C49036NfS(context, fbUserSession, this), new LEO("com.bloks.www.bloks.caa.reg.start.async", mapA0w, false));
            return;
        }
        NEi nEi = new NEi();
        nEi.A00 = ActivityOptions.makeCustomAnimation(context, R.anim._name_removed__res_0x7f01008b, R.anim._name_removed__res_0x7f01008f);
        Bundle bundle = ActivityOptions.makeCustomAnimation(context, android.R.anim.slide_in_left, android.R.anim.slide_out_right).toBundle();
        Intent intent = nEi.A01;
        intent.putExtra("android.support.customtabs.extra.EXIT_ANIMATION_BUNDLE", bundle);
        intent.putExtra(AbstractC44809L6o.A00(322), true);
        MWi mWiA01 = nEi.A01();
        try {
            int i2 = num == C0RG.A00 ? 0 : 1;
            if (browserToNativeSSOTokens == null || browserToNativeSSOTokens.encryptedToken == null) {
                this.A06.get();
                C3MF c3mf = (C3MF) AbstractC272018e.A05(101390);
                boolean zA00 = C83923vA.A00(context);
                C3MF.A01(c3mf);
                c3mf.A0D = z;
                C3MF.A01(c3mf);
                C3MF.A01(c3mf);
                c3mf.A09 = z2;
                C3MF.A01(c3mf);
                c3mf.A0C = !AbstractC29281Ij.A0A(str);
                c3mf.A00 = str;
                C3MF.A01(c3mf);
                if (!AbstractC29281Ij.A0A(str2)) {
                    boolean z3 = z;
                    c3mf.A0B = z3;
                    c3mf.A01 = str2;
                    C3MF.A01(c3mf);
                    String strValueOf = String.valueOf(i);
                    c3mf.A08 = true;
                    c3mf.A04 = strValueOf;
                    C3MF.A01(c3mf);
                    c3mf.A0A = true;
                    C3MF.A01(c3mf);
                    c3mf.A07 = !z;
                    c3mf.A03 = String.valueOf(i2);
                    C3MF.A01(c3mf);
                    c3mf.A06 = true;
                    c3mf.A05 = zA00;
                    uriA02 = c3mf.A02();
                    C3LI c3li = (C3LI) this.A05.get();
                    String string = uriA02.toString();
                    boolean zA002 = C83923vA.A00(context);
                    HashMap mapA0w2 = AnonymousClass001.A0w();
                    mapA0w2.put("mreg_test_group", strValueOf);
                    mapA0w2.put("url", string);
                    if (!z) {
                        mapA0w2.put(Property.SYMBOL_Z_ORDER_SOURCE, C3DX.A00(num).toLowerCase(Locale.US));
                    }
                    mapA0w2.put("cct", String.valueOf(zA002));
                    C3LI.A00(c3li, "msite_open", mapA0w2);
                }
            } else {
                this.A06.get();
                String str3 = browserToNativeSSOTokens.encryptedToken;
                C3MF c3mf2 = (C3MF) AbstractC272018e.A05(101390);
                boolean zA003 = C83923vA.A00(context);
                C3MF.A01(c3mf2);
                c3mf2.A0D = z;
                C3MF.A01(c3mf2);
                C3MF.A01(c3mf2);
                c3mf2.A0C = !AbstractC29281Ij.A0A(str);
                c3mf2.A00 = str;
                C3MF.A01(c3mf2);
                if (!AbstractC29281Ij.A0A(str2)) {
                    boolean z4 = z;
                    c3mf2.A0B = z4;
                    c3mf2.A01 = str2;
                    C3MF.A01(c3mf2);
                    String strValueOf2 = String.valueOf(i);
                    c3mf2.A08 = true;
                    c3mf2.A04 = strValueOf2;
                    C3MF.A01(c3mf2);
                    c3mf2.A09 = z2;
                    C3MF.A01(c3mf2);
                    c3mf2.A07 = !z;
                    c3mf2.A03 = String.valueOf(i2);
                    C3MF.A01(c3mf2);
                    c3mf2.A06 = true;
                    c3mf2.A05 = zA003;
                    C3MF.A01(c3mf2);
                    c3mf2.A0E = true;
                    c3mf2.A02 = str3;
                    uriA02 = c3mf2.A02();
                    C3LI c3li2 = (C3LI) this.A05.get();
                    String string2 = uriA02.toString();
                    HashMap mapA0w3 = AnonymousClass001.A0w();
                    if (!z) {
                        mapA0w3.put(Property.SYMBOL_Z_ORDER_SOURCE, C3DX.A00(num));
                    }
                    mapA0w3.put("mreg_test_group", strValueOf2);
                    mapA0w3.put("url", string2);
                    C3LI.A00(c3li2, "msite_open_with_native_sso", mapA0w3);
                }
            }
            mWiA01.A00(context, uriA02);
        } catch (ActivityNotFoundException unused) {
            ((C133746Pz) this.A0B.get()).A01(new C152387Av(context.getResources().getString(2132021110)));
            C3LI.A00((C3LI) this.A05.get(), "launch_custom_tab_failed", null);
        }
    }

    public void A05(Context context, FbUserSession fbUserSession, Integer num, String str, String str2, boolean z, boolean z2) {
        C0M4 c0m4 = this.A05;
        C3LI.A00((C3LI) c0m4.get(), "native_sso_token_fetch_start", null);
        C3H5 c3h5 = (C3H5) this.A08.get();
        C54802cN c54802cN = new C54802cN(new CallableC62262rw(c3h5, fbUserSession, 0));
        C18N.A14(c3h5.A01).execute(c54802cN);
        if (!c54802cN.isDone()) {
            C34820Gfu c34820Gfu = this.A00;
            if (c34820Gfu == null) {
                c34820Gfu = new C34820Gfu(context, 2132034634);
                this.A00 = c34820Gfu;
            }
            c34820Gfu.ABM();
            C1E6.A0C(this.A0C, new C82723sa(context, fbUserSession, this, num, str, str2, z, z2), c54802cN);
            return;
        }
        try {
            BrowserToNativeSSOTokens browserToNativeSSOTokens = (BrowserToNativeSSOTokens) C1E6.A0B(c54802cN);
            if (browserToNativeSSOTokens != null) {
                C3LI.A00((C3LI) c0m4.get(), "native_sso_token_fetch_success", null);
                C83923vA c83923vA = (C83923vA) this.A06.get();
                String str3 = browserToNativeSSOTokens.plainTextToken;
                C48c c48cA0V = C18P.A0V(c83923vA.A01);
                c48cA0V.CkF(AbstractC37941kT.A09, str3);
                c48cA0V.commit();
                A04(context, fbUserSession, browserToNativeSSOTokens, num, str, str2, 201, z, z2);
                return;
            }
        } catch (Exception unused) {
        }
        A01(context, this);
    }

    public void A06(AuthIdentifyUserResult authIdentifyUserResult, EnumC46611MHt enumC46611MHt) {
        String str;
        if (authIdentifyUserResult == null || (str = authIdentifyUserResult.A03) == null) {
            str = "";
        }
        String str2 = authIdentifyUserResult.A00;
        ((NPK) this.A02.get()).A0L(enumC46611MHt, A00(str2 != null ? str2 : ""), str);
    }

    public void A07(EnumC46611MHt enumC46611MHt) {
        FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(this.A04);
        C28051Cd c28051Cd = AbstractC37941kT.A0E;
        C24750yX.A0G(c28051Cd, 1);
        String strA3Y = ((C19F) fbSharedPreferencesA0Q).A3Y(c28051Cd, "");
        if (AbstractC29281Ij.A0A(strA3Y)) {
            return;
        }
        if (enumC46611MHt == EnumC46611MHt.A1P || enumC46611MHt == EnumC46611MHt.A1O) {
            A09("");
        }
        ((NPK) this.A02.get()).A0D(enumC46611MHt, strA3Y);
    }

    public void A08(EnumC46611MHt enumC46611MHt, long j) {
        long seconds = TimeUnit.MILLISECONDS.toSeconds(C18P.A0D(this.A03) - j);
        NPK npk = (NPK) this.A02.get();
        String strValueOf = String.valueOf(seconds);
        C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) npk.A02.get()), C1OD.A04, AbstractC44809L6o.A00(24));
        if (c62112rgA00.isSampled()) {
            HashMap mapA0w = AnonymousClass001.A0w();
            if (npk.A01) {
                mapA0w.put(NHM.A00(C0RG.A0D), ConstantsKt.CAMERA_ID_BACK);
            }
            mapA0w.put(NHM.A00(C0RG.A0J), strValueOf);
            c62112rgA00.A7f("event", enumC46611MHt.name);
            c62112rgA00.A6Z("extra", mapA0w);
            c62112rgA00.Beo();
        }
    }

    public void A09(String str) {
        C48c c48cA0V = C18P.A0V(this.A04);
        c48cA0V.CkF(AbstractC37941kT.A0E, str);
        c48cA0V.commit();
    }

    public void A0A(boolean z) {
        ((FbSharedPreferences) this.A04.get()).edit().putBoolean(AbstractC37941kT.A0A, z).commit();
    }

    public boolean A0B() {
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) this.A04.get();
        C24750yX.A0G(AbstractC37941kT.A04, 1);
        return !((C19F) fbSharedPreferences).A3Y(r2, "").equals("");
    }

    public boolean A0C() {
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) this.A04.get();
        C24750yX.A0G(AbstractC37941kT.A0E, 1);
        return !((C19F) fbSharedPreferences).A3Y(r2, "").equals("");
    }

    public boolean A0D(String str) {
        boolean zA02 = A02();
        if (!A02()) {
            C48c c48cA0V = C18P.A0V(this.A04);
            c48cA0V.CkF(AbstractC37941kT.A05, AbstractC44809L6o.A00(558));
            c48cA0V.commit();
        }
        if (!zA02 && A02()) {
            return false;
        }
        C0M4 c0m4 = this.A04;
        C48c c48cA0V2 = C18P.A0V(c0m4);
        c48cA0V2.CkF(AbstractC37941kT.A04, str);
        c48cA0V2.commit();
        User user = (User) C18O.A0d(this.A01, 66265);
        String str2 = user != null ? user.A17 : "";
        if (AbstractC29281Ij.A0A(str2)) {
            return true;
        }
        C48c c48cA0V3 = C18P.A0V(c0m4);
        c48cA0V3.CkF(AbstractC37941kT.A06, str2);
        c48cA0V3.commit();
        return true;
    }
}
