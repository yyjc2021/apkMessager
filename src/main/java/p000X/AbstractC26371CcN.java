package p000X;

import java.net.URLConnection;

/* renamed from: X.CcN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26371CcN {
    public static void A00(C26203CYk c26203CYk, URLConnection uRLConnection, boolean z) {
        uRLConnection.setDoOutput(z);
        C24750yX.A0D(EBE.A00);
        C24750yX.A0G(c26203CYk, 0);
        C53072Yi c53072Yi = c26203CYk.A00;
        C53072Yi c53072Yi2 = C53072Yi.A01;
        String str = c53072Yi.A00;
        if (str != null) {
            uRLConnection.setRequestProperty("Authorization", AbstractC10760Rg.A0Z("Bearer ", str));
        } else {
            AnonymousClass066.A00(str);
            throw C0RU.createAndThrow();
        }
    }
}
