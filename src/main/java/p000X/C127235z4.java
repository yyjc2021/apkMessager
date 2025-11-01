package p000X;

import android.content.Context;
import android.graphics.Typeface;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.widget.text.BetterTextView;

/* renamed from: X.5z4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C127235z4 extends C4DG {
    public final float A00;
    public final Typeface A01;
    public final MigColorScheme A02;
    public final CharSequence A03;
    public final Integer A04;
    public final int A05;
    public final int A06;

    public C127235z4(Typeface typeface, MigColorScheme migColorScheme, CharSequence charSequence, Integer num, float f, int i, int i2) {
        C24750yX.A0G(migColorScheme, 4);
        this.A03 = charSequence;
        this.A00 = f;
        this.A01 = typeface;
        this.A02 = migColorScheme;
        this.A04 = num;
        this.A06 = i;
        this.A05 = i2;
    }

    @Override // p000X.C4DG
    public C2G1 A0A(C49352Fl c49352Fl) {
        C24750yX.A0G(c49352Fl, 0);
        final int iMin = Math.min(this.A06, ((Number) C2J4.A00(c49352Fl, new C186688qS(49, c49352Fl, this), new Object[]{this.A03, Float.valueOf(this.A00)})).intValue());
        final int i = this.A05;
        return new C2G1(null, new C4FA(iMin, i) { // from class: X.5z5
            public final int A00;
            public final int A01;

            {
                this.A01 = iMin;
                this.A00 = i;
            }

            @Override // p000X.C4FA
            /* renamed from: BX5 */
            public boolean isEquivalentTo(C4FA c4fa) {
                C24750yX.A0G(c4fa, 1);
                return C2HV.A03(this, c4fa);
            }

            @Override // p000X.C4FA
            public C2HS Bdb(C2HH c2hh, long j) {
                return new C2HS(Math.min(C49502Gb.A01(j), this.A01), this.A00, null);
            }

            @Override // p000X.C4BZ
            public /* bridge */ /* synthetic */ boolean isEquivalentTo(Object obj) {
                C24750yX.A0G(obj, 1);
                return C2HV.A03(this, obj);
            }
        }, new C49402Fq(new C2TK(C49382Fo.A00, new InterfaceC90334Jk() { // from class: X.5z6
            @Override // p000X.InterfaceC90334Jk
            public /* bridge */ /* synthetic */ Object A8C(Context context) {
                C24750yX.A0G(context, 0);
                return new BetterTextView(context);
            }
        }, 3, false), new C186618qK(this, 47), c49352Fl.A02()));
    }
}
