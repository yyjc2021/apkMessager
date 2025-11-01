package p000X;

import java.util.HashSet;

/* renamed from: X.0yg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C24840yg implements InterfaceC24820ye {
    @Override // p000X.InterfaceC24820ye
    public boolean ASA(HashSet hashSet, String[] strArr) {
        for (String str : strArr) {
            if (hashSet.contains(str)) {
                return true;
            }
        }
        return false;
    }
}
