package com.facebook.messaging.payments.p2p.stax.composer;

import com.facebook.xapp.messaging.composer.activate.event.ActivateEvent;
import java.util.List;
import kotlin.enums.EnumEntries;
import p000X.AbstractC16250gj;
import p000X.AbstractC269016z;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class PeerToPeerPaymentsCreation implements ActivateEvent {
    public static final List A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ PeerToPeerPaymentsCreation[] A02;
    public static final PeerToPeerPaymentsCreation A03;
    public final String traceName = "PeerToPeerPaymentsCreation";

    static {
        PeerToPeerPaymentsCreation peerToPeerPaymentsCreation = new PeerToPeerPaymentsCreation();
        A03 = peerToPeerPaymentsCreation;
        PeerToPeerPaymentsCreation[] peerToPeerPaymentsCreationArr = {peerToPeerPaymentsCreation};
        A02 = peerToPeerPaymentsCreationArr;
        A01 = AbstractC269016z.A00(peerToPeerPaymentsCreationArr);
        A00 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.composer.activate.event.ActivateEvent", "com.facebook.xapp.messaging.composer.event.ComposerEvent");
    }

    public static PeerToPeerPaymentsCreation valueOf(String str) {
        return (PeerToPeerPaymentsCreation) Enum.valueOf(PeerToPeerPaymentsCreation.class, str);
    }

    public static PeerToPeerPaymentsCreation[] values() {
        return (PeerToPeerPaymentsCreation[]) A02.clone();
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.payments.p2p.stax.composer.PeerToPeerPaymentsCreation";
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
