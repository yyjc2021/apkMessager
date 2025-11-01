package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.services.UgcAiBotPickerFetchSectionService;
import com.facebook.messaging.aibot.botpicker.ugcbot.services.UgcAiBotPickerFetchService;
import com.facebook.messaging.aibot.botpicker.ugcbot.services.UgcAiBotSearchService;
import java.util.List;

/* loaded from: classes6.dex */
public final class CWw {
    public FbUserSession A00;
    public UgcAiBotPickerFetchSectionService A01;
    public UgcAiBotPickerFetchService A02;
    public UgcAiBotSearchService A03;

    public final C07290Ad A00(Context context, LifecycleOwner lifecycleOwner) {
        C24750yX.A0G(lifecycleOwner, 1);
        C07400Ar c07400Ar = new C07400Ar(C22389Akp.A06(this, context, null, 37));
        return AbstractC07350Aj.A02(new C23954BSr((List) null, (List) null, 28, true, false), AbstractC22356AkH.A13(lifecycleOwner), c07400Ar, C07320Ag.A01);
    }
}
