package p000X;

import android.app.Activity;
import com.facebook.base.activity.FbFragmentActivity;

/* renamed from: X.Nze, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49801Nze implements InterfaceC44534KyG {
    public final /* synthetic */ C51q A00;
    public final /* synthetic */ String[] A01;
    public final /* synthetic */ String[] A02;
    public final /* synthetic */ String[] A03;

    public C49801Nze(C51q c51q, String[] strArr, String[] strArr2, String[] strArr3) {
        this.A00 = c51q;
        this.A02 = strArr;
        this.A01 = strArr2;
        this.A03 = strArr3;
    }

    @Override // p000X.InterfaceC44534KyG
    public void CGw() {
        C51q c51q = this.A00;
        String[] strArr = this.A02;
        C51q.A00(c51q, "SECONDARY", strArr);
        c51q.A02.onPermissionsNotGranted(this.A03, strArr);
    }

    @Override // p000X.InterfaceC44534KyG
    public void CLJ() {
        C51q c51q = this.A00;
        String[] strArr = this.A02;
        C51q.A00(c51q, "PRIMARY", strArr);
        String[] strArr2 = this.A01;
        String[] strArr3 = this.A03;
        if (c51q.A01.A09) {
            Activity activity = c51q.A00;
            if (activity instanceof FbFragmentActivity) {
                ((L77) c51q.A07.get()).A04(activity);
                ((FbFragmentActivity) activity).A5G(new LWK(4, strArr2, strArr3, strArr, c51q));
                return;
            }
        }
        ((L77) c51q.A07.get()).A02();
        c51q.A02.onPermissionsCheckCanceled();
    }

    @Override // p000X.InterfaceC44534KyG
    public void onCancel() {
        C51q c51q = this.A00;
        String[] strArr = this.A02;
        C51q.A00(c51q, "CANCEL", strArr);
        c51q.A02.onPermissionsNotGranted(this.A03, strArr);
    }
}
