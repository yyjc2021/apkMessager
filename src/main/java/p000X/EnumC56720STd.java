package p000X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import redex.C$StoreFenceHelper;

/* renamed from: X.STd */
/* loaded from: classes11.dex */
public abstract class EnumC56720STd extends Enum {
    public static final EnumC56720STd A00;
    public static final EnumC56720STd A01;
    public static final EnumC56720STd A02;
    public static final EnumC56720STd A03;
    public static final EnumC56720STd A04;
    public static final EnumC56720STd A05;
    public static final EnumC56720STd A06 = new C56480S9s(C56467S9f.A00, 1);
    public static final EnumC56720STd A07 = new C56480S9s(C56462S9a.A00, 2);
    public static final EnumC56720STd A08;
    public static final EnumC56720STd A09;
    public final AbstractC57226SjD type;

    static {
        C56464S9c c56464S9c = new C56464S9c();
        c56464S9c.A00 = 32;
        c56464S9c.A01 = true;
        A04 = new C56480S9s(c56464S9c, 3);
        C56464S9c c56464S9c2 = new C56464S9c();
        c56464S9c2.A00 = 64;
        c56464S9c2.A01 = true;
        A00 = new C56480S9s(c56464S9c2, 4);
        SUZ suz = SUZ.SINGLE;
        C56463S9b c56463S9b = new C56463S9b();
        c56463S9b.A00 = suz;
        A02 = new C56480S9s(c56463S9b, 5);
        SUZ suz2 = SUZ.DOUBLE;
        C56463S9b c56463S9b2 = new C56463S9b();
        c56463S9b2.A00 = suz2;
        A03 = new C56480S9s(c56463S9b2, 6);
        A01 = new C56480S9s(C56466S9e.A00, 7);
        A09 = new C56480S9s(C56468S9g.A00, 8);
        A08 = new C56480S9s(C56465S9d.A00, 9);
        A05 = new C56480S9s(S9Z.A00, 0);
    }

    public EnumC56720STd(AbstractC57226SjD abstractC57226SjD, String str, int i) {
        super(str, i);
        this.type = abstractC57226SjD;
    }

    public InterfaceC60179UCj A00(C58438TFl c58438TFl, String str) {
        switch (((C56480S9s) this).f3315$t) {
            case 0:
                InterfaceC60179UCj interfaceC60179UCj = C56476S9o.A08;
                C56476S9o c56476S9o = new C56476S9o();
                ((AbstractC58789Tch) c56476S9o).A00 = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c56476S9o.A00 = 15880;
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(0);
                c56476S9o.A06 = byteBufferAllocate;
                ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                byteBufferAllocate.order(byteOrder);
                c56476S9o.A05 = interfaceC60179UCj;
                c56476S9o.A01 = 0;
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(0);
                c56476S9o.A07 = byteBufferAllocate2;
                byteBufferAllocate2.order(byteOrder);
                c56476S9o.A04 = c58438TFl;
                c56476S9o.A03 = 497;
                c56476S9o.A02 = 0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c56476S9o;
            case 1:
                return C58786Tce.A00;
            case 2:
                return new S9X(c58438TFl, str);
            case 3:
                return new C56475S9n(c58438TFl, str, 4);
            case 4:
                return new C56474S9m(c58438TFl, str, 8);
            case 5:
                return new C56471S9j(c58438TFl, str, 4);
            case 6:
                return new C56472S9k(c58438TFl, str, 8);
            case 7:
                return new C56473S9l(c58438TFl, str, 0);
            case 8:
                return new C56478S9q(c58438TFl, str);
            default:
                return new C56477S9p(c58438TFl, str);
        }
    }
}
