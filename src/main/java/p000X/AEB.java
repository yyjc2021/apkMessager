package p000X;

import com.facebook.messaging.model.messages.GroupPollingInfoProperties;

/* loaded from: classes5.dex */
public final class AEB implements InterfaceC21999Adw {
    public final /* synthetic */ C41681s6 A00;
    public final /* synthetic */ GroupPollingInfoProperties A01;
    public final /* synthetic */ InterfaceC21988Adl A02;
    public final /* synthetic */ AEC A03;

    public AEB(C41681s6 c41681s6, GroupPollingInfoProperties groupPollingInfoProperties, InterfaceC21988Adl interfaceC21988Adl, AEC aec) {
        this.A00 = c41681s6;
        this.A03 = aec;
        this.A01 = groupPollingInfoProperties;
        this.A02 = interfaceC21988Adl;
    }

    @Override // p000X.InterfaceC21999Adw
    public final void Buw(C181488gO c181488gO) {
        this.A02.CL9(this.A01);
    }
}
