package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.0me, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C18680me {
    public static final C18680me A05;
    public int A00;
    public String A01;
    public String A02;
    public boolean A03;
    public boolean A04;

    static {
        C18680me c18680me = new C18680me();
        c18680me.A01 = "";
        c18680me.A02 = "";
        c18680me.A00 = 1;
        c18680me.A04 = AnonymousClass001.A1O("".length());
        c18680me.A03 = AbstractC18660mc.A00("") || AbstractC18660mc.A00("");
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A05 = c18680me;
    }

    public final void A00(StringBuilder sb, String str) {
        sb.append(str);
        sb.append("prefix = \"");
        sb.append(this.A01);
        sb.append("\",");
        sb.append('\n');
        sb.append(str);
        sb.append("suffix = \"");
        sb.append(this.A02);
        sb.append("\",");
        sb.append('\n');
        sb.append(str);
        sb.append("removeLeadingZeros = ");
        sb.append(false);
        sb.append(',');
        sb.append('\n');
        sb.append(str);
        sb.append("minLength = ");
        sb.append(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("NumberHexFormat(");
        sbA0k.append('\n');
        A00(sbA0k, "    ");
        sbA0k.append('\n');
        return AnonymousClass001.A0e(")", sbA0k);
    }
}
