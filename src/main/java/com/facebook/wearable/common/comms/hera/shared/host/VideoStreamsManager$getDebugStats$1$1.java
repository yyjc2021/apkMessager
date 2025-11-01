package com.facebook.wearable.common.comms.hera.shared.host;

import com.facebook.wearable.common.comms.hera.shared.host.VideoStreamsManager;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC10760Rg;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C24750yX;

/* loaded from: classes10.dex */
public final class VideoStreamsManager$getDebugStats$1$1 extends C0RQ implements Function2 {
    public final /* synthetic */ StringBuilder $stats;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoStreamsManager$getDebugStats$1$1(StringBuilder sb) {
        super(2);
        this.$stats = sb;
    }

    public final void invoke(Integer num, VideoStreamsManager.RemoteClientVideoState remoteClientVideoState) {
        C24750yX.A0I(num, remoteClientVideoState);
        StringBuilder sb = this.$stats;
        sb.append(AbstractC10760Rg.A0R("Client ", ':', num.intValue()));
        sb.append('\n');
        sb.append(remoteClientVideoState.getDebugStats());
        sb.append('\n');
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Integer) obj, (VideoStreamsManager.RemoteClientVideoState) obj2);
        return C0Es.A00;
    }
}
