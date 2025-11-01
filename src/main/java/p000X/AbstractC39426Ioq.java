package p000X;

/* renamed from: X.Ioq */
/* loaded from: classes8.dex */
public abstract class AbstractC39426Ioq extends AbstractC39432Iow {
    public float A00;
    public int A01;
    public int A02;

    public static final String A00(AbstractC39426Ioq abstractC39426Ioq) {
        int i = abstractC39426Ioq.A02;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (i == 4) {
            sbA0k.append(abstractC39426Ioq.A01);
        } else {
            int i2 = abstractC39426Ioq.A01;
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            while (i2 > 0) {
                int i3 = i2 - 1;
                sbA0k2.append((char) ((i3 % 26) + 97));
                i2 = i3 / 26;
            }
            sbA0k2.reverse();
            sbA0k.append(C24750yX.A03(sbA0k2));
        }
        return AnonymousClass001.A0g(sbA0k, '.');
    }
}
