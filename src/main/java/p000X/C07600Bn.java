package p000X;

import android.view.View;

/* renamed from: X.0Bn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C07600Bn {
    public static final Integer A00(int i) {
        if (i == 0) {
            return C0RG.A01;
        }
        if (i == 4) {
            return C0RG.A0N;
        }
        if (i == 8) {
            return C0RG.A0C;
        }
        throw AbstractC10760Rg.A03("Unknown visibility ", i);
    }

    public final Integer A01(View view) {
        return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? C0RG.A0N : A00(view.getVisibility());
    }
}
