package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.GKu */
/* loaded from: classes7.dex */
public final class C34380GKu {
    public FUV A00;
    public final C77713jH A01;
    public final C34242GEl A02;

    public C34380GKu() {
        C77713jH c77713jH = (C77713jH) C272118f.A01(32774);
        C34242GEl c34242GEl = (C34242GEl) C272118f.A01(100864);
        this.A01 = c77713jH;
        this.A02 = c34242GEl;
    }

    private FUV A00(FUV fuv, FUV fuv2) {
        List list;
        if (fuv2 == null) {
            return fuv;
        }
        if (fuv == null) {
            return fuv2;
        }
        H2G h2g = fuv2.A00;
        List<H3K> list2 = fuv.A00.deliveryReceipts;
        HashMap mapA0w = AnonymousClass001.A0w();
        for (H3K h3k : list2) {
            mapA0w.put(C34242GEl.A00(h3k), h3k);
        }
        for (H3K h3k2 : h2g.deliveryReceipts) {
            ThreadKey threadKeyA00 = C34242GEl.A00(h3k2);
            H3K h3k3 = (H3K) mapA0w.get(threadKeyA00);
            if (h3k3 != null) {
                if (h3k3.watermarkTimestamp.longValue() < h3k2.watermarkTimestamp.longValue()) {
                    list = h3k3.messageIds;
                } else {
                    list = h3k2.messageIds;
                    h3k2 = h3k3;
                }
                LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
                linkedHashSetA1B.addAll(list);
                linkedHashSetA1B.addAll(h3k2.messageIds);
                Long l = h3k2.messageSenderFbid;
                Long l2 = h3k2.watermarkTimestamp;
                Long l3 = h3k2.threadFbid;
                ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) linkedHashSetA1B);
                Long l4 = h3k2.messageRecipientFbid;
                Boolean bool = h3k2.isGroupThread;
                ImmutableList immutableListM410of = ImmutableList.m410of();
                String str = h3k2.traceId;
                String str2 = h3k2.edgeId;
                String str3 = h3k2.requestId;
                h3k2 = new H3K();
                h3k2.messageSenderFbid = l;
                h3k2.watermarkTimestamp = l2;
                h3k2.threadFbid = l3;
                h3k2.messageIds = immutableListCopyOf;
                h3k2.messageRecipientFbid = l4;
                h3k2.isGroupThread = bool;
                h3k2.adPageMessageTypes = immutableListM410of;
                h3k2.traceId = str;
                h3k2.edgeId = str2;
                h3k2.requestId = str3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            mapA0w.put(threadKeyA00, h3k2);
        }
        ImmutableList immutableListCopyOf2 = ImmutableList.copyOf(mapA0w.values());
        Long lValueOf = Long.valueOf(AbstractC09130Jc.A00());
        String strA0k = fuv2.A00.source;
        String str4 = fuv.A00.source;
        if (!strA0k.equals(str4)) {
            strA0k = AbstractC10760Rg.A0k(strA0k, "/", str4);
        }
        H2G h2g2 = new H2G();
        h2g2.deliveryReceipts = immutableListCopyOf2;
        h2g2.batchId = lValueOf;
        h2g2.source = strA0k;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.addAll(fuv.A01);
        ImmutableList immutableListA02 = C1C4.A02(builder, fuv2.A01);
        FUV fuv3 = new FUV();
        fuv3.A00 = h2g2;
        fuv3.A01 = immutableListA02;
        return fuv3;
    }

    public synchronized FUV A01(H2G h2g) {
        FUV fuv;
        FUV fuvA00;
        if (h2g != null) {
            ImmutableList immutableListM410of = ImmutableList.m410of();
            fuv = new FUV();
            fuv.A00 = h2g;
            fuv.A01 = immutableListM410of;
        } else {
            fuv = null;
        }
        fuvA00 = A00(this.A00, fuv);
        this.A00 = null;
        return fuvA00;
    }

    public synchronized void A02(FUV fuv) {
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.addAll(fuv.A01);
        H2G h2g = fuv.A00;
        ImmutableList immutableListA14 = ECF.A14(builder, h2g.batchId);
        FUV fuv2 = new FUV();
        fuv2.A00 = h2g;
        fuv2.A01 = immutableListA14;
        this.A00 = A00(this.A00, fuv2);
    }
}
