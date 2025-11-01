package p000X;

import android.view.View;
import java.util.Comparator;

/* renamed from: X.0Qe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C10540Qe implements Comparator {
    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        C10560Qi c10560Qi = (C10560Qi) ((View) obj).getLayoutParams();
        C10560Qi c10560Qi2 = (C10560Qi) ((View) obj2).getLayoutParams();
        boolean z = c10560Qi.A04;
        return z != c10560Qi2.A04 ? z ? 1 : -1 : c10560Qi.A03 - c10560Qi2.A03;
    }
}
