package p000X;

import java.io.Serializable;
import java.util.HashMap;

/* renamed from: X.3Uj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C72433Uj implements C4GF, Serializable {
    public static final long serialVersionUID = 1;
    public HashMap _classMappings = null;

    @Override // p000X.C4GF
    public AbstractC83613uS AUN(AbstractC38111ku abstractC38111ku) {
        HashMap map = this._classMappings;
        if (map == null) {
            return null;
        }
        return (AbstractC83613uS) map.get(new RKO(abstractC38111ku._class));
    }
}
