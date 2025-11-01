package p000X;

import android.graphics.ComposePathEffect;
import android.graphics.DashPathEffect;
import android.graphics.PathEffect;
import java.util.Arrays;

/* renamed from: X.64u */
/* loaded from: classes4.dex */
public final class C1287564u {
    public int A00;
    public C41731sB A01;
    public final C1287664v A02 = new C1287664v();
    public final PathEffect[] A03 = new PathEffect[2];

    public C1287564u(C41681s6 c41681s6) {
        this.A01 = c41681s6.A0E;
    }

    private final C41731sB A00() {
        C41731sB c41731sB = this.A01;
        if (c41731sB != null) {
            return c41731sB;
        }
        throw AnonymousClass001.A0P("This builder has already been disposed / built!");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C1287664v A01() {
        C1287664v c1287664v;
        PathEffect composePathEffect;
        C1287664v c1287664v2;
        if (this.A01 == null) {
            A00();
        }
        this.A01 = null;
        int i = this.A00;
        if (i != 2) {
            if (i > 0) {
                c1287664v = this.A02;
                composePathEffect = this.A03[0];
            }
            c1287664v2 = this.A02;
            if (c1287664v2.A00 != null) {
                int[] iArr = c1287664v2.A03;
                C24750yX.A0G(iArr, 0);
                int i2 = iArr[0];
                int i3 = 1;
                while (iArr[i3] == i2) {
                    i3++;
                    if (i3 < 4) {
                    }
                }
                throw AnonymousClass001.A0L("Borders do not currently support different widths with a path effect");
            }
            return c1287664v2;
        }
        c1287664v = this.A02;
        PathEffect[] pathEffectArr = this.A03;
        composePathEffect = new ComposePathEffect(pathEffectArr[0], pathEffectArr[1]);
        c1287664v.A00 = composePathEffect;
        c1287664v2 = this.A02;
        if (c1287664v2.A00 != null) {
        }
        return c1287664v2;
    }

    public final void A02(float f) {
        C41731sB c41731sBA00 = this.A01;
        if (c41731sBA00 == null) {
            c41731sBA00 = A00();
        }
        A04(c41731sBA00.A01(f));
    }

    public final void A03(float f, int i) {
        C41731sB c41731sBA00 = this.A01;
        if (c41731sBA00 == null) {
            c41731sBA00 = A00();
        }
        A06(i, c41731sBA00.A01(f));
    }

    public final void A04(int i) {
        if (this.A01 == null) {
            A00();
        }
        Arrays.fill(this.A02.A01, 0, 4, i);
    }

    public final void A05(int i) {
        A04(A00().A05(i));
    }

    public final void A06(int i, int i2) {
        if (this.A01 == null) {
            A00();
        }
        float f = i2;
        if (f < 0.0f) {
            throw AnonymousClass001.A0L("Can't have a negative radius value");
        }
        this.A02.A01[i] = f;
    }

    public final void A07(AnonymousClass277 anonymousClass277, float f) {
        C41731sB c41731sBA00 = this.A01;
        if (c41731sBA00 == null) {
            c41731sBA00 = A00();
        }
        A0A(anonymousClass277, c41731sBA00.A01(f));
    }

    public final void A08(AnonymousClass277 anonymousClass277, int i) {
        C24750yX.A0G(anonymousClass277, 0);
        if (this.A01 == null) {
            A00();
        }
        C1287664v.A04.A02(anonymousClass277, this.A02.A02, i);
    }

    public final void A09(AnonymousClass277 anonymousClass277, int i) {
        A08(anonymousClass277, A00().A03(i));
    }

    public final void A0A(AnonymousClass277 anonymousClass277, int i) {
        C24750yX.A0G(anonymousClass277, 0);
        if (this.A01 == null) {
            A00();
        }
        C1287664v c1287664v = this.A02;
        if (i < 0) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0F(i, "Given negative border width value: ", " for edge ", anonymousClass277.name()));
        }
        C1287664v.A04.A02(anonymousClass277, c1287664v.A03, i);
    }

    public final void A0B(AnonymousClass277 anonymousClass277, int i) {
        A0A(anonymousClass277, A00().A05(i));
    }

    public final void A0C(float[] fArr) {
        A00();
        int i = this.A00;
        if (i >= 2) {
            throw AnonymousClass001.A0L("You cannot specify more than 2 effects to compose");
        }
        PathEffect[] pathEffectArr = this.A03;
        this.A00 = i + 1;
        pathEffectArr[i] = new DashPathEffect(fArr, 0.0f);
    }
}
