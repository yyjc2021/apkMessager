package com.facebook.account.switcher.storage;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;
import com.facebook.auth.credentials.DBLFacebookCredentials;
import com.facebook.auth.credentials.DBLLocalAuthCredentials;
import com.facebook.auth.credentials.FacebookCredentials;
import com.facebook.auth.protocol.AuthenticationResultImpl;
import com.facebook.common.util.TriState;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.User;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;
import p000X.AbstractC103834tM;
import p000X.AbstractC10760Rg;
import p000X.AbstractC29281Ij;
import p000X.AbstractC44809L6o;
import p000X.C02P;
import p000X.C056302e;
import p000X.C06F;
import p000X.C0M4;
import p000X.C103824tL;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C18Q;
import p000X.C19F;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C1Ed;
import p000X.C1YC;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28051Cd;
import p000X.C39511nr;
import p000X.C3BF;
import p000X.C43266Kbv;
import p000X.C47P;
import p000X.C56Y;
import p000X.C57E;
import p000X.C59362mL;
import p000X.C62112rg;
import p000X.HTL;
import p000X.InterfaceC76423fI;
import p000X.InterfaceC88924Cq;
import p000X.OGE;

/* loaded from: classes2.dex */
public final class DeviceBasedLoginSessionPersister {
    public final C0M4 A08 = new C271818c(66309);
    public final C0M4 A03 = new C271918d(98458);
    public final C0M4 A09 = new C271818c(98421);
    public final C0M4 A05 = new C271818c(65727);
    public final C0M4 A02 = new C271818c(131160);
    public final C0M4 A07 = new C271818c(65663);
    public final C0M4 A06 = new C271818c(67732);
    public final C0M4 A04 = new C271818c(49399);
    public final C0M4 A0A = C273518x.A00(131090);
    public final C02P A00 = (C02P) C272118f.A01(131141);
    public final C0M4 A01 = new C271918d(101383);

    public static DBLLocalAuthCredentials A00(DeviceBasedLoginSessionPersister deviceBasedLoginSessionPersister, String str) {
        if (!AbstractC29281Ij.A0A(str)) {
            String string = ((C056302e) deviceBasedLoginSessionPersister.A08.get()).A00(AbstractC10760Rg.A0k("dbl_local_auth", "_", str)).getString("credentials", null);
            if (!AbstractC29281Ij.A0A(string)) {
                try {
                    return (DBLLocalAuthCredentials) ((C47P) deviceBasedLoginSessionPersister.A09.get()).A0S(string, DBLLocalAuthCredentials.class);
                } catch (IOException e) {
                    C18N.A0I(deviceBasedLoginSessionPersister.A05).softReport("DeviceBasedLoginSessionPersister", "Unable to read localauth credentials from preferences", e);
                    return null;
                }
            }
        }
        return null;
    }

    public static boolean A01(DeviceBasedLoginSessionPersister deviceBasedLoginSessionPersister, String str) {
        return deviceBasedLoginSessionPersister.A00 == C02P.A0Q && ((C39511nr) C272118f.A01(67322)).A00.Ac4(18311940958936107L) && deviceBasedLoginSessionPersister.A07(str);
    }

