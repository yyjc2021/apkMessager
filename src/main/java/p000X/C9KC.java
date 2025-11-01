package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9KC, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9KC extends C1H4 {
    public MigColorScheme A00;
    public C9HD A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        long j = this.A01.A00;
        C2JG c2jgA00 = C2JB.A00(c479229a, new C29110DnJ(10, j, this, c479229a));
        Object objA00 = C2J4.A00(c479229a, new C55263ReF(2, j, c2jgA00, this, c479229a), C18N.A1a(j));
        MigColorScheme migColorScheme = this.A00;
        Drawable drawable = (Drawable) C188018sx.A01(c479229a, this, new Object[]{migColorScheme}, 49);
        C2HE c2heA05 = C2H9.A05(c479229a.A06, 0);
        c2heA05.A2q((CharSequence) c2jgA00.A00());
        C29Y c29y = C29X.A02;
        AbstractC49322Fi.A00(c2heA05, AbstractC165627oS.A0Y(AbstractC165627oS.A0Y(null, C0RG.A00, new C36872Heh(objA00, 6)), C0RG.A01, new C36872Heh(objA00, 7)));
        c2heA05.A0h(35.0f);
        c2heA05.A0g(26.0f);
        c2heA05.A2L((CharSequence) c2jgA00.A00());
        c2heA05.A2p(migColorScheme);
        c2heA05.A2X();
        c2heA05.A2U();
        c2heA05.A2Q();
        c2heA05.A0r(8.0f);
        c2heA05.A10(8.0f);
        c2heA05.A11(4.0f);
        c2heA05.A1Q(drawable);
        c2heA05.A2g(1);
        return c2heA05.A2N();
    }
}
