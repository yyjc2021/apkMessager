package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.contactstab.plugins.loader.activenow.ContactsTabActiveNowLoader;
import com.facebook.messaging.contactstab.plugins.loader.customstatus.ContactsTabCustomStatusLoader;
import com.facebook.messaging.contactstab.plugins.loader.montage.ContactsTabMontageLoader;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ge0 */
/* loaded from: classes7.dex */
public final class C34708Ge0 implements InterfaceC36396HQv {
    public Context A00;
    public FbUserSession A01;
    public C4H2 A02;
    public C61632qs A03;
    public C33746Fuv A04;
    public C1YE A05;
    public ContactsTabActiveNowLoader A06;
    public ContactsTabCustomStatusLoader A07;
    public ContactsTabMontageLoader A08;
    public Object A09;
    public Object A0A;
    public Object A0B;

    private boolean A00() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A09 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            c1ye.A02("messaging.contactstab.loader.activenow.ContactsTabActiveNowLoader");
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
                        this.A06 = AbstractC33055FjC.A00(this.A00, this.A01, this.A04);
                        this.A09 = C1Y5.A02;
                    } else {
                        this.A09 = C1Y5.A03;
                    }
                } catch (Exception e) {
                    this.A09 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A09 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x006b A[Catch: Exception -> 0x0070, all -> 0x0076, TRY_LEAVE, TryCatch #0 {Exception -> 0x0070, blocks: (B:40:0x0012, B:42:0x0016, B:44:0x001c, B:52:0x0036, B:54:0x004a, B:55:0x006b, B:45:0x0021, B:47:0x0027, B:49:0x002b, B:50:0x0030), top: B:67:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0A == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            c1ye.A02("messaging.contactstab.loader.customstatus.ContactsTabCustomStatusLoader");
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
                        FbUserSession fbUserSession = this.A01;
                        Context context = this.A00;
                        C24750yX.A0G(fbUserSession, 0);
                        AbstractC272018e.A05(68418);
                        if (C35791gc.A04(fbUserSession)) {
                            C33746Fuv c33746Fuv = this.A04;
                            C24750yX.A0H(context, 1, c33746Fuv);
                            ContactsTabCustomStatusLoader contactsTabCustomStatusLoader = new ContactsTabCustomStatusLoader();
                            contactsTabCustomStatusLoader.A00 = context;
                            contactsTabCustomStatusLoader.A02 = c33746Fuv;
                            contactsTabCustomStatusLoader.A01 = fbUserSession;
                            contactsTabCustomStatusLoader.A03 = new C30226EDx(contactsTabCustomStatusLoader, 1);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A07 = contactsTabCustomStatusLoader;
                            this.A0A = C1Y5.A02;
                        } else {
                            this.A0A = C1Y5.A03;
                        }
                    }
                } catch (Exception e) {
                    this.A0A = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0A != C1Y5.A03;
    }

    private boolean A02() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0B == null) {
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
                        this.A08 = AbstractC33056FjD.A00(this.A00, this.A01, this.A04);
                        this.A0B = C1Y5.A02;
                    } else {
                        this.A0B = C1Y5.A03;
                    }
                } catch (Exception e) {
                    this.A0B = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0B != C1Y5.A03;
    }

    @Override // p000X.InterfaceC36396HQv
    public void Bym() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A05;
        c1ye.A05("messaging.contactstab.loader.ContactsTabLoaderInterfaceSpec", "onCreateView");
        try {
            if (A00()) {
                ECH.A1R(c1ye, "onCreateView", atomicIntegerA15);
            }
            if (A01()) {
                ECH.A1Q(c1ye, "onCreateView", atomicIntegerA15);
            }
            if (A02()) {
                ECG.A1L(c1ye, "onCreateView", atomicIntegerA15);
                try {
                    try {
                        this.A08.A01();
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } finally {
                    C18P.A18(c1ye);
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
            if (A02()) {
                ECG.A1L(c1ye, "onLoadMoreContent", atomicIntegerA15);
                try {
                    try {
                        ContactsTabMontageLoader contactsTabMontageLoader = this.A08;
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
                ECH.A1R(c1ye, "init", atomicIntegerA15);
                try {
                    try {
                        this.A06.A01();
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } finally {
                    C18P.A18(c1ye);
                }
            }
            if (A01()) {
                ECH.A1Q(c1ye, "init", atomicIntegerA15);
                C18P.A18(c1ye);
            }
            if (A02()) {
                ECG.A1L(c1ye, "init", atomicIntegerA15);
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
            try {
                if (A00()) {
                    ECH.A1R(c1ye, "start", atomicIntegerA15);
                    try {
                        this.A06.A02();
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A01()) {
                    ECH.A1Q(c1ye, "start", atomicIntegerA15);
                    ContactsTabCustomStatusLoader contactsTabCustomStatusLoader = this.A07;
                    ((EB7) AbstractC29061Hl.A06(contactsTabCustomStatusLoader.A01, 65623)).CmL(contactsTabCustomStatusLoader.A03);
                    ContactsTabCustomStatusLoader.A00(contactsTabCustomStatusLoader);
                }
                if (A02()) {
                    ECG.A1L(c1ye, "start", atomicIntegerA15);
                    this.A08.A02();
                    C18P.A18(c1ye);
                }
            } finally {
                C18P.A18(c1ye);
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
            try {
                if (A00()) {
                    ECH.A1R(c1ye, "stop", atomicIntegerA15);
                    try {
                        this.A06.A03();
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A01()) {
                    ECH.A1Q(c1ye, "stop", atomicIntegerA15);
                    ContactsTabCustomStatusLoader contactsTabCustomStatusLoader = this.A07;
                    ((EB7) AbstractC29061Hl.A06(contactsTabCustomStatusLoader.A01, 65623)).DGu(contactsTabCustomStatusLoader.A03);
                }
                if (A02()) {
                    ECG.A1L(c1ye, "stop", atomicIntegerA15);
                    this.A08.A03();
                    C18P.A18(c1ye);
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }
}
