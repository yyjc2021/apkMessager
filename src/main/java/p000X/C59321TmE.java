package p000X;

import java.io.IOException;
import java.util.Iterator;

/* renamed from: X.TmE, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59321TmE implements U8a {
    public C30471Nz A00;

    @Override // p000X.U8a
    public /* bridge */ /* synthetic */ void BnR(U8U u8u, Object obj) {
        AbstractC57240SjS abstractC57240SjS = (AbstractC57240SjS) obj;
        if (abstractC57240SjS instanceof SNK) {
            try {
                TL3 tl3 = ((SNK) abstractC57240SjS).A00;
                C3LH c3lh = C3LH.A01;
                C3Jz c3Jz = new C3Jz();
                C30441Nv c30441Nv = new C30441Nv();
                Iterator itA00 = C59351Tmn.A00(tl3.A00);
                while (itA00.hasNext()) {
                    Sfj sfj = (Sfj) itA00.next();
                    C3J0 c3j0 = c3lh.A00;
                    C3Jz c3Jz2 = new C3Jz();
                    c3Jz2.A05("key", (String) sfj.A00);
                    c3Jz2.A01(((TG0) sfj.A01).A01(), "value");
                    c30441Nv.A00(c3j0.A00(c3Jz2.A00()));
                }
                c3Jz.A02(c30441Nv, "configs");
                C30441Nv c30441Nv2 = new C30441Nv();
                Iterator itA002 = C59351Tmn.A00(tl3.A01);
                while (itA002.hasNext()) {
                    Sfj sfj2 = (Sfj) itA002.next();
                    C3J0 c3j02 = c3lh.A00;
                    C3Jz c3Jz3 = new C3Jz();
                    c3Jz3.A05("key", (String) sfj2.A00);
                    TF0 tf0 = (TF0) sfj2.A01;
                    C3Jz c3Jz4 = new C3Jz();
                    c3Jz4.A04("was_acked", Boolean.valueOf(tf0.A02));
                    c3Jz4.A04(C18M.A00(2238), Boolean.valueOf(tf0.A03));
                    c3Jz4.A03(Long.valueOf(tf0.A00), C18M.A00(1451));
                    c3Jz4.A04(C18M.A00(2242), Boolean.valueOf(tf0.A01));
                    c3Jz3.A01(c3Jz4.A00(), "value");
                    c30441Nv2.A00(c3j02.A00(c3Jz3.A00()));
                }
                c3Jz.A02(c30441Nv2, "states");
                c3Jz.A04("enabled", Boolean.valueOf(tl3.A02));
                this.A00.A01(C18M.A00(2140), C24750yX.A03(c3Jz.A00().nodeInner));
            } catch (IOException unused) {
            }
        }
    }
}
