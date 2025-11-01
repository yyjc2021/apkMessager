package p000X;

import android.content.res.Resources;
import com.facebook.messaging.montage.model.art.ArtItem;
import com.facebook.orca.R$color.C01872;

/* loaded from: classes8.dex */
public final class IYv extends AbstractC39215IjL {
    public void A0G(C45761zk c45761zk, ArtItem artItem) throws Resources.NotFoundException {
        int iA04;
        int i;
        int i2;
        C24750yX.A0G(c45761zk, 1);
        EnumC39878IwN enumC39878IwN = artItem.A03;
        if (enumC39878IwN != null) {
            int iOrdinal = enumC39878IwN.ordinal();
            if (iOrdinal == 1) {
                iA04 = c45761zk.A04(EnumC34131dQ.A22);
                i = C01872._name_removed__res_0x7f1802d5;
                i2 = 2132027156;
            } else if (iOrdinal == 3) {
                iA04 = c45761zk.A04(EnumC34131dQ.A11);
                i = C01872._name_removed__res_0x7f1802ca;
                i2 = 2132027144;
            } else if (iOrdinal != 0) {
                iA04 = c45761zk.A04(EnumC34131dQ.A1T);
                i = C01872._name_removed__res_0x7f1802d5;
                i2 = 2132027145;
            } else {
                iA04 = c45761zk.A04(EnumC34131dQ.A5l);
                i = C01872._name_removed__res_0x7f1802d1;
                i2 = 2132027147;
            }
            super.A0F(iA04, i, i2);
        }
    }
}
