package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.orca.R;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Gjn, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35056Gjn implements InterfaceC182638if {
    public int A00;
    public int A01;
    public C0M4 A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public ThreadKey A07;
    public ThreadSummary A08;
    public ImmutableList A09;
    public ImmutableList A0A;
    public String A0B;

    @Override // p000X.InterfaceC182638if
    public ImmutableList AnY() throws Resources.NotFoundException {
        String strA0r;
        ImmutableList immutableListM410of;
        String quantityString;
        ImmutableList immutableList = this.A09;
        if (immutableList.isEmpty()) {
            ThreadSummary threadSummary = this.A08;
            if (C2TH.A08(threadSummary)) {
                quantityString = AbstractC22360AkL.A0r(ECK.A0C(this.A02), this.A01, R.plurals._name_removed__res_0x7f12002d);
            } else {
                if (C2TH.A07(threadSummary)) {
                    int i = (int) threadSummary.A0E;
                    if (i != 0) {
                        Integer numValueOf = Integer.valueOf(i);
                        C0M4 c0m4 = this.A02;
                        quantityString = ECK.A0C(c0m4).getQuantityString(R.plurals._name_removed__res_0x7f12002c, i, C0RB.A00(C18N.A0F((Context) c0m4.get()), numValueOf, Integer.valueOf(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), true, true, false));
                    }
                } else if ((!C273418w.A0K(this.A04) || this.A0A.isEmpty()) && !AbstractC93754aD.A1Y(this.A05)) {
                    int i2 = this.A00;
                    Resources resourcesA0C = ECK.A0C(this.A02);
                    if (i2 > 0) {
                        strA0r = AbstractC22360AkL.A0r(resourcesA0C, i2, R.plurals._name_removed__res_0x7f120029);
                    } else {
                        C273418w.A0G(this.A03);
                        strA0r = AbstractC22360AkL.A0r(resourcesA0C, this.A01, R.plurals._name_removed__res_0x7f12002a);
                    }
                    ImmutableList immutableListM411of = ImmutableList.m411of((Object) strA0r);
                    C24750yX.A0F(immutableListM411of);
                    return immutableListM411of;
                }
                immutableListM410of = ImmutableList.m410of();
            }
            immutableListM410of = ImmutableList.m411of((Object) quantityString);
        } else {
            immutableListM410of = C1C4.A02(ImmutableList.builder(), immutableList);
        }
        C24750yX.A0C(immutableListM410of);
        return immutableListM410of;
    }

    @Override // p000X.InterfaceC182638if
    public CharSequence Axk() {
        Resources resourcesA0C;
        int i;
        if (C273418w.A0K(this.A04)) {
            C273418w.A0G(this.A06);
            return null;
        }
        ThreadSummary threadSummary = this.A08;
        if (C2TH.A08(threadSummary)) {
            resourcesA0C = ECK.A0C(this.A02);
            i = 2132020841;
        } else {
            boolean zA07 = C2TH.A07(threadSummary);
            resourcesA0C = ECK.A0C(this.A02);
            if (!zA07) {
                return AbstractC93744aC.A0l(resourcesA0C, this.A0B, 2132020826);
            }
            i = 2132031167;
        }
        return resourcesA0C.getString(i);
    }
}
