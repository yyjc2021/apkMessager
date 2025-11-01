package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import redex.C$StoreFenceHelper;

/* renamed from: X.0mn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C18770mn {
    public static final C18770mn A09;
    public int A00;
    public int A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    static {
        C18770mn c18770mn = new C18770mn();
        c18770mn.A01 = Integer.MAX_VALUE;
        c18770mn.A00 = Integer.MAX_VALUE;
        c18770mn.A05 = "  ";
        c18770mn.A03 = "";
        c18770mn.A02 = "";
        c18770mn.A04 = "";
        c18770mn.A07 = true;
        c18770mn.A08 = "".length() == 0;
        c18770mn.A06 = AbstractC18660mc.A00("  ") || AbstractC18660mc.A00("") || AbstractC18660mc.A00("") || AbstractC18660mc.A00("");
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A09 = c18770mn;
    }

    public final void A00(StringBuilder sb, String str) {
        sb.append(str);
        sb.append("bytesPerLine = ");
        sb.append(this.A01);
        sb.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        sb.append('\n');
        sb.append(str);
        sb.append("bytesPerGroup = ");
        sb.append(this.A00);
        sb.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        sb.append('\n');
        sb.append(str);
        sb.append("groupSeparator = \"");
        sb.append(this.A05);
        sb.append("\",");
        sb.append('\n');
        sb.append(str);
        sb.append("byteSeparator = \"");
        sb.append(this.A03);
        sb.append("\",");
        sb.append('\n');
        sb.append(str);
        sb.append("bytePrefix = \"");
        sb.append(this.A02);
        sb.append("\",");
        sb.append('\n');
        sb.append(str);
        sb.append("byteSuffix = \"");
        sb.append(this.A04);
        sb.append("\"");
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BytesHexFormat(");
        sbA0k.append('\n');
        A00(sbA0k, "    ");
        sbA0k.append('\n');
        return AnonymousClass001.A0e(")", sbA0k);
    }
}
