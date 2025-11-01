package p000X;

import android.os.Build;
import android.os.Bundle;
import com.facebook.messaging.quicksnap.creation.audience.p061ui.fragment.MsgrQuicksnapAudiencePickerFragment;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudienceList;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Dn7 */
/* loaded from: classes6.dex */
public final class C29098Dn7 extends C0RQ implements Function0 {
    public final /* synthetic */ MsgrQuicksnapAudiencePickerFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29098Dn7(MsgrQuicksnapAudiencePickerFragment msgrQuicksnapAudiencePickerFragment) {
        super(0);
        this.this$0 = msgrQuicksnapAudiencePickerFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        int i = Build.VERSION.SDK_INT;
        Bundle bundle = this.this$0.mArguments;
        if (i >= 33) {
            if (bundle != null) {
                return bundle.getParcelable("selected_audience_key", MsgrQuicksnapAudienceList.class);
            }
        } else if (bundle != null) {
            return bundle.getParcelable("selected_audience_key");
        }
        return null;
    }
}
