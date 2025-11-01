package com.facebook.cameracore.mediapipeline.services.instruction;

import android.os.Handler;
import java.util.List;
import p000X.InterfaceC55903Rs5;
import p000X.RQG;
import p000X.RQH;
import p000X.RVH;
import p000X.RunnableC54752RLw;

/* loaded from: classes10.dex */
public class InstructionServiceListenerWrapper {
    public InterfaceC55903Rs5 mListener;
    public Handler mUIHandler;

    public void hideInstruction() {
        this.mUIHandler.post(new RunnableC54752RLw(this));
    }

    public void setVisibleAutomaticInstruction(int i, List list, List list2, List list3) {
        this.mUIHandler.post(new RVH(this, list, list2, list3, i));
    }

    public void showInstructionForToken(String str) {
        this.mUIHandler.post(new RQG(this, str));
    }

    public void showInstructionWithCustomText(String str) {
        this.mUIHandler.post(new RQH(this, str));
    }
}
