package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import redex.C$StoreFenceHelper;

/* renamed from: X.0md, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C18670md {
    public static final C18670md A03;
    public static final C18670md A04;
    public C18770mn A00;
    public C18680me A01;
    public boolean A02;

    static {
        C18770mn c18770mn = C18770mn.A09;
        C18680me c18680me = C18680me.A05;
        C24750yX.A0J(c18770mn, c18680me);
        C18670md c18670md = new C18670md();
        c18670md.A02 = false;
        c18670md.A00 = c18770mn;
        c18670md.A01 = c18680me;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = c18670md;
        C18670md c18670md2 = new C18670md();
        c18670md2.A02 = true;
        c18670md2.A00 = c18770mn;
        c18670md2.A01 = c18680me;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A04 = c18670md2;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("HexFormat(");
        sbA0k.append('\n');
        sbA0k.append("    upperCase = ");
        sbA0k.append(this.A02);
        sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        sbA0k.append('\n');
        sbA0k.append("    bytes = BytesHexFormat(");
        sbA0k.append('\n');
        this.A00.A00(sbA0k, "        ");
        sbA0k.append('\n');
        sbA0k.append("    ),");
        sbA0k.append('\n');
        sbA0k.append("    number = NumberHexFormat(");
        sbA0k.append('\n');
        this.A01.A00(sbA0k, "        ");
        sbA0k.append('\n');
        sbA0k.append("    )");
        sbA0k.append('\n');
        return AnonymousClass001.A0e(")", sbA0k);
    }
}
