package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.9Hl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C194969Hl extends C0JW {

    /* renamed from: $t */
    public final int f672$t;
    public final Object A00;

    public C194969Hl(C9DC c9dc) {
        this.f672$t = 6;
        this.A00 = c9dc;
    }

    @NeverInline
    public static boolean A00(int i, Object obj) {
        return (obj instanceof C194969Hl) && ((C194969Hl) obj).f672$t == i;
    }

    public boolean equals(Object obj) {
        int i;
        switch (this.f672$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                break;
            case 1:
                if (this == obj) {
                    return true;
                }
                i = 1;
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                i = 2;
                break;
            case 3:
                if (this == obj) {
                    return true;
                }
                i = 3;
                break;
            case 4:
                if (this == obj) {
                    return true;
                }
                i = 4;
                break;
            case 5:
                if (this == obj) {
                    return true;
                }
                i = 5;
                break;
            case 6:
                if (this == obj) {
                    return true;
                }
                i = 6;
                break;
            default:
                if (this == obj) {
                    return true;
                }
                i = 7;
                break;
        }
        return A00(i, obj) && C24750yX.areEqual(this.A00, ((C194969Hl) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        String str;
        int i = this.f672$t;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        switch (i) {
            case 0:
                str = "RichResponseXmaBlockLatexSection(blockLatex=";
                break;
            case 1:
                str = "RichResponseXmaCodeSection(codeBlock=";
                break;
            case 2:
                str = "RichResponseXmaHScrollSection(attachments=";
                break;
            case 3:
                str = "RichResponseXmaMediaSection(media=";
                break;
            case 4:
                str = "RichResponseXmaRichTextSection(richTextParams=";
                break;
            case 5:
                str = "RichResponseXmaTableSection(table=";
                break;
            case 6:
                str = "RichResponseXmaUnifiedResponse(response=";
                break;
            default:
                str = "RichResponseXmaVStackSection(attachments=";
                break;
        }
        sbA0k.append(str);
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    public C194969Hl(Object obj, int i) {
        this.f672$t = i;
        this.A00 = obj;
    }
}
