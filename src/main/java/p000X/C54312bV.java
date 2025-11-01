package p000X;

import android.text.Editable;
import java.util.List;
import java.util.regex.Pattern;

/* renamed from: X.2bV */
/* loaded from: classes2.dex */
public final class C54312bV implements InterfaceC89164Ds {
    public static final InterfaceC89074Dj A07 = new InterfaceC89074Dj() { // from class: X.2bX
        @Override // p000X.InterfaceC89074Dj
        public List AjS(Editable editable, C79573mr c79573mr) {
            return c79573mr.A03;
        }
    };
    public final InterfaceC89074Dj A00;
    public final Integer A01;
    public final Pattern A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;
    public final InterfaceC89164Ds A06;

    public C54312bV(InterfaceC89074Dj interfaceC89074Dj, InterfaceC89164Ds interfaceC89164Ds, Integer num, Pattern pattern, boolean z, boolean z2, boolean z3) {
        C24750yX.A0G(num, 1);
        this.A01 = num;
        this.A02 = pattern;
        this.A06 = interfaceC89164Ds;
        this.A04 = z;
        this.A05 = z2;
        this.A00 = interfaceC89074Dj;
        this.A03 = z3;
    }

    @Override // p000X.InterfaceC89164Ds
    public List ALt(JTX jtx) {
        C24750yX.A0G(jtx, 0);
        return this.A06.ALt(jtx);
    }
}
