package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes7.dex */
public interface HRG {
    void A6L(JQ2 jq2);

    void AEI(MediaResource mediaResource);

    void AEJ(String str);

    void ARr(Message message);

    C152397Aw B12(MontageCard montageCard);

    double B7l(MediaResource mediaResource);

    C30333EIp BFW(MediaResource mediaResource);

    C152397Aw BMB(Message message);

    boolean Bcc();

    void Cou(JQ2 jq2);

    MontageCard CsJ(MontageCard montageCard);

    Message CsP(Message message);

    void D5P(Capabilities capabilities);

    ListenableFuture DCr(MediaResource mediaResource);

    ListenableFuture DCs(MediaResource mediaResource, boolean z);
}
