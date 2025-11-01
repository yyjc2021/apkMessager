package p000X;

import com.google.common.collect.ImmutableMap;
import java.util.Set;

/* renamed from: X.9g4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C200919g4 {
    public ImmutableMap A00;

    public boolean A00(String str) {
        Set set;
        C21313AGt c21313AGt = (C21313AGt) this.A00.get(str);
        if (c21313AGt == null || (set = c21313AGt.action_capabilities_as_participant) == null) {
            return false;
        }
        return set.contains(EnumC198569Zn.SOFT_MUTE);
    }
}
