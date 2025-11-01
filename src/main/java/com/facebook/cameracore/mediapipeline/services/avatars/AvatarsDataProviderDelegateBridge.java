package com.facebook.cameracore.mediapipeline.services.avatars;

import p000X.InterfaceC55859RrC;

/* loaded from: classes10.dex */
public class AvatarsDataProviderDelegateBridge {
    public InterfaceC55859RrC mDelegate;

    public byte[] consumeAvatarFrame(String str) {
        return null;
    }

    public String getDefaultAvatarResourcePath(String str) {
        return null;
    }

    public String getPersonalAvatarUriOverride() {
        return this.mDelegate.B5I();
    }

    public void onAvatarColorizationFailure(String str, String str2) {
    }

    public void onAvatarRendered() {
    }

    public void onInitialAvatarColorizationApplied() {
    }

    public void onLoadFailure(String str) {
        this.mDelegate.CCR();
    }

    public void onLoadSuccess(String str) {
        this.mDelegate.CCu();
    }

    public void sendAnimationLoadedStatus(String str, boolean z) {
    }

    public void sendAvatarFrame(String str, byte[] bArr) {
    }

    public void sendAvatarMemoryCreationSuccess(String str) {
    }

    public void sendAvatarMemoryLoadResult(String str, String str2, boolean z, String str3) {
    }

    public void sendAvatarModelEndEvent(String str) {
    }

    public void sendAvatarModelStartEvent(String str) {
    }

    public void sendAvatarPrimitivesEndEvent(String str) {
    }

    public void sendAvatarPrimitivesStartEvent(String str) {
    }

    public void sendAvatarRampUpdateEvent(String str, String str2) {
    }

    public void sendBehaviorEndEvent() {
    }

    public void sendBehaviorStartEvent() {
    }
}
