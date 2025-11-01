package p000X;

import java.util.HashSet;

/* renamed from: X.0yf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C24830yf implements InterfaceC24820ye {
    @Override // p000X.InterfaceC24820ye
    public boolean ASA(HashSet hashSet, String[] strArr) {
        for (String str : strArr) {
            if (!hashSet.contains(str)) {
                return false;
            }
        }
        return true;
    }
}
