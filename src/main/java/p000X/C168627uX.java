package p000X;

import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* renamed from: X.7uX */
/* loaded from: classes5.dex */
public final class C168627uX extends C1H4 {
    public final int A00;
    public final View.OnClickListener A01;
    public final C1GB A02;
    public final C146206sB A03;
    public final C146186s8 A04;
    public final MigColorScheme A05;
    public final CharSequence A06;
    public final String A07;

    public C168627uX(View.OnClickListener onClickListener, C1GB c1gb, C146206sB c146206sB, C146186s8 c146186s8, MigColorScheme migColorScheme, CharSequence charSequence, String str, int i) {
        C24750yX.A0G(migColorScheme, 1);
        this.A05 = migColorScheme;
        this.A02 = c1gb;
        this.A04 = c146186s8;
        this.A03 = c146206sB;
        this.A06 = charSequence;
        this.A01 = onClickListener;
        this.A07 = str;
        this.A00 = i;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Object objA00 = C2J4.A00(c479229a, new C186568qF(this, 19), new Object[]{Integer.valueOf(this.A00)});
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(AbstractC51872Rq.A04, "transition_title_bar");
        c51932RwA00.A03(C2IU.A00);
        c51932RwA00.A01(0.0f);
        c51932RwA00.A02(0.0f);
        C2S1.A00(c479229a, c51932RwA00);
        C28u c28u = C28u.CENTER;
        C29X c29x = C29X.A02;
        CharSequence charSequence = this.A06;
        if (charSequence != null) {
            c29x = new C29X(null, new C61692qy(C0RG.A0N, charSequence, 0));
        }
        C61692qy c61692qy = new C61692qy(C0RG.A1G, new C186608qJ(this, 7), 2);
        if (c29x == c29x) {
            c29x = null;
        }
        C29X c29x2 = new C29X(c29x, c61692qy);
        String str = this.A07;
        if (str != null) {
            c29x2 = new C29X(c29x2, new C61692qy(C0RG.A01, str, 0));
        }
        C29X c29x3 = new C29X(c29x2, new C61692qy(C0RG.A15, objA00, 2));
        Integer num = C0RG.A0C;
        C29X c29x4 = new C29X(c29x3, new C61692qy(num, false, 2));
        C41681s6 c41681s6 = c479229a.A06;
        C29X c29x5 = new C29X(c29x4, new C123305rI(c41681s6, EnumC51922Rv.LOCAL, "transition_title_bar"));
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        c2h4.A00(this.A02);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C29X c29x6 = new C29X(new C29X(new C29X(null, new C61672qw(C0RG.A01, 1.0f, 1)), new C61672qw(num, 1.0f, 1)), new C61682qx(num, 0, Double.doubleToRawLongBits(48.0d)));
        C41681s6 c41681s62 = c2h4.A00;
        C2H4 c2h42 = new C2H4(c41681s62, new ArrayList());
        c2h42.A00(this.A04);
        c2h42.A00(this.A03);
        c2h4.A00(C2H5.A0H(c41681s62, c2h42, c29x6, null, null, null, enumC49622Gn, null, false));
        return C2H5.A0g(c41681s6, c2h4, c29x5, null, null, c28u, null, null, false);
    }
}
