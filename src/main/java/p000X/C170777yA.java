package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableMultimap;
import kotlin.jvm.functions.Function1;

/* renamed from: X.7yA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C170777yA extends C1H4 {
    public final FbUserSession A00;
    public final InterfaceC22058Aeu A01;
    public final InterfaceC22221Ahy A02;
    public final InterfaceC22208Ahj A03;
    public final InterfaceC22060Aew A04;
    public final InterfaceC22184AhD A05;
    public final ImmutableMultimap A06;
    public final String A07;
    public final String A08;
    public final Function1 A09;
    public final boolean A0A;
    public final C29X A0B;

    public C170777yA(FbUserSession fbUserSession, C29X c29x, InterfaceC22058Aeu interfaceC22058Aeu, InterfaceC22221Ahy interfaceC22221Ahy, InterfaceC22208Ahj interfaceC22208Ahj, InterfaceC22060Aew interfaceC22060Aew, InterfaceC22184AhD interfaceC22184AhD, ImmutableMultimap immutableMultimap, String str, String str2, Function1 function1, boolean z) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(str, 5);
        C24750yX.A0G(interfaceC22221Ahy, 6);
        C24750yX.A0G(interfaceC22208Ahj, 7);
        C24750yX.A0G(interfaceC22184AhD, 8);
        C24750yX.A0G(interfaceC22060Aew, 9);
        C24750yX.A0G(interfaceC22058Aeu, 10);
        this.A00 = fbUserSession;
        this.A0B = c29x;
        this.A06 = immutableMultimap;
        this.A0A = z;
        this.A07 = str;
        this.A02 = interfaceC22221Ahy;
        this.A03 = interfaceC22208Ahj;
        this.A05 = interfaceC22184AhD;
        this.A04 = interfaceC22060Aew;
        this.A01 = interfaceC22058Aeu;
        this.A09 = function1;
        this.A08 = str2;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        ImmutableMultimap immutableMultimap = this.A06;
        if (immutableMultimap.isEmpty()) {
            return null;
        }
        InterfaceC22208Ahj interfaceC22208Ahj = this.A03;
        boolean z = this.A0A;
        Drawable drawable = (Drawable) C2J4.A00(c479229a, new C186698qT(13, c479229a, this), new Object[]{interfaceC22208Ahj, Boolean.valueOf(z)});
        String str = (String) C2J4.A00(c479229a, new C186698qT(12, c479229a, this), new Object[]{immutableMultimap});
        Object objA00 = C2J4.A00(c479229a, new C186578qG(this, 45), new Object[]{immutableMultimap});
        int i = immutableMultimap.A00;
        String strValueOf = i > 1 ? String.valueOf(i) : null;
        FbUserSession fbUserSession = this.A00;
        Context context = c479229a.A06.A0C;
        C24750yX.A0C(context);
        int iB8p = interfaceC22208Ahj.B8p(context, fbUserSession, C0RG.A00, z);
        C29Y c29y = C29X.A02;
        return new C170747y7(drawable, new C29X(null, new C61692qy(C0RG.A1G, new C186678qR(3, c479229a, this), 2)).A00(this.A0B), null, str, strValueOf, new C186738qX(14, objA00, this, c479229a), iB8p);
    }
}
