package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.L7i, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC44826L7i implements C4GU {
    public final FbUserSession A00;

    public AbstractC44826L7i(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
    }

    public abstract void A00(EnumC96134em enumC96134em, int i);

    @Override // p000X.C4GU
    public void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        C24750yX.A0I(fbSharedPreferences, c28051Cd);
        EnumC96134em[] enumC96134emArrValues = EnumC96134em.values();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (EnumC96134em enumC96134em : enumC96134emArrValues) {
            AbstractC44814L6t.A1Q(enumC96134em.A00(), c28051Cd, enumC96134em, arrayListA0t);
        }
        Iterator it = AbstractC12100Xa.A0m(arrayListA0t).iterator();
        while (it.hasNext()) {
            AbstractC70243Kc.A00(new RunnableC50155OEp((EnumC96134em) it.next(), this, fbSharedPreferences, c28051Cd));
        }
    }
}
