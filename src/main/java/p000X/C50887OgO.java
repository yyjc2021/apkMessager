package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import java.util.Collection;

/* renamed from: X.OgO */
/* loaded from: classes10.dex */
public class C50887OgO extends C79Y {
    public String A00;
    public final C40691qE A01;
    public final InterfaceC12750aj A02;
    public final InterfaceC12750aj A03;
    public final Resources A04;
    public final C5UO A05;
    public final C5UN A06;

    public C50887OgO() {
        Context contextA0H = C18P.A0H();
        C5UN c5un = (C5UN) C272118f.A01(49285);
        C40691qE c40691qE = (C40691qE) C272118f.A01(16674);
        C50879OgG c50879OgG = new C50879OgG(this, 0);
        C50879OgG c50879OgG2 = new C50879OgG(this, 1);
        this.A04 = contextA0H.getResources();
        this.A06 = c5un;
        this.A01 = c40691qE;
        this.A05 = new HVH() { // from class: X.5UO
            public C5UO() {
            }

            @Override // p000X.HVH
            public Class A05() {
                return C54396R3x.class;
            }

            @Override // p000X.HVH
            public /* bridge */ /* synthetic */ void A06(InterfaceC21871Abq interfaceC21871Abq) {
                L0J l0j;
                C54396R3x c54396R3x = (C54396R3x) interfaceC21871Abq;
                C50887OgO c50887OgO = this.A00;
                C5UP c5up = (C5UP) ((C79Y) c50887OgO).A00.get(c54396R3x.A03);
                if (c5up == null || (l0j = c5up.A01) == null) {
                    return;
                }
                int iIntValue = c54396R3x.A01.intValue();
                if (iIntValue == 0) {
                    l0j.BxF(c54396R3x.A02);
                } else if (iIntValue == 1) {
                    l0j.Bt5();
                } else {
                    if (iIntValue != 2) {
                        return;
                    }
                    C0X0 c0x0 = c5up.A00;
                    if (c0x0 != null && C0A8.A01(c0x0) && c54396R3x.A00.ordinal() == 2) {
                        InterfaceC55665RmS interfaceC55665RmS = (InterfaceC55665RmS) c50887OgO.A02.get();
                        Object obj = c54396R3x.A02;
                        String str = c54396R3x.A03;
                        interfaceC55665RmS.Aju(c5up, obj, str).A0x(c5up.A00, str);
                    } else {
                        L0J l0j2 = c5up.A01;
                        if (l0j2 != null) {
                            l0j2.Bt5();
                        }
                    }
                }
                c50887OgO.A00 = null;
            }
        };
        this.A02 = c50879OgG;
        this.A03 = c50879OgG2;
    }

    @Override // p000X.C79Y
    public C09Z A01(C5UP c5up, Object obj, String str) {
        int iIntValue = c5up.A02.intValue();
        if (iIntValue != 1) {
            if (iIntValue != 0) {
                throw AnonymousClass001.A0T("Unsupported dialog");
            }
            this.A00 = str;
            return ((InterfaceC55665RmS) ((this.A01.A06(C18M.A00(30)) ? PfB.UPSELL : PfB.NO_UPSELL).ordinal() != 2 ? this.A02 : this.A03).get()).Aju(c5up, obj, str);
        }
        String str2 = c5up.A05;
        C51753P0l.A01 = str2;
        String str3 = c5up.A03;
        C51753P0l.A00 = str3;
        Bundle bundleA08 = AbstractC51756P0o.A08(PfB.UNKOWN, obj, str, str2, str3);
        C51753P0l c51753P0l = new C51753P0l();
        c51753P0l.setArguments(bundleA08);
        return c51753P0l;
    }

    @Override // p000X.C79Y
    public String A02() {
        return this.A00;
    }

    @Override // p000X.C79Y
    public String A03() {
        return this.A04.getString(2132035693);
    }

    @Override // p000X.C79Y
    public void A04() {
        C5UN c5un = this.A06;
        C5UO c5uo = this.A05;
        Collection collection = (Collection) c5un.A00.get(C54396R3x.class);
        if (collection != null) {
            collection.clear();
        }
        c5un.A09(c5uo);
    }

    @Override // p000X.C79Y
    public boolean A08(String str) {
        return this.A01.A06(str);
    }
}
