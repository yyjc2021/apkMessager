package p000X;

import android.content.Context;
import com.facebook.orca.R$color.C01872;
import java.util.BitSet;

/* renamed from: X.BZj */
/* loaded from: classes6.dex */
public final class C24062BZj extends AbstractC88894Cm {
    public C41681s6 A00;
    public C25493BxV A01;
    public BitSet A02;
    public String[] A03;

    public static int A06(Context context, C45761zk c45761zk, C24062BZj c24062BZj, int i, int i2) {
        String string = context.getString(i);
        C25493BxV c25493BxV = c24062BZj.A01;
        c25493BxV.A09 = string;
        BitSet bitSet = c24062BZj.A02;
        bitSet.set(3);
        c25493BxV.A00 = i2;
        bitSet.set(11);
        c24062BZj.A01.A01 = c45761zk.A0A(EnumC34131dQ.A4w, context.getColor(C01872._name_removed__res_0x7f1802d4));
        c24062BZj.A02.set(4);
        c24062BZj.A01.A02 = c45761zk.A0A(EnumC34131dQ.A27, context.getColor(C01872._name_removed__res_0x7f1802d4));
        return C01872._name_removed__res_0x7f1802d4;
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 15);
        A0D();
        return this.A01;
    }
}
