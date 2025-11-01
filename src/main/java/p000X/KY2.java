package p000X;

import com.facebook.rsys.netobject.gen.NetObjectSession;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KY2 implements Runnable {
    public static final String __redex_internal_original_name = "LmsRtssController$sendDataMessageToPeers$1";
    public final /* synthetic */ C23943BRu A00;
    public final /* synthetic */ C36556HYj A01;
    public final /* synthetic */ List A02;
    public final /* synthetic */ byte[] A03;

    public KY2(C23943BRu c23943BRu, C36556HYj c36556HYj, List list, byte[] bArr) {
        this.A01 = c36556HYj;
        this.A03 = bArr;
        this.A00 = c23943BRu;
        this.A02 = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C36556HYj c36556HYj = this.A01;
        byte[] bArr = this.A03;
        int i = this.A00.A00;
        EB3 eb3 = c36556HYj.A01;
        C24750yX.A0G(eb3, 2);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int iAzz = eb3.Azz();
        int i2 = 256000 - iAzz;
        int length = bArr.length;
        int iA07 = AbstractC36435HSq.A07(length / i2);
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            int i5 = i2 + i3;
            if (i5 > length) {
                i5 = length;
            }
            try {
                SeV seV = new SeV();
                seV.A00 = new byte[(i5 - i3) + iAzz];
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                eb3.A67(seV, new byte[]{(byte) ((i >> 24) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 8) & 255), (byte) (i & 255)}, i4, iA07);
                System.arraycopy(bArr, i3, seV.A00, iAzz, i5 - i3);
                arrayListA0t.add(seV);
                i3 += i2;
                i4++;
            } catch (Exception e) {
                C78333kU.A00.A05("LmsMediaChunker", "Error chunking image", e);
            }
        }
        C78333kU.A00.A05("LmsMediaChunker", AbstractC10760Rg.A0V("chunked image. Total size: ", length), null);
        List list = this.A02;
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            SeV seV2 = (SeV) it.next();
            NetObjectSession netObjectSession = c36556HYj.A00;
            if (netObjectSession != null) {
                netObjectSession.sendRawData(2, AnonymousClass001.A0v(list), seV2.A00);
            }
        }
    }
}
