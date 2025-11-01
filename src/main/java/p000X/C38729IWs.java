package p000X;

import com.facebook.litho.annotations.Comparable;
import com.google.common.base.Preconditions;
import java.util.Set;

/* renamed from: X.IWs */
/* loaded from: classes8.dex */
public final class C38729IWs extends AbstractC64162vT {

    @Comparable(type = 13)
    public InterfaceC44121KrR A00;

    @Comparable(type = 13)
    public C41677Jlc A01;

    @Comparable(type = 13)
    public String A02;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        C1287464t c1287464t;
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == 0) {
            c1287464t = new C1287464t();
            c1287464t.A00 = this.A00;
            J82 j82 = (J82) objArr[0];
            C41677Jlc c41677Jlc = (C41677Jlc) objArr[2];
            int i2 = j82.A00;
            String strA05 = IVY.A05(i2);
            if (i2 - ((int) AnonymousClass001.A06()) <= 0) {
                Object obj = c1287464t.A00;
                Preconditions.checkNotNull(obj);
                c41677Jlc.A01((InterfaceC44121KrR) obj);
            }
            this.A02 = strA05;
        } else {
            if (i != 1) {
                return;
            }
            c1287464t = new C1287464t();
            Object kfp = this.A00;
            c1287464t.A00 = kfp;
            C41681s6 c41681s6 = (C41681s6) objArr[0];
            C41677Jlc c41677Jlc2 = (C41677Jlc) objArr[1];
            J82 j822 = (J82) objArr[2];
            JOC joc = (JOC) objArr[3];
            if (kfp == null) {
                kfp = new KFP(c41681s6, joc, c41677Jlc2, j822);
                c1287464t.A00 = kfp;
            }
            Preconditions.checkNotNull(kfp);
            synchronized (c41677Jlc2) {
                Set set = c41677Jlc2.A01;
                set.add(kfp);
                if (set.size() == 1) {
                    C41677Jlc.A00(c41677Jlc2);
                }
            }
        }
        this.A00 = (InterfaceC44121KrR) c1287464t.A00;
    }
}
