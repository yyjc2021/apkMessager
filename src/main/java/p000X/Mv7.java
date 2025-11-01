package p000X;

import java.util.List;

/* loaded from: classes9.dex */
public final class Mv7 {
    public final C273418w A00;
    public final List A01;
    public final List A02;
    public final int A03;
    public final int A04;
    public final int A05;

    public Mv7() {
        C273418w c273418wA0b = AbstractC93734aB.A0b();
        this.A00 = c273418wA0b;
        this.A01 = AnonymousClass001.A0t();
        this.A02 = AnonymousClass001.A0t();
        int iA08 = C18N.A08(AbstractC93744aC.A0L(c273418wA0b), 36597274596151063L);
        int iA082 = C18N.A08(AbstractC93744aC.A0L(this.A00), 36597274595430158L);
        this.A03 = iA082;
        int iA083 = C18N.A08(AbstractC93744aC.A0L(this.A00), 36597274596413209L);
        this.A05 = iA083;
        int iA084 = C18N.A08(AbstractC93744aC.A0L(this.A00), 36597274596544282L);
        this.A04 = iA084;
        int iA085 = C18N.A08(AbstractC93744aC.A0L(this.A00), 36597274596019989L);
        int i = (iA082 - iA08) / iA085;
        int i2 = (iA084 - iA083) / iA085;
        while (iA08 <= this.A03) {
            this.A01.add(Integer.valueOf(iA08));
            iA08 += i;
        }
        for (int i3 = this.A05; i3 <= this.A04; i3 += i2) {
            this.A02.add(Integer.valueOf(i3));
        }
    }
}
