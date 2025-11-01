package p000X;

import android.content.Context;
import com.facebook.orca.R;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.2Sz */
/* loaded from: classes2.dex */
public final class C52202Sz extends C4DG {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final C4JF A08;
    public final C4FK A09;
    public final InterfaceC88834Ce A0A;
    public final AbstractC36968HgI A0B;
    public final C4A9 A0C;
    public final InterfaceC118555i8 A0D;
    public final Integer A0E;
    public final List A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final boolean A0K;
    public final boolean A0L;
    public final boolean A0M;
    public final boolean A0N;
    public final boolean A0O;
    public final boolean A0P;
    public final boolean A0Q;
    public final boolean A0R;
    public final C29X A0S;
    public final C873844v A0T;
    public final Integer A0U;
    public final List A0V;
    public final Function0 A0W;

    public C52202Sz(C4A9 c4a9) {
        this(null, new C43621vt() { // from class: X.2ym
            {
                ((C4Hv) this).A00 = false;
            }
        }, null, null, null, c4a9, null, null, null, null, null, null, null, 0, 0, 0, 0, -16777216, 0, -1, 0, true, true, true, false, false, true, true, true, true, true, false);
    }

    @Override // p000X.C4DG
    public C2G1 A0A(C49352Fl c49352Fl) {
        C2TK c2tk;
        Function1 c29742Dxb;
        C24750yX.A0G(c49352Fl, 0);
        C2JG c2jgA00 = C2JB.A00(c49352Fl, C2T1.A00);
        C2JG c2jgA002 = C2JB.A00(c49352Fl, new C2r6(this, 27));
        Integer num = this.A0U;
        if (num == null) {
            num = c49352Fl.A06.A03.A01.A07;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            Function0 function0 = this.A0W;
            List list = this.A0V;
            C873844v c873844v = this.A0T;
            Function1 function1 = (Function1) c2jgA002.A00();
            C24750yX.A0G(function1, 7);
            c2tk = new C2TK(C49382Fo.A00, new InterfaceC90334Jk() { // from class: X.3TZ
                @Override // p000X.InterfaceC90334Jk
                public /* bridge */ /* synthetic */ Object A8C(Context context) {
                    C24750yX.A0G(context, 0);
                    C45251ym c45251ym = new C45251ym(context, new C2TT(context));
                    c45251ym.setId(R.id._name_removed__res_0x7f0b12c8);
                    return c45251ym;
                }
            }, 3, false);
            c29742Dxb = new C29742Dxb(c49352Fl, c2jgA00, this, c873844v, list, function0, function1);
        } else {
            if (iIntValue != 1) {
                throw C18N.A16();
            }
            Function0 function02 = this.A0W;
            List list2 = this.A0V;
            C873844v c873844v2 = this.A0T;
            Function1 function12 = (Function1) c2jgA002.A00();
            c2tk = new C2TK(C49382Fo.A00, C2TJ.A00, 3, false);
            c29742Dxb = new C2TL(c49352Fl, c2jgA00, this, c873844v2, list2, function02, function12);
        }
        C49402Fq c49402Fq = new C49402Fq(c2tk, c29742Dxb, c49352Fl.A02());
        return new C2G1(this.A0S, new C2TO(this.A0C, new C2r6(c2jgA00, 26), this.A02, this.A06, this.A07, this.A00), c49402Fq);
    }

    public C52202Sz(C4JF c4jf, C4FK c4fk, InterfaceC88834Ce interfaceC88834Ce, AbstractC36968HgI abstractC36968HgI, C29X c29x, C4A9 c4a9, InterfaceC118555i8 interfaceC118555i8, C873844v c873844v, Integer num, Integer num2, List list, List list2, Function0 function0, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11) {
        C24750yX.A0G(c4a9, 1);
        this.A0C = c4a9;
        this.A0U = num;
        this.A0H = true;
        this.A0K = z;
        this.A02 = i;
        this.A07 = i2;
        this.A06 = i3;
        this.A00 = i4;
        this.A0E = num2;
        this.A05 = i5;
        this.A0J = z2;
        this.A0N = z3;
        this.A0F = list;
        this.A0L = z4;
        this.A0R = z5;
        this.A0M = z6;
        this.A0P = z7;
        this.A0Q = z8;
        this.A0I = z9;
        this.A01 = i6;
        this.A08 = c4jf;
        this.A04 = i7;
        this.A03 = i8;
        this.A09 = c4fk;
        this.A0T = c873844v;
        this.A0V = list2;
        this.A0B = abstractC36968HgI;
        this.A0O = z10;
        this.A0D = interfaceC118555i8;
        this.A0A = interfaceC88834Ce;
        this.A0W = function0;
        this.A0G = z11;
        this.A0S = c29x;
    }
}
