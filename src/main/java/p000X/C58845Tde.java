package p000X;

import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.advancedcrypto.plugins.receiverfetch.privacysetting.XmaPreviewPreferenceActivity;
import com.facebook.messaging.advancedcrypto.plugins.receiverfetch.privacysetting.XmaPreviewPrivacySettings;
import com.facebook.messaging.encryptedbackups.minos.plugins.verifykeysinchat.privacysetting.VerifyKeysInChatPrivacySettingRow;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tde, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58845Tde implements EAS {
    public int A00;
    public Context A01;
    public LifecycleOwner A02;
    public FbUserSession A03;
    public C4H2 A04;
    public C1YE A05;
    public InterfaceC36308HNj A06;
    public String A07;
    public XmaPreviewPrivacySettings A08;
    public VerifyKeysInChatPrivacySettingRow A09;
    public Object A0A;
    public Object A0B;

    /* JADX WARN: Removed duplicated region for block: B:28:0x0081 A[Catch: Exception -> 0x008d, all -> 0x0093, TryCatch #1 {Exception -> 0x008d, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:23:0x005a, B:25:0x006b, B:27:0x007c, B:29:0x0083, B:28:0x0081, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030, B:21:0x0052, B:18:0x0036, B:20:0x004f, B:33:0x0089, B:34:0x008c), top: B:46:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0A == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            c1ye.A02("messaging.advancedcrypto.receiverfetch.privacysetting.XmaPreviewPrivacySettings");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.advancedcrypto.plugins.receiverfetch.AdvancedcryptoReceiverfetchKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC57063SdG.A00;
                        if (i2 != i || (bool = AbstractC57063SdG.A01) == null) {
                            if (AbstractC57063SdG.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.advancedcrypto.receiverfetch.AdvancedcryptoReceiverfetchKillSwitch");
                                try {
                                    try {
                                        AbstractC57063SdG.A01 = C18P.A0b(C1CO.A08(), 36321082428507396L);
                                        AbstractC57063SdG.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC57063SdG.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = this.A03;
                        if (C18N.A1X(C1CO.A0A(fbUserSession), 36321082428507396L)) {
                            Context context = this.A01;
                            C24750yX.A0G(context, 1);
                            XmaPreviewPrivacySettings xmaPreviewPrivacySettings = new XmaPreviewPrivacySettings();
                            xmaPreviewPrivacySettings.A00 = context;
                            xmaPreviewPrivacySettings.A01 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A08 = xmaPreviewPrivacySettings;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0A = obj;
                    }
                } catch (Exception e2) {
                    this.A0A = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0A != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005b A[Catch: Exception -> 0x0092, all -> 0x0098, TryCatch #3 {Exception -> 0x0092, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:25:0x005e, B:27:0x006f, B:28:0x0088, B:24:0x005b, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030, B:21:0x0052, B:18:0x0036, B:20:0x004f, B:32:0x008e, B:33:0x0091), top: B:47:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0B == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            c1ye.A02("messaging.encryptedbackups.minos.verifykeysinchat.privacysetting.VerifyKeysInChatPrivacySettingRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.encryptedbackups.minos.plugins.verifykeysinchat.EncryptedbackupsMinosVerifykeysinchatKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC57068SdL.A00;
                        if (i2 != i || (bool = AbstractC57068SdL.A01) == null) {
                            if (AbstractC57068SdL.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.encryptedbackups.minos.verifykeysinchat.EncryptedbackupsMinosVerifykeysinchatKillSwitch");
                                try {
                                    try {
                                        AbstractC57068SdL.A01 = C18P.A0b(C1CO.A08(), 36315726625908860L);
                                        AbstractC57068SdL.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC57068SdL.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = this.A03;
                        if (C18N.A1X(C1CO.A0A(fbUserSession), 36315726625908860L)) {
                            Context context = this.A01;
                            String str = this.A07;
                            C18O.A1L(context, 1, str);
                            VerifyKeysInChatPrivacySettingRow verifyKeysInChatPrivacySettingRow = new VerifyKeysInChatPrivacySettingRow();
                            verifyKeysInChatPrivacySettingRow.A00 = context;
                            verifyKeysInChatPrivacySettingRow.A01 = fbUserSession;
                            verifyKeysInChatPrivacySettingRow.A02 = str;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A09 = verifyKeysInChatPrivacySettingRow;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0B = obj;
                    }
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

    /* JADX WARN: Type inference failed for: r4v5, types: [boolean, int] */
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
                if (A01()) {
                    i3 = A1N + 1;
                }
                this.A00 = i3;
                i2 = i3;
            }
            ArrayList arrayListA0u = AnonymousClass001.A0u(i2);
            try {
                if (A00()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.advancedcrypto.receiverfetch.privacysetting.XmaPreviewPrivacySettings", strA0h);
                    try {
                        XmaPreviewPrivacySettings xmaPreviewPrivacySettings = this.A08;
                        C34350GJk c34350GJk = (C34350GJk) AbstractC272018e.A05(99787);
                        C139796gU c139796gU = (C139796gU) C272118f.A01(67737);
                        Context context = xmaPreviewPrivacySettings.A00;
                        String strA0t = C18N.A0t(context, 2132030972);
                        String string = context.getString(2132030971, context.getString(c139796gU.A00() ? 2132030970 : 2132030969));
                        C24750yX.A0C(string);
                        ECI.A1E(c0Kf, c34350GJk.A01(new Intent(context, (Class<?>) XmaPreviewPreferenceActivity.class), TRw.A00.A01(context), TgC.A00, strA0t, string, "xma_preview"), arrayListA0u);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A01()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.encryptedbackups.minos.verifykeysinchat.privacysetting.VerifyKeysInChatPrivacySettingRow", strA0h);
                    VerifyKeysInChatPrivacySettingRow verifyKeysInChatPrivacySettingRow = this.A09;
                    AbstractC272018e.A05(99787);
                    Context context2 = verifyKeysInChatPrivacySettingRow.A00;
                    String strA0t2 = C18N.A0t(context2, 2132035127);
                    String string2 = context2.getString(((C27494Cw4) AbstractC272018e.A05(82347)).A00() ? 2132035126 : 2132035125);
                    C24750yX.A0F(string2);
                    String string3 = context2.getString(2132035124, string2);
                    C24750yX.A0C(string3);
                    ECI.A1E(c0Kf, C34350GJk.A00(TRw.A00(context2), new DRS(verifyKeysInChatPrivacySettingRow, 57), strA0t2, string3, "minos_verify_keys_in_chat"), arrayListA0u);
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
