package com.facebook.messenger.plugins.msysexperimentcacheplugin;

import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;
import com.facebook.msys.mci.PrivacyContext;
import java.util.Map;
import p000X.C0RU;

/* loaded from: classes3.dex */
public abstract class Premailbox {
    public MessengerSessionedMCPContext mAppContext;

    public Premailbox(MessengerSessionedMCPContext messengerSessionedMCPContext) {
        this.mAppContext = messengerSessionedMCPContext;
    }

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheCopyGKCacheJNI */
    private byte[] m214x9358800f() {
        mo193xf2c57bb6();
        throw C0RU.createAndThrow();
    }

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheCreateJNI */
    private void m215x93e48016(byte[] bArr, Map map, Map map2) {
    }

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheCreateWithExistingCacheJNI */
    private void m216xf4d9803(Object obj) {
    }

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetGKValueJNI */
    private int m217x702695db(int i, PrivacyContext privacyContext) {
        mo196xa268196a(i, privacyContext);
        throw C0RU.createAndThrow();
    }

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetInternalObject_DO_NOT_USEJNI */
    private Object m218xf207071e() {
        mo197xfe9fe707();
        throw C0RU.createAndThrow();
    }

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetMobileConfigBooleanJNI */
    private boolean m219x89009804(long j, boolean z, boolean z2) {
        return mo198xfc5c6fe1(j, z, z2);
    }

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetMobileConfigBoolean__DEPRECATEDJNI */
    private boolean m220x470c7f11(String str, String str2, boolean z, boolean z2) {
        throw new IllegalAccessError("Deprecated method should not be used.");
    }

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetMobileConfigCacheIsSetJNI */
    private boolean m221x2f1f6848() {
        mo200xae15261d();
        throw C0RU.createAndThrow();
    }

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetMobileConfigDoubleJNI */
    private double m222xac41bf8d(long j, double d, boolean z) {
        return mo201x34da9cf8(j, d, z);
    }

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetMobileConfigDouble__DEPRECATEDJNI */
    private double m223x2ae9a11a(String str, String str2, double d, boolean z) {
        throw new IllegalAccessError("Deprecated method should not be used.");
    }

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetMobileConfigInt32JNI */
    private int m224x36c1019e(long j, int i, boolean z) {
        return mo203xc82bfc87(j, i, z);
    }

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetMobileConfigInt32__DEPRECATEDJNI */
    private int m225x8d4951ab(String str, String str2, int i, boolean z) {
        throw new IllegalAccessError("Deprecated method should not be used.");
    }

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetMobileConfigInt64JNI */
    private long m226x36ec30df(long j, long j2, boolean z) {
        return mo205xc82bfce6(j, j2, z);
    }

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetMobileConfigInt64__DEPRECATEDJNI */
    private long m227x426aa76c(String str, String str2, long j, boolean z) {
        throw new IllegalAccessError("Deprecated method should not be used.");
    }

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetMobileConfigStringJNI */
    private String m228xd106734d(long j, String str, boolean z) {
        return mo207x4eb88138(j, str, z);
    }

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetMobileConfigString__DEPRECATEDJNI */
    private String m229xc97eb4da(String str, String str2, String str3, boolean z) {
        throw new IllegalAccessError("Deprecated method should not be used.");
    }

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheLogExperimentExposureJNI */
    private void m230xd31f9d50(String str) {
        mo209x74604e15(str);
        throw C0RU.createAndThrow();
    }

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheLogMobileConfigExposureJNI */
    private void m231x264790a9(long j) {
        mo210xb53fc15c(j);
        throw C0RU.createAndThrow();
    }

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheLogMobileConfigExposure__DEPRECATEDJNI */
    private void m232xd412a836(String str, String str2) {
        mo211x25259cef(str, str2);
        throw C0RU.createAndThrow();
    }

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheSetGKCacheJNI */
    private void m233xd881c036(byte[] bArr, PrivacyContext privacyContext) {
        mo212x14cd84ef(bArr, privacyContext);
        throw C0RU.createAndThrow();
    }

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheSetMobileConfigCacheJNI */
    private boolean m234x781bcb36(Map map, Map map2, PrivacyContext privacyContext) {
        mo213xa36759ef(map, map2, privacyContext);
        throw C0RU.createAndThrow();
    }

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheCopyGKCache */
    public abstract byte[] mo193xf2c57bb6();

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheCreate */
    public abstract void mo194x7105d10f(byte[] bArr, Map map, Map map2);

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheCreateWithExistingCache */
    public abstract void mo195xc248842(Object obj);

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetGKValue */
    public abstract int mo196xa268196a(int i, PrivacyContext privacyContext);

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetInternalObject_DO_NOT_USE */
    public abstract Object mo197xfe9fe707();

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetMobileConfigBoolean */
    public abstract boolean mo198xfc5c6fe1(long j, boolean z, boolean z2);

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetMobileConfigBoolean__DEPRECATED */
    public abstract boolean mo199x9abfabf4(String str, String str2, boolean z, boolean z2);

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetMobileConfigCacheIsSet */
    public abstract boolean mo200xae15261d();

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetMobileConfigDouble */
    public abstract double mo201x34da9cf8(long j, double d, boolean z);

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetMobileConfigDouble__DEPRECATED */
    public abstract double mo202x7c27ee8b(String str, String str2, double d, boolean z);

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetMobileConfigInt32 */
    public abstract int mo203xc82bfc87(long j, int i, boolean z);

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetMobileConfigInt32__DEPRECATED */
    public abstract int mo204x78936f9a(String str, String str2, int i, boolean z);

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetMobileConfigInt64 */
    public abstract long mo205xc82bfce6(long j, long j2, boolean z);

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetMobileConfigInt64__DEPRECATED */
    public abstract long mo206xfb32d979(String str, String str2, long j, boolean z);

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetMobileConfigString */
    public abstract String mo207x4eb88138(long j, String str, boolean z);

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetMobileConfigString__DEPRECATED */
    public abstract String mo208x51172cb(String str, String str2, String str3, boolean z);

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheLogExperimentExposure */
    public abstract void mo209x74604e15(String str);

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheLogMobileConfigExposure */
    public abstract void mo210xb53fc15c(long j);

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheLogMobileConfigExposure__DEPRECATED */
    public abstract void mo211x25259cef(String str, String str2);

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheSetGKCache */
    public abstract void mo212x14cd84ef(byte[] bArr, PrivacyContext privacyContext);

    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheSetMobileConfigCache */
    public abstract boolean mo213xa36759ef(Map map, Map map2, PrivacyContext privacyContext);

    public abstract void MsysExperimentCachePluginPremailboxExtensionsDestroy();
}
