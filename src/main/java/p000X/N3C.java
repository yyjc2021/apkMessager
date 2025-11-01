package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.io.IOException;
import java.util.List;

/* loaded from: classes9.dex */
public final class N3C {
    public final String A00;
    public final String A01;
    public final String A02;
    public final List A03;
    public final List A04;

    public N3C(String str, String str2, String str3, List list, List list2) {
        AbstractC22363AkO.A1U(str, str2, str3, list);
        C24750yX.A0G(list2, 5);
        this.A02 = str;
        this.A00 = str2;
        this.A01 = str3;
        this.A03 = list;
        this.A04 = list2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N3C)) {
            return false;
        }
        N3C n3c = (N3C) obj;
        if (C24750yX.areEqual(this.A02, n3c.A02) && C24750yX.areEqual(this.A00, n3c.A00) && C24750yX.areEqual(this.A01, n3c.A01) && C24750yX.areEqual(this.A03, n3c.A03)) {
            return C24750yX.areEqual(this.A04, n3c.A04);
        }
        return false;
    }

    public int hashCode() {
        return C18N.A07(this.A04, AnonymousClass002.A03(this.A03, AnonymousClass001.A04(this.A01, AnonymousClass001.A04(this.A00, AbstractC93734aB.A03(this.A02)))));
    }

    public String toString() throws IOException {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("\n            |ForeignKey {\n            |   referenceTable = '");
        sbA0k.append(this.A02);
        sbA0k.append("',\n            |   onDelete = '");
        sbA0k.append(this.A00);
        sbA0k.append("',\n            |   onUpdate = '");
        sbA0k.append(this.A01);
        sbA0k.append("',\n            |   columnNames = {");
        AbstractC18280lx.A0l(AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", AbstractC12100Xa.A0l(this.A03), null, -1));
        AbstractC18280lx.A0l("},");
        C0Es c0Es = C0Es.A00;
        sbA0k.append(c0Es);
        sbA0k.append("\n            |   referenceColumnNames = {");
        AbstractC18280lx.A0l(AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", AbstractC12100Xa.A0l(this.A04), null, -1));
        AbstractC18280lx.A0l(" }");
        sbA0k.append(c0Es);
        return AbstractC18280lx.A0l(AbstractC18280lx.A0n(AnonymousClass001.A0e("\n            |}\n        ", sbA0k)));
    }
}
