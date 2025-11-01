package p000X;

import com.facebook.xapp.messaging.contentsearch.messengerexternalmedia.model.MessengerExternalMediaResource;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class E30 extends C0RQ implements Function1 {
    public static final E30 A00 = new E30();

    public E30() {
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
