package p000X;

/* renamed from: X.NCh, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48613NCh {
    public final int A00;
    public static final EnumC44846L8g A02 = EnumC44846L8g.A02;
    public static final EnumC44846L8g A01 = EnumC44846L8g.A03;

    public AbstractC48613NCh(int i) throws MLb {
        if (i != A02.mNk && i != A01.mNk) {
            throw new MLb(AbstractC10760Rg.A0V("Unsupported key length: ", i));
        }
        this.A00 = i;
    }
}
