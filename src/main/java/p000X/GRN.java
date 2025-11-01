package p000X;

import android.net.Uri;
import com.facebook.xapp.messaging.tee.data.AiClientAction;
import java.util.List;

/* loaded from: classes7.dex */
public final class GRN {
    public static final C5I4 A02 = C5IA.A00(HL4.A00, C5I4.A03);
    public final C273418w A00 = C18N.A0L();
    public final C48M A01 = new C42911uX();

    public static final C28051Cd A00(String str) {
        C28051Cd c28051Cd = C1DM.A08;
        C24750yX.A0G(str, 0);
        C4JC c4jcA06 = C1DM.A46.A06(Uri.encode(str)).A06("meta_ai_client_actions_shown");
        C24750yX.A0C(c4jcA06);
        return C18O.A0K(c4jcA06, "meta_ai_client_actions_shown");
    }

    public static final List A01(String str) {
        return str.length() == 0 ? C17700kr.A00 : (List) A02.A00(str, new C2WP(AiClientAction.Companion.serializer()));
    }
}
