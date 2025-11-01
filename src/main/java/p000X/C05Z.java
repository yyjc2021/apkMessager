package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.05Z, reason: invalid class name */
/* loaded from: classes.dex */
public final class C05Z {
    public C05h A00;
    public final C062105c A01;
    public final C061905a A02 = new C061905a();
    public final C062005b A03 = new C062005b();

    public int A00(int i, int i2) {
        C061905a c061905a = this.A02;
        c061905a.A01 = i;
        c061905a.A00 = i2;
        C062105c c062105c = this.A01;
        C062005b c062005b = this.A03;
        if (c062105c.A04(c061905a, c062005b)) {
            return c062005b.A00;
        }
        return 0;
    }

    public void A01(int i, int i2, int i3) {
        if (i3 == 0) {
            throw AnonymousClass001.A0L("Value 0 is reserved and can't be put into the map");
        }
        C061905a c061905a = this.A02;
        c061905a.A01 = i;
        c061905a.A00 = i2;
        C062005b c062005b = this.A03;
        c062005b.A00 = i3;
        this.A01.A02(c061905a, c062005b, this.A00);
    }

    public C05Z(ByteBuffer byteBuffer) {
        this.A01 = new C062105c(new C061905a(), new C062005b(), byteBuffer, 4);
    }
}
