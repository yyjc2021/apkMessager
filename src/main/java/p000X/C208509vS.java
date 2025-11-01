package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.mediapipeline.dataproviders.framebrightness.interfaces.FrameBrightnessDataProviderConfig;

/* renamed from: X.9vS */
/* loaded from: classes5.dex */
public final class C208509vS {
    public final C273418w A00 = C18N.A0L();

    public final C174978Eu A00(Context context, String str) {
        C8ER c8er = (C8ER) AbstractC272018e.A07(context, 66331);
        C8EV c8ev = (C8EV) AbstractC272018e.A05(68403);
        C174888Ek c174888Ek = new C174888Ek(C8EV.A00(), C8EV.A01(c8ev, 0, false, true), new FrameBrightnessDataProviderConfig(0, 0, 0, 7, null), null, (C8Ea) C273418w.A0D(c8ev.A03), C273418w.A06(c8ev.A02), str, null);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        C8EY c8ey = new C8EY(C273418w.A0B(this.A00).Ac7(C8EW.A01, false) ? C8EX.A04 : C8EX.A03, 0, false);
        C8ES c8es = new C8ES(c8er);
        c8es.A01(c174888Ek, c8ey);
        c8es.A01 = fbUserSessionA08;
        return c8es.A00();
    }
}
