package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.9oW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C205229oW {
    public final A1G A00;

    public C205229oW(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, C205599pA c205599pA, InterfaceC161457h9 interfaceC161457h9, EBB ebb, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        A1G a1g = new A1G();
        a1g.A02 = C1Y9.A02;
        a1g.A09 = C1YE.A01;
        a1g.A01 = fbUserSession;
        a1g.A00 = context;
        a1g.A08 = ebb;
        a1g.A06 = c205599pA;
        a1g.A03 = abstractC90674Kz;
        a1g.A07 = interfaceC161457h9;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = a1g;
    }
}
