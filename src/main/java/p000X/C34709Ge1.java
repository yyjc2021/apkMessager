package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.contactstab.plugins.loader.activenow.ContactsTabActiveNowLoader;
import com.facebook.messaging.contactstab.plugins.loader.montage.ContactsTabMontageLoader;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Ge1 */
/* loaded from: classes7.dex */
public final class C34709Ge1 implements InterfaceC36396HQv {
    public Context A00;
    public FbUserSession A01;
    public C4H2 A02;
    public C61632qs A03;
    public C33746Fuv A04;
    public C1YE A05;
    public ContactsTabActiveNowLoader A06;
    public ContactsTabMontageLoader A07;
    public Object A08;
    public Object A09;
    public Object A0A;
    public Object A0B;

    private boolean A00() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A08 == null) {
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
                        this.A08 = C1Y5.A02;
                    } else {
                        this.A08 = C1Y5.A03;
                    }
                } catch (Exception e) {
                    this.A08 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A08 != C1Y5.A03;
    }

    private boolean A01() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A09 == null) {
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
                        this.A07 = AbstractC33056FjD.A00(this.A00, this.A01, this.A04);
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

    private boolean A02() {
        int i;
        if (this.A0A == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            c1ye.A02("messaging.contactstab.loader.recommendedpublicchannels.RecommendedPublicChannelsLoaderImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A02;
                    if ((c4h2 == null || c4h2.BZU("com.facebook.messaging.contactstab.plugins.loader.ContactstabLoaderKillSwitch") == null) && (AbstractC33579Frx.A00 != (i = C1Y5.A00) || AbstractC33579Frx.A01 == null)) {
                        AbstractC33579Frx.A00(c1ye, atomicIntegerA15, i);
                    }
                    this.A0A = C1Y5.A03;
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

    private boolean A03() {
        int i;
        int i2;
        if (this.A0B == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            c1ye.A02("messaging.highlightstab.loader.contactstabhighlightspymk.ContactsTabHighlightsPymkLoader");
            try {
                try {
                    C4H2 c4h2 = this.A02;
                    if ((c4h2 == null || c4h2.BZU("com.facebook.messaging.highlightstab.plugins.loader.HighlightstabLoaderKillSwitch") == null) && (((i2 = FRQ.A00) != (i = C1Y5.A00) || FRQ.A01 == null) && (FRQ.A01 == null || i2 != i))) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A03("messaging.highlightstab.loader.HighlightstabLoaderKillSwitch");
                        try {
                            try {
                                FRQ.A01 = true;
                                FRQ.A00 = i;
                                c1ye.A01();
                            } catch (Exception e) {
                                throw e;
                            }
                        } catch (Throwable th) {
                            c1ye.A01();
                            throw th;
                        }
                    }
                    this.A0B = C1Y5.A03;
                } catch (Exception e2) {
                    this.A0B = C1Y5.A03;
                    throw e2;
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
                ECG.A1L(c1ye, "onCreateView", atomicIntegerA15);
                try {
                    try {
                        this.A07.A01();
                        C18P.A18(c1ye);
                    } finally {
                        C18P.A18(c1ye);
                    }
                } catch (Exception e) {
                    throw e;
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
            if (A01()) {
                ECG.A1L(c1ye, "onLoadMoreContent", atomicIntegerA15);
                try {
                    try {
                        ContactsTabMontageLoader contactsTabMontageLoader = this.A07;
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
            try {
                if (A00()) {
                    ECH.A1R(c1ye, "init", atomicIntegerA15);
                    try {
                        this.A06.A01();
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A03()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.highlightstab.loader.contactstabhighlightspymk.ContactsTabHighlightsPymkLoader", "init");
                    throw AnonymousClass001.A0R("inboxPymkRepository$delegate");
                }
                if (A01()) {
                    ECG.A1L(c1ye, "init", atomicIntegerA15);
                }
            } finally {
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
                ECH.A1R(c1ye, "start", atomicIntegerA15);
                try {
                    try {
                        this.A06.A02();
                    } catch (Exception e) {
                        throw e;
                    }
                } finally {
                    C18P.A18(c1ye);
                }
            }
            if (A03()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.highlightstab.loader.contactstabhighlightspymk.ContactsTabHighlightsPymkLoader", "start");
                throw AnonymousClass001.A0R("inboxPymkRepository$delegate");
            }
            if (A01()) {
                ECG.A1L(c1ye, "start", atomicIntegerA15);
                this.A07.A02();
            }
            if (A02()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.contactstab.loader.recommendedpublicchannels.RecommendedPublicChannelsLoaderImplementation", "start");
                throw AnonymousClass001.A0R("channelsLoader$delegate");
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
                ECH.A1R(c1ye, "stop", atomicIntegerA15);
                try {
                    try {
                        this.A06.A03();
                    } catch (Exception e) {
                        throw e;
                    }
                } finally {
                    C18P.A18(c1ye);
                }
            }
            if (A03()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.highlightstab.loader.contactstabhighlightspymk.ContactsTabHighlightsPymkLoader", "stop");
                throw AnonymousClass001.A0R("inboxPymkRepository$delegate");
            }
            if (A01()) {
                ECG.A1L(c1ye, "stop", atomicIntegerA15);
                this.A07.A03();
            }
            if (A02()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.contactstab.loader.recommendedpublicchannels.RecommendedPublicChannelsLoaderImplementation", "stop");
                throw AnonymousClass001.A0R("channelsLoader$delegate");
            }
        } finally {
            c1ye.A00();
        }
    }
}
