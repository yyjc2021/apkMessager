package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.wellbeing.selfremediation.restrict.plugins.privacysettings.RestrictedListPrivacySettings;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.TdZ, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58840TdZ implements EAS {
    public int A00;
    public Context A01;
    public LifecycleOwner A02;
    public FbUserSession A03;
    public C4H2 A04;
    public C1YE A05;
    public InterfaceC36308HNj A06;
    public RestrictedListPrivacySettings A07;
    public Object A08;

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b A[Catch: Exception -> 0x0053, all -> 0x0059, TryCatch #1 {Exception -> 0x0053, blocks: (B:5:0x0015, B:7:0x0019, B:9:0x001f, B:14:0x002e, B:16:0x003f, B:18:0x0045, B:19:0x0050, B:13:0x002b, B:10:0x0024), top: B:31:0x0015, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        Object obj;
        Boolean boolBZU;
        if (this.A08 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            String strA00 = AbstractC165597oP.A00(7);
            c1ye.A02("messaging.wellbeing.selfremediation.restrict.privacysettings.RestrictedListPrivacySettings");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC44813L6s.A1J(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        FbUserSession fbUserSession = this.A03;
                        if (!((C180958fI) AbstractC272018e.A05(101073)).A02() || C18P.A1O()) {
                            obj = C1Y5.A03;
                        } else {
                            this.A07 = new RestrictedListPrivacySettings(fbUserSession, this.A01);
                            obj = C1Y5.A02;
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
                c1ye.A04("messaging.wellbeing.selfremediation.restrict.privacysettings.RestrictedListPrivacySettings", strA0h);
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
        C18N.A19();
        AbstractC56225RyY.A1E(this.A05);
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
