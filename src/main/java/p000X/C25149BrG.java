package p000X;

import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.BrG, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25149BrG extends C1H4 {
    public int A00;
    public Function1 A01;

    public C25149BrG(int i) {
        this.A00 = i;
        this.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA01 = C61692qy.A01(C61672qw.A00(C61682qx.A00(null, C0RG.A00, zA1b ? 1 : 0, AbstractC480029j.A05(c479229a, this.A00)), C0RG.A0C, 0.0f, 1), C0RG.A0u, Boolean.valueOf(zA1b), 2);
        boolean z = this.A01 != null;
        C22370AkW c22370AkW = new C22370AkW(this, 26);
        Integer num = C0RG.A1G;
        if (!z) {
            c22370AkW = null;
        }
        return C2H5.A0Q(c479229a.A06, C61692qy.A01(c29xA01, num, c22370AkW, 2));
    }

    public C25149BrG() {
        this.A00 = C01882._name_removed__res_0x7f19001b;
        this.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
