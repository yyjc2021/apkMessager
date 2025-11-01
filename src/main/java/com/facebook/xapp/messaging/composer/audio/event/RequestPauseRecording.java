package com.facebook.xapp.messaging.composer.audio.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;
import p000X.AbstractC93754aD;

/* loaded from: classes4.dex */
public final class RequestPauseRecording extends Enum implements ComposerEvent {
    public static final List A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ RequestPauseRecording[] A02;
    public static final RequestPauseRecording A03;
    public static final RequestPauseRecording A04;
    public final boolean shouldLaunchPreview;
    public final String traceName = "RequestPauseRecording";

    static {
        RequestPauseRecording requestPauseRecording = new RequestPauseRecording("FOR_PREVIEW", 0, true);
        A03 = requestPauseRecording;
        RequestPauseRecording requestPauseRecording2 = new RequestPauseRecording("NO_PREVIEW", 1, false);
        A04 = requestPauseRecording2;
        RequestPauseRecording[] requestPauseRecordingArr = {requestPauseRecording, requestPauseRecording2};
        A02 = requestPauseRecordingArr;
        A01 = AbstractC269016z.A00(requestPauseRecordingArr);
        A00 = AbstractC93754aD.A0x();
    }

    public RequestPauseRecording(String str, int i, boolean z) {
        super(str, i);
        this.shouldLaunchPreview = z;
        this.traceName = "RequestPauseRecording";
    }

    public static RequestPauseRecording valueOf(String str) {
        return (RequestPauseRecording) Enum.valueOf(RequestPauseRecording.class, str);
    }

    public static RequestPauseRecording[] values() {
        return (RequestPauseRecording[]) A02.clone();
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.audio.event.RequestPauseRecording";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A00;
    }

    @Override // com.facebook.xapp.messaging.composer.event.ComposerEvent
    public /* synthetic */ boolean B9X() {
        return false;
    }

    @Override // com.facebook.xapp.messaging.composer.event.ComposerEvent
    public /* synthetic */ boolean BAe() {
        return false;
    }

    @Override // com.facebook.xapp.messaging.composer.event.ComposerEvent
    public String BKa() {
        return this.traceName;
    }
}
