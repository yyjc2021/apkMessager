package p000X;

import android.content.Context;

/* renamed from: X.JlX, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41673JlX {
    public final int A00;
    public final int A01;
    public final EnumC41571rt A02;

    public C41673JlX(int i, int i2) {
        this.A02 = null;
        this.A01 = i;
        this.A00 = i2;
    }

    public final int A00(Context context) {
        EnumC41571rt enumC41571rt = this.A02;
        if (enumC41571rt != null) {
            return AbstractC22353AkE.A03(context, enumC41571rt);
        }
        return JCU.A00(context, C41611rx.A00) ? this.A00 : this.A01;
    }

    public C41673JlX(EnumC41571rt enumC41571rt) {
        C24750yX.A0G(enumC41571rt, 1);
        this.A02 = enumC41571rt;
        this.A01 = 0;
        this.A00 = 0;
    }
}
