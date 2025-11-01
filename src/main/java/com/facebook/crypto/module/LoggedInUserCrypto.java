package com.facebook.crypto.module;

import com.facebook.account.switcher.storage.DeviceBasedLoginSessionPersister;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.crypto.keychain.UserStorageKeyChainLegacy;
import com.facebook.crypto.keychain.UserStorageKeyChainV2;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.LigerSamplePolicy;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p000X.AbstractC10760Rg;
import p000X.AbstractC272018e;
import p000X.AbstractC29151Hw;
import p000X.AbstractC44809L6o;
import p000X.AnonymousClass066;
import p000X.C056302e;
import p000X.C0NH;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18O;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C1NT;
import p000X.C1O9;
import p000X.C1PW;
import p000X.C1PX;
import p000X.C272118f;
import p000X.C30381Nj;
import p000X.C30681Pc;
import p000X.C31C;
import p000X.C46C;
import p000X.InterfaceC89464Fh;
import p000X.InterfaceC90234Iy;

/* loaded from: classes2.dex */
public final class LoggedInUserCrypto {
    public InterfaceC89464Fh A00;
    public C30681Pc A01;
    public final C0NH A02;
    public final List A03 = new ArrayList();
    public final C1NT A04;
    public final C30381Nj A05;
    public static final AbstractC29151Hw A07 = AbstractC29151Hw.A00.A01();
    public static SettableFuture A06 = new SettableFuture();

    /* loaded from: classes9.dex */
    public final class AuthListener {
        public String A00;
        public final DeviceBasedLoginSessionPersister A01;
        public final C0NH A02;
        public final LoggedInUserCrypto A03;

        public AuthListener() {
            LoggedInUserCrypto loggedInUserCrypto = (LoggedInUserCrypto) C272118f.A01(16576);
            C0NH c0nhA0D = C18O.A0D();
            DeviceBasedLoginSessionPersister deviceBasedLoginSessionPersister = (DeviceBasedLoginSessionPersister) C272118f.A01(16684);
            this.A03 = loggedInUserCrypto;
            this.A02 = c0nhA0D;
            this.A01 = deviceBasedLoginSessionPersister;
        }
    }

    public LoggedInUserCrypto(FbUserSession fbUserSession, C0NH c0nh, C1NT c1nt, C30381Nj c30381Nj) {
        this.A02 = c0nh;
        this.A05 = c30381Nj;
        this.A04 = c1nt;
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        if (fbUserSessionImpl.A04) {
            return;
        }
        A00(fbUserSession, this, fbUserSessionImpl.A00);
        A06.set(true);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r11v0 com.facebook.crypto.module.LoggedInUserCrypto) */
    /* JADX WARN: Removed duplicated region for block: B:39:0x005f A[Catch: all -> 0x0096, TRY_LEAVE, TryCatch #1 {, blocks: (B:31:0x0001, B:33:0x002c, B:35:0x003b, B:36:0x004a, B:37:0x005d, B:43:0x008b, B:44:0x008c, B:49:0x0095, B:39:0x005f, B:40:0x0080, B:42:0x0084), top: B:55:0x0001, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void A00(FbUserSession fbUserSession, LoggedInUserCrypto loggedInUserCrypto, String str) {
        InterfaceC89464Fh c1px;
        LoggedInUserCryptoHybrid loggedInUserCryptoHybrid;
        synchronized (loggedInUserCrypto) {
            C30381Nj c30381Nj = loggedInUserCrypto.A05;
            AbstractC29151Hw abstractC29151Hw = LightSharedPreferencesPersistence.A02;
            LightSharedPreferencesPersistence lightSharedPreferencesPersistence = new LightSharedPreferencesPersistence((C0NH) c30381Nj.A04.get(), (C056302e) c30381Nj.A01.get());
            if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36311865428676673L)) {
                if (lightSharedPreferencesPersistence.A00.getBoolean(AbstractC10760Rg.A0Z("has_migrated_to_versioned_storage", str), false)) {
                    boolean z = UserStorageKeyChainV2.A0A;
                    C1NT c1nt = (C1NT) c30381Nj.A02.get();
                    c30381Nj.A05.get();
                    c1px = new C1PX((C1PW) c30381Nj.A03.get(), c1nt, lightSharedPreferencesPersistence, c30381Nj, C1O9.A02(fbUserSession), str);
                } else {
                    Integer num = UserStorageKeyChainLegacy.A06;
                    c1px = new C31C((C1NT) c30381Nj.A02.get(), lightSharedPreferencesPersistence, c30381Nj, str);
                }
                loggedInUserCrypto.A00 = c1px;
                loggedInUserCrypto.A01 = new C30681Pc(c1px, loggedInUserCrypto.A04.A00, C0RG.A01);
                LoggedInUserCryptoHybrid loggedInUserCryptoHybrid2 = LoggedInUserCryptoHybrid.sInstance;
                synchronized (LoggedInUserCryptoHybrid.class) {
                    loggedInUserCryptoHybrid = LoggedInUserCryptoHybrid.sInstance;
                    if (loggedInUserCryptoHybrid == null) {
                        loggedInUserCryptoHybrid = new LoggedInUserCryptoHybrid();
                        LoggedInUserCryptoHybrid.sInstance = loggedInUserCryptoHybrid;
                    }
                }
                loggedInUserCryptoHybrid.setKeyChain(loggedInUserCrypto.A00);
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r4v0 com.facebook.crypto.module.LoggedInUserCrypto) */
    public static synchronized void A01(LoggedInUserCrypto loggedInUserCrypto, boolean z) {
        synchronized (loggedInUserCrypto) {
            try {
                loggedInUserCrypto.A00.Bhx(z);
            } catch (Exception e) {
                loggedInUserCrypto.A02.softReport(AbstractC44809L6o.A00(107), "Unexpected error disabling encryption", e);
            }
            List list = loggedInUserCrypto.A03;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((C46C) it.next()).DHB();
            }
            list.clear();
        }
    }

    public synchronized void A02(C46C c46c) {
        try {
            boolean zBooleanValue = ((Boolean) A06.get(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT, TimeUnit.MILLISECONDS)).booleanValue();
            if (!zBooleanValue) {
                AnonymousClass066.A04(zBooleanValue);
                throw C0RU.createAndThrow();
            }
            List list = this.A03;
            try {
                if (!list.contains(c46c)) {
                    try {
                        if (!this.A00.BRU()) {
                            this.A02.DBI(AbstractC44809L6o.A00(107), "UserCrypto not available");
                            throw new Exception() { // from class: X.3m3
                            };
                        }
                        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
                        FbUserSession fbUserSession = C19p.A07;
                        C1BN.A06(interfaceC90234Iy);
                        c46c.D0U(this.A00.BRU() ? this.A00.getCipherKey() : null);
                        list.add(c46c);
                    } catch (Throwable th) {
                    }
                }
            } catch (Throwable th2) {
            }
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            throw new IllegalStateException("LoggedInUserCrypto is not initialized, ensureConfigure failed.", e);
        }
    }
}
