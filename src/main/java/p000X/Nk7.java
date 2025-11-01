package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.cutover.plugins.threadsettings.masterbuild.cutovertool.ThreadLevelCutoverToolRow;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class Nk7 implements HQT {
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
    public ThreadLevelCutoverToolRow A0I;
    public Object A0J;
    public String[] A0K;

    private boolean A00() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0J == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.cutover.threadsettings.masterbuild.cutovertool.ThreadLevelCutoverToolRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.cutover.plugins.threadsettings.masterbuild.CutoverThreadsettingsMasterbuildKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC46728MNi.A00;
                        if (i2 != i || (bool = AbstractC46728MNi.A01) == null) {
                            if (AbstractC46728MNi.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.cutover.threadsettings.masterbuild.CutoverThreadsettingsMasterbuildKillSwitch");
                                try {
                                    try {
                                        AbstractC46728MNi.A01 = true;
                                        AbstractC46728MNi.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC46728MNi.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        ThreadKey threadKey = this.A05;
                        ImmutableList immutableList = this.A0H;
                        FbUserSession fbUserSession = this.A03;
                        C24750yX.A0G(threadKey, 0);
                        C24750yX.A0H(immutableList, 1, fbUserSession);
                        C4GG c4ggA0e = C18N.A0e(immutableList);
                        while (true) {
                            if (c4ggA0e.hasNext()) {
                                if (!((User) c4ggA0e.next()).A0r.A00(75)) {
                                    break;
                                }
                            } else {
                                if (!C18N.A1V(new C1DO().A02(), C1CO.A08(), 36316448159181933L) || !threadKey.A1T()) {
                                    break;
                                }
                                Context context = this.A01;
                                C24750yX.A0G(context, 1);
                                ThreadLevelCutoverToolRow threadLevelCutoverToolRow = new ThreadLevelCutoverToolRow();
                                threadLevelCutoverToolRow.A00 = context;
                                threadLevelCutoverToolRow.A02 = threadKey;
                                threadLevelCutoverToolRow.A01 = fbUserSession;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0I = threadLevelCutoverToolRow;
                                obj = C1Y5.A02;
                            }
                        }
                        obj = C1Y5.A03;
                        this.A0J = obj;
                    } else {
                        obj = C1Y5.A03;
                        this.A0J = obj;
                    }
                } catch (Exception e2) {
                    this.A0J = C1Y5.A03;
                    throw e2;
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
                strArr[0] = "cutover_tool_row";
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
            if (!str.equals("cutover_tool_row") || !A00()) {
                return null;
            }
            atomicIntegerA15.getAndIncrement();
            c1ye.A04("messaging.cutover.threadsettings.masterbuild.cutovertool.ThreadLevelCutoverToolRow", strA0Y);
            try {
                try {
                    ThreadLevelCutoverToolRow threadLevelCutoverToolRow = this.A0I;
                    Context context = threadLevelCutoverToolRow.A00;
                    String strA0t = C18N.A0t(context, 2132034178);
                    C273418w c273418wA01 = C273318u.A01(context, 69531);
                    C273418w c273418wA012 = C273318u.A01(context, 82912);
                    GS9 gs9A00 = GS9.A00();
                    gs9A00.A05(strA0t);
                    GS9 gs9A04 = gs9A00.A04(FND.A0v);
                    gs9A04.A00 = 1963450438L;
                    GS9.A02(EnumC34141dR.A26, null, gs9A04);
                    gs9A04.A05 = new GL2(null, null, EnumC34131dQ.A4n, null, null);
                    return C35533Gtw.A00(new GaD(7, c273418wA01, c273418wA012, threadLevelCutoverToolRow), gs9A04);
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
