package p000X;

import com.facebook.xapp.messaging.contentsearch.messengerexternalmedia.model.MessengerExternalMediaResource;

/* renamed from: X.CgH, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26592CgH {
    public static final boolean A00(InterfaceC30059E6w interfaceC30059E6w, InterfaceC30059E6w interfaceC30059E6w2) {
        Object objValueOf;
        Object objValueOf2;
        if ((interfaceC30059E6w instanceof MessengerExternalMediaResource) && (interfaceC30059E6w2 instanceof MessengerExternalMediaResource)) {
            MessengerExternalMediaResource messengerExternalMediaResource = (MessengerExternalMediaResource) interfaceC30059E6w;
            MessengerExternalMediaResource messengerExternalMediaResource2 = (MessengerExternalMediaResource) interfaceC30059E6w2;
            objValueOf2 = String.valueOf(messengerExternalMediaResource != null ? messengerExternalMediaResource.A06 : null);
            objValueOf = String.valueOf(messengerExternalMediaResource2 != null ? messengerExternalMediaResource2.A06 : null);
        } else {
            if (!(interfaceC30059E6w instanceof C42700KHs) || !(interfaceC30059E6w2 instanceof C42700KHs)) {
                return false;
            }
            C42700KHs c42700KHs = (C42700KHs) interfaceC30059E6w;
            C42700KHs c42700KHs2 = (C42700KHs) interfaceC30059E6w2;
            objValueOf = null;
            objValueOf2 = c42700KHs != null ? c42700KHs.A00 : null;
            if (c42700KHs2 != null) {
                objValueOf = c42700KHs2.A00;
            }
        }
        return C24750yX.areEqual(objValueOf2, objValueOf);
    }
}
