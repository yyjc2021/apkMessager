package p000X;

import com.google.common.base.Preconditions;
import java.io.OutputStream;
import redex.C$StoreFenceHelper;

/* renamed from: X.Lod */
/* loaded from: classes9.dex */
public abstract class AbstractC46050Lod extends AbstractC90994Mq {
    public long A00;
    public String A01;

    @Override // p000X.AbstractC90994Mq
    public long A00() {
        return this.A00;
    }

    @Override // p000X.AbstractC90994Mq
    public String A01() {
        return null;
    }

    @Override // p000X.AbstractC90994Mq
    public String A02() {
        return this.A01;
    }

    @Override // p000X.AbstractC90994Mq
    public String A03() {
        return "binary";
    }

    @Override // p000X.AbstractC90994Mq
    public final void A04(OutputStream outputStream) throws C46548MEy {
        long j = this.A00;
        MEt mEt = new MEt(outputStream);
        Preconditions.checkArgument(C18O.A1S((j > 0L ? 1 : (j == 0L ? 0 : -1))), "Limit must be non-negative");
        mEt.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C871343n c871343n = new C871343n(mEt);
        A05(c871343n);
        long j2 = c871343n.A00;
        if (j2 < j) {
            throw new C46548MEy(AbstractC10760Rg.A0w(AnonymousClass000.A00(173), " bytes but got ", " bytes", j, j2));
        }
    }

    public abstract void A05(OutputStream outputStream);
}
