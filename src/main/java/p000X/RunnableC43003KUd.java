package p000X;

import android.view.View;
import android.widget.TextView;
import com.facebook.orca.R;

/* renamed from: X.KUd */
/* loaded from: classes8.dex */
public final class RunnableC43003KUd implements Runnable {
    public static final String __redex_internal_original_name = "CanvasOverlayXpostSettingButton$1";
    public final /* synthetic */ IZ6 A00;
    public final /* synthetic */ IFA A01;

    public RunnableC43003KUd(IZ6 iz6, IFA ifa) {
        this.A00 = iz6;
        this.A01 = ifa;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0012  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        int i;
        View view = this.A00.A00;
        AnonymousClass066.A00(view);
        IFA ifa = this.A01;
        if (ifa.A02) {
            i = ifa.A01 ? 4 : 0;
        }
        view.setVisibility(i);
        View viewFindViewById = view.findViewById(R.id._name_removed__res_0x7f0b18c4);
        AnonymousClass066.A00(viewFindViewById);
        ((TextView) viewFindViewById).setText(ifa.A04 ? 2132027262 : 2132027261);
    }
}
