package p000X;

import java.util.HashMap;

/* renamed from: X.DHb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27979DHb implements C48Y {
    public final /* synthetic */ C27851D9w A00;
    public final /* synthetic */ HashMap A01;
    public final /* synthetic */ boolean A02;

    public C27979DHb(C27851D9w c27851D9w, HashMap map, boolean z) {
        this.A02 = z;
        this.A00 = c27851D9w;
        this.A01 = map;
    }

    @Override // p000X.C48Y
    public /* bridge */ /* synthetic */ void Ct4(Object obj) {
        C41796Jnj c41796Jnj;
        Integer num;
        Integer num2;
        if (obj != null) {
            if (obj instanceof C11260To) {
                boolean z = this.A02;
                c41796Jnj = (C41796Jnj) C273418w.A0D(this.A00.A00);
                if (z) {
                    num2 = C0RG.A05;
                    c41796Jnj.A03(num2, this.A01);
                } else {
                    num = C0RG.A15;
                    c41796Jnj.A02(num);
                }
            }
            if (!(obj instanceof C0UP)) {
                throw C18N.A16();
            }
            boolean z2 = this.A02;
            c41796Jnj = (C41796Jnj) C273418w.A0D(this.A00.A00);
            if (z2) {
                num2 = C0RG.A04;
                c41796Jnj.A03(num2, this.A01);
            } else {
                num = C0RG.A1G;
                c41796Jnj.A02(num);
            }
        }
    }
}
