package p000X;

import com.facebook.messaging.montage.model.MontageBucket;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.Gmt, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35208Gmt implements HQ6 {
    public final /* synthetic */ EI1 A00;

    public C35208Gmt(EI1 ei1) {
        this.A00 = ei1;
    }

    @Override // p000X.HQ6
    public void CNr() {
    }

    @Override // p000X.HQ6
    public void CNs(List list) {
        EI1 ei1 = this.A00;
        ei1.A0G = list;
        EOP eop = ei1.A08;
        if (eop != null) {
            MontageBucket montageBucket = ei1.A05;
            eop.A06 = list;
            eop.A04 = montageBucket;
            AbstractC17590kg.A00(eop, 889470705);
        }
    }

    @Override // p000X.HQ6
    public void CNt(List list) {
        if (list.isEmpty()) {
            return;
        }
        EI1 ei1 = this.A00;
        ei1.A0F = list;
        EOu eOu = ei1.A09;
        if (eOu != null) {
            int i = ei1.A01;
            ImmutableList immutableList = ei1.A0B;
            C4G6 c4g6 = ei1.A0C;
            List list2 = eOu.A0B;
            list2.clear();
            list2.addAll(list);
            eOu.A00 = i;
            eOu.A0A = immutableList;
            eOu.A08 = c4g6;
            EOu.A00(eOu);
            eOu.A07();
        }
    }
}