    public AuthenticationResultImpl A02(String str) {
        DBLLocalAuthCredentials dBLLocalAuthCredentialsA00;
        C1Ed c1Ed;
        long j;
        if (!A06(str)) {
            A04(str);
        } else if (!A05(str) && (dBLLocalAuthCredentialsA00 = A00(this, str)) != null) {
            C59362mL c59362mL = (C59362mL) this.A06.get();
            String str2 = dBLLocalAuthCredentialsA00.machineId;
            String strA02 = c59362mL.A02();
            if (C59362mL.A01(strA02)) {
                String str3 = C59362mL.A07;
                strA02 = (str3 == null || C59362mL.A01(str3)) ? C59362mL.A06 : null;
                if (!C59362mL.A01(strA02)) {
                    c1Ed = c59362mL.A05;
                    j = 18310308871690056L;
                    if (!c1Ed.Ac4(j)) {
                    }
                }
                strA02 = str2;
            } else {
                if (!C24750yX.areEqual(str2, strA02)) {
                    c1Ed = c59362mL.A05;
                    j = 18310308871624519L;
                    if (!c1Ed.Ac4(j)) {
                    }
                }
                strA02 = str2;
            }
            if (strA02 == null) {
                strA02 = "";
            }
            FacebookCredentials facebookCredentials = new FacebookCredentials(str, dBLLocalAuthCredentialsA00.accessToken, null, null, dBLLocalAuthCredentialsA00.sessionCookieString, dBLLocalAuthCredentialsA00.secret, dBLLocalAuthCredentialsA00.sessionKey, dBLLocalAuthCredentialsA00.username, dBLLocalAuthCredentialsA00.analyticsClaim, false);
            FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(this.A07);
            C28051Cd c28051Cd = C1YC.A0A;
            C24750yX.A0G(c28051Cd, 1);
            return new AuthenticationResultImpl(facebookCredentials, TriState.fromDbValue(dBLLocalAuthCredentialsA00.confirmationStatus), 0, str, strA02, ((C19F) fbSharedPreferencesA0Q).BGH(c28051Cd), null, null);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:91:0x00f6, code lost:
    
        r1 = new p000X.C47P();
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x00fb, code lost:
    
        if (r9 != null) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x00fd, code lost:
    
        r9 = new android.accounts.Account(r10.A01.A02, r12);
        r7.addAccountExplicitly(r9, null, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0109, code lost:
    
        r7.setUserData(r9, p000X.AnonymousClass000.A00(285), r1.A0T(r10));
        r7.setUserData(r9, "persisted_ts", r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x011c, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x011d, code lost:
    
        android.util.Log.e("LocalAuthDataManager", p000X.AbstractC10760Rg.A1C("Failed to serialize ssoCredentials", r1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A03() {
        Long lA0c;
        Account account;
        if (((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.A0A.get())).Ac4(2324152768329372973L)) {
            ArrayList arrayListCsh = ((InterfaceC76423fI) this.A03.get()).Csh();
            ArrayList arrayList = new ArrayList();
            ((C19p) C272118f.A01(66011)).A02();
            Iterator it = arrayListCsh.iterator();
            while (it.hasNext()) {
                DBLFacebookCredentials dBLFacebookCredentials = (DBLFacebookCredentials) it.next();
                String str = dBLFacebookCredentials.mUserId;
                if (!A05(str)) {
                    DBLLocalAuthCredentials dBLLocalAuthCredentialsA00 = A00(this, str);
                    long jA04 = C18Q.A04(this.A08.get(), str);
                    if (dBLLocalAuthCredentialsA00 != null) {
                        C3BF c3bf = new C3BF();
                        c3bf.A01 = dBLLocalAuthCredentialsA00;
                        c3bf.A00 = dBLFacebookCredentials;
                        c3bf.A02 = Long.valueOf(jA04);
                        arrayList.add(c3bf);
                    }
                }
            }
            C103824tL c103824tL = (C103824tL) this.A04.get();
            C0M4 c0m4 = c103824tL.A04;
            FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m4.get();
            C28051Cd c28051Cd = AbstractC103834tM.A07;
            if (fbSharedPreferences.Ac7(c28051Cd, false) || !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36315211208074823L)) {
                return;
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C3BF c3bf2 = (C3BF) it2.next();
                DBLLocalAuthCredentials dBLLocalAuthCredentials = c3bf2.A01;
                long jLongValue = c3bf2.A02.longValue();
                C57E c57eA00 = C103824tL.A00(c3bf2.A00, dBLLocalAuthCredentials);
                if (c57eA00 != null) {
                    c103824tL.A02.get();
                    Context context = c103824tL.A00;
                    C56Y c56y = C56Y.A02;
                    String strValueOf = String.valueOf(jLongValue);
                    C24750yX.A0G(context, 0);
                    String str2 = c56y.accountManagerType;
                    C24750yX.A0G(str2, 2);
                    AccountManager accountManager = AccountManager.get(context);
                    C24750yX.A0C(accountManager);
                    Account[] accountsByType = accountManager.getAccountsByType(str2);
                    C24750yX.A0C(accountsByType);
                    int length = accountsByType.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            account = null;
                            break;
                        } else {
                            account = accountsByType[i];
                            if (!C24750yX.areEqual(account.name, c57eA00.A01.A02)) {
                                i++;
                            }
                        }
                    }
                }
            }
            C18N.A1I(C18P.A0V(c0m4), c28051Cd, true);
            C43266Kbv c43266KbvA1Z = ((HTL) c103824tL.A05.get()).A1Z();
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c43266KbvA1Z.A00), "fx_sso_library");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("fx_sso_library_event", "account_switcher_migration");
                c62112rgA0A.A7f("fx_sso_library_failure_reason", null);
                if (C273418w.A0D(c43266KbvA1Z.A02) != null) {
                    User user = (User) C273418w.A0D(c43266KbvA1Z.A02);
                    C24750yX.A0F(user);
                    String str3 = user.A17;
                    C24750yX.A0C(str3);
                    lA0c = C18O.A0c(str3);
                } else {
                    lA0c = null;
                }
                c62112rgA0A.A6X("initiator_account_id", lA0c);
                c62112rgA0A.A5q(null, "initiator_account_type");
                c62112rgA0A.A7f("version_id", "1.0");
                c62112rgA0A.A6Z(AbstractC44809L6o.A00(112), null);
                c62112rgA0A.Beo();
            }
        }
    }

    public boolean A04(String str) {
        if (AbstractC29281Ij.A0A(str)) {
            return false;
        }
        C1BN.A0B();
        C103824tL c103824tL = (C103824tL) this.A04.get();
        if (C18N.A1X(C1CO.A08(), 36315211208140360L)) {
            ((Executor) C272118f.A01(16437)).execute(new OGE(c103824tL, str));
        }
        A00(this, str);
        C06F c06fA0E = C18O.A0E((C056302e) this.A08.get(), AbstractC10760Rg.A0Z("dbl_local_auth_", str));
        c06fA0E.A07("credentials");
        c06fA0E.A07("persisted_ts");
        c06fA0E.A07("new_localauth_expiry");
        c06fA0E.A0D();
        return true;
    }

    public boolean A05(String str) {
        if (C18P.A0D(this.A02) - C18Q.A04(this.A08.get(), str) > 31536000000L || !A06(str)) {
            return A04(str);
        }
        return false;
    }

    public boolean A06(String str) {
        if (A01(this, str)) {
            return true;
        }
        if (!((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.A0A.get())).Ac4(2324152768329307436L)) {
            return false;
        }
        C0M4 c0m4 = this.A03;
        return (!((InterfaceC76423fI) c0m4.get()).BWz(str) || ((InterfaceC76423fI) c0m4.get()).BZz(str) || ((InterfaceC76423fI) c0m4.get()).Csg(str) == null || ((InterfaceC76423fI) c0m4.get()).Csg(str).mIsPinSet.booleanValue()) ? false : true;
    }

    public boolean A07(String str) {
        if (AbstractC29281Ij.A0A(str)) {
            return false;
        }
        return !AbstractC29281Ij.A0A(((C056302e) this.A08.get()).A00(AbstractC10760Rg.A0Z("dbl_local_auth_", str)).getString("credentials", null));
    }
}
