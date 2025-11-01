package p000X;

/* renamed from: X.J7t, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40274J7t {
    /* JADX WARN: Multi-variable type inference failed */
    public void A01(int i) {
        C38785IZh c38785IZh = (C38785IZh) this;
        JXD jxd = c38785IZh.A01;
        jxd.A00 = i;
        int i2 = c38785IZh.A00;
        if (i == i2 || i2 == -1) {
            if (jxd.A04 != EnumC131556Ha.A06) {
                jxd.A01.performHapticFeedback(1);
            }
            EnumC131556Ha enumC131556Ha = (EnumC131556Ha) jxd.A06.get(jxd.A00);
            jxd.A04 = enumC131556Ha;
            jxd.A03.A00(enumC131556Ha);
            c38785IZh.A00 = -1;
        }
    }

    public void A02(int i) {
        ((C38785IZh) this).A00 = i;
    }
}
