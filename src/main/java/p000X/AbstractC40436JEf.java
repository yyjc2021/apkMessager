package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.JEf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40436JEf {
    public static ITZ A00(Uri uri, FbUserSession fbUserSession, C41681s6 c41681s6, Message message, C203449kp c203449kp, int i, int i2) {
        ITZ itz = new ITZ();
        C38329IHe c38329IHe = new C38329IHe(itz, c41681s6, 0, 0);
        c38329IHe.A03 = new String[]{"audioPlaybackControllerProvider", "audioPlaybackUri", "buttonBackgroundColor", "fbUserSession", "message", "progressIndicatorColor"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(6);
        c38329IHe.A02 = bitSetA1D;
        c38329IHe.A01 = itz;
        c38329IHe.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        itz.A03 = fbUserSession;
        bitSetA1D.set(3);
        itz.A02 = uri;
        bitSetA1D.set(1);
        itz.A05 = c203449kp;
        bitSetA1D.set(0);
        itz.A01 = i;
        bitSetA1D.set(5);
        itz.A00 = i2;
        bitSetA1D.set(2);
        itz.A04 = message;
        bitSetA1D.set(4);
        c38329IHe.A1z(AnonymousClass277.RIGHT, C01882._name_removed__res_0x7f19001b);
        c38329IHe.A0L();
        AbstractC88894Cm.A05(c38329IHe.A02, c38329IHe.A03, 6);
        c38329IHe.A0D();
        return c38329IHe.A01;
    }
}
