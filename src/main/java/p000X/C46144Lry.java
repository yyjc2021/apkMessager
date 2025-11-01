package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import java.util.Map;

/* renamed from: X.Lry, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46144Lry extends C1H4 {
    public final NG9 A00;

    public C46144Lry(NG9 ng9) {
        C24750yX.A0G(ng9, 1);
        this.A00 = ng9;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x004b  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        String strBGU;
        C24750yX.A0G(c479229a, 0);
        Class<?> cls = c479229a.getClass();
        Map map = C08O.A03;
        C24750yX.A0G(cls, 1);
        String strA01 = AbstractC069208n.A01(cls);
        if (strA01 != null) {
            AbstractC30205ECy abstractC30205ECy = (AbstractC30205ECy) AbstractC29061Hl.A06(C95914eP.A05().A01, 99083);
            CallerContext.A0B(strA01);
            if (abstractC30205ECy.A01) {
                strBGU = ((MobileConfigUnsafeContext) this.A00.A0D.A00).BGU(C1DO.A0A, 1189809243546650371L);
                C24750yX.A0F(strBGU);
                if (AbstractC18130li.A0Q(strBGU)) {
                    strBGU = null;
                }
            }
        }
        C29Y c29y = C29X.A02;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(10.0d);
        NG9 ng9 = this.A00;
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(null, C0RG.A07, 0, jDoubleToRawLongBits), C0RG.A1G, 0, Double.doubleToRawLongBits(0.0d));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        c2h4A00.A00(new IPO(ng9, strBGU, R.string._name_removed__res_0x7f140046, R.string._name_removed__res_0x7f140045, C01892.fb_ic_folder_lock_outline_24));
        C24750yX.A0G(ng9, 0);
        ng9.A0D.A00.Ac6(AbstractC47622MlR.A02);
        c2h4A00.A00(new IPO(ng9, null, R.string._name_removed__res_0x7f14003f, R.string._name_removed__res_0x7f14003e, C01892.fb_ic_settings_outline_24));
        if (!ng9.A0D.A00.Ac6(AbstractC99644l3.A0I)) {
            C99424kh c99424kh = ng9.A0D;
            C28471Ev c28471Ev = AbstractC99644l3.A0L;
            InterfaceC90164Io interfaceC90164Io = c99424kh.A00;
            C1DO c1do = C1DO.A0A;
            if (!interfaceC90164Io.AcC(c28471Ev, c1do)) {
                boolean zAcC = c99424kh.A00.AcC(AbstractC99644l3.A0M, c1do);
                int i = R.string._name_removed__res_0x7f140042;
                if (zAcC) {
                    i = R.string._name_removed__res_0x7f140041;
                }
                c2h4A00.A00(new IPO(ng9, null, R.string._name_removed__res_0x7f140044, i, C01892.fb_ic_news_feed_outline_24));
            }
        }
        return C2H5.A0F(c41681s6, c2h4A00, c29xA00);
    }
}
