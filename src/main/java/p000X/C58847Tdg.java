package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.integrity.plugins.core.privacysettings.PrivacySettingsBlockPeople;
import com.facebook.messaging.wellbeing.plugins.core.privacysettings.PrivacySettingsMessageRow;
import com.facebook.messaging.wellbeing.selfremediation.restrict.plugins.privacysettings.RestrictedListPrivacySettings;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tdg, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58847Tdg implements EAS {
    public int A00;
    public Context A01;
    public LifecycleOwner A02;
    public FbUserSession A03;
    public C4H2 A04;
    public C1YE A05;
    public InterfaceC36308HNj A06;
    public PrivacySettingsBlockPeople A07;
    public PrivacySettingsMessageRow A08;
    public RestrictedListPrivacySettings A09;
    public Object A0A;
    public Object A0B;
    public Object A0C;

    /* JADX WARN: Removed duplicated region for block: B:22:0x0054 A[Catch: Exception -> 0x0059, all -> 0x005f, TryCatch #0 {Exception -> 0x0059, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:17:0x0036, B:19:0x0040, B:21:0x004f, B:23:0x0056, B:22:0x0054, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030), top: B:35:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0A == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            c1ye.A02("messaging.integrity.core.privacysettings.PrivacySettingsBlockPeople");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.integrity.plugins.core.IntegrityCoreKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC58307T8u.A00 != i || (bool = AbstractC58307T8u.A01) == null) ? AbstractC58307T8u.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A01;
                        FbUserSession fbUserSession = this.A03;
                        if (AbstractC33128FkR.A00(context, fbUserSession)) {
                            C24750yX.A0H(context, 1, fbUserSession);
                            PrivacySettingsBlockPeople privacySettingsBlockPeople = new PrivacySettingsBlockPeople();
                            privacySettingsBlockPeople.A00 = context;
                            privacySettingsBlockPeople.A01 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A07 = privacySettingsBlockPeople;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0A = obj;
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

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b A[Catch: Exception -> 0x0060, all -> 0x0066, TryCatch #0 {Exception -> 0x0060, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:17:0x0036, B:19:0x0040, B:21:0x0056, B:23:0x005d, B:22:0x005b, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030), top: B:35:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0B == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            c1ye.A02("messaging.wellbeing.core.privacysettings.PrivacySettingsMessageRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.wellbeing.plugins.core.WellbeingCoreKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (T93.A00 != i || (bool = T93.A01) == null) ? T93.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A01;
                        FbUserSession fbUserSession = this.A03;
                        if (AbstractC57646SsN.A00(context, fbUserSession)) {
                            C24750yX.A0G(fbUserSession, 1);
                            PrivacySettingsMessageRow privacySettingsMessageRow = new PrivacySettingsMessageRow();
                            privacySettingsMessageRow.A00 = fbUserSession;
                            privacySettingsMessageRow.A01 = C273318u.A00(99787);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A08 = privacySettingsMessageRow;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0B = obj;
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b A[Catch: Exception -> 0x0053, all -> 0x0059, TryCatch #1 {Exception -> 0x0053, blocks: (B:5:0x0015, B:7:0x0019, B:9:0x001f, B:14:0x002e, B:16:0x003f, B:18:0x0045, B:19:0x0050, B:13:0x002b, B:10:0x0024), top: B:31:0x0015, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        Object obj;
        Boolean boolBZU;
        if (this.A0C == null) {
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
                            this.A09 = new RestrictedListPrivacySettings(fbUserSession, this.A01);
                            obj = C1Y5.A02;
                        }
                        this.A0C = obj;
                    }
                } catch (Exception e) {
                    this.A0C = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0C != C1Y5.A03;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [boolean, int] */
    @Override // p000X.EAS
    public List ALS(C0Kf c0Kf) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A05;
        String strA0h = AbstractC56224RyX.A0h(c1ye);
        try {
            int i = this.A00;
            int i2 = i;
            if (i == -1) {
                ?? A1N = AnonymousClass001.A1N(A01() ? 1 : 0);
                int i3 = A1N;
                if (A02()) {
                    i3 = A1N + 1;
                }
                int i4 = i3;
                if (A00()) {
                    i4 = i3 + 1;
                }
                this.A00 = i4;
                i2 = i4;
            }
            ArrayList arrayListA0u = AnonymousClass001.A0u(i2);
            try {
                if (A01()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.wellbeing.core.privacysettings.PrivacySettingsMessageRow", strA0h);
                    try {
                        ECI.A1E(c0Kf, this.A08.A00(this.A01), arrayListA0u);
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A02()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.wellbeing.selfremediation.restrict.privacysettings.RestrictedListPrivacySettings", strA0h);
                    ECI.A1E(c0Kf, this.A09.A00(), arrayListA0u);
                }
                if (A00()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.integrity.core.privacysettings.PrivacySettingsBlockPeople", strA0h);
                    ECI.A1E(c0Kf, this.A07.A00(), arrayListA0u);
                    C18P.A18(c1ye);
                }
                return arrayListA0u;
            } finally {
                C18P.A18(c1ye);
            }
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
