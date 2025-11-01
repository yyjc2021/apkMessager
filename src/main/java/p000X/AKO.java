package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.publicchats.messageaspage.components.JoinAsPageForUnjoinedChannelBottomsheet;
import com.facebook.xapp.messaging.feature.threadpreview.params.ThreadPreviewParams;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnDataFetchRenderStart;
import java.util.List;

/* loaded from: classes5.dex */
public final class AKO implements InterfaceC30531Og {
    public boolean A00;
    public boolean A01;
    public final ThreadKey A02;
    public final HeterogeneousMap A03;
    public final InterfaceC90084Ig A04;

    public AKO(ThreadKey threadKey, HeterogeneousMap heterogeneousMap, InterfaceC90084Ig interfaceC90084Ig) {
        C18Q.A0W(interfaceC90084Ig, heterogeneousMap, threadKey);
        this.A04 = interfaceC90084Ig;
        this.A03 = heterogeneousMap;
        this.A02 = threadKey;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d3, code lost:
    
        if (r12.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadNoLongerVisible") != false) goto L48;
     */
    @Override // p000X.InterfaceC30531Og
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        ThreadPreviewParams threadPreviewParams;
        C9HN c9hn;
        InterfaceC21908AcS interfaceC21908AcS;
        InterfaceC164647mX interfaceC164647mX;
        C9II c9ii;
        C0X0 c0x0BjJ;
        boolean zA0Q = C24750yX.A0Q(0, interfaceC872644c, str);
        switch (str.hashCode()) {
            case -798010397:
                if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnDataFetchRenderStart")) {
                    OnDataFetchRenderStart onDataFetchRenderStart = (OnDataFetchRenderStart) interfaceC872644c;
                    C24750yX.A0G(onDataFetchRenderStart, 0);
                    if (!this.A01 || this.A00 || (threadPreviewParams = (ThreadPreviewParams) this.A03.A00(ThreadPreviewParams.A04)) == null || threadPreviewParams.A00 != 153 || threadPreviewParams.A03) {
                        return;
                    }
                    InterfaceC22249AiT interfaceC22249AiT = onDataFetchRenderStart.A00;
                    if (!interfaceC22249AiT.Ae2().A00(254) || interfaceC22249AiT.Ae2().A00(223) || (c9hn = (C9HN) interfaceC22249AiT.B06().A00(C9HN.A02)) == null) {
                        return;
                    }
                    String str2 = c9hn.A00;
                    String str3 = c9hn.A01;
                    List listB9h = interfaceC22249AiT.B9h();
                    if (listB9h == null || (interfaceC21908AcS = (InterfaceC21908AcS) AbstractC12100Xa.A0V(listB9h)) == null || (interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00) == null || (c9ii = (C9II) interfaceC164647mX.B09(AMA.A00)) == null || (c0x0BjJ = this.A04.BjJ()) == null) {
                        return;
                    }
                    C202879jp c202879jp = JoinAsPageForUnjoinedChannelBottomsheet.A06;
                    long j = this.A02.A04;
                    String str4 = c9ii.A03;
                    if (str4 == null) {
                        str4 = "";
                    }
                    C18P.A1I(str2, str4);
                    JoinAsPageForUnjoinedChannelBottomsheet joinAsPageForUnjoinedChannelBottomsheet = new JoinAsPageForUnjoinedChannelBottomsheet();
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putLong("thread_id", j);
                    AbstractC165637oT.A13(bundleA0G, joinAsPageForUnjoinedChannelBottomsheet, str2, str4, str3);
                    joinAsPageForUnjoinedChannelBottomsheet.A0x(c0x0BjJ, "JoinAsPageBottomsheet");
                    this.A00 = zA0Q;
                    return;
                }
                throw C18P.A0c(str);
            case 120335550:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible")) {
                    this.A01 = zA0Q;
                    return;
                }
                throw C18P.A0c(str);
            case 875530260:
                break;
            case 1956440992:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
                    this.A00 = false;
                    break;
                }
                throw C18P.A0c(str);
            default:
                throw C18P.A0c(str);
        }
        this.A01 = false;
    }
}
