package p000X;

import android.content.Context;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableList;

/* loaded from: classes6.dex */
public final class D3S {
    public final Context A00;
    public final C273418w A02;
    public final C273418w A05;
    public final ThreadKey A06;
    public final C273418w A04 = C273518x.A00(68224);
    public final C273418w A03 = C273518x.A00(16759);
    public final C0M4 A01 = C273518x.A00(100097);

    public D3S(Context context, ThreadKey threadKey) {
        this.A00 = context;
        this.A06 = threadKey;
        this.A02 = C27791Ba.A00(context, 99999);
        this.A05 = C27791Ba.A00(context, 69572);
    }

    public static final void A00(D3S d3s, Message message, MediaMessageItem mediaMessageItem, NavigationTrigger navigationTrigger, boolean z) {
        String strA00 = AbstractC93724aA.A00(92);
        if (message != null) {
            ImmutableList immutableList = message.A10;
            if (!immutableList.isEmpty() && immutableList.size() == 1) {
                GDE gde = (GDE) C273418w.A0D(d3s.A02);
                Context context = d3s.A00;
                if (navigationTrigger == null) {
                    navigationTrigger = NavigationTrigger.A03(strA00);
                }
                gde.A02(context, message, navigationTrigger, z);
                return;
            }
        }
        GDE gde2 = (GDE) C273418w.A0D(d3s.A02);
        Context context2 = d3s.A00;
        MediaResource mediaResourceAyd = mediaMessageItem.Ayd();
        if (navigationTrigger == null) {
            navigationTrigger = NavigationTrigger.A03(strA00);
        }
        gde2.A03(context2, navigationTrigger, mediaResourceAyd, z);
    }
}
