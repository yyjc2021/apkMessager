package p000X;

import android.view.ViewGroup;
import com.facebook.quicksilver.webviewprocess.QuicksilverWebViewActivity;

/* renamed from: X.NmP */
/* loaded from: classes9.dex */
public final class C49339NmP implements InterfaceC75653dP {
    public final /* synthetic */ ViewGroup A00;
    public final /* synthetic */ QuicksilverWebViewActivity A01;

    public C49339NmP(ViewGroup viewGroup, QuicksilverWebViewActivity quicksilverWebViewActivity) {
        this.A00 = viewGroup;
        this.A01 = quicksilverWebViewActivity;
    }

    @Override // p000X.InterfaceC75653dP
    public boolean A97(int i, int i2, int i3, int i4) {
        ViewGroup viewGroup = this.A00;
        QuicksilverWebViewActivity quicksilverWebViewActivity = this.A01;
        viewGroup.setBackgroundColor(AbstractC22353AkE.A03(quicksilverWebViewActivity, EnumC41571rt.A04));
        if (AnonymousClass001.A1P(quicksilverWebViewActivity.A00, 11)) {
            viewGroup.setPadding(i, 0, i3, 0);
            return false;
        }
        viewGroup.setPadding(i, i2, i3, 0);
        return false;
    }
}
