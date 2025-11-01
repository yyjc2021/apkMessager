package p000X;

import android.database.SQLException;

/* renamed from: X.MWj */
/* loaded from: classes9.dex */
public final class C46920MWj {
    public LA2 A00;
    public L80 A01;

    public final void A00(InterfaceC50857OfT interfaceC50857OfT, Object[] objArr) {
        C24750yX.A0G(interfaceC50857OfT, 0);
        for (Object obj : objArr) {
            try {
                this.A01.A02(interfaceC50857OfT, obj);
            } catch (SQLException e) {
                String message = e.getMessage();
                if (message == null || !(AbstractC18130li.A0V(message, "unique", true) || AbstractC18130li.A0V(message, "2067", false) || AbstractC18130li.A0V(message, "1555", false))) {
                    throw e;
                }
                this.A00.A02(interfaceC50857OfT, obj);
            }
        }
    }
}
