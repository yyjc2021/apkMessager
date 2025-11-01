package p000X;

import com.facebook.rsys.netobject.gen.NetObjectSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.KWw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43074KWw implements Runnable {
    public static final String __redex_internal_original_name = "LmsRtssController$updateCarouselItem$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C23943BRu A01;
    public final /* synthetic */ C36556HYj A02;

    public RunnableC43074KWw(C23943BRu c23943BRu, C36556HYj c36556HYj, int i) {
        this.A02 = c36556HYj;
        this.A01 = c23943BRu;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C36556HYj c36556HYj = this.A02;
        NetObjectSession netObjectSession = c36556HYj.A00;
        JTB jtb = c36556HYj.A02;
        if (netObjectSession == null || jtb == null) {
            return;
        }
        long jCreateObjectWithTypeName = netObjectSession.createObjectWithTypeName("carousel_item");
        netObjectSession.getUpdateTime(jCreateObjectWithTypeName);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        netObjectSession.setIntValue(jCreateObjectWithTypeName, AbstractC22358AkJ.A1Z(C0RG.A00.intValue()) ? 1 : 0, this.A01.A00);
        netObjectSession.setIntValue(jCreateObjectWithTypeName, AbstractC22358AkJ.A1Z(C0RG.A01.intValue()) ? 1 : 0, this.A00);
        netObjectSession.publishUpdates();
    }
}
