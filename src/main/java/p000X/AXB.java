package p000X;

import com.facebook.rsys.audio.gen.AudioStream;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public final /* synthetic */ class AXB extends C0L1 implements Function1 {
    public static final AXB A00 = new AXB();

    public AXB() {
        super(1, C8R2.class, "isBotAudioEnabled", "isBotAudioEnabled(Lcom/facebook/rsys/call/gen/CallModel;)Ljava/lang/Boolean;", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Object next;
        Object next2;
        CallModel callModel = (CallModel) obj;
        C24750yX.A0G(callModel, 0);
        ArrayList arrayList = callModel.remoteParticipants;
        if (arrayList == null) {
            return true;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (C24750yX.areEqual(((CallParticipant) next).userId, ConstantsKt.CAMERA_ID_FRONT)) {
                break;
            }
        }
        CallParticipant callParticipant = (CallParticipant) next;
        if (callParticipant == null) {
            return true;
        }
        ArrayList arrayList2 = callParticipant.mediaState.audioStreams;
        C24750yX.A0B(arrayList2);
        Iterator it2 = arrayList2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
            if (((AudioStream) next2).type == 9) {
                break;
            }
        }
        AudioStream audioStream = (AudioStream) next2;
        if (audioStream != null) {
            return Boolean.valueOf(audioStream.streamStateDesired == 3);
        }
        return null;
    }
}
