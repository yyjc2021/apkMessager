package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.zero.common.zerobalance.ZeroBalanceConfigs;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Set;

/* renamed from: X.QiF */
/* loaded from: classes10.dex */
public final class C53899QiF {
    public InterfaceC60106U8g A00;
    public TMh A01;
    public final C0M4 A03 = C271818c.A00(16518);
    public final Object A04 = AnonymousClass001.A0S();
    public boolean A02 = false;
    public final C0M4 A06 = C271918d.A00(148496);
    public final C0M4 A07 = C271918d.A00(65997);
    public final Set A05 = ECH.A16();

    public static void A00(EnumC57432hl enumC57432hl, C53899QiF c53899QiF, String str) {
        for (RDC rdc : c53899QiF.A05) {
            synchronized (rdc.A02) {
                String strA06 = ((C36881iW) rdc.A01.get()).A06();
                C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) rdc.A00.get(), "external_zero_balance_detection");
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f("step", AbstractC53260Q9m.A00(C0RG.A0N));
                    c62112rgA0A.A7f("external_zero_balance_result", enumC57432hl.logEvent);
                    AbstractC50866Og1.A1F(c62112rgA0A, str, strA06);
                }
                rdc.A03.put(EnumC52153Pdd.EXTERNAL_BALANCE_DETECTION, enumC57432hl);
                AbstractC44812L6r.A1F(FbInjector.A00());
                RDC.A00(rdc, str);
            }
        }
    }

    public static void A01(C53899QiF c53899QiF) {
        synchronized (c53899QiF.A04) {
            c53899QiF.A02 = false;
            c53899QiF.A00 = null;
            c53899QiF.A01 = null;
        }
    }

    public void A02(String str, final String str2) {
        InterfaceC60106U8g interfaceC60106U8g;
        synchronized (this.A04) {
            String strA06 = ((C36881iW) this.A07.get()).A06();
            final FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(FbInjector.A00());
            if (this.A02) {
                C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) this.A03.get(), "external_zero_balance_detection");
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f("step", AbstractC53260Q9m.A00(C0RG.A01));
                    AbstractC50866Og1.A1F(c62112rgA0A, str2, strA06);
                }
                TMh tMh = this.A01;
                if (tMh != null && (interfaceC60106U8g = this.A00) != null) {
                    tMh.A02.remove(interfaceC60106U8g);
                    ListenableFuture listenableFuture = this.A01.A00;
                    if (listenableFuture != null) {
                        listenableFuture.cancel(false);
                    }
                    A01(this);
                }
            }
            C62112rg c62112rgA0A2 = C18O.A0A((InterfaceC12540aG) this.A03.get(), "external_zero_balance_detection");
            if (c62112rgA0A2.isSampled()) {
                c62112rgA0A2.A7f("step", AbstractC53260Q9m.A00(C0RG.A00));
                AbstractC50866Og1.A1F(c62112rgA0A2, str2, strA06);
            }
            ZeroBalanceConfigs zeroBalanceConfigsA00 = ((C57462ho) this.A06.get()).A00();
            if (zeroBalanceConfigsA00 == null) {
                A00(EnumC57432hl.UNKNOWN_BALANCE, this, str2);
            } else {
                String str3 = !str.equals(C18M.A00(579)) ? !str.equals(C18M.A00(2252)) ? "" : zeroBalanceConfigsA00.mZbRedirectExternalUrl : zeroBalanceConfigsA00.mZbTimeoutExternalUrl;
                if (str3.equals("")) {
                    A00(EnumC57432hl.UNKNOWN_BALANCE, this, str2);
                } else {
                    this.A02 = true;
                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                    TMh tMh2 = new TMh(FbInjector.A00(), SU4.PAID_EXTERNAL, str3, (int) mobileConfigUnsafeContext.AxI(36592751999386695L), (int) mobileConfigUnsafeContext.AxI(36592751999452232L));
                    this.A01 = tMh2;
                    InterfaceC60106U8g interfaceC60106U8g2 = new InterfaceC60106U8g() { // from class: X.RDB
                        @Override // p000X.InterfaceC60106U8g
                        public final void Ccq(SU4 su4, int i) {
                            C53899QiF c53899QiF = this;
                            C53899QiF.A00(i == AbstractC57707Sth.A00(C0RG.A00) ? EnumC57432hl.FULL_BALANCE : EnumC57432hl.NO_BALANCE, c53899QiF, str2);
                            C53899QiF.A01(c53899QiF);
                        }
                    };
                    this.A00 = interfaceC60106U8g2;
                    tMh2.A02.add(interfaceC60106U8g2);
                    this.A01.A00();
                }
            }
            A01(this);
        }
    }
}
