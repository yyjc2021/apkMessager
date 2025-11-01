package p000X;

import java.util.Map;

/* renamed from: X.KEo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42619KEo implements InterfaceC44313KuY {
    public Map A00;

    @Override // p000X.InterfaceC44313KuY
    public Object Ack(String str) {
        Map map = this.A00;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }
}
