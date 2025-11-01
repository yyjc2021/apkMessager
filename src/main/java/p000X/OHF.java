package p000X;

import com.facebook.account.common.logging.AccountSwitchPerfLogger;
import com.facebook.common.callercontext.CallerContext;
import java.util.concurrent.Callable;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OHF implements Callable {
    public final /* synthetic */ NjO A00;
    public final /* synthetic */ CallerContext A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ boolean A05;

    public OHF(NjO njO, CallerContext callerContext, String str, String str2, String str3, boolean z) {
        this.A00 = njO;
        this.A02 = str;
        this.A03 = str2;
        this.A01 = callerContext;
        this.A04 = str3;
        this.A05 = z;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        String str;
        NjO njO = this.A00;
        AccountSwitchPerfLogger.A01(AbstractC44810L6p.A08(njO.A0O), "ExpireSession_start");
        C1UK c1ukA0W = AbstractC44812L6r.A0W();
        try {
            String str2 = this.A02;
            if (str2 == null || (str = this.A03) == null) {
                C49481Np1 c49481Np1 = njO.A0B;
                String str3 = this.A04;
                boolean z = this.A05;
                C46790MPw c46790MPw = new C46790MPw();
                c46790MPw.A00 = str3;
                c46790MPw.A01 = z;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c1ukA0W.A06(this.A01, c49481Np1, c46790MPw);
            } else {
                InterfaceC93664a3 interfaceC93664a3A0F = AbstractC44810L6p.A0F(njO.A0R);
                C46791MPx c46791MPx = new C46791MPx();
                c46791MPx.A01 = str2;
                c46791MPx.A00 = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c1ukA0W.A06(this.A01, interfaceC93664a3A0F, c46791MPx);
            }
            return AnonymousClass001.A0K();
        } catch (Exception e) {
            C18N.A0I(njO.A0e).softReport("AuthExpireSession failure", e);
            return C18N.A0g();
        }
    }
}
