package p000X;

import com.facebook.browser.lite.BrowserLiteActivity;
import com.facebook.smartcapture.view.BaseSelfieCaptureActivity;
import com.facebook.smartcapture.view.IdCaptureBaseActivity;

/* renamed from: X.OsP */
/* loaded from: classes10.dex */
public final class C51393OsP extends C0RY {

    /* renamed from: $t */
    public final int f3100$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C51393OsP(AbstractC52687Prf abstractC52687Prf) {
        super(false);
        this.f3100$t = 0;
        this.A00 = abstractC52687Prf;
    }

    @Override // p000X.C0RY
    public void A02() {
        switch (this.f3100$t) {
            case 0:
                C54076Qnv c54076Qnv = ((AbstractC52687Prf) this.A00).A04;
                if (c54076Qnv.A0G.isEmpty()) {
                    return;
                }
                AbstractC53780Qb1 abstractC53780Qb1A0A = c54076Qnv.A0A();
                C24750yX.A0F(abstractC53780Qb1A0A);
                if (c54076Qnv.A0E(abstractC53780Qb1A0A.A03.A00, true, false)) {
                    C54076Qnv.A07(c54076Qnv);
                    return;
                }
                return;
            case 1:
                A04(false);
                ((BrowserLiteActivity) this.A00).onBackPressed();
                break;
            case 2:
                A04(false);
                ((BaseSelfieCaptureActivity) this.A00).onBackPressed();
                break;
            default:
                A04(false);
                ((IdCaptureBaseActivity) this.A00).onBackPressed();
                break;
        }
        A04(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C51393OsP(Object obj, int i) {
        super(true);
        this.f3100$t = i;
        this.A00 = obj;
    }
}
