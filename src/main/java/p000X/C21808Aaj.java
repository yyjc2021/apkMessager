package p000X;

import com.facebook.rsys.audio.gen.AudioStream;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rsys.call.gen.ParticipantMediaState;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Aaj, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21808Aaj extends C0RQ implements Function1 {
    public static final C21808Aaj A00 = new C21808Aaj();

    public C21808Aaj() {
        super(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0056  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean z;
        ArrayList arrayList;
        Object next;
        ParticipantMediaState participantMediaState;
        ArrayList arrayList2;
        C80023nd c80023nd = (C80023nd) obj;
        C24750yX.A0G(c80023nd, 0);
        CallModel callModel = (CallModel) c80023nd.A00(CallModel.class);
        if (callModel == null || (arrayList = callModel.remoteParticipants) == null) {
            z = false;
        } else {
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
            if (callParticipant != null && (participantMediaState = callParticipant.mediaState) != null && (arrayList2 = participantMediaState.audioStreams) != null) {
                Iterator it2 = arrayList2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (((AudioStream) next2).type == 9) {
                        z = true;
                        if (next2 == null) {
                            break;
                        }
                    }
                }
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }
}
