package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.plugins.communitynavigation.threadsettingsrow.CommunityNavigationThreadSettingsRow;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gen, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34756Gen implements HQT {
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
    public CommunityNavigationThreadSettingsRow A0I;
    public Object A0J;
    public String[] A0K;

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b2 A[Catch: Exception -> 0x00be, all -> 0x00c4, TRY_ENTER, TryCatch #1 {Exception -> 0x00be, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:23:0x0051, B:25:0x005d, B:27:0x0063, B:29:0x006b, B:31:0x006f, B:33:0x0073, B:36:0x007f, B:38:0x0087, B:42:0x00b4, B:47:0x00bd, B:41:0x00b2, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030, B:21:0x0049, B:18:0x0036, B:20:0x0046, B:46:0x00ba), top: B:61:0x0012, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        String str;
        Boolean boolBZU;
        if (this.A0J == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.communitymessaging.communitynavigation.threadsettingsrow.CommunityNavigationThreadSettingsRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.communitynavigation.CommunitymessagingCommunitynavigationKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = FRA.A00;
                        if (i2 != i || (bool = FRA.A01) == null) {
                            if (FRA.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.communitymessaging.communitynavigation.CommunitymessagingCommunitynavigationKillSwitch");
                                try {
                                    try {
                                        FRA.A01 = true;
                                        FRA.A00 = i;
                                        c1ye.A01();
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    c1ye.A01();
                                    throw th;
                                }
                            }
                            zBooleanValue = FRA.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        ThreadSummary threadSummary = this.A06;
                        C33901cz c33901cz = this.A0F;
                        C24750yX.A0G(c33901cz, 1);
                        if (threadSummary == null || !ECF.A1b(threadSummary) || c33901cz.A01(Community.class) == null || threadSummary.A0g == null || (str = threadSummary.A1j) == null || !(!AbstractC18130li.A0Q(str))) {
                            obj = C1Y5.A03;
                            this.A0J = obj;
                        } else {
                            try {
                                if (((C41121qz) C272118f.A01(83029)).A00()) {
                                    Context context = this.A01;
                                    MigColorScheme migColorScheme = this.A0C;
                                    FbUserSession fbUserSession = this.A03;
                                    AbstractC22361AkM.A0y(1, context, migColorScheme, fbUserSession);
                                    CommunityNavigationThreadSettingsRow communityNavigationThreadSettingsRow = new CommunityNavigationThreadSettingsRow();
                                    communityNavigationThreadSettingsRow.A00 = context;
                                    communityNavigationThreadSettingsRow.A05 = c33901cz;
                                    communityNavigationThreadSettingsRow.A04 = migColorScheme;
                                    communityNavigationThreadSettingsRow.A01 = fbUserSession;
                                    communityNavigationThreadSettingsRow.A03 = threadSummary;
                                    communityNavigationThreadSettingsRow.A02 = C273518x.A00(99993);
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    this.A0I = communityNavigationThreadSettingsRow;
                                    obj = C1Y5.A02;
                                }
                                this.A0J = obj;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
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
                strArr[0] = "community_navigation_row";
            }
            this.A0K = strArr;
        }
        return strArr;
    }

    @Override // p000X.HQT
    public HO0 BBK(String str) {
        HO0 ho0A01;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        c1ye.A05("messaging.threadsettings.row.RowInterfaceSpec", "getRow");
        try {
            if (!str.equals("community_navigation_row") || !A00()) {
                return null;
            }
            atomicIntegerA15.getAndIncrement();
            c1ye.A04("messaging.communitymessaging.communitynavigation.threadsettingsrow.CommunityNavigationThreadSettingsRow", "getRow");
            try {
                try {
                    CommunityNavigationThreadSettingsRow communityNavigationThreadSettingsRow = this.A0I;
                    Community community = (Community) communityNavigationThreadSettingsRow.A05.A02(null, Community.class);
                    if (community != null) {
                        DAl dAl = new DAl();
                        dAl.A07 = communityNavigationThreadSettingsRow.A04;
                        dAl.A00 = CommunityNavigationThreadSettingsRow.A06;
                        String str2 = community.A0X;
                        C24750yX.A0C(str2);
                        String string = communityNavigationThreadSettingsRow.A00.getString(2132020450);
                        MigColorScheme migColorScheme = communityNavigationThreadSettingsRow.A04;
                        try {
                            Uri uriA04 = C0C4.A04(str2);
                            if (uriA04 != null) {
                                dAl.A03 = AbstractC157497a8.A01(uriA04, AbstractC53282Ze.A04, EnumC53302Zg.ROUND_RECT, migColorScheme, string, 0);
                                Context context = communityNavigationThreadSettingsRow.A00;
                                dAl.A08(context.getString(2132020452));
                                Resources resources = context.getResources();
                                int i = community.A04;
                                dAl.A07(resources.getQuantityString(R.plurals._name_removed__res_0x7f120025, i, community.A0W, Integer.valueOf(i)));
                                dAl.A06 = CJ8.REGULAR;
                                dAl.A06(new C57A(null, Gv5.A03(communityNavigationThreadSettingsRow, 20), null, null, null, "android.widget.Button", 1, false, false));
                                InterfaceC163557ke interfaceC163557keA05 = dAl.A05();
                                C2N6.A07(interfaceC163557keA05, "listItem");
                                ho0A01 = new C35532Gtv(interfaceC163557keA05, FND.A0k);
                            }
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                        throw AnonymousClass001.A0O();
                    }
                    GS9 gs9A00 = GS9.A00();
                    gs9A00.A05(communityNavigationThreadSettingsRow.A00.getString(2132020451, communityNavigationThreadSettingsRow.A03.A1j));
                    gs9A00.A02 = FND.A0k;
                    gs9A00.A00 = CommunityNavigationThreadSettingsRow.A06;
                    GS9.A02(EnumC34141dR.A10, null, gs9A00);
                    G3U g3u = new G3U();
                    g3u.A02 = EnumC34131dQ.A28;
                    gs9A00.A05 = new GL2(g3u);
                    ho0A01 = C35533Gtw.A01(gs9A00, communityNavigationThreadSettingsRow, 27);
                    return ho0A01;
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
