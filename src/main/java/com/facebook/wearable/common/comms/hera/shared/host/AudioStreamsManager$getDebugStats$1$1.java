package com.facebook.wearable.common.comms.hera.shared.host;

import com.facebook.wearable.common.comms.hera.shared.host.AudioStreamsManager;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC10760Rg;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C24750yX;

/* loaded from: classes10.dex */
public final class AudioStreamsManager$getDebugStats$1$1 extends C0RQ implements Function2 {
    public final /* synthetic */ StringBuilder $stats;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioStreamsManager$getDebugStats$1$1(StringBuilder sb) {
        super(2);
        this.$stats = sb;
    }

    public final void invoke(Integer num, AudioStreamsManager.RemoteClientAudioState remoteClientAudioState) {
        C24750yX.A0I(num, remoteClientAudioState);
        StringBuilder sb = this.$stats;
        sb.append(AbstractC10760Rg.A0R("Client ", ':', num.intValue()));
        sb.append('\n');
        sb.append(remoteClientAudioState.getDebugStats());
        sb.append('\n');
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Integer) obj, (AudioStreamsManager.RemoteClientAudioState) obj2);
        return C0Es.A00;
    }
}
