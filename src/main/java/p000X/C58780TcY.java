package p000X;

import com.facebook.privacy.e2ee.genericimpl.backup.common.BackupException;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.TcY, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58780TcY implements U9L {
    public final /* synthetic */ THN A00;
    public final /* synthetic */ TDC A01;
    public final /* synthetic */ C22I A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public C58780TcY(THN thn, TDC tdc, C22I c22i, String str, String str2) {
        this.A00 = thn;
        this.A03 = str;
        this.A01 = tdc;
        this.A04 = str2;
        this.A02 = c22i;
    }

    @Override // p000X.U9L
    public void C4X(BackupException backupException, Integer num, Integer num2) {
        EnumC56750SUk enumC56750SUkA00 = TDC.A00(backupException);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Restore module fetch failure (error: ");
        sbA0k.append(enumC56750SUkA00.loggingName);
        sbA0k.append(", attempts remaining: ");
        Object obj = StrictModeDI.empty;
        Object obj2 = num;
        if (num == null) {
            obj2 = StrictModeDI.empty;
        }
        sbA0k.append(obj2);
        sbA0k.append(", backoff time (s): ");
        if (num2 != null) {
            obj = num2;
        }
        C18960nH.A0H("VestaLoginClient", AnonymousClass001.A0b(obj, sbA0k), backupException);
        THN thn = this.A00;
        String str = enumC56750SUkA00.loggingName;
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = thn.A02;
        int i = thn.A00;
        int i2 = thn.A01;
        lightweightQuickPerformanceLogger.markerPoint(i, i2, "fetch_recovery_code_error");
        lightweightQuickPerformanceLogger.markerAnnotate(i, i2, "failure_type", "fetch_recovery_code_error");
        lightweightQuickPerformanceLogger.markerAnnotate(i, i2, "fetch_rc_error", str);
        this.A02.A05(new TFr(enumC56750SUkA00, C18N.A0g(), num2, num));
    }

    @Override // p000X.U9L
    public void onSuccess(String str) {
        THN thn = this.A00;
        thn.A02.markerPoint(thn.A00, thn.A01, "fetch_recovery_code_success");
        C27086Cod c27086Cod = new C27086Cod();
        String str2 = this.A03;
        this.A01.A01.A0E(CLS.A08, str, str2, null, this.A04).A04(new C27986DHi(this.A02, thn, c27086Cod, str2, 0));
    }
}
