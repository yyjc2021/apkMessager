package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.publicchats.plugins.threaddetails.fubssubscribesettingsrow.FubsSubscribeSettingsRow;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.NkB, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49222NkB implements HQT {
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
    public FubsSubscribeSettingsRow A0I;
    public Object A0J;
    public String[] A0K;

    /* JADX WARN: Removed duplicated region for block: B:23:0x0088 A[Catch: Exception -> 0x008d, all -> 0x0093, TryCatch #1 {Exception -> 0x008d, blocks: (B:5:0x0015, B:7:0x0019, B:9:0x001f, B:12:0x002a, B:14:0x0048, B:16:0x0052, B:18:0x0056, B:20:0x005a, B:22:0x0067, B:24:0x008a, B:23:0x0088, B:10:0x0024), top: B:36:0x0015, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        Object obj;
        C31748Ern c31748Ern;
        Boolean boolBZU;
        if (this.A0J == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = AbstractC165597oP.A00(3);
            c1ye.A02("messaging.publicchats.threaddetails.fubssubscribesettingsrow.FubsSubscribeSettingsRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC33604FsM.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        FbUserSession fbUserSession = this.A03;
                        C33901cz c33901cz = this.A0F;
                        AbstractC93754aD.A1N(fbUserSession, c33901cz, 1);
                        MP3 mp3 = (MP3) C1C7.A02(null, fbUserSession, 68620);
                        if (C18N.A1X(mp3.A00, 72343849313380581L) && (c31748Ern = (C31748Ern) c33901cz.A02(null, C31748Ern.class)) != null && c31748Ern.A01 && c31748Ern.A00 != null && C18N.A1X(mp3.A00, 72343849313249508L)) {
                            Context context = this.A01;
                            C24750yX.A0G(context, 1);
                            FubsSubscribeSettingsRow fubsSubscribeSettingsRow = new FubsSubscribeSettingsRow();
                            fubsSubscribeSettingsRow.A00 = context;
                            fubsSubscribeSettingsRow.A01 = fbUserSession;
                            fubsSubscribeSettingsRow.A03 = c33901cz;
                            fubsSubscribeSettingsRow.A02 = C273318u.A00(98361);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0I = fubsSubscribeSettingsRow;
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
                strArr[0] = "fubs_subscribe_row";
            }
            this.A0K = strArr;
        }
        return strArr;
    }

    @Override // p000X.HQT
    public HO0 BBK(String str) {
        String str2;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        String strA0Y = AbstractC44811L6q.A0Y(c1ye);
        try {
            if (!str.equals("fubs_subscribe_row") || !A00()) {
                return null;
            }
            atomicIntegerA15.getAndIncrement();
            c1ye.A04("messaging.publicchats.threaddetails.fubssubscribesettingsrow.FubsSubscribeSettingsRow", strA0Y);
            try {
                try {
                    FubsSubscribeSettingsRow fubsSubscribeSettingsRow = this.A0I;
                    C31748Ern c31748Ern = (C31748Ern) fubsSubscribeSettingsRow.A03.A02(null, C31748Ern.class);
                    C35533Gtw c35533Gtw = null;
                    if (c31748Ern != null && (str2 = c31748Ern.A00) != null) {
                        GS9 gs9A00 = GS9.A00();
                        Context context = fubsSubscribeSettingsRow.A00;
                        GS9.A01(context, gs9A00, 2132034368);
                        GS9 gs9A04 = gs9A00.A04(FND.A05);
                        gs9A04.A00 = 604074157L;
                        gs9A04.A0D = context.getString(2132034367);
                        gs9A04.A01 = new ViewOnClickListenerC48798NbB(str2, fubsSubscribeSettingsRow, 2);
                        gs9A04.A08 = new C49622Nrd(fubsSubscribeSettingsRow, str2);
                        c35533Gtw = new C35533Gtw(gs9A04);
                    }
                    return c35533Gtw;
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
