package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messenger.neue.MainActivity;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.rsys.metaaivoicestate.gen.ClientInstruction;

/* loaded from: classes6.dex */
public final class D45 {
    public static final D45 A00 = new D45();

    public final void A00(FbUserSession fbUserSession, MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession, ClientInstruction clientInstruction) {
        C24750yX.A0H(fbUserSession, 1, metaAiRsysSdkRealTimeSession);
        int i = clientInstruction.instructionType;
        if (i == 0) {
            C18960nH.A0E("MessengerMetaAiVoiceClientInstructionUtil", "Unknown instruction");
            return;
        }
        if (i == 1) {
            String str = clientInstruction.turnId;
            String str2 = clientInstruction.requestId;
            C166767qn c166767qn = (C166767qn) C1C7.A02(null, fbUserSession, 68006);
            if (c166767qn.A03(EnumC170477xf.A03)) {
                AbstractC42681u7.A02(null, null, new C43321KdO(metaAiRsysSdkRealTimeSession, c166767qn, str2, str, null, 5), AbstractC93754aD.A10(), 3);
            } else {
                Context contextA00 = FbInjector.A00();
                Intent intentA0E = C18N.A0E(FbInjector.A00(), MainActivity.class);
                intentA0E.putExtra(AbstractC76793hO.A00(289), true);
                AbstractC10200Or.A09(contextA00, intentA0E);
            }
        }
    }
}
