package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;

@Deprecated
/* renamed from: X.1fg */
/* loaded from: classes2.dex */
public final class C35271fg {
    public final C0M4 A00 = new C271818c(98396);
    public final C0M4 A01;
    public final Context A02;

    public C35271fg() {
        this.A02 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A01 = new C271818c(66303);
    }

    public static void A00(C2R7 c2r7, C63082tI c63082tI) {
        AbstractC12320Yq.A01("buildAndDispatch");
        try {
            String str = c2r7.A05;
            if (str != "AUTO_SET" && !(c63082tI instanceof C1MX)) {
                C63082tI.A04(c63082tI);
                if (str == null) {
                    throw AnonymousClass001.A0L("processName cannot be null if specified explicitly");
                }
                c63082tI.A0E = str;
            }
            long j = c2r7.A01;
            if (j != -1) {
                c63082tI.A0A(j);
            }
            C06T c06tA07 = c63082tI.A07();
            C2L6 c2l6 = c2r7.A03;
            if (c2l6 != null) {
                try {
                    AbstractC56002en.A02(c06tA07, c2l6);
                } catch (IllegalArgumentException e) {
                    throw new IllegalArgumentException(AbstractC10760Rg.A0x("name=", c2r7.A04, " extra=", ""), e);
                }
            }
            long j2 = c2r7.A00;
            if (j2 != -1) {
                c63082tI.A02 = j2;
                c63082tI.A0G = true;
            }
            C77173i9 c77173i9 = c2r7.A02;
            if (c77173i9 != null) {
                int size = c77173i9._children.size();
                C066006y c066006yA0C = c63082tI.A07().A0C("enabled_features");
                for (int i = 0; i < size; i++) {
                    if (c77173i9.A0E(i) != null) {
                        C066006y.A00(c066006yA0C, c77173i9.A0E(i).A0L());
                    }
                }
            }
            c63082tI.A09();
        } finally {
            AbstractC12330Yr.A00();
        }
    }

    public static boolean A01(C35271fg c35271fg, String str) {
        return ((C28441Es) c35271fg.A00.get()).A01(str).A00 != 0;
    }

    public void A02(C2R7 c2r7) {
        String str = c2r7.A04;
        if (A01(this, str)) {
            C63082tI c63082tIA02 = C1MV.A02((C1MV) this.A01.get(), C0RG.A00, null, str, true);
            if (c63082tIA02.A0F()) {
                A00(c2r7, c63082tIA02);
            }
        }
    }

    public void A03(C2R7 c2r7) {
        if (c2r7 != null) {
            String str = c2r7.A04;
            if (A01(this, str)) {
                C63082tI c63082tIA02 = C1MV.A02((C1MV) this.A01.get(), C0RG.A00, null, str, c2r7.A0H());
                if (c63082tIA02.A0F()) {
                    A00(c2r7, c63082tIA02);
                }
            }
        }
    }
}
