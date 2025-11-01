package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Czx */
/* loaded from: classes6.dex */
public final class C27688Czx {
    public static C1GB A00(FbUserSession fbUserSession, C1GB c1gb, C41681s6 c41681s6, Message message) {
        if (!C18N.A1X(C1CO.A08(), 36311319967763473L)) {
            return c1gb;
        }
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(c41681s6.A0C, 66203);
        C25359BvL c25359BvL = new C25359BvL();
        C23995BWu c23995BWu = new C23995BWu(c25359BvL, c41681s6, 0, 0);
        c23995BWu.A03 = new String[]{"colorScheme", "component", "fbUserSession", "message"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        c23995BWu.A02 = bitSetA1D;
        c23995BWu.A01 = c25359BvL;
        c23995BWu.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25359BvL.A00 = fbUserSession;
        bitSetA1D.set(2);
        c25359BvL.A01 = c1gb.makeShallowCopy();
        BitSet bitSet = c23995BWu.A02;
        bitSet.set(1);
        C25359BvL c25359BvL2 = c23995BWu.A01;
        c25359BvL2.A02 = message;
        bitSet.set(3);
        c25359BvL2.A03 = migColorScheme;
        bitSet.set(0);
        AbstractC88894Cm.A02(bitSet, c23995BWu.A03);
        c23995BWu.A0D();
        return c23995BWu.A01;
    }
}
