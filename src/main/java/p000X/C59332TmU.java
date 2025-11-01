package p000X;

import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.TmU */
/* loaded from: classes11.dex */
public final class C59332TmU implements U8b {
    public final /* synthetic */ int A00;
    public final /* synthetic */ InterfaceC60129U9t A01;
    public final /* synthetic */ U8b A02;
    public final /* synthetic */ TEd A03;
    public final /* synthetic */ C59330TmN A04;

    public C59332TmU(InterfaceC60129U9t interfaceC60129U9t, U8b u8b, TEd tEd, C59330TmN c59330TmN, int i) {
        this.A04 = c59330TmN;
        this.A01 = interfaceC60129U9t;
        this.A03 = tEd;
        this.A00 = i;
        this.A02 = u8b;
    }

    @Override // p000X.U8b
    public void C2c(Object obj) {
        C59330TmN c59330TmN = this.A04;
        if (c59330TmN.A00) {
            return;
        }
        c59330TmN.A00 = true;
        Iterator it = c59330TmN.A01.A00().iterator();
        while (it.hasNext()) {
            InterfaceC60129U9t interfaceC60129U9t = (InterfaceC60129U9t) it.next();
            if (interfaceC60129U9t != this.A01) {
                interfaceC60129U9t.ADs(this.A03);
            }
        }
        int i = this.A00;
        Sfg sfg = new Sfg();
        sfg.A00 = i;
        sfg.A01 = obj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02.C2c(sfg);
    }
}
