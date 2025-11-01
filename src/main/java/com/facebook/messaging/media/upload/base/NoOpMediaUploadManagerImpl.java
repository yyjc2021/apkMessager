package com.facebook.messaging.media.upload.base;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.util.concurrent.ListenableFuture;
import p000X.C152397Aw;
import p000X.C1FJ;
import p000X.C30333EIp;
import p000X.EnumC30327EIj;
import p000X.HRG;
import p000X.JQ2;

/* loaded from: classes4.dex */
public final class NoOpMediaUploadManagerImpl implements HRG {
    @Override // p000X.HRG
    public void A6L(JQ2 jq2) {
    }

    @Override // p000X.HRG
    public void AEI(MediaResource mediaResource) {
    }

    @Override // p000X.HRG
    public void AEJ(String str) {
    }

    @Override // p000X.HRG
    public void ARr(Message message) {
    }

    @Override // p000X.HRG
    public C152397Aw B12(MontageCard montageCard) {
        return null;
    }

    @Override // p000X.HRG
    public double B7l(MediaResource mediaResource) {
        return 1.0d;
    }

    @Override // p000X.HRG
    public C30333EIp BFW(MediaResource mediaResource) {
        return C30333EIp.A0D;
    }

    @Override // p000X.HRG
    public C152397Aw BMB(Message message) {
        return new C152397Aw(EnumC30327EIj.SUCCEEDED, C30333EIp.A0D);
    }

    @Override // p000X.HRG
    public boolean Bcc() {
        return false;
    }

    @Override // p000X.HRG
    public void Cou(JQ2 jq2) {
    }

    @Override // p000X.HRG
    public MontageCard CsJ(MontageCard montageCard) {
        return null;
    }

    @Override // p000X.HRG
    public Message CsP(Message message) {
        return null;
    }

    @Override // p000X.HRG
    public void D5P(Capabilities capabilities) {
    }

    @Override // p000X.HRG
    public ListenableFuture DCr(MediaResource mediaResource) {
        return C1FJ.A01;
    }

    @Override // p000X.HRG
    public ListenableFuture DCs(MediaResource mediaResource, boolean z) {
        return C1FJ.A01;
    }
}
