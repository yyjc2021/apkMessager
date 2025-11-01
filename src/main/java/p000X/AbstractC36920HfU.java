package p000X;

import java.util.LinkedHashMap;

/* renamed from: X.HfU, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36920HfU {
    public static final C36884Het A00(C36884Het... c36884HetArr) {
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        for (C36884Het c36884Het : c36884HetArr) {
            linkedHashMapA10.putAll(c36884Het.A00);
            linkedHashMapA102.putAll(c36884Het.A01);
        }
        return new C36884Het(C05A.A0A(linkedHashMapA102), C05A.A0A(linkedHashMapA10));
    }
}
