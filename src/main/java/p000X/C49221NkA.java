package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.plugins.core.threadsettingsrow.proactivemetaairesponse.ThreadSettingsEnableProactiveMetaAIResponseRow;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.NkA, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49221NkA implements HQT {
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
    public ThreadSettingsEnableProactiveMetaAIResponseRow A0I;
    public Object A0J;
    public String[] A0K;

    private boolean A00() {
        Object obj;
        Boolean boolBZU;
        if (this.A0J == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.groups.core.threadsettingsrow.proactivemetaairesponse.ThreadSettingsEnableProactiveMetaAIResponseRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.groups.plugins.core.GroupsCoreKillSwitch")) == null) ? ECJ.A1Z(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) && C18N.A1X(C1CO.A0A(this.A03), 36323766786609805L)) {
                        Context context = this.A01;
                        ThreadSummary threadSummary = this.A06;
                        C24750yX.A0G(context, 1);
                        ThreadSettingsEnableProactiveMetaAIResponseRow threadSettingsEnableProactiveMetaAIResponseRow = new ThreadSettingsEnableProactiveMetaAIResponseRow();
                        threadSettingsEnableProactiveMetaAIResponseRow.A00 = context;
                        threadSettingsEnableProactiveMetaAIResponseRow.A01 = threadSummary;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A0I = threadSettingsEnableProactiveMetaAIResponseRow;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0J = obj;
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

    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    @Override // p000X.HQT
    public String[] B1f() {
        String[] strArr = this.A0K;
        if (strArr == null) {
            int i = this.A00;
            int i2 = i;
            if (i == -1) {
                ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                this.A00 = A1N;
                i2 = A1N;
            }
            strArr = new String[i2];
            if (A00()) {
                strArr[0] = "enable_meta_ai_proactive_response_row";
            }
            this.A0K = strArr;
        }
        return strArr;
    }

    @Override // p000X.HQT
    public HO0 BBK(String str) {
        C18N.A19();
        return AbstractC44815L6u.A0K(this.A07);
    }

    @Override // p000X.HQT
    public ImmutableList BBQ(String str) {
        C18N.A19();
        return ECK.A13(this.A07);
    }

    @Override // p000X.HQT
    public C31788EtO BPD(String str) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        String strA0Z = AbstractC44811L6q.A0Z(c1ye);
        try {
            if (!str.equals("enable_meta_ai_proactive_response_row") || !A00()) {
                return null;
            }
            atomicIntegerA15.getAndIncrement();
            c1ye.A04("messaging.groups.core.threadsettingsrow.proactivemetaairesponse.ThreadSettingsEnableProactiveMetaAIResponseRow", strA0Z);
            try {
                try {
                    ThreadSettingsEnableProactiveMetaAIResponseRow threadSettingsEnableProactiveMetaAIResponseRow = this.A0I;
                    if (threadSettingsEnableProactiveMetaAIResponseRow.A01 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C2ZU c2zuA0O = AbstractC44811L6q.A0O(EnumC34131dQ.A54);
                    Context context = threadSettingsEnableProactiveMetaAIResponseRow.A00;
                    String strA0t = C18N.A0t(context, 2132034359);
                    String string = context.getString(2132034358);
                    return new C31788EtO(FND.A10, c2zuA0O, ECF.A12(), C0RG.A00, "enable_meta_ai_proactive_response_row", strA0t, string, null, true);
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }
}
