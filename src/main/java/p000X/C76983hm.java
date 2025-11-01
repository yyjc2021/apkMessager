package p000X;

import com.facebook.litho.BaseMountingView;
import com.facebook.yoga.YogaNodeJNIBase;

/* renamed from: X.3hm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C76983hm {
    public static final C76983hm A00 = new C76983hm();

    public static final void A00(C76983hm c76983hm, C51062Nr c51062Nr, StringBuilder sb, int i) {
        boolean z;
        C29G c29gA03 = null;
        C2H3 c2h3 = null;
        sb.append(c51062Nr.A03().getSimpleName());
        sb.append('{');
        BaseMountingView baseMountingViewA02 = c51062Nr.A02();
        if (c51062Nr.A01 == 0) {
            c2h3 = c51062Nr.A06;
            z = true;
            c29gA03 = c2h3.A03();
        } else {
            z = false;
        }
        sb.append((baseMountingViewA02 == null || baseMountingViewA02.getVisibility() != 0) ? "H" : "V");
        if (z) {
            C42051so c42051so = c29gA03.A0M;
            if (c42051so != null && c42051so.A0K != null) {
                sb.append(" [clickable]");
            }
            sb.append(" ");
            C24750yX.A0G(c2h3, 0);
            YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) c2h3.A02.A0M;
            float[] fArr = yogaNodeJNIBase.arr;
            sb.append(fArr != null ? fArr[2] : 0.0f);
            sb.append("x");
            float[] fArr2 = yogaNodeJNIBase.arr;
            sb.append(fArr2 != null ? fArr2[1] : 0.0f);
        }
        sb.append('}');
        for (C51062Nr c51062Nr2 : c51062Nr.A04()) {
            sb.append("\n");
            if (i >= 0) {
                while (true) {
                    sb.append("  ");
                    int i2 = i2 != i ? i2 + 1 : 0;
                }
            }
            A00(c76983hm, c51062Nr2, sb, i + 1);
        }
    }
}
