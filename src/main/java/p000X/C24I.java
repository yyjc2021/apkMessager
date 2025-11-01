package p000X;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: X.24I, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C24I {
    public final float A00;
    public final int A01;
    public final long A02;
    public final C07720Bz A03;
    public final List A04 = new ArrayList();

    public C24I(int i, float f, int i2) {
        this.A02 = TimeUnit.MILLISECONDS.toNanos(i);
        this.A00 = f;
        this.A01 = i2;
        this.A03 = new C07720Bz(i2);
    }
}
