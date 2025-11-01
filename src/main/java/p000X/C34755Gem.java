package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.plugins.core.threadsettings.creatorinforow.ThreadSettingsAiBotCreatorInfoRow;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gem, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34755Gem implements HQT {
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
    public ThreadSettingsAiBotCreatorInfoRow A0I;
    public Object A0J;
    public String[] A0K;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0045 A[Catch: Exception -> 0x008e, all -> 0x0094, TryCatch #0 {Exception -> 0x008e, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:17:0x0048, B:19:0x004c, B:21:0x0050, B:23:0x005f, B:24:0x008b, B:16:0x0045, B:10:0x0021), top: B:36:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        Object obj;
        Boolean boolBZU;
        if (this.A0J == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.aibot.core.threadsettings.creatorinforow.ThreadSettingsAiBotCreatorInfoRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        Capabilities capabilities = this.A0E;
                        C33901cz c33901cz = this.A0F;
                        FbUserSession fbUserSession = this.A03;
                        AbstractC93764aE.A0j(1, capabilities, c33901cz, fbUserSession);
                        C5TO c5to = (C5TO) c33901cz.A01(C5TO.class);
                        if (!capabilities.A00(239) || c5to == null || ((c5to.A02 == null && c5to.A03 == null) || !C18N.A1X(C1CO.A03(), 72340211476271584L))) {
                            obj = C1Y5.A03;
                        } else {
                            ThreadKey threadKey = this.A05;
                            C0X0 c0x0 = this.A02;
                            AbstractC165637oT.A11(1, context, threadKey, c0x0);
                            ThreadSettingsAiBotCreatorInfoRow threadSettingsAiBotCreatorInfoRow = new ThreadSettingsAiBotCreatorInfoRow();
                            threadSettingsAiBotCreatorInfoRow.A00 = context;
                            threadSettingsAiBotCreatorInfoRow.A05 = threadKey;
                            threadSettingsAiBotCreatorInfoRow.A06 = c33901cz;
                            threadSettingsAiBotCreatorInfoRow.A01 = c0x0;
                            threadSettingsAiBotCreatorInfoRow.A02 = fbUserSession;
                            threadSettingsAiBotCreatorInfoRow.A04 = AbstractC165607oQ.A0M();
                            threadSettingsAiBotCreatorInfoRow.A03 = C273318u.A00(82349);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0I = threadSettingsAiBotCreatorInfoRow;
                            obj = C1Y5.A02;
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
                strArr[0] = "ai_bot_creator_info_row";
            }
            this.A0K = strArr;
        }
        return strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0049 A[Catch: Exception -> 0x00a0, all -> 0x00a2, TRY_ENTER, TryCatch #0 {Exception -> 0x00a0, blocks: (B:8:0x0024, B:10:0x003f, B:12:0x0043, B:15:0x004b, B:17:0x0051, B:19:0x0055, B:22:0x006a, B:25:0x0074, B:14:0x0049), top: B:40:0x0024, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0071  */
    @Override // p000X.HQT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HO0 BBK(String str) {
        Uri uriA04;
        String str2;
        int i;
        String str3;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        c1ye.A05("messaging.threadsettings.row.RowInterfaceSpec", "getRow");
        try {
            if (!str.equals("ai_bot_creator_info_row") || !A00()) {
                return null;
            }
            atomicIntegerA15.getAndIncrement();
            c1ye.A04("messaging.aibot.core.threadsettings.creatorinforow.ThreadSettingsAiBotCreatorInfoRow", "getRow");
            try {
                try {
                    ThreadSettingsAiBotCreatorInfoRow threadSettingsAiBotCreatorInfoRow = this.A0I;
                    Drawable drawableA0A = AbstractC165617oR.A0D(threadSettingsAiBotCreatorInfoRow.A04).A0A(EnumC34131dQ.A5w, 0);
                    C5TO c5to = (C5TO) threadSettingsAiBotCreatorInfoRow.A06.A02(null, C5TO.class);
                    if (c5to == null || (str3 = c5to.A06) == null) {
                        uriA04 = Uri.EMPTY;
                    } else {
                        try {
                            uriA04 = C0C4.A04(str3);
                            if (uriA04 == null) {
                            }
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                    }
                    GS9 gs9A00 = GS9.A00();
                    if (c5to == null || (str2 = c5to.A05) == null) {
                        str2 = null;
                    }
                    gs9A00.A05(String.valueOf(str2));
                    gs9A00.A02 = FND.A07;
                    gs9A00.A00 = -1311036110L;
                    if (c5to != null) {
                        i = c5to.A02 == null ? 2132034294 : 2132034292;
                    }
                    gs9A00.A0D = C18N.A0t(threadSettingsAiBotCreatorInfoRow.A00, i);
                    C2N6.A07(drawableA0A, "placeholderDrawable");
                    gs9A00.A07 = new GCN(drawableA0A, uriA04);
                    gs9A00.A05 = new GL2(drawableA0A, uriA04, null, null, AnonymousClass001.A0K());
                    return C35533Gtw.A02(gs9A00, c5to, threadSettingsAiBotCreatorInfoRow, 4);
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
