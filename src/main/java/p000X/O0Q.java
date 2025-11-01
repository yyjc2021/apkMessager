package p000X;

import java.util.HashSet;

/* loaded from: classes9.dex */
public final class O0Q implements InterfaceC75953eE {
    public final /* synthetic */ C47D A00;
    public final /* synthetic */ HashSet A01;

    public O0Q(C47D c47d, HashSet hashSet) {
        this.A00 = c47d;
        this.A01 = hashSet;
    }

    @Override // p000X.InterfaceC75953eE
    public long Cgz(C37591jn c37591jn, String str) {
        if (this.A01.contains(((C63422tx) c37591jn).A00)) {
            return 0L;
        }
        this.A00.A06(str);
        return 1L;
    }
}
