package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.memu.fragment.MemuSettingFragment;
import com.facebook.messaging.aibot.plugins.core.threadsettings.memurow.ThreadSettingsAiBotMemuRow;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class Nk1 implements HQT {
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
    public ThreadSettingsAiBotMemuRow A0I;
    public Object A0J;
    public String[] A0K;

    /* JADX WARN: Removed duplicated region for block: B:18:0x0063 A[Catch: Exception -> 0x006d, all -> 0x0073, TRY_ENTER, TryCatch #1 {Exception -> 0x006d, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:14:0x0041, B:16:0x0051, B:19:0x0066, B:20:0x006a, B:18:0x0063, B:10:0x0021), top: B:32:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        Object obj;
        Boolean boolBZU;
        if (this.A0J == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.aibot.core.threadsettings.memurow.ThreadSettingsAiBotMemuRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadKey threadKey = this.A05;
                        FbUserSession fbUserSession = this.A03;
                        AbstractC93754aD.A1N(threadKey, fbUserSession, 1);
                        C0M4 c0m4 = ThreadSettingsAiBotMemuRow.A02.A00;
                        if (C18N.A1X(C1CO.A09(c0m4), 36321052372976761L) && ((C34781ei) c0m4.get()).A1T(C18O.A0g(threadKey))) {
                            Context context = this.A01;
                            C24750yX.A0G(context, 1);
                            ThreadSettingsAiBotMemuRow threadSettingsAiBotMemuRow = new ThreadSettingsAiBotMemuRow();
                            threadSettingsAiBotMemuRow.A00 = context;
                            threadSettingsAiBotMemuRow.A01 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0I = threadSettingsAiBotMemuRow;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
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
                strArr[0] = "ai_bot_memu_row";
            }
            this.A0K = strArr;
        }
        return strArr;
    }

    @Override // p000X.HQT
    public HO0 BBK(String str) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        String strA0Y = AbstractC44811L6q.A0Y(c1ye);
        try {
            if (!str.equals("ai_bot_memu_row") || !A00()) {
                return null;
            }
            atomicIntegerA15.getAndIncrement();
            c1ye.A04("messaging.aibot.core.threadsettings.memurow.ThreadSettingsAiBotMemuRow", strA0Y);
            try {
                try {
                    ThreadSettingsAiBotMemuRow threadSettingsAiBotMemuRow = this.A0I;
                    GCM gcm = new GCM(EnumC34141dR.A1T, null);
                    Bundle bundleA0G = C18N.A0G();
                    C273418w.A0G(ThreadSettingsAiBotMemuRow.A02);
                    bundleA0G.putBoolean("memu_enable_tx_il_nux_content", C18N.A1X(C1CO.A0A(threadSettingsAiBotMemuRow.A01), 36321052374877322L));
                    MemuSettingFragment memuSettingFragment = new MemuSettingFragment();
                    memuSettingFragment.setArguments(bundleA0G);
                    GS9 gs9A00 = GS9.A00();
                    Context context = threadSettingsAiBotMemuRow.A00;
                    GS9.A01(context, gs9A00, 2132034421);
                    GS9 gs9A04 = gs9A00.A04(FND.A0E);
                    gs9A04.A00 = -2138177726L;
                    gs9A04.A04 = gcm;
                    gs9A04.A05 = new GL2(null, null, EnumC34131dQ.A3w, null, null);
                    gs9A04.A0D = context.getString(2132034420);
                    return C35533Gtw.A00(new DFG(memuSettingFragment, 31), gs9A04);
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
