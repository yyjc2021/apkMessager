package p000X;

import android.app.Application;
import com.facebook.errorreporting.field.ReportFieldString;
import java.io.File;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.0sw */
/* loaded from: classes.dex */
public final class C22200sw implements InterfaceC21720s7 {
    public final Application A00;

    @Override // p000X.InterfaceC21720s7
    public void A7l(C20970qr c20970qr, Integer num) {
        C24750yX.A0G(num, 0);
        C24750yX.A0G(c20970qr, 1);
        if (num == C0RG.A0C || num == C0RG.A0j || num == C0RG.A1O || num == C0RG.A0Y) {
            c20970qr.A06(AbstractC20300pb.A00() ? EnumC20320pd.LARGE_REPORT : EnumC20320pd.CRITICAL_REPORT, new InterfaceC20940qo() { // from class: X.10I
                @Override // p000X.InterfaceC20940qo
                public /* bridge */ /* synthetic */ Object AJC(C21070r1 c21070r1) {
                    C24750yX.A0G(c21070r1, 0);
                    HashSet hashSetA04 = c21070r1.A05().A04();
                    int size = hashSetA04.size();
                    File[] fileArr = new File[size];
                    Iterator it = hashSetA04.iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        fileArr[i] = c21070r1.A05().A03(AnonymousClass001.A0h(it));
                        i++;
                    }
                    ReportFieldString reportFieldString = C19980p2.A02;
                    C04f c04fA00 = C04f.A00();
                    File[] fileArr2 = (File[]) Arrays.copyOf(fileArr, size);
                    C19980p2 c19980p2 = new C19980p2();
                    c19980p2.A00 = c04fA00;
                    c19980p2.A01 = fileArr2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c19980p2;
                }
            });
        }
    }

    @Override // p000X.InterfaceC21720s7
    public void A7m(C0r3 c0r3, C21710s6 c21710s6) {
        C24750yX.A0G(c0r3, 1);
        c0r3.A02(new C18H(this, 3));
    }

    public C22200sw(Application application) {
        this.A00 = application;
    }
}
