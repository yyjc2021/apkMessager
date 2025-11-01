package p000X;

import java.util.Collections;
import java.util.HashSet;

/* renamed from: X.2Kw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C50612Kw<E> extends HashSet<E> {
    public static C50612Kw A00(Object... objArr) {
        HashSet hashSet = new HashSet(objArr.length);
        Collections.addAll(hashSet, objArr);
        return new C50612Kw(hashSet);
    }
}
