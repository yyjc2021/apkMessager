package p000X;

import com.google.common.base.Preconditions;
import java.util.Map;

/* renamed from: X.SlY */
/* loaded from: classes11.dex */
public final class C57334SlY {
    public C57158ShC A00;
    public Map A01;
    public Map A02;

    public synchronized int A00(String str) {
        Integer num;
        Preconditions.checkArgument(!AbstractC29281Ij.A0A(str));
        num = (Integer) this.A01.get(str);
        return num != null ? num.intValue() : 0;
    }

    public synchronized int A01(String str) {
        int iA00;
        Preconditions.checkArgument(!AbstractC29281Ij.A0A(str));
        iA00 = A00(str) + 1;
        C18N.A1N(str, this.A01, iA00);
        return iA00;
    }

    public synchronized TsG A02(String str) {
        Preconditions.checkArgument(!AbstractC29281Ij.A0A(str));
        Map map = this.A02;
        if (map.containsKey(str)) {
            C18N.A1N(str, map, AnonymousClass001.A02(map.get(str)) + 1);
        } else {
            C18N.A1N(str, map, 1);
        }
        return new TsG(this, str);
    }

    public synchronized String[] A03() {
        Map map;
        map = this.A02;
        return (String[]) map.keySet().toArray(new String[map.size()]);
    }
}
