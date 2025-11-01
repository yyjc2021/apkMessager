package p000X;

import java.io.OutputStream;
import redex.C$StoreFenceHelper;

/* renamed from: X.Loa, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46047Loa extends C46048Lob {
    public C69663Gv A00;

    @Override // p000X.C46048Lob, p000X.AbstractC46050Lod
    public void A05(OutputStream outputStream) {
        C69663Gv c69663Gv = this.A00;
        MEs mEs = new MEs(outputStream);
        mEs.A01 = c69663Gv;
        mEs.A00 = 0L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        super.A05(mEs);
    }
}
