package com.facebook.advancedcryptotransport.plugins.reinstalldataprovider.msg;

import com.facebook.messaging.lockbox.LockBoxStorageManager;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.meta.common.appcontext.AppContext;
import p000X.AbstractC10760Rg;
import p000X.C06F;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C18N;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C1DO;
import p000X.C24080wt;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C29101Hq;
import p000X.C29111Hr;
import p000X.C30341Nf;

/* loaded from: classes2.dex */
public final class MSGAdvancedCryptoTransportReinstallDataProviderPluginSessionless extends Sessionless {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(MSGAdvancedCryptoTransportReinstallDataProviderPluginSessionless.class, "qpl", "getQpl()Lcom/facebook/quicklog/QuickPerformanceLogger;"), new C24080wt(MSGAdvancedCryptoTransportReinstallDataProviderPluginSessionless.class, "tincanExperimentsUtil", "<v#0>", 0)};
    public final String LOCK_BOX_STORAGE_KEY = "rf";
    public final C273418w qpl$delegate = C273518x.A00(16494);

    private final QuickPerformanceLogger getQpl() {
        return C273418w.A0C(this.qpl$delegate);
    }

    private final boolean loggingEnabled() {
        C273418w.A0D(C273318u.A01(AppContext.A01(), 67523));
        C1BN.A0A();
        return C18N.A1V(C1DO.A07, C1CO.A08(), 36313789588446913L);
    }

    public static final C30341Nf loggingEnabled$lambda$0(C273418w c273418w) {
        return (C30341Nf) C273418w.A0D(c273418w);
    }

    private final String sharedPrefsKey(String str) {
        return AbstractC10760Rg.A0Z("messenger.android.reinstall.flag/", str);
    }

    private final String sharedPrefsKeyForRegistrationID(String str) {
        return AbstractC10760Rg.A0Z("messenger.android.registration.id/", str);
    }

    private final int toInt(boolean z) {
        return z ? 1 : 0;
    }

    @Override // com.facebook.advancedcryptotransport.plugins.reinstalldataprovider.msg.Sessionless
    /* renamed from: MEMReinstallDataProviderImpl_MEMReinstallDataProviderAppIsReinstalled */
    public int mo47xa187647b(String str, String str2) throws InterruptedException {
        boolean zA0Q = C24750yX.A0Q(0, str, str2);
        if (!loggingEnabled()) {
            return 0;
        }
        String strLockBoxGetSecret = LockBoxStorageManager.lockBoxGetSecret(str, this.LOCK_BOX_STORAGE_KEY);
        if (strLockBoxGetSecret == null) {
            return 7;
        }
        C273418w.A0C(this.qpl$delegate).markerAnnotate(736574651, "lockbox_wa_device_id", strLockBoxGetSecret);
        boolean zContains = C29101Hq.A00.A00(AppContext.A01()).contains(AbstractC10760Rg.A0Z("messenger.android.reinstall.flag/", str));
        C273418w.A0C(this.qpl$delegate).markerAnnotate(736574651, "shared_prefs_flag", zContains ? 1 : 0);
        if (strLockBoxGetSecret.equals("t")) {
            return zContains ? 6 : 3;
        }
        if (!strLockBoxGetSecret.equals(str2)) {
            return zContains ? 5 : 2;
        }
        if (zContains) {
            return 4;
        }
        return zA0Q ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0035  */
    @Override // com.facebook.advancedcryptotransport.plugins.reinstalldataprovider.msg.Sessionless
    /* renamed from: MEMReinstallDataProviderImpl_MEMReinstallDataProviderIsRegistrationIDChanged */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo48x6e289697(String str, String str2) {
        C24750yX.A0I(str, str2);
        boolean z = false;
        if (loggingEnabled()) {
            String string = C29101Hq.A00.A00(AppContext.A01()).getString(AbstractC10760Rg.A0Z("messenger.android.registration.id/", str), null);
            if (string != null) {
                C273418w.A0C(this.qpl$delegate).markerAnnotate(736574651, "shared_prefs_registration_id", string);
                z = string.equals(str2) ? false : true;
                C273418w.A0C(this.qpl$delegate).markerAnnotate(736574651, "is_registration_id_changed", z ? 1 : 0);
            }
        }
        return z;
    }

    @Override // com.facebook.advancedcryptotransport.plugins.reinstalldataprovider.msg.Sessionless
    /* renamed from: MEMReinstallDataProviderImpl_MEMReinstallDataProviderRecordFreshInstall */
    public boolean mo49x9fc7a1bd(String str, String str2, String str3) {
        C24750yX.A0G(str, 0);
        C24750yX.A0H(str2, 1, str3);
        if (loggingEnabled()) {
            C29111Hr c29111Hr = C29101Hq.A00;
            C06F c06fAQD = c29111Hr.A00(AppContext.A01()).AQD();
            c06fAQD.A0C(AbstractC10760Rg.A0Z("messenger.android.reinstall.flag/", str), true);
            c06fAQD.A05();
            C06F c06fAQD2 = c29111Hr.A00(AppContext.A01()).AQD();
            c06fAQD2.A0A(AbstractC10760Rg.A0Z("messenger.android.registration.id/", str), str3);
            c06fAQD2.A05();
            if (LockBoxStorageManager.lockBoxSaveSecret(str, this.LOCK_BOX_STORAGE_KEY, str2) != 1) {
                return false;
            }
        }
        return true;
    }
}
