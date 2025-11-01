package p000X;

import android.os.Build;
import android.os.Bundle;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryViewerLoggerData;
import com.facebook.messaging.montage.p055ui.addyours.participation.fragment.AddYoursParticipationViewerSettingsFragment;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Dn4 */
/* loaded from: classes6.dex */
public final class C29095Dn4 extends C0RQ implements Function0 {
    public final /* synthetic */ AddYoursParticipationViewerSettingsFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29095Dn4(AddYoursParticipationViewerSettingsFragment addYoursParticipationViewerSettingsFragment) {
        super(0);
        this.this$0 = addYoursParticipationViewerSettingsFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        int i = Build.VERSION.SDK_INT;
        Bundle bundle = this.this$0.mArguments;
        if (i >= 33) {
            if (bundle != null) {
                return bundle.getParcelable("REQUEST_LOGGER_DATA", MessengerStoryViewerLoggerData.class);
            }
        } else if (bundle != null) {
            return bundle.getParcelable("REQUEST_LOGGER_DATA");
        }
        return null;
    }
}
