package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.zero.common.zerobalance.ZeroBalanceUrlConfig;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Tmo, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59352Tmo implements InterfaceC60106U8g {
    public int A00;
    public int A01;
    public int A02;
    public Context A03;
    public FbUserSession A04;
    public C0M4 A05;
    public C0M4 A06;
    public ZeroBalanceUrlConfig A07;
    public Integer A08;
    public Map A09;
    public Map A0A;
    public Set A0B;
    public AtomicInteger A0C;

    @Override // p000X.InterfaceC60106U8g
    public void Ccq(SU4 su4, int i) {
        int iOrdinal = su4.ordinal();
        if (iOrdinal == 0) {
            this.A01 = i;
        } else if (iOrdinal == 1) {
            this.A02 = i;
        } else if (iOrdinal == 2) {
            this.A00 = i;
        }
        if (this.A0C.decrementAndGet() == 0) {
            for (InterfaceC60132U9w interfaceC60132U9w : this.A0B) {
                boolean zA05 = ((C40691qE) this.A06.get()).A05("external_zbd");
                int i2 = this.A01;
                int i3 = this.A02;
                if (zA05) {
                    interfaceC60132U9w.CKC(i2, i3, this.A00);
                } else {
                    interfaceC60132U9w.CKB(i2, i3);
                }
            }
        }
    }
}
