package p000X;

import android.content.res.Resources;
import com.facebook.messaging.montage.model.art.ArtItem;
import com.facebook.orca.R$color.C01872;

/* loaded from: classes8.dex */
public final class IYu extends AbstractC39215IjL {
    public void A0G(C45761zk c45761zk, ArtItem artItem) throws Resources.NotFoundException {
        int iA04;
        int i;
        int i2;
        C24750yX.A0G(c45761zk, 1);
        EnumC39884IwT enumC39884IwT = artItem.A01;
        if (enumC39884IwT != null) {
            int iOrdinal = enumC39884IwT.ordinal();
            if (iOrdinal == 1) {
                iA04 = c45761zk.A04(EnumC34131dQ.A0n);
                i = C01872._name_removed__res_0x7f1802d1;
                i2 = 2132027148;
            } else if (iOrdinal == 2) {
                iA04 = c45761zk.A04(EnumC34131dQ.A5G);
                i = C01872._name_removed__res_0x7f1802d2;
                i2 = 2132027149;
            } else if (iOrdinal == 3) {
                iA04 = c45761zk.A04(EnumC34131dQ.A5j);
                i = C01872._name_removed__res_0x7f1802de;
                i2 = 2132027141;
            } else if (iOrdinal != 4) {
                iA04 = c45761zk.A04(EnumC34131dQ.A5p);
                i = C01872._name_removed__res_0x7f1802d3;
                i2 = 2132027150;
            } else {
                iA04 = c45761zk.A04(EnumC34131dQ.A0J);
                i = C01872._name_removed__res_0x7f1802de;
                i2 = 2132027142;
            }
            super.A0F(iA04, i, i2);
        }
    }
}
