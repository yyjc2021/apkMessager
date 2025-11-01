package p000X;

import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.I0p, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37919I0p extends AbstractC37931I1b {
    public EnumC40084Izy A00;
    public EnumC39915Iwy A01;
    public C41627Jki A02;
    public C89744Gn A03;
    public C57162hE A04;
    public CharSequence A05;
    public CharSequence A06;
    public CharSequence A07;
    public CharSequence A08;
    public Object A09;
    public boolean A0A;

    @Override // p000X.AbstractC37931I1b
    public AbstractC88894Cm A0S(C40334JAd c40334JAd) {
        String string;
        C24750yX.A0G(c40334JAd, 0);
        if (this.A02 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (this.A00 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        EnumC39915Iwy enumC39915Iwy = this.A01;
        if (enumC39915Iwy == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        A0P(enumC39915Iwy != EnumC39915Iwy.A02, "Dropdown behavior requires a click listener");
        C41681s6 c41681s6 = super.A04;
        ITR itr = new ITR();
        C38383IJg c38383IJg = new C38383IJg(itr, c41681s6, 0, 0);
        c38383IJg.A03 = new String[]{"context", "style", "textInputOptions", "type"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        c38383IJg.A02 = bitSetA1D;
        c38383IJg.A00 = itr;
        c38383IJg.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        itr.A00 = c40334JAd;
        bitSetA1D.set(0);
        itr.A06 = this.A05;
        itr.A05 = this.A04;
        CharSequence charSequence = this.A06;
        if (charSequence == null || (string = charSequence.toString()) == null) {
            string = "";
        }
        ITR itr2 = c38383IJg.A00;
        itr2.A07 = string;
        itr2.A08 = this.A07;
        itr2.A09 = this.A08;
        itr2.A03 = this.A02;
        c38383IJg.A02.set(2);
        itr2.A04 = this.A03;
        c38383IJg.A2M(!this.A0A);
        Object obj = this.A09;
        ITR itr3 = c38383IJg.A00;
        itr3.A0A = obj;
        itr3.A02 = enumC39915Iwy;
        BitSet bitSet = c38383IJg.A02;
        bitSet.set(3);
        itr3.A01 = this.A00;
        bitSet.set(1);
        return c38383IJg;
    }
}
