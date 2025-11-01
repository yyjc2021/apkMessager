package p000X;

import com.facebook.xapp.messaging.contentsearch.messengerexternalmedia.model.MessengerExternalMediaResource;
import kotlin.jvm.functions.Function1;

/* renamed from: X.E2p, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29948E2p extends C0RQ implements Function1 {
    public static final C29948E2p A00 = new C29948E2p();

    public C29948E2p() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        MessengerExternalMediaResource messengerExternalMediaResource = (MessengerExternalMediaResource) obj;
        C24750yX.A0G(messengerExternalMediaResource, 0);
        String strValueOf = String.valueOf(messengerExternalMediaResource.A06);
        return strValueOf == null ? "" : strValueOf;
    }
}
