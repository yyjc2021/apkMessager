package p000X;

import com.facebook.errorreporting.field.ReportFieldString;

/* renamed from: X.0oe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C19760oe implements InterfaceC13230bV {
    public final Integer A00;
    public final InterfaceC13230bV[] A01;

    @Override // p000X.InterfaceC13230bV
    public Integer B1V() {
        return this.A00;
    }

    @Override // p000X.InterfaceC13230bV
    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) {
        for (InterfaceC13230bV interfaceC13230bV : this.A01) {
            try {
                interfaceC13230bV.Chi(c19700oY, enumC20320pd);
            } catch (Throwable th) {
                AbstractC23000uN.A00().C3q(AbstractC19750od.A00(this.A00), th, null);
                ReportFieldString reportFieldString = AbstractC19630oQ.A6t;
                String strA0c = AnonymousClass001.A0c(reportFieldString, c19700oY.A09);
                if (strA0c == null) {
                    strA0c = "";
                }
                c19700oY.A0A(reportFieldString, AbstractC10760Rg.A13(strA0c, "Error: ", AbstractC19750od.A00(interfaceC13230bV.B1V()), ": ", th.getMessage(), "\n"));
            }
        }
    }

    public C19760oe(Integer num, InterfaceC13230bV... interfaceC13230bVArr) {
        this.A00 = num;
        this.A01 = interfaceC13230bVArr;
    }

    @Override // p000X.InterfaceC13230bV
    public /* synthetic */ boolean BRP(Integer num) {
        return false;
    }
}
