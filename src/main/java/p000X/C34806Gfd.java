package p000X;

import android.view.View;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gfd, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34806Gfd implements InterfaceC36419HRz {
    public String A02;
    public String A03;
    public String A01 = null;
    public View.OnClickListener A00 = null;

    public C34806Gfd(String str, String str2) {
        this.A03 = str;
        this.A02 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.HMP
    public Object A3e(InterfaceC36399HQz interfaceC36399HQz, Object obj) {
        return interfaceC36399HQz.DKf(this, obj);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("header: ");
        sbA0k.append(this.A03);
        String str = this.A02;
        if (str != null) {
            sbA0k.append(", key: ");
            sbA0k.append(str);
        }
        return sbA0k.toString();
    }
}
