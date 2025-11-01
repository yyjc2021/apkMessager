package p000X;

/* renamed from: X.7VE, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7VE {
    public static final C6FS A00(String str) {
        for (C6FS c6fs : C6FS.values()) {
            if (C24750yX.areEqual(c6fs.actionName, str)) {
                return c6fs;
            }
        }
        return C6FS.A20;
    }
}
