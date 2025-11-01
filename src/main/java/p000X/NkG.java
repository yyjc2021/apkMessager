package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.ads.leadgen.plugins.messenger.threadsettingsrow.privacypolicy.MessengerThreadSettingsPagePrivacyPolicyRow;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NkG implements HQT {
    public int A00;
    public Context A01;
    public C0X0 A02;
    public FbUserSession A03;
    public C4H2 A04;
    public ThreadKey A05;
    public ThreadSummary A06;
    public C1YE A07;
    public HRZ A08;
    public InterfaceC30126E9m A09;
    public HPU A0A;
    public InterfaceC30127E9n A0B;
    public MigColorScheme A0C;
    public User A0D;
    public Capabilities A0E;
    public C33901cz A0F;
    public C31759Es8 A0G;
    public ImmutableList A0H;
    public MessengerThreadSettingsPagePrivacyPolicyRow A0I;
    public Object A0J;
    public Object A0K;
    public String[] A0L;

    /* JADX WARN: Removed duplicated region for block: B:26:0x0059 A[Catch: Exception -> 0x005e, all -> 0x0064, TryCatch #0 {Exception -> 0x005e, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:17:0x0036, B:19:0x0046, B:21:0x004a, B:23:0x0050, B:25:0x0056, B:27:0x005b, B:26:0x0059, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030), top: B:39:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        boolean zA00;
        Boolean bool;
        String str;
        Boolean boolBZU;
        if (this.A0J == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.business.ads.leadgen.messenger.threadsettingsrow.pagedescription.MessengerThreadSettingsPageDescriptionRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.business.ads.leadgen.plugins.messenger.BusinessAdsLeadgenMessengerKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC47568MkY.A00 != i || (bool = AbstractC47568MkY.A01) == null) ? AbstractC47568MkY.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        C33901cz c33901cz = this.A0F;
                        C24750yX.A0G(c33901cz, 0);
                        C32697FYd c32697FYd = (C32697FYd) c33901cz.A01(C32697FYd.class);
                        Object obj = (c32697FYd == null || (str = c32697FYd.A01) == null || str.length() == 0 || !AbstractC34385GLa.A02(c33901cz)) ? C1Y5.A03 : C1Y5.A02;
                        this.A0J = obj;
                    }
                } catch (Exception e) {
                    this.A0J = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0J != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0066 A[Catch: Exception -> 0x0070, all -> 0x0076, TRY_ENTER, TryCatch #0 {Exception -> 0x0070, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:17:0x0036, B:19:0x0046, B:21:0x004a, B:23:0x0050, B:25:0x0056, B:28:0x0069, B:29:0x006d, B:27:0x0066, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030), top: B:41:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        boolean zA00;
        Boolean bool;
        Object obj;
        String str;
        Boolean boolBZU;
        if (this.A0K == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.business.ads.leadgen.messenger.threadsettingsrow.privacypolicy.MessengerThreadSettingsPagePrivacyPolicyRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.business.ads.leadgen.plugins.messenger.BusinessAdsLeadgenMessengerKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC47568MkY.A00 != i || (bool = AbstractC47568MkY.A01) == null) ? AbstractC47568MkY.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        C33901cz c33901cz = this.A0F;
                        C24750yX.A0G(c33901cz, 0);
                        C32697FYd c32697FYd = (C32697FYd) c33901cz.A01(C32697FYd.class);
                        if (c32697FYd == null || (str = c32697FYd.A03) == null || str.length() == 0 || !AbstractC34385GLa.A02(c33901cz)) {
                            obj = C1Y5.A03;
                        } else {
                            FbUserSession fbUserSession = this.A03;
                            C24750yX.A0G(fbUserSession, 1);
                            MessengerThreadSettingsPagePrivacyPolicyRow messengerThreadSettingsPagePrivacyPolicyRow = new MessengerThreadSettingsPagePrivacyPolicyRow();
                            messengerThreadSettingsPagePrivacyPolicyRow.A00 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0I = messengerThreadSettingsPagePrivacyPolicyRow;
                            obj = C1Y5.A02;
                        }
                        this.A0K = obj;
                    }
                } catch (Exception e) {
                    this.A0K = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0K != C1Y5.A03;
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    @Override // p000X.HQT
    public String[] B1f() {
        String[] strArr = this.A0L;
        if (strArr != null) {
            return strArr;
        }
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
        String[] strArr2 = new String[i2];
        char c = 0;
        if (A00()) {
            strArr2[0] = "page_description";
            c = 1;
        }
        if (A01()) {
            strArr2[c] = "page_privacy_policy";
        }
        this.A0L = strArr2;
        return strArr2;
    }

    @Override // p000X.HQT
    public HO0 BBK(String str) {
        long j;
        C35533Gtw c35533GtwA00;
        long j2;
        String str2;
        boolean zA0F;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        String strA0Y = AbstractC44811L6q.A0Y(c1ye);
        try {
            if (str.equals("page_description") && A00()) {
                try {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.business.ads.leadgen.messenger.threadsettingsrow.pagedescription.MessengerThreadSettingsPageDescriptionRow", strA0Y);
                    try {
                        C33901cz c33901cz = this.A0F;
                        C24750yX.A0G(c33901cz, 0);
                        GS9 gs9A00 = GS9.A00();
                        C32697FYd c32697FYd = (C32697FYd) c33901cz.A02(null, C32697FYd.class);
                        if (c32697FYd == null || (str2 = c32697FYd.A01) == null) {
                            throw AnonymousClass001.A0O();
                        }
                        gs9A00.A05(str2);
                        GS9 gs9A04 = gs9A00.A04(FND.A1z);
                        gs9A04.A00 = 1813067585L;
                        gs9A04.A0G = true;
                        c35533GtwA00 = new C35533Gtw(gs9A04);
                        if (zA0F) {
                            C0CT.A00(j2, 820237276);
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    th = th;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    C0CT.A00(j, 820237276);
                    throw th;
                }
            } else {
                if (!str.equals("page_privacy_policy") || !A01()) {
                    return null;
                }
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.business.ads.leadgen.messenger.threadsettingsrow.privacypolicy.MessengerThreadSettingsPagePrivacyPolicyRow", strA0Y);
                try {
                    try {
                        MessengerThreadSettingsPagePrivacyPolicyRow messengerThreadSettingsPagePrivacyPolicyRow = this.A0I;
                        Context context = this.A01;
                        C33901cz c33901cz2 = this.A0F;
                        C24750yX.A0I(context, c33901cz2);
                        C273418w c273418wA00 = C273518x.A00(100027);
                        GCM gcm = new GCM(EnumC34141dR.A22, null);
                        GS9 gs9A002 = GS9.A00();
                        GS9.A01(context, gs9A002, 2132030025);
                        GS9 gs9A042 = gs9A002.A04(FND.A22);
                        gs9A042.A00 = 2037497743L;
                        gs9A042.A04 = gcm;
                        gs9A042.A05 = new GL2(null, null, EnumC34131dQ.A4j, null, null);
                        c35533GtwA00 = C35533Gtw.A00(new ViewOnClickListenerC48803NbG(0, c273418wA00, c33901cz2, messengerThreadSettingsPagePrivacyPolicyRow, context), gs9A042);
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } catch (Exception e2) {
                        throw e2;
                    }
                } finally {
                    th = th;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                    }
                    C0CT.A00(j, 820237276);
                    throw th;
                }
            }
            return c35533GtwA00;
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.HQT
    public ImmutableList BBQ(String str) {
        C18N.A19();
        return ECK.A13(this.A07);
    }

    @Override // p000X.HQT
    public C31788EtO BPD(String str) {
        C18N.A19();
        return ECI.A0g(this.A07);
    }
}
