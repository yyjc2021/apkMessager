package p000X;

import android.os.Bundle;
import com.facebook.messaging.extensions.common.ExtensionParams;
import com.facebook.messaging.model.business.MessageSuggestedReply;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import java.util.List;

/* renamed from: X.6ir */
/* loaded from: classes4.dex */
public interface InterfaceC141096ir {
    void A8n(String str);

    void AFQ();

    void AGP();

    void AGV(ExtensionParams extensionParams);

    C4H5 AfU();

    Message AfZ();

    String BIa();

    void BQW(MessageSuggestedReply messageSuggestedReply);

    void BSI();

    boolean BVI();

    boolean BW0();

    void BjR(String str);

    void BjS(ParcelableSecondaryData parcelableSecondaryData, String str);

    void BjX();

    void CfS();

    void Cg7(Message message);

    void Ciu(C2ON c2on, List list);

    void Cr8();

    void Crw();

    void Csw(Message message, MediaResource mediaResource);

    void Cv6(C5QV c5qv, List list);

    void Cv8(List list);

    void CvC(C5QV c5qv, Message message);

    void CvJ(Bundle bundle, Message message, NavigationTrigger navigationTrigger);

    void CvZ(Sticker sticker, C5VY c5vy);

    void CxX();

    void DCR(MontageComposerFragmentParams montageComposerFragmentParams, NavigationTrigger navigationTrigger);
}
