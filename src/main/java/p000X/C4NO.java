package p000X;

import com.facebook.presence.note.models.MentionData;
import java.util.Comparator;

/* renamed from: X.4NO, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4NO implements Comparator {

    /* renamed from: $t */
    public final int f364$t;

    public C4NO(int i) {
        this.f364$t = i;
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        switch (this.f364$t) {
            case 0:
                C4MI c4mi = (C4MI) obj;
                C4MI c4mi2 = (C4MI) obj2;
                boolean zA0V = C24750yX.A0V(c4mi, c4mi2);
                if (c4mi.A00 < c4mi2.A00) {
                    return -1;
                }
                return zA0V ? 1 : 0;
            case 1:
                return C06B.A00(Integer.valueOf(((MentionData) obj).A00), Integer.valueOf(((MentionData) obj2).A00));
            default:
                return 0;
        }
    }
}
