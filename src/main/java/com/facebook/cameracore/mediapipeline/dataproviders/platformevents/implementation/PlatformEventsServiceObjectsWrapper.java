package com.facebook.cameracore.mediapipeline.dataproviders.platformevents.implementation;

import com.facebook.jni.HybridData;
import com.google.common.base.Preconditions;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC18130li;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C24750yX;
import p000X.InterfaceC55636Rlz;
import p000X.QN8;

/* loaded from: classes10.dex */
public final class PlatformEventsServiceObjectsWrapper {
    public boolean _isAlive;
    public final InterfaceC55636Rlz delegate;
    public final QN8 input;
    public final HybridData mHybridData;

    public PlatformEventsServiceObjectsWrapper(InterfaceC55636Rlz interfaceC55636Rlz, QN8 qn8) {
        this.delegate = interfaceC55636Rlz;
        this.input = qn8;
        if (qn8 != null) {
            qn8.A00 = this;
        }
        this.mHybridData = initHybrid();
    }

    private final native void enqueueEventNative(String str);

    private final native HybridData initHybrid();

    public final void didReceiveEngineEvent(String str) {
        try {
            JSONObject jSONObjectA18 = C18N.A18(str);
            InterfaceC55636Rlz interfaceC55636Rlz = this.delegate;
            if (interfaceC55636Rlz != null) {
                interfaceC55636Rlz.AOG(jSONObjectA18);
            }
        } catch (JSONException e) {
            throw AnonymousClass002.A05(e, "Invalid json events from engine: ", AnonymousClass001.A0k());
        }
    }

    public void enqueueEvent(JSONObject jSONObject) {
        C24750yX.A0G(jSONObject, 0);
        if (!this._isAlive || AbstractC18130li.A0Q(C24750yX.A03(jSONObject))) {
            return;
        }
        enqueueEventNative(C24750yX.A03(jSONObject));
    }

    public final void start() {
        PlatformEventsServiceObjectsWrapper platformEventsServiceObjectsWrapper;
        this._isAlive = true;
        QN8 qn8 = this.input;
        if (qn8 == null || (platformEventsServiceObjectsWrapper = qn8.A00) == null || !platformEventsServiceObjectsWrapper._isAlive) {
            return;
        }
        while (true) {
            LinkedList linkedList = qn8.A01;
            if (linkedList.isEmpty()) {
                return;
            }
            PlatformEventsServiceObjectsWrapper platformEventsServiceObjectsWrapper2 = qn8.A00;
            Object objPop = linkedList.pop();
            Preconditions.checkNotNull(objPop);
            platformEventsServiceObjectsWrapper2.enqueueEvent((JSONObject) objPop);
        }
    }
}
