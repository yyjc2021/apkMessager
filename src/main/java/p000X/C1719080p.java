package p000X;

import java.util.Map;

/* renamed from: X.80p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1719080p implements InterfaceC22083AfQ {
    @Override // p000X.InterfaceC22083AfQ
    public String BBT() {
        return "MAX_WORD_CHECK";
    }

    @Override // p000X.InterfaceC22083AfQ
    public boolean D91(Map map) {
        String str = (String) map.get("text");
        String str2 = (String) map.get("maxWords");
        if (str2 == null) {
            str2 = "3";
        }
        return str != null && AbstractC18130li.A0M(str, new char[]{' '}, 0).size() <= Integer.parseInt(str2);
    }
}
