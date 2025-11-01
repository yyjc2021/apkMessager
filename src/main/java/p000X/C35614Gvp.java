package p000X;

import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.ReachabilitySetting;
import java.util.HashMap;

/* renamed from: X.Gvp, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35614Gvp implements HOD {
    public final /* synthetic */ F4C A00;

    public C35614Gvp(F4C f4c) {
        this.A00 = f4c;
    }

    @Override // p000X.HOD
    public final void Bzv(ReachabilitySetting reachabilitySetting, String str) {
        HashMap map;
        F4C f4c = this.A00;
        f4c.A01 = reachabilitySetting;
        if (str == null || (map = f4c.A02) == null) {
            return;
        }
        map.put(str, ECI.A15(reachabilitySetting.A06, reachabilitySetting.A02.A00));
    }
}
