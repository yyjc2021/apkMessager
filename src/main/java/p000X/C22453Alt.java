package p000X;

import com.facebook.messaging.composer.OneLineComposerView;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.p104rp.platform.metaai.messenger.MessengerMetaAiRealTimeSessionController;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Alt, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22453Alt implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f925$t;
    public final Object A00;

    @NeverInline
    public C22453Alt(Object obj, int i) {
        this.f925$t = i;
        this.A00 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        D9q d9q;
        switch (this.f925$t) {
            case 0:
                OneLineComposerView oneLineComposerView = (OneLineComposerView) this.A00;
                Iterator it = oneLineComposerView.A0w.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else {
                        MediaResource mediaResource = (MediaResource) it.next();
                        if (mediaResource.A0G == obj) {
                            NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03("messenger_montage_swipeable_media_picker");
                            MontageComposerFragmentParams.Builder builder = new MontageComposerFragmentParams.Builder();
                            builder.A0E = C6HV.A17;
                            builder.A0A = C6HZ.A05;
                            builder.A04(AnonymousClass001.A0t());
                            builder.A0b = true;
                            builder.A0O = C18P.A0i();
                            builder.A0G = mediaResource;
                            builder.A0D = C6HY.A09;
                            builder.A05 = oneLineComposerView.A0m;
                            C180208df c180208df = oneLineComposerView.A0g;
                            builder.A06 = c180208df != null ? c180208df.A02 : null;
                            MontageComposerFragmentParams montageComposerFragmentParamsA00 = builder.A00();
                            C0X0 c0x0 = oneLineComposerView.A0A;
                            C24750yX.A0G(c0x0, 2);
                            AbstractC157367Zs.A01(c0x0, montageComposerFragmentParamsA00, navigationTriggerA03, 0);
                            break;
                        }
                    }
                }
            case 1:
            case 2:
            case 3:
            case 4:
            default:
                ((C84083vS) this.A00).A02((String) obj);
                break;
            case 5:
                InterfaceC30131E9r interfaceC30131E9r = (InterfaceC30131E9r) this.A00;
                if (AnonymousClass001.A1U(obj) && (d9q = ((MessengerMetaAiRealTimeSessionController) interfaceC30131E9r).A09) != null) {
                    d9q.A04();
                    break;
                }
                break;
            case 6:
                InterfaceC09350Kg interfaceC09350Kg = (InterfaceC09350Kg) this.A00;
                C0Es c0Es = C0Es.A00;
                interfaceC09350Kg.resumeWith(c0Es);
                return c0Es;
        }
        return C0Es.A00;
    }
}
