package p000X;

import java.util.Comparator;

/* renamed from: X.Twl, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59750Twl implements Comparator {
    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        return obj.getClass().getCanonicalName().compareTo(obj2.getClass().getCanonicalName());
    }
}
