package p000X;

import com.facebook.messaging.aibot.voice.viewcreator.setting.voicesettingfragment.AiVoiceSettingsBottomSheet;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.orca.R;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.DQq */
/* loaded from: classes6.dex */
public final class C28218DQq implements InterfaceC30127E9n {
    public final /* synthetic */ AiVoiceSettingsBottomSheet A00;

    public C28218DQq(AiVoiceSettingsBottomSheet aiVoiceSettingsBottomSheet) {
        this.A00 = aiVoiceSettingsBottomSheet;
    }

    @Override // p000X.InterfaceC30127E9n
    public void Cfy(int i) {
        Cfz(null, null, null, i, -1L, false);
    }

    @Override // p000X.InterfaceC30127E9n
    public void Cfz(ThreadSummary threadSummary, UserKey userKey, Capabilities capabilities, int i, long j, boolean z) {
        AiVoiceSettingsBottomSheet aiVoiceSettingsBottomSheet = this.A00;
        C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
        aiVoiceSettingsBottomSheet.A02 = true;
        C74 c74 = new C74();
        C0A7 c0a7A0L = AbstractC22358AkJ.A0L(aiVoiceSettingsBottomSheet);
        c0a7A0L.A0O(c74, R.id._name_removed__res_0x7f0b00de);
        c0a7A0L.A0X(null);
        c0a7A0L.A07();
    }
}
