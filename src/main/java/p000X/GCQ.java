package p000X;

import android.content.UriMatcher;
import android.net.Uri;
import java.util.Map;

/* loaded from: classes7.dex */
public final class GCQ {
    public int A00 = 1;
    public final UriMatcher A01 = new UriMatcher(-1);
    public final Map A02 = AnonymousClass001.A0w();

    public AbstractC34183GBg A00(Uri uri) {
        int iMatch = this.A01.match(uri);
        if (iMatch == -1) {
            throw AnonymousClass002.A05(uri, AnonymousClass000.A00(54), AnonymousClass001.A0k());
        }
        AbstractC34183GBg abstractC34183GBg = (AbstractC34183GBg) AbstractC93744aC.A0h(this.A02, iMatch);
        if (abstractC34183GBg != null) {
            return abstractC34183GBg;
        }
        throw AnonymousClass001.A0P("Table is null?");
    }

    public void A01(AbstractC34183GBg abstractC34183GBg, String str, String str2) {
        int i = this.A00;
        this.A00 = i + 1;
        this.A01.addURI(str, str2, i);
        C18N.A1M(abstractC34183GBg, this.A02, i);
    }
}
