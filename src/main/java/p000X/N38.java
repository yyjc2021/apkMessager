package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.io.IOException;
import java.util.List;

/* loaded from: classes9.dex */
public final class N38 {
    public List A00;
    public final String A01;
    public final List A02;
    public final boolean A03;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    public N38(String str, List list, List list2, boolean z) {
        AbstractC93764aE.A0k(1, str, list, list2);
        this.A01 = str;
        this.A03 = z;
        this.A02 = list;
        this.A00 = list2;
        if (list2.isEmpty()) {
            int size = list.size();
            list2 = AnonymousClass001.A0u(size);
            for (int i = 0; i < size; i++) {
                list2.add("ASC");
            }
        }
        this.A00 = list2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof N38) {
            N38 n38 = (N38) obj;
            if (this.A03 == n38.A03 && C24750yX.areEqual(this.A02, n38.A02) && C24750yX.areEqual(this.A00, n38.A00)) {
                String str = this.A01;
                return AbstractC18140lj.A0d(str, "index_", false) ? AbstractC18140lj.A0d(n38.A01, "index_", false) : C24750yX.areEqual(str, n38.A01);
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.A01;
        return C18N.A07(this.A00, AnonymousClass002.A03(this.A02, (((AbstractC18140lj.A0d(str, "index_", false) ? -1184239155 : str.hashCode()) * 31) + (this.A03 ? 1 : 0)) * 31));
    }

    public String toString() throws IOException {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("\n            |Index {\n            |   name = '");
        sbA0k.append(this.A01);
        sbA0k.append("',\n            |   unique = '");
        sbA0k.append(this.A03);
        sbA0k.append("',\n            |   columns = {");
        AbstractC18280lx.A0l(AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", this.A02, null, -1));
        AbstractC18280lx.A0l("},");
        C0Es c0Es = C0Es.A00;
        sbA0k.append(c0Es);
        sbA0k.append("\n            |   orders = {");
        AbstractC18280lx.A0l(AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", this.A00, null, -1));
        AbstractC18280lx.A0l(" }");
        sbA0k.append(c0Es);
        return AbstractC18280lx.A0l(AbstractC18280lx.A0n(AnonymousClass001.A0e("\n            |}\n        ", sbA0k)));
    }
}
