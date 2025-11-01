package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.4Vn */
/* loaded from: classes3.dex */
public class C4Vn implements InterfaceC93224Yi {
    public int A00;
    public int A02;
    public AbstractC92694Vo A05;
    public InterfaceC93224Yi A03 = null;
    public boolean A09 = false;
    public boolean A0A = false;
    public Integer A06 = C0RG.A00;
    public int A01 = 1;
    public C4OG A04 = null;
    public boolean A0B = false;
    public List A07 = AnonymousClass001.A0t();
    public List A08 = AnonymousClass001.A0t();

    public C4Vn(AbstractC92694Vo abstractC92694Vo) {
        this.A05 = abstractC92694Vo;
    }

    public static void A00(C4Vn c4Vn, Object obj) {
        c4Vn.A07.add(obj);
    }

    public void A01() {
        this.A08.clear();
        this.A07.clear();
        this.A0B = false;
        this.A02 = 0;
        this.A0A = false;
        this.A09 = false;
    }

    public void A02(int i) {
        if (this.A0B) {
            return;
        }
        this.A0B = true;
        this.A02 = i;
        Iterator it = this.A07.iterator();
        while (it.hasNext()) {
            ((InterfaceC93224Yi) it.next()).DHV();
        }
    }

    @Override // p000X.InterfaceC93224Yi
    public void DHV() {
        List<C4Vn> list = this.A08;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!((C4Vn) it.next()).A0B) {
                return;
            }
        }
        this.A0A = true;
        InterfaceC93224Yi interfaceC93224Yi = this.A03;
        if (interfaceC93224Yi != null) {
            interfaceC93224Yi.DHV();
        }
        if (this.A09) {
            this.A05.DHV();
            return;
        }
        C4Vn c4Vn = null;
        int i = 0;
        for (C4Vn c4Vn2 : list) {
            if (!(c4Vn2 instanceof C4OG)) {
                i++;
                c4Vn = c4Vn2;
            }
        }
        if (c4Vn != null && i == 1 && c4Vn.A0B) {
            C4OG c4og = this.A04;
            if (c4og != null) {
                if (!c4og.A0B) {
                    return;
                } else {
                    this.A00 = this.A01 * c4og.A02;
                }
            }
            A02(c4Vn.A02 + this.A00);
        }
        InterfaceC93224Yi interfaceC93224Yi2 = this.A03;
        if (interfaceC93224Yi2 != null) {
            interfaceC93224Yi2.DHV();
        }
    }

    public String toString() {
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A05.A02.A0n);
        sbA0k.append(":");
        switch (this.A06.intValue()) {
            case 0:
                str = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                break;
            case 1:
                str = "HORIZONTAL_DIMENSION";
                break;
            case 2:
                str = "VERTICAL_DIMENSION";
                break;
            case 3:
                str = "LEFT";
                break;
            case 4:
                str = "RIGHT";
                break;
            case 5:
                str = "TOP";
                break;
            case 6:
                str = "BOTTOM";
                break;
            default:
                str = "BASELINE";
                break;
        }
        sbA0k.append(str);
        sbA0k.append("(");
        sbA0k.append(this.A0B ? Integer.valueOf(this.A02) : "unresolved");
        sbA0k.append(") <t=");
        sbA0k.append(this.A08.size());
        sbA0k.append(":d=");
        sbA0k.append(this.A07.size());
        return AnonymousClass001.A0e(">", sbA0k);
    }
}
