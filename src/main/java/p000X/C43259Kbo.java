package p000X;

/* renamed from: X.Kbo */
/* loaded from: classes8.dex */
public final class C43259Kbo implements InterfaceC17470kT {

    /* renamed from: $t */
    public final int f2488$t;
    public final Object A00;
    public final String A01;

    public C43259Kbo(C37453Hqx c37453Hqx, String str, int i) {
        this.f2488$t = i;
        this.A00 = c37453Hqx;
        this.A01 = str;
    }

    @Override // p000X.InterfaceC17470kT
    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object value;
        C41974Jss c41974Jss;
        switch (this.f2488$t) {
            case 0:
                C41974Jss c41974Jss2 = (C41974Jss) obj;
                C0WC c0wc = ((C42021Jtx) this.A00).A02;
                String str = this.A01;
                do {
                    value = c0wc.getValue();
                    c41974Jss = (C41974Jss) value;
                    if (c41974Jss == null) {
                        c41974Jss = new C41974Jss(EnumC39956Ixd.A04, "RECENTS_SECTION_ID");
                    }
                } while (!c0wc.AH4(value, C41974Jss.A00(c41974Jss2.A00, c41974Jss2.A01, c41974Jss.A02, c41974Jss.A04, c41974Jss.A03, str != null ? C42021Jtx.A05(c41974Jss.A06, c41974Jss2.A06) : c41974Jss2.A06, c41974Jss.A05)));
            case 1:
                C42021Jtx c42021Jtx = (C42021Jtx) this.A00;
                C42021Jtx.A07(c42021Jtx, this.A01, new HK8(obj, c42021Jtx, null, 30));
                break;
            default:
                ((C37453Hqx) this.A00).A03.A08((InterfaceC44181KsP) obj, this.A01);
                break;
        }
        return C0Es.A00;
    }

    public C43259Kbo(C42021Jtx c42021Jtx, String str, int i) {
        this.f2488$t = i;
        this.A00 = c42021Jtx;
        this.A01 = str;
    }
}
