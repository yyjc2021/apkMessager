package p000X;

import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0rE */
/* loaded from: classes.dex */
public final class C21180rE {
    public AnonymousClass119 A00;
    public C21230rJ A01;
    public final List A02;
    public final List A03;

    public final Integer A01(String str) {
        String str2;
        String strA0x;
        C24750yX.A0G(str, 0);
        AnonymousClass119 anonymousClass119 = this.A00;
        Uri uriA03 = C0C4.A03(anonymousClass119, str, false);
        if (uriA03 == null) {
            str2 = "WebViewUriHandler";
            strA0x = "Uri cannot be parsed so we block it.";
        } else {
            Iterator it = this.A02.iterator();
            while (it.hasNext()) {
                if (((AbstractC18500mL) it.next()).A01(uriA03)) {
                    return C0RG.A00;
                }
            }
            String scheme = uriA03.getScheme();
            String authority = uriA03.getAuthority();
            if (scheme == null) {
                scheme = "cannot parse";
            }
            if (authority == null) {
                authority = "cannot parse";
            }
            str2 = "WebViewUriHandler";
            strA0x = AbstractC10760Rg.A0x("Uri is blocked, scheme: ", scheme, " , authority: ", authority);
        }
        anonymousClass119.CqP(str2, strA0x, null);
        return C0RG.A0C;
    }

    public C21180rE(AnonymousClass119 anonymousClass119, C21230rJ c21230rJ, List list, List list2) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        this.A03 = arrayListA0t;
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        this.A02 = arrayListA0t2;
        arrayListA0t2.addAll(list2);
        arrayListA0t.addAll(list);
        this.A00 = anonymousClass119;
        this.A01 = c21230rJ;
    }

    public final Integer A00(Context context, String str) {
        C24750yX.A0I(context, str);
        AnonymousClass119 anonymousClass119 = this.A00;
        Uri uriA03 = C0C4.A03(anonymousClass119, str, false);
        if (uriA03 == null) {
            anonymousClass119.CqP("WebViewUriHandler", "Uri cannot be parsed so we block it.", null);
            return C0RG.A0C;
        }
        Iterator it = this.A03.iterator();
        while (it.hasNext()) {
            if (((InterfaceC15950gF) it.next()).Bd4(context, uriA03)) {
                return C0RG.A01;
            }
        }
        return A01(str);
    }
}
