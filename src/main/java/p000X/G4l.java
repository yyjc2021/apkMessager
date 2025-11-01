package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class G4l {
    public Context A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C0M4 A03;
    public GS4 A04;
    public G8X A05;

    public static boolean A00(C31686Eqn c31686Eqn, G4l g4l) {
        C31370ElV c31370ElVA0w;
        if (c31686Eqn == null || (c31370ElVA0w = c31686Eqn.A0w()) == null) {
            return false;
        }
        if (!c31370ElVA0w.getBooleanValue(-2024077166) && !c31370ElVA0w.getBooleanValue(-351255718)) {
            return false;
        }
        GLG glg = (GLG) g4l.A03.get();
        if (GLG.A00(glg, false)) {
            return C18N.A1V(C1DO.A0A, AbstractC93744aC.A0L(glg.A00), 36319179758779482L);
        }
        return false;
    }
}
