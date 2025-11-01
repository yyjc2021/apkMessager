package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.graph.plugins.usercontrols.hidecontact.privacycontrols.HideContactPrivacyControlSettingsRow;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public final class TdY implements EAS {
    public int A00;
    public Context A01;
    public LifecycleOwner A02;
    public FbUserSession A03;
    public C4H2 A04;
    public C1YE A05;
    public InterfaceC36308HNj A06;
    public HideContactPrivacyControlSettingsRow A07;
    public Object A08;

    /* JADX WARN: Removed duplicated region for block: B:18:0x0037 A[Catch: Exception -> 0x0051, all -> 0x0057, TryCatch #1 {Exception -> 0x0051, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:19:0x003a, B:21:0x0042, B:22:0x004e, B:18:0x0037, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030), top: B:34:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A08 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            c1ye.A02("messaging.graph.usercontrols.hidecontact.privacycontrols.HideContactPrivacyControlSettingsRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.graph.plugins.usercontrols.hidecontact.GraphUsercontrolsHidecontactKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC58304T8r.A00 != i || (bool = AbstractC58304T8r.A01) == null) ? AbstractC58304T8r.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A03;
                        if (SpZ.A00(fbUserSession)) {
                            this.A07 = AbstractC33094Fjq.A00(this.A01, this.A02, fbUserSession);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A08 = obj;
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

    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    @Override // p000X.EAS
    public List ALS(C0Kf c0Kf) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A05;
        String strA0h = AbstractC56224RyX.A0h(c1ye);
        try {
            int i = this.A00;
            int i2 = i;
            if (i == -1) {
                ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                this.A00 = A1N;
                i2 = A1N;
            }
            ArrayList arrayListA0u = AnonymousClass001.A0u(i2);
            if (A00()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.graph.usercontrols.hidecontact.privacycontrols.HideContactPrivacyControlSettingsRow", strA0h);
                try {
                    try {
                        ECI.A1E(c0Kf, this.A07.A00(), arrayListA0u);
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
            return arrayListA0u;
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.EAS
    public void Bh9() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A05;
        c1ye.A05("messaging.messengerprefs.privacysettings.settingitems.PrivacySettingsItemInterfaceSpec", "logRowImpression");
        try {
            if (A00()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.graph.usercontrols.hidecontact.privacycontrols.HideContactPrivacyControlSettingsRow", "logRowImpression");
                try {
                    try {
                        this.A07.A01();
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

    @Override // p000X.EAS
    public void DDt() {
        C18N.A19();
        AbstractC56224RyX.A0v(this.A05);
    }

    @Override // p000X.EAS
    public void DHE() {
        C18N.A19();
        AbstractC56224RyX.A0w(this.A05);
    }
}
