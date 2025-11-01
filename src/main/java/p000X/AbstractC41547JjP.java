package p000X;

import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;

/* renamed from: X.JjP, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41547JjP {
    public static final C37047Hhg A01 = new C37047Hhg();
    public static final long A00 = 0 << 32;

    public static final TextDirectionHeuristic A00(int i) {
        return i != 0 ? i != 1 ? i != 2 ? TextDirectionHeuristics.FIRSTSTRONG_RTL : TextDirectionHeuristics.FIRSTSTRONG_LTR : TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
    }
}
