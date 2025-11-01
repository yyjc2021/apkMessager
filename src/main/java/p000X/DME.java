package p000X;

import com.facebook.messaging.model.messages.Message;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class DME implements E9O {
    public final /* synthetic */ DHY A00;

    public DME(DHY dhy) {
        this.A00 = dhy;
    }

    @Override // p000X.E9O
    public void CSy(String str, String str2, String str3, boolean z) {
        C24750yX.A0G(str, 0);
        DHY dhy = this.A00;
        C8VR c8vr = dhy.A0N;
        Message message = dhy.A0H;
        CJ3 cj3 = dhy.A0I;
        CJ3 cj32 = CJ3.A03;
        String str4 = z ? cj3 == cj32 ? "overreact_search" : "custom_react_search" : cj3 == cj32 ? "reaction_tray_overreact" : "custom_react_tray";
        String strA01 = DHY.A01(dhy);
        Integer num = dhy.A0V;
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("previous_skin_tone", str2);
        mapA0w.put("skin_tone", str3);
        c8vr.A00(message, null, num, str4, "select_skin_tone_picker", null, str, strA01, mapA0w);
    }

    @Override // p000X.E9O
    public void CUV(String str, boolean z) {
        C24750yX.A0G(str, 0);
        DHY dhy = this.A00;
        C8VR c8vr = dhy.A0N;
        Message message = dhy.A0H;
        CJ3 cj3 = dhy.A0I;
        CJ3 cj32 = CJ3.A03;
        c8vr.A00(message, null, dhy.A0V, z ? cj3 == cj32 ? "overreact_search" : "custom_react_search" : cj3 == cj32 ? "reaction_tray_overreact" : "custom_react_tray", "enter_skin_tone_picker", null, str, DHY.A01(dhy), null);
    }
}
