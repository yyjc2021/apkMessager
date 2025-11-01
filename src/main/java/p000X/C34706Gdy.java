package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.contactstab.plugins.loader.montage.ContactsTabMontageLoader;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Gdy */
/* loaded from: classes7.dex */
public final class C34706Gdy implements InterfaceC36396HQv {
    public Context A00;
    public FbUserSession A01;
    public C4H2 A02;
    public C61632qs A03;
    public C33746Fuv A04;
    public C1YE A05;
    public ContactsTabMontageLoader A06;
    public Object A07;

    private boolean A00() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A07 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            c1ye.A02("messaging.contactstab.loader.montage.ContactsTabMontageLoader");
            try {
                try {
                    C4H2 c4h2 = this.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.contactstab.plugins.loader.ContactstabLoaderKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33579Frx.A00 != i || (bool = AbstractC33579Frx.A01) == null) ? AbstractC33579Frx.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        this.A06 = AbstractC33056FjD.A00(this.A00, this.A01, this.A04);
                        this.A07 = C1Y5.A02;
                    } else {
                        this.A07 = C1Y5.A03;
                    }
                } catch (Exception e) {
                    this.A07 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A07 != C1Y5.A03;
    }

    @Override // p000X.InterfaceC36396HQv
    public void Bym() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A05;
        c1ye.A05("messaging.contactstab.loader.ContactsTabLoaderInterfaceSpec", "onCreateView");
        try {
            if (A00()) {
                ECG.A1L(c1ye, "onCreateView", atomicIntegerA15);
                try {
                    try {
                        this.A06.A01();
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC36396HQv
    public void CCY(boolean z) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A05;
        c1ye.A05("messaging.contactstab.loader.ContactsTabLoaderInterfaceSpec", "onLoadMoreContent");
        try {
            if (A00()) {
                ECG.A1L(c1ye, "onLoadMoreContent", atomicIntegerA15);
                try {
                    try {
                        ContactsTabMontageLoader contactsTabMontageLoader = this.A06;
                        if (z) {
                            contactsTabMontageLoader.A02();
                        }
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC36396HQv
    public void init() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A05;
        c1ye.A05("messaging.contactstab.loader.ContactsTabLoaderInterfaceSpec", "init");
        try {
            if (A00()) {
                ECG.A1L(c1ye, "init", atomicIntegerA15);
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC36396HQv
    public void onDestroy() {
        C18N.A19();
        C1YE c1ye = this.A05;
        c1ye.A05("messaging.contactstab.loader.ContactsTabLoaderInterfaceSpec", "onDestroy");
        c1ye.A00();
    }

    @Override // p000X.InterfaceC36396HQv
    public void start() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A05;
        c1ye.A05("messaging.contactstab.loader.ContactsTabLoaderInterfaceSpec", "start");
        try {
            if (A00()) {
                ECG.A1L(c1ye, "start", atomicIntegerA15);
                try {
                    try {
                        this.A06.A02();
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC36396HQv
    public void stop() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A05;
        c1ye.A05("messaging.contactstab.loader.ContactsTabLoaderInterfaceSpec", "stop");
        try {
            if (A00()) {
                ECG.A1L(c1ye, "stop", atomicIntegerA15);
                try {
                    try {
                        this.A06.A03();
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }
}
