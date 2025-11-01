package p000X;

import com.facebook.user.model.User;
import java.util.Comparator;

/* renamed from: X.2PR, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2PR implements Comparator {
    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        float f = ((User) obj).A0A;
        float f2 = ((User) obj2).A0A;
        if (f > f2) {
            return -1;
        }
        return f < f2 ? 1 : 0;
    }
}
