package com.facebook.messaging.msys.thread.composer.plugin.location.events;

import com.facebook.xapp.messaging.composer.activate.event.ActivateEvent;
import java.util.List;
import kotlin.enums.EnumEntries;
import p000X.AbstractC16250gj;
import p000X.AbstractC269016z;

/* loaded from: classes4.dex */
public final class ActivateLocation extends Enum implements ActivateEvent {
    public static final List A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ ActivateLocation[] A02;
    public static final ActivateLocation A03;
    public final String traceName = "ActivateLocation";

    static {
        ActivateLocation activateLocation = new ActivateLocation();
        A03 = activateLocation;
        ActivateLocation[] activateLocationArr = {activateLocation};
        A02 = activateLocationArr;
        A01 = AbstractC269016z.A00(activateLocationArr);
        A00 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.composer.activate.event.ActivateEvent", "com.facebook.xapp.messaging.composer.event.ComposerEvent");
    }

    public ActivateLocation() {
        super("INSTANCE_MORE_DRAWER", 0);
        this.traceName = "ActivateLocation";
    }

    public static ActivateLocation valueOf(String str) {
        return (ActivateLocation) Enum.valueOf(ActivateLocation.class, str);
    }

    public static ActivateLocation[] values() {
        return (ActivateLocation[]) A02.clone();
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.msys.thread.composer.plugin.location.events.ActivateLocation";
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

    @Override // com.facebook.xapp.messaging.composer.activate.event.ActivateEvent
    public /* synthetic */ boolean Bl6() {
        return false;
    }

    @Override // com.facebook.xapp.messaging.composer.activate.event.ActivateEvent
    public boolean BlA() {
        return false;
    }
}
