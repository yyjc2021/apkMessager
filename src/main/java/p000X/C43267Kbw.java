package p000X;

import android.app.Activity;
import java.util.Map;

/* renamed from: X.Kbw */
/* loaded from: classes8.dex */
public final class C43267Kbw implements InterfaceC50554OYg {
    public final Activity A00;
    public final String A01;
    public final String A02;
    public final Map A03;
    public final OXP A04;

    public C43267Kbw(C37754Hwu c37754Hwu, Map map, C03G c03g) {
        String str;
        this.A00 = c37754Hwu.requireActivity();
        this.A04 = new C43268Kbx(c37754Hwu);
        String str2 = c37754Hwu.A02;
        if (str2 == null) {
            str = "appId";
        } else {
            this.A01 = str2;
            Object obj = c03g.element;
            if (obj != null) {
                this.A02 = (String) obj;
                this.A03 = map;
                return;
            }
            str = "flow";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC50554OYg
    public Activity AXY() {
        return this.A00;
    }

    @Override // p000X.InterfaceC50554OYg
    public String Abp() {
        return this.A01;
    }

    @Override // p000X.InterfaceC50554OYg
    public String Abq() {
        return this.A02;
    }

    @Override // p000X.InterfaceC50554OYg
    public Map Abu() {
        return this.A03;
    }

    @Override // p000X.InterfaceC50554OYg
    public OXP AfH() {
        return this.A04;
    }

    @Override // p000X.InterfaceC50554OYg
    public boolean BE8() {
        return true;
    }
}
