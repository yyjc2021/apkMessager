package p000X;

import com.facebook.quicklog.QuickEventImpl;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes10.dex */
public final class P40 extends AbstractC882549g {
    public final C0M4 A00 = C271818c.A00(147632);

    public static void A00(QuickEventImpl quickEventImpl, String str, int i, int i2) {
        quickEventImpl.B04().A02(str, i - i2);
    }

    @Override // p000X.AbstractC882549g
    public /* bridge */ /* synthetic */ Object A02() {
        QKW qkw = new QKW();
        C0M4 c0m4 = this.A00;
        qkw.A02 = ((C5YY) c0m4.get()).A02.get();
        qkw.A01 = ((C5YY) c0m4.get()).A01.get();
        qkw.A00 = ((C5YY) c0m4.get()).A00.get();
        qkw.A06 = ((C5YY) c0m4.get()).A06.get();
        qkw.A04 = ((C5YY) c0m4.get()).A04.get();
        qkw.A05 = ((C5YY) c0m4.get()).A05.get();
        qkw.A03 = ((C5YY) c0m4.get()).A03.get();
        return qkw;
    }

    @Override // p000X.C4J1
    public /* bridge */ /* synthetic */ ListenableFuture ANI(QuickEventImpl quickEventImpl, Object obj, Object obj2) {
        QKW qkw = (QKW) obj;
        QKW qkw2 = (QKW) obj2;
        if (qkw != null && qkw2 != null) {
            A00(quickEventImpl, "total_ct", qkw2.A02, qkw.A02);
            A00(quickEventImpl, "outlier_ct", qkw2.A01, qkw.A01);
            A00(quickEventImpl, "fail_ct", qkw2.A00, qkw.A00);
            A00(quickEventImpl, "500_ct", qkw2.A06, qkw.A06);
            A00(quickEventImpl, "slow_ct", qkw2.A04, qkw.A04);
            A00(quickEventImpl, "3k_ct", qkw2.A05, qkw.A05);
            A00(quickEventImpl, "10k_ct", qkw2.A03, qkw.A03);
        }
        return C1FJ.A01;
    }

    @Override // p000X.C4J1
    public String B84() {
        return "image_stats";
    }

    @Override // p000X.C4J1
    public int B85() {
        return 53;
    }

    @Override // p000X.C4J1
    public Class BEY() {
        return QKW.class;
    }

    @Override // p000X.C4J1
    public boolean BWv(C31081Rc c31081Rc) {
        return false;
    }
}
