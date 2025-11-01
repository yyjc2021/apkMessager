package com.facebook.xapp.messaging.audio.playback.event;

import java.util.List;
import p000X.C24750yX;
import p000X.C6BT;
import p000X.InterfaceC872644c;

/* loaded from: classes5.dex */
public final class OnAudioMessagePlaybackCompleted implements InterfaceC872644c {
    public final C6BT A00;

    public OnAudioMessagePlaybackCompleted(C6BT c6bt) {
        C24750yX.A0G(c6bt, 1);
        this.A00 = c6bt;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.audio.playback.event.OnAudioMessagePlaybackCompleted";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return null;
    }
}
