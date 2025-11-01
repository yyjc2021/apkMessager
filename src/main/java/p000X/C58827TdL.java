package p000X;

import com.facebook.privacy.e2ee.backuprestore.IVestaServerRestoreProvider;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.util.UUID;

/* renamed from: X.TdL */
/* loaded from: classes11.dex */
public final class C58827TdL implements C48Y {
    public final /* synthetic */ int A00;
    public final /* synthetic */ THN A01;
    public final /* synthetic */ TUy A02;
    public final /* synthetic */ C22I A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ boolean A06;
    public final /* synthetic */ boolean A07;

    public C58827TdL(THN thn, TUy tUy, C22I c22i, String str, String str2, int i, boolean z, boolean z2) {
        this.A02 = tUy;
        this.A00 = i;
        this.A05 = str;
        this.A04 = str2;
        this.A06 = z;
        this.A07 = z2;
        this.A01 = thn;
        this.A03 = c22i;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b8  */
    @Override // p000X.C48Y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Ct4(Object obj) {
        THN thn;
        String str;
        IVestaServerRestoreProvider iVestaServerRestoreProvider;
        CP8 cp8 = (CP8) obj;
        if (!(cp8 instanceof C93844aN)) {
            boolean z = cp8 instanceof C23227AzL;
            TUy tUy = this.A02;
            C58416TEh c58416TEh = tUy.A01;
            int i = this.A00;
            c58416TEh.A00.markerAnnotate(178991798, i, "vdid_is_present", false);
            C22I c22i = this.A03;
            if (z) {
                TUy.A06(tUy, EnumC56750SUk.A05, c22i, i);
                thn = this.A01;
                str = "VDID_FETCH_FAILED";
            } else {
                TUy.A06(tUy, EnumC56750SUk.A0E, c22i, i);
                thn = this.A01;
                str = "MISSING_VDID_RESULT";
            }
            thn.A04(str);
            return;
        }
        C26211CYs c26211CYs = (C26211CYs) ((C93844aN) cp8).A00;
        String str2 = c26211CYs.A01;
        boolean zA1W = C18O.A1W(c26211CYs.A00, EnumC25951CKx.A02);
        TUy tUy2 = this.A02;
        C58416TEh c58416TEh2 = tUy2.A01;
        int i2 = this.A00;
        c58416TEh2.A00.markerAnnotate(178991798, i2, "vdid_is_present", true);
        TDC tdc = tUy2.A02;
        tdc.A03 = AbstractC165627oS.A1a(tUy2.isLoginHighPriorityEnabled);
        tdc.A04 = AbstractC165627oS.A1a(tUy2.isLoginLongLivedRetryEnabled);
        tdc.A00 = AnonymousClass001.A01(tUy2.hardTimeoutInSecondsForLogin.invoke());
        String str3 = this.A05;
        String str4 = this.A04;
        boolean z2 = this.A06;
        boolean z3 = this.A07;
        THN thn2 = this.A01;
        C24750yX.A0G(str2, 2);
        C22I c22iA00 = C22I.A00();
        if (zA1W) {
            C57102Sdt c57102SdtA00 = AbstractC57441SnL.A00(str3);
            if (c57102SdtA00 == null) {
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = thn2.A02;
                int i3 = thn2.A00;
                int i4 = thn2.A01;
                lightweightQuickPerformanceLogger.markerPoint(i3, i4, "pin_normalization_failed");
                lightweightQuickPerformanceLogger.markerAnnotate(i3, i4, "pin_normalization_error", "PIN normalization failed");
                AbstractC56224RyX.A1D(lightweightQuickPerformanceLogger, "PIN normalization failed", i3, i4);
                EnumC56750SUk enumC56750SUk = EnumC56750SUk.A0J;
                thn2.A04(enumC56750SUk.loggingName);
                c22iA00.A05(new TFr(enumC56750SUk, false, null, null));
            } else {
                thn2.A02.markerPoint(thn2.A00, thn2.A01, "pin_normalization_success");
                str3 = c57102SdtA00.A00;
                C58564TSs c58564TSs = tdc.A02;
                iVestaServerRestoreProvider = c58564TSs.A00;
                if (iVestaServerRestoreProvider instanceof C59135Tiw) {
                }
                UUID uuidA00 = AbstractC066106z.A00();
                C24750yX.A0C(uuidA00);
                String strA03 = C24750yX.A03(uuidA00);
                c58564TSs.A04(thn2, new C58780TcY(thn2, tdc, c22iA00, str4, strA03), str3, str2, strA03, z2, z3);
            }
        } else {
            C58564TSs c58564TSs2 = tdc.A02;
            iVestaServerRestoreProvider = c58564TSs2.A00;
            if (iVestaServerRestoreProvider instanceof C59135Tiw) {
                C59135Tiw c59135Tiw = (C59135Tiw) iVestaServerRestoreProvider;
                c59135Tiw.A04 = tdc.A03;
                c59135Tiw.A05 = tdc.A04;
                c59135Tiw.A00 = tdc.A00;
            }
            UUID uuidA002 = AbstractC066106z.A00();
            C24750yX.A0C(uuidA002);
            String strA032 = C24750yX.A03(uuidA002);
            c58564TSs2.A04(thn2, new C58780TcY(thn2, tdc, c22iA00, str4, strA032), str3, str2, strA032, z2, z3);
        }
        c22iA00.A04(new C58824TdI(i2, 0, thn2, tUy2, this.A03));
    }
}
