package p000X;

import android.net.Uri;
import redex.C$StoreFenceHelper;

/* renamed from: X.GsY, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35454GsY implements InterfaceC36310HNl {
    public Uri A00;
    public C7JN A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    public C35454GsY(String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        Uri uriA04;
        if (str == null) {
            uriA04 = null;
        } else {
            try {
                uriA04 = C0C4.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused) {
                uriA04 = null;
            }
        }
        this.A00 = uriA04;
        this.A04 = str2;
        this.A03 = str3;
        this.A05 = str4;
        this.A02 = str6;
        this.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC36310HNl
    public String getId() {
        return "LINK_PREVIEW_ID";
    }

    public C35454GsY(String str, String str2, String str3, String str4, String str5) {
        this(str, str2, str3, str4, "", str5, false);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
