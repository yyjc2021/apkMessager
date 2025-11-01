package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.ads.orderhistory.plugins.threadorderhistory.threadsettingsplacedordersrows.ThreadSettingsPlacedOrderRows;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.nativepagereply.orders.threadsettings.model.BusinessInboxPlacedOrder;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes9.dex */
public final class Nk0 implements HQT {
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
    public Object A0I;
    public String[] A0J;

    /* JADX WARN: Removed duplicated region for block: B:27:0x0078 A[Catch: Exception -> 0x0086, all -> 0x008c, TryCatch #0 {Exception -> 0x0086, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:17:0x003a, B:19:0x004b, B:21:0x004f, B:23:0x0055, B:28:0x007b, B:30:0x0081, B:31:0x0083, B:27:0x0078, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:43:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        boolean zA00;
        Boolean bool;
        Object obj;
        ImmutableList immutableList;
        Boolean boolBZU;
        if (this.A0I == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = AbstractC165597oP.A00(80);
            c1ye.A02("messaging.business.ads.orderhistory.threadorderhistory.threadsettingsplacedordersrows.ThreadSettingsPlacedOrderRows");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC47569MkZ.A00 != i || (bool = AbstractC47569MkZ.A01) == null) ? AbstractC47569MkZ.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A03;
                        C33901cz c33901cz = this.A0F;
                        C24750yX.A0H(fbUserSession, 1, c33901cz);
                        CRQ crq = (CRQ) c33901cz.A01(CRQ.class);
                        if (crq == null || (immutableList = crq.A00) == null || immutableList.isEmpty()) {
                            obj = C1Y5.A03;
                            this.A0I = obj;
                        } else {
                            AbstractC272018e.A05(131734);
                            boolean z = C1CL.A02(fbUserSession).mIsPageContext;
                            C1DO c1do = C1DO.A07;
                            C24750yX.A0D(c1do);
                            if (C18N.A1V(c1do, C1CO.A08(), z ? 36315816798464290L : 36316671496957237L)) {
                                obj = C1Y5.A02;
                            }
                            this.A0I = obj;
                        }
                    }
                } catch (Exception e) {
                    this.A0I = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0I != C1Y5.A03;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    @Override // p000X.HQT
    public String[] B1f() {
        String[] strArr = this.A0J;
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
                strArr[0] = "placed_order_row";
            }
            this.A0J = strArr;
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
        ImmutableList immutableList;
        long j;
        int i;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        c1ye.A05("messaging.threadsettings.row.RowInterfaceSpec", "getRows");
        try {
            if (!str.equals("placed_order_row") || !A00()) {
                return null;
            }
            try {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.business.ads.orderhistory.threadorderhistory.threadsettingsplacedordersrows.ThreadSettingsPlacedOrderRows", "getRows");
                try {
                    Context context = this.A01;
                    FbUserSession fbUserSession = this.A03;
                    C33901cz c33901cz = this.A0F;
                    ThreadKey threadKey = this.A05;
                    MigColorScheme migColorScheme = this.A0C;
                    boolean zA1a = AbstractC22361AkM.A1a(context, fbUserSession, c33901cz);
                    C18O.A1M(threadKey, 3, migColorScheme);
                    ImmutableList immutableListBuild = null;
                    CRQ crq = (CRQ) c33901cz.A02(null, CRQ.class);
                    if (crq != null && (immutableList = crq.A00) != null) {
                        C271918d c271918dA00 = C271918d.A00(82280);
                        C10700Qz c10700Qz = new C10700Qz();
                        if (C1CL.A02(fbUserSession).mIsPageContext) {
                            c10700Qz.element = threadKey.A05;
                            j = threadKey.A02;
                            i = 82403;
                        } else {
                            c10700Qz.element = threadKey.A02;
                            j = threadKey.A05;
                            i = 82404;
                        }
                        C273418w c273418wA00 = C273318u.A00(i);
                        C29110DnJ c29110DnJ = new C29110DnJ(zA1a ? 1 : 0, j, c10700Qz, c273418wA00);
                        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                        int i2 = 0;
                        for (Object obj : AbstractC12100Xa.A0p(immutableList, 3)) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                AbstractC16250gj.A1L();
                                throw C0RU.createAndThrow();
                            }
                            BusinessInboxPlacedOrder businessInboxPlacedOrder = (BusinessInboxPlacedOrder) obj;
                            C29110DnJ c29110DnJ2 = null;
                            if (i2 == 0) {
                                c29110DnJ2 = c29110DnJ;
                            }
                            CuY cuY = (CuY) c271918dA00.get();
                            C24750yX.A0F(businessInboxPlacedOrder);
                            InterfaceC163557ke interfaceC163557keA00 = cuY.A00(context, fbUserSession, businessInboxPlacedOrder, migColorScheme, c29110DnJ2, new C55263ReF(zA1a ? 1 : 0, j, c273418wA00, c10700Qz, businessInboxPlacedOrder), AnonymousClass001.A0Z(ThreadSettingsPlacedOrderRows.class, businessInboxPlacedOrder.A03, AnonymousClass001.A0k()).hashCode());
                            C2N6.A07(interfaceC163557keA00, "listItem");
                            builderA0x.add((Object) new C35532Gtv(interfaceC163557keA00, FND.A1u));
                            i2 = i3;
                        }
                        if (immutableList.size() > 3) {
                            String strA0t = C18N.A0t(context, 2132034472);
                            GS9 gs9A00 = GS9.A00();
                            gs9A00.A05(strA0t);
                            GS9 gs9A04 = gs9A00.A04(FND.A1w);
                            gs9A04.A00 = AnonymousClass001.A0Z(ThreadSettingsPlacedOrderRows.class, strA0t, AnonymousClass001.A0k()).hashCode();
                            builderA0x.add((Object) C35533Gtw.A00(new ViewOnClickListenerC27920DEt(fbUserSession, c273418wA00, immutableList, c10700Qz, j), gs9A04));
                        }
                        immutableListBuild = builderA0x.build();
                    }
                    return immutableListBuild;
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
    public C31788EtO BPD(String str) {
        C18N.A19();
        return ECI.A0g(this.A07);
    }
}
