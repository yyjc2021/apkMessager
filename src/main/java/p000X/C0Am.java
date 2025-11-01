package p000X;

/* renamed from: X.0Am */
/* loaded from: classes.dex */
public abstract class C0Am {
    public static final C0AO A00 = new C0AO("NO_VALUE");

    public static final C07370Ao A00(Integer num, int i, int i2) {
        if (i2 < 0) {
            throw AbstractC10760Rg.A03("extraBufferCapacity cannot be negative, but was ", i2);
        }
        if (i <= 0 && i2 <= 0 && num != C0RG.A00) {
            throw AbstractC10760Rg.A04("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy ", AbstractC69193Es.A00(num));
        }
        int i3 = i2 + i;
        if (i3 < 0) {
            i3 = Integer.MAX_VALUE;
        }
        return new C07370Ao(num, i, i3);
    }
}
