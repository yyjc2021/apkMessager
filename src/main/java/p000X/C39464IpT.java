package p000X;

import android.os.Handler;
import java.util.List;

/* renamed from: X.IpT, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39464IpT extends AbstractC40954JZj {
    public Handler A00;
    public JAZ A01;

    @Override // p000X.AbstractC40954JZj
    public void A01() {
        super.A01();
        C18N.A1S(this.A07, 0);
    }

    public void A03() {
        this.A04 = null;
        int i = super.A00;
        if (i >= 0) {
            List list = this.A07;
            if (i < list.size()) {
                int i2 = super.A00;
                int iA06 = AbstractC93754aD.A06(list, i2);
                int iA062 = i2 < AnonymousClass001.A05(list) ? AbstractC93754aD.A06(list, i2 + 1) : this.A05.length();
                String str = this.A05;
                if (iA06 >= str.length() || iA06 >= iA062) {
                    return;
                }
                String strA05 = C24750yX.A05(str, iA06, iA062);
                JPG jpg = this.A02;
                if (jpg != null) {
                    jpg.A00.A03(strA05);
                }
                this.A04 = strA05;
                RunnableC42995KTv runnableC42995KTv = new RunnableC42995KTv(this);
                this.A03 = runnableC42995KTv;
                this.A00.postDelayed(runnableC42995KTv, this.A01.A04 * C18O.A0w(strA05, " ", 0).size());
            }
        }
    }
}
