package com.facebook.xapp.messaging.composer.audio.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;
import p000X.AbstractC93754aD;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class RequestRestartRecording implements ComposerEvent {
    public static final List A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ RequestRestartRecording[] A02;
    public static final RequestRestartRecording A03;
    public final String traceName = "RequestRestartRecording";

    static {
        RequestRestartRecording requestRestartRecording = new RequestRestartRecording();
        A03 = requestRestartRecording;
        RequestRestartRecording[] requestRestartRecordingArr = {requestRestartRecording};
        A02 = requestRestartRecordingArr;
        A01 = AbstractC269016z.A00(requestRestartRecordingArr);
        A00 = AbstractC93754aD.A0x();
    }

    public static RequestRestartRecording valueOf(String str) {
        return (RequestRestartRecording) Enum.valueOf(RequestRestartRecording.class, str);
    }

    public static RequestRestartRecording[] values() {
        return (RequestRestartRecording[]) A02.clone();
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.audio.event.RequestRestartRecording";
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
