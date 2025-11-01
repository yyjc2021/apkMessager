package p000X;

import android.os.Handler;
import java.util.List;

/* renamed from: X.IpS, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39463IpS extends AbstractC40954JZj {
    public Handler A00;
    public JAZ A01;

    public void A03() {
        String strA05 = null;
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
                String strA052 = C24750yX.A05(str, iA06, iA062);
                int i3 = super.A00;
                int iA063 = AbstractC93754aD.A06(list, i3);
                int iA064 = i3 < AnonymousClass001.A05(list) ? AbstractC93754aD.A06(list, i3 + 1) : this.A05.length();
                String str2 = this.A05;
                if (iA063 < str2.length() && iA063 < iA064) {
                    strA05 = C24750yX.A05(str2, iA063, iA064);
                }
                this.A04 = strA05;
                JAZ jaz = this.A01;
                JPG jpg = this.A02;
                if (jpg != null) {
                    jpg.A00.A03(strA052);
                }
                this.A04 = strA052;
                super.A01 = iA062;
                this.A06 = AbstractC93734aB.A18(this.A05, iA062);
                super.A00++;
                RunnableC42996KTw runnableC42996KTw = new RunnableC42996KTw(this);
                this.A03 = runnableC42996KTw;
                this.A00.postDelayed(runnableC42996KTw, jaz.A04 * C18O.A0w(strA052, " ", 0).size());
            }
        }
    }
}
