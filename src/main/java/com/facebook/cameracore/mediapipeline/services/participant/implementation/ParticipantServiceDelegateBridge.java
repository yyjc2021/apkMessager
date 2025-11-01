package com.facebook.cameracore.mediapipeline.services.participant.implementation;

import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.cameracore.mediapipeline.services.participant.interfaces.ParticipantData;
import java.util.List;
import p000X.C208059uE;
import p000X.C21137A9t;
import p000X.C24750yX;
import p000X.Rk1;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class ParticipantServiceDelegateBridge {
    public Rk1 delegate;

    public final ParticipantData getCurrentUserDataSnapshot() {
        Rk1 rk1 = this.delegate;
        if (rk1 == null) {
            return null;
        }
        C208059uE c208059uE = ((C21137A9t) rk1).A03;
        String str = ((FbUserSessionImpl) c208059uE.A00).A00;
        Long l = c208059uE.A07;
        if (l == null) {
            return null;
        }
        String strValueOf = String.valueOf(Long.parseLong(str) + l.longValue());
        ParticipantData participantData = new ParticipantData();
        participantData.mParticipantId = strValueOf;
        participantData.mIsActiveInCall = true;
        participantData.mIsActiveInSameEffect = true;
        participantData.mloadStatus = 1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return participantData;
    }

    public final List getPeersDataSnapshot() {
        Rk1 rk1 = this.delegate;
        if (rk1 != null) {
            return ((C21137A9t) rk1).A01;
        }
        return null;
    }

    public final void setParticipantUpdateHandler(Object obj) {
        Rk1 rk1 = this.delegate;
        if (rk1 != null) {
            ParticipantUpdateHandlerHybrid participantUpdateHandlerHybrid = (ParticipantUpdateHandlerHybrid) obj;
            C24750yX.A0G(participantUpdateHandlerHybrid, 0);
            ((C21137A9t) rk1).A00 = participantUpdateHandlerHybrid;
        }
    }
}
