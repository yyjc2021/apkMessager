package p000X;

import androidx.activity.ComponentActivity;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.bloks.messenger.activity.MSGBloksActivity;
import com.facebook.messaging.msys.thread.fragment.MsysThreadViewActivity;
import com.facebook.messaging.threadview.surfaceoptions.model.ThreadViewSurfaceOptions;

/* renamed from: X.Gfh */
/* loaded from: classes7.dex */
public final class C34810Gfh implements InterfaceC78143k6 {

    /* renamed from: $t */
    public final int f1829$t;
    public final Object A00;

    public C34810Gfh(Object obj, int i) {
        this.f1829$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC78143k6
    public final boolean CHg() {
        ComponentActivity componentActivity;
        switch (this.f1829$t) {
            case 0:
                ((MSGBloksActivity) this.A00).finish();
                return true;
            case 1:
            default:
                componentActivity = (FbFragmentActivity) this.A00;
                break;
            case 2:
                F02 f02 = (F02) this.A00;
                ThreadViewSurfaceOptions threadViewSurfaceOptions = F02.A0G;
                C33721FuV c33721FuV = f02.A09;
                if (c33721FuV == null) {
                    return true;
                }
                C56319S0n.A0Z(c33721FuV.A00);
                return true;
            case 3:
                MsysThreadViewActivity msysThreadViewActivity = (MsysThreadViewActivity) this.A00;
                ((C19p) C273418w.A0D(msysThreadViewActivity.fbUserSessionManager$delegate)).A03(msysThreadViewActivity);
                msysThreadViewActivity.getIntent();
                componentActivity = msysThreadViewActivity;
                break;
        }
        componentActivity.finish();
        return true;
    }
}
