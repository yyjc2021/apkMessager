package p000X;

import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Dn9, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29100Dn9 extends C0RQ implements Function0 {
    public final /* synthetic */ boolean $isScreenSharingStarted;
    public final /* synthetic */ C23332B4b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29100Dn9(C23332B4b c23332B4b, boolean z) {
        super(0);
        this.$isScreenSharingStarted = z;
        this.this$0 = c23332B4b;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        if (this.$isScreenSharingStarted) {
            C41889JrA.A0C.A01();
        } else {
            FragmentActivity activity = this.this$0.getActivity();
            Window window = activity != null ? activity.getWindow() : null;
            MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSessionA0i = AbstractC22360AkL.A0i(this.this$0);
            String str = metaAiRsysSdkRealTimeSessionA0i != null ? metaAiRsysSdkRealTimeSessionA0i.A09 : null;
            if (window != null && str != null) {
                C41889JrA.A00(window, (AnonymousClass469) C272118f.A01(16406), C41889JrA.A0C, str, AbstractC42831uN.A02(AbstractC42501to.A00));
            }
        }
        return C0Es.A00;
    }
}
