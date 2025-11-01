package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import redex.C$StoreFenceHelper;

/* renamed from: X.9oX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C205239oX {
    public final C4ZT A00;

    /* JADX WARN: Multi-variable type inference failed */
    public C205239oX(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, InterfaceC161447h8 interfaceC161447h8, InterfaceC161457h9 interfaceC161457h9, EBB ebb, Capabilities capabilities, String str) {
        AAC aac;
        if (str.equals(AbstractC76793hO.A00(116))) {
            AAC aac2 = new AAC();
            aac2.A03 = C1Y9.A02;
            aac2.A00 = -1;
            aac2.A08 = C1YE.A01;
            aac2.A02 = fbUserSession;
            aac2.A01 = context;
            aac2.A09 = capabilities;
            aac2.A07 = ebb;
            aac2.A05 = interfaceC161447h8;
            aac2.A06 = interfaceC161457h9;
            aac2.A04 = abstractC90674Kz;
            aac = aac2;
        } else {
            if (!str.equals(C18M.A00(679))) {
                throw C18P.A0h(str);
            }
            AAB aab = new AAB();
            aab.A03 = C1Y9.A02;
            aab.A00 = -1;
            aab.A08 = C1YE.A01;
            aab.A02 = fbUserSession;
            aab.A01 = context;
            aab.A09 = capabilities;
            aab.A07 = ebb;
            aab.A05 = interfaceC161447h8;
            aab.A06 = interfaceC161457h9;
            aab.A04 = abstractC90674Kz;
            aac = aab;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = aac;
    }
}
