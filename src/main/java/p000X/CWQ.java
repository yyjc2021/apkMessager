package p000X;

import java.lang.ref.Reference;
import java.util.Map;

/* loaded from: classes6.dex */
public final class CWQ {
    public Map A00;

    public C27556CxS A00(String str) {
        C27556CxS c27556CxS;
        Reference reference = (Reference) this.A00.get(str);
        if (reference != null) {
            c27556CxS = (C27556CxS) reference.get();
            if (c27556CxS == null) {
            }
            return c27556CxS;
        }
        c27556CxS = null;
        this.A00.remove(str);
        return c27556CxS;
    }
}
