package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.LruCache;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.advancedcrypto.plugins.core.privacysettings.readreceiptcontrol.PrivacySettingsReadReceiptControlRow;
import com.facebook.messaging.graph.plugins.sharecontact.privacycontrol.privacysettings.ContactSharePrivacyControlSettingsRow;
import com.facebook.messaging.montage.plugins.core.privacysettings.storycontrols.PrivacySettingsStoryControls;
import com.facebook.messaging.montage.prefs.MontagePreferenceActivity;
import com.facebook.messaging.presence.plugins.core.privacysettingsrow.ActiveStatusPrivacySettingsRow;
import com.facebook.messaging.quicksnap.plugins.privacysettings.MsgrQuicksnapPrivacySettingsRow;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tdk, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58851Tdk implements EAS {
    public int A00;
    public Context A01;
    public LifecycleOwner A02;
    public FbUserSession A03;
    public C4H2 A04;
    public C1YE A05;
    public InterfaceC36308HNj A06;
    public String A07;
    public PrivacySettingsReadReceiptControlRow A08;
    public ContactSharePrivacyControlSettingsRow A09;
    public PrivacySettingsStoryControls A0A;
    public ActiveStatusPrivacySettingsRow A0B;
    public MsgrQuicksnapPrivacySettingsRow A0C;
    public Object A0D;
    public Object A0E;
    public Object A0F;
    public Object A0G;
    public Object A0H;

    /* JADX WARN: Removed duplicated region for block: B:18:0x003a A[Catch: Exception -> 0x006a, all -> 0x0070, TryCatch #1 {Exception -> 0x006a, blocks: (B:5:0x0015, B:7:0x0019, B:9:0x001f, B:19:0x003d, B:21:0x004e, B:22:0x0067, B:18:0x003a, B:10:0x0024, B:12:0x002a, B:14:0x002e, B:15:0x0033), top: B:34:0x0015, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0D == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            String strA00 = AbstractC93724aA.A00(4);
            c1ye.A02("messaging.advancedcrypto.core.privacysettings.readreceiptcontrol.PrivacySettingsReadReceiptControlRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC124295tE.A00 != i || (bool = AbstractC124295tE.A01) == null) ? AbstractC124295tE.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A03;
                        if (C18N.A1X(C1CO.A0A(fbUserSession), 36321013708899382L)) {
                            Context context = this.A01;
                            String str = this.A07;
                            C24750yX.A0J(context, str);
                            PrivacySettingsReadReceiptControlRow privacySettingsReadReceiptControlRow = new PrivacySettingsReadReceiptControlRow();
                            privacySettingsReadReceiptControlRow.A01 = fbUserSession;
                            privacySettingsReadReceiptControlRow.A00 = context;
                            privacySettingsReadReceiptControlRow.A02 = str;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A08 = privacySettingsReadReceiptControlRow;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0D = obj;
                    }
                } catch (Exception e) {
                    this.A0D = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0D != C1Y5.A03;
    }

    private boolean A01() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0E == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            c1ye.A02("messaging.graph.sharecontact.privacycontrol.privacysettings.ContactSharePrivacyControlSettingsRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.graph.plugins.sharecontact.privacycontrol.GraphSharecontactPrivacycontrolKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC57071SdO.A00;
                        if (i2 != i || (bool = AbstractC57071SdO.A01) == null) {
                            if (AbstractC57071SdO.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.graph.sharecontact.privacycontrol.GraphSharecontactPrivacycontrolKillSwitch");
                                try {
                                    try {
                                        AbstractC57071SdO.A01 = C18P.A0b(C1CO.A08(), 36316065906895375L);
                                        AbstractC57071SdO.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC57071SdO.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = this.A03;
                        Context context = this.A01;
                        LifecycleOwner lifecycleOwner = this.A02;
                        C18Q.A0J(1, fbUserSession, context, lifecycleOwner, this.A07);
                        ContactSharePrivacyControlSettingsRow contactSharePrivacyControlSettingsRow = new ContactSharePrivacyControlSettingsRow();
                        contactSharePrivacyControlSettingsRow.A02 = fbUserSession;
                        contactSharePrivacyControlSettingsRow.A00 = context;
                        contactSharePrivacyControlSettingsRow.A01 = lifecycleOwner;
                        contactSharePrivacyControlSettingsRow.A03 = C273318u.A00(99787);
                        contactSharePrivacyControlSettingsRow.A04 = C27791Ba.A00(context, 115553);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A09 = contactSharePrivacyControlSettingsRow;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0E = obj;
                } catch (Exception e2) {
                    this.A0E = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0E != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0071 A[Catch: Exception -> 0x0076, all -> 0x007c, TryCatch #0 {Exception -> 0x0076, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:17:0x003a, B:19:0x004f, B:21:0x0059, B:23:0x006c, B:25:0x0073, B:24:0x0071, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:37:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0F == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            String strA00 = AbstractC165597oP.A00(87);
            c1ye.A02("messaging.montage.core.privacysettings.storycontrols.PrivacySettingsStoryControls");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC178078Yv.A00 != i || (bool = AbstractC178078Yv.A01) == null) ? AbstractC178078Yv.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        C34581eE c34581eE = (C34581eE) C272118f.A01(98435);
                        C03b c03bA01 = AnonymousClass016.A01(C59957U1v.A00);
                        if (!c34581eE.A00() || AnonymousClass001.A1U(c03bA01.getValue())) {
                            obj = C1Y5.A03;
                        } else {
                            Context context = this.A01;
                            FbUserSession fbUserSession = this.A03;
                            C24750yX.A0H(context, 1, fbUserSession);
                            PrivacySettingsStoryControls privacySettingsStoryControls = new PrivacySettingsStoryControls();
                            privacySettingsStoryControls.A00 = context;
                            privacySettingsStoryControls.A01 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0A = privacySettingsStoryControls;
                            obj = C1Y5.A02;
                        }
                        this.A0F = obj;
                    }
                } catch (Exception e) {
                    this.A0F = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0F != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065 A[Catch: Exception -> 0x006a, all -> 0x0070, TryCatch #1 {Exception -> 0x006a, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:17:0x003a, B:19:0x004f, B:21:0x0060, B:23:0x0067, B:22:0x0065, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:35:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0G == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            String strA00 = C18M.A00(80);
            c1ye.A02("messaging.presence.core.privacysettingsrow.ActiveStatusPrivacySettingsRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (C2PP.A00 != i || (bool = C2PP.A01) == null) ? C2PP.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A03;
                        C24750yX.A0G(fbUserSession, 0);
                        if (((C34331dm) C272118f.A01(67365)).A03(fbUserSession, 0)) {
                            Context context = this.A01;
                            C24750yX.A0G(context, 1);
                            ActiveStatusPrivacySettingsRow activeStatusPrivacySettingsRow = new ActiveStatusPrivacySettingsRow();
                            activeStatusPrivacySettingsRow.A00 = context;
                            activeStatusPrivacySettingsRow.A01 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0B = activeStatusPrivacySettingsRow;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0G = obj;
                    }
                } catch (Exception e) {
                    this.A0G = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0G != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006b A[Catch: Exception -> 0x0070, all -> 0x0076, TryCatch #0 {Exception -> 0x0070, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:17:0x003a, B:19:0x0055, B:21:0x0066, B:23:0x006d, B:22:0x006b, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:35:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A04() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0H == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            String strA00 = C18M.A00(1150);
            c1ye.A02("messaging.quicksnap.privacysettings.MsgrQuicksnapPrivacySettingsRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC58312T8z.A00 != i || (bool = AbstractC58312T8z.A01) == null) ? AbstractC58312T8z.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A03;
                        C24750yX.A0G(fbUserSession, 0);
                        C272118f.A01(68148);
                        if (C18N.A1X(C1CO.A03(), 72342990320379278L)) {
                            Context context = this.A01;
                            C24750yX.A0G(context, 1);
                            MsgrQuicksnapPrivacySettingsRow msgrQuicksnapPrivacySettingsRow = new MsgrQuicksnapPrivacySettingsRow();
                            msgrQuicksnapPrivacySettingsRow.A00 = context;
                            msgrQuicksnapPrivacySettingsRow.A01 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0C = msgrQuicksnapPrivacySettingsRow;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0H = obj;
                    }
                } catch (Exception e) {
                    this.A0H = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0H != C1Y5.A03;
    }

    /* JADX WARN: Type inference failed for: r1v16, types: [boolean, int] */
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
                int i3 = A1N;
                if (A03()) {
                    i3 = A1N + 1;
                }
                int i4 = i3;
                if (A02()) {
                    i4 = i3 + 1;
                }
                int i5 = i4;
                if (A04()) {
                    i5 = i4 + 1;
                }
                int i6 = i5;
                if (A01()) {
                    i6 = i5 + 1;
                }
                this.A00 = i6;
                i2 = i6;
            }
            ArrayList arrayListA0u = AnonymousClass001.A0u(i2);
            try {
                if (A00()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.advancedcrypto.core.privacysettings.readreceiptcontrol.PrivacySettingsReadReceiptControlRow", strA0h);
                    try {
                        PrivacySettingsReadReceiptControlRow privacySettingsReadReceiptControlRow = this.A08;
                        AbstractC272018e.A05(99787);
                        Context context = privacySettingsReadReceiptControlRow.A00;
                        ECI.A1E(c0Kf, C34350GJk.A00(TRw.A00(context), new DRS(privacySettingsReadReceiptControlRow, 2), C18N.A0t(context, 2132030880), C18N.A0t(context, 2132030879), "read_receipt"), arrayListA0u);
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A03()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.presence.core.privacysettingsrow.ActiveStatusPrivacySettingsRow", strA0h);
                    ActiveStatusPrivacySettingsRow activeStatusPrivacySettingsRow = this.A0B;
                    C27835D8s c27835D8s = (C27835D8s) AbstractC272018e.A05(82870);
                    FbUserSession fbUserSession = activeStatusPrivacySettingsRow.A01;
                    Context context2 = activeStatusPrivacySettingsRow.A00;
                    C24750yX.A0I(fbUserSession, context2);
                    AbstractC272018e.A05(99787);
                    String string = context2.getString(2132017925, C27835D8s.A00(context2, c27835D8s));
                    C24750yX.A0C(string);
                    ECI.A1E(c0Kf, C34350GJk.A00(TRw.A00(context2), new C22959AuW(18, context2, fbUserSession, c27835D8s), C18N.A0t(context2, 2132017931), string, "active_status"), arrayListA0u);
                    C18P.A18(c1ye);
                }
                if (A02()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.montage.core.privacysettings.storycontrols.PrivacySettingsStoryControls", strA0h);
                    PrivacySettingsStoryControls privacySettingsStoryControls = this.A0A;
                    C34350GJk c34350GJk = (C34350GJk) AbstractC272018e.A05(99787);
                    Context context3 = privacySettingsStoryControls.A00;
                    String strA0t = C18N.A0t(context3, 2132033588);
                    String strA0t2 = C18N.A0t(context3, 2132033587);
                    SkO skOA00 = TRw.A00(context3);
                    Intent intent = new Intent(privacySettingsStoryControls.A00, (Class<?>) MontagePreferenceActivity.class);
                    intent.putExtra(ECE.A00(556), true);
                    String strA00 = ECE.A00(65);
                    LruCache lruCache = C0C4.A00;
                    intent.setData(Uri.parse(strA00));
                    ECI.A1E(c0Kf, c34350GJk.A01(intent, skOA00, null, strA0t, strA0t2, "story_controls"), arrayListA0u);
                    C18P.A18(c1ye);
                }
                if (A04()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.quicksnap.privacysettings.MsgrQuicksnapPrivacySettingsRow", strA0h);
                    MsgrQuicksnapPrivacySettingsRow msgrQuicksnapPrivacySettingsRow = this.A0C;
                    AbstractC272018e.A05(99787);
                    Context context4 = msgrQuicksnapPrivacySettingsRow.A00;
                    ECI.A1E(c0Kf, C34350GJk.A00(TRw.A00(context4), DRP.A00, C18N.A0t(context4, 2132027527), C18N.A0t(context4, 2132027526), "quicksnap_controls"), arrayListA0u);
                }
                if (A01()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.graph.sharecontact.privacycontrol.privacysettings.ContactSharePrivacyControlSettingsRow", strA0h);
                    ContactSharePrivacyControlSettingsRow contactSharePrivacyControlSettingsRow = this.A09;
                    Context context5 = contactSharePrivacyControlSettingsRow.A00;
                    String strA0t3 = C18N.A0t(context5, 2132020730);
                    String strA0t4 = C18N.A0t(context5, 2132020729);
                    C273418w.A0G(contactSharePrivacyControlSettingsRow.A03);
                    ECI.A1E(c0Kf, C34350GJk.A00(TRw.A00(context5), new DRS(contactSharePrivacyControlSettingsRow, 107), strA0t3, strA0t4, "contact_card"), arrayListA0u);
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
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A05;
        c1ye.A05("messaging.messengerprefs.privacysettings.settingitems.PrivacySettingsItemInterfaceSpec", "subscribe");
        try {
            if (A01()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.graph.sharecontact.privacycontrol.privacysettings.ContactSharePrivacyControlSettingsRow", "subscribe");
                try {
                    try {
                        ContactSharePrivacyControlSettingsRow contactSharePrivacyControlSettingsRow = this.A09;
                        contactSharePrivacyControlSettingsRow.A01.getLifecycle().addObserver(new C58763TcH(contactSharePrivacyControlSettingsRow));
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
    public void DHE() {
        C18N.A19();
        AbstractC56224RyX.A0w(this.A05);
    }
}
