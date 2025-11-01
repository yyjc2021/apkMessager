package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.9IO, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9IO extends C0JW implements InterfaceC118405he {

    /* renamed from: $t */
    public final int f683$t;
    public final String A00;

    @NeverInline
    public C9IO(String str, int i) {
        this.f683$t = i;
        switch (i) {
            case 0:
            case 2:
            case 3:
            case 4:
            case 6:
                C24750yX.A0G(str, 1);
                break;
        }
        this.A00 = str;
    }

    public boolean equals(Object obj) {
        int i;
        switch (this.f683$t) {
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
            default:
                if (this == obj) {
                    return true;
                }
                i = 6;
                break;
        }
        if (!(obj instanceof C9IO)) {
            return false;
        }
        C9IO c9io = (C9IO) obj;
        return c9io.f683$t == i && C24750yX.areEqual(this.A00, c9io.A00);
    }

    public int hashCode() {
        int i = this.f683$t;
        String str = this.A00;
        switch (i) {
            case 1:
            case 5:
                if (str == null) {
                    return 0;
                }
                break;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k;
        String str;
        switch (this.f683$t) {
            case 3:
                sbA0k = AnonymousClass001.A0k();
                str = "MessageSendFailStateMetadata(failureMessage=";
                break;
            case 4:
                sbA0k = AnonymousClass001.A0k();
                str = "XmaSnippetMetadata(snippetText=";
                break;
            default:
                return super.toString();
        }
        sbA0k.append(str);
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }
}
