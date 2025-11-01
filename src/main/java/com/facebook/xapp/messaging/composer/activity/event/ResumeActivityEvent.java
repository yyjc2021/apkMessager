package com.facebook.xapp.messaging.composer.activity.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import kotlin.enums.EnumEntries;
import p000X.AbstractC16250gj;
import p000X.AbstractC269016z;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class ResumeActivityEvent implements ComposerEvent {
    public static final List A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ ResumeActivityEvent[] A02;
    public static final ResumeActivityEvent A03;
    public final String traceName = "ResumeActivityEvent";

    static {
        ResumeActivityEvent resumeActivityEvent = new ResumeActivityEvent();
        A03 = resumeActivityEvent;
        ResumeActivityEvent[] resumeActivityEventArr = {resumeActivityEvent};
        A02 = resumeActivityEventArr;
        A01 = AbstractC269016z.A00(resumeActivityEventArr);
        A00 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.composer.event.ComposerEvent");
    }

    public static ResumeActivityEvent valueOf(String str) {
        return (ResumeActivityEvent) Enum.valueOf(ResumeActivityEvent.class, str);
    }

    public static ResumeActivityEvent[] values() {
        return (ResumeActivityEvent[]) A02.clone();
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.activity.event.ResumeActivityEvent";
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
