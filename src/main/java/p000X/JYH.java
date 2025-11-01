package p000X;

import android.content.Context;
import android.os.PowerManager;
import com.facebook.common.network.FbNetworkManager;
import java.util.List;

/* loaded from: classes8.dex */
public final class JYH {
    public Context A00;
    public PowerManager A01;
    public C99234kL A02;
    public FbNetworkManager A03;
    public C0M4 A04;
    public InterfaceC76673fl A05;
    public List A06;
    public boolean A07;

    private synchronized void A00() {
        List list = this.A06;
        list.clear();
        String strBGI = C18N.A0Q(this.A04).BGI(C51042Np.A04, "");
        if (!strBGI.matches("([01][01])*")) {
            strBGI = "";
        }
        int i = 0;
        while (true) {
            boolean z = true;
            if (i < (strBGI.length() / 2) * 2) {
                boolean zA1P = AnonymousClass001.A1P(strBGI.charAt(i), 49);
                if (strBGI.charAt(i + 1) != '1') {
                    z = false;
                }
                list.add(new C40767JRm(this, zA1P, z));
                i += 2;
            } else {
                this.A07 = true;
            }
        }
    }

    public synchronized Integer A01() {
        Integer num;
        if (!this.A07) {
            AbstractC36437HSs.A1Q(this.A05);
            A00();
        }
        List<C40767JRm> list = this.A06;
        if (list.size() < 50) {
            num = C0RG.A0C;
        } else {
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            for (C40767JRm c40767JRm : list) {
                if (c40767JRm.A00) {
                    i3++;
                    if (c40767JRm.A01) {
                        i4++;
                    }
                } else {
                    i++;
                    if (c40767JRm.A01) {
                        i2++;
                    }
                }
            }
            if (i < 10) {
                num = C0RG.A0C;
            } else {
                double d = (i2 * 1.0d) / i;
                if (d > 0.18d) {
                    num = C0RG.A01;
                } else if (i3 < 10) {
                    num = C0RG.A0C;
                } else {
                    double d2 = (i4 * 1.0d) / i3;
                    num = (d2 >= 0.5d && d2 / d > 5.0d) ? C0RG.A00 : C0RG.A0C;
                }
            }
        }
        return num;
    }

    public synchronized void A02(boolean z, boolean z2) {
        AbstractC36437HSs.A1Q(this.A05);
        if (!this.A07) {
            A00();
        }
        if (!this.A03.A0P() && !this.A01.isPowerSaveMode()) {
            C99234kL c99234kL = this.A02;
            if (c99234kL.A01() >= 0.0f && !c99234kL.A04(20)) {
                List list = this.A06;
                list.add(new C40767JRm(this, z, z2));
                if (list.size() > 100) {
                    list.remove(0);
                }
                StringBuilder sbA0k = AnonymousClass001.A0k();
                for (C40767JRm c40767JRm : this.A06) {
                    char c = '1';
                    sbA0k.append(c40767JRm.A00 ? '1' : '0');
                    if (!c40767JRm.A01) {
                        c = '0';
                    }
                    sbA0k.append(c);
                }
                C48c c48cA0V = C18P.A0V(this.A04);
                c48cA0V.CkF(C51042Np.A04, sbA0k.toString());
                c48cA0V.commit();
            }
        }
    }
}
