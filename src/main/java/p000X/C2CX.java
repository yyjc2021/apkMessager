package p000X;

import android.net.Uri;
import com.facebook.common.callercontext.ContextChain;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;

/* renamed from: X.2CX, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2CX implements InterfaceC876446e {
    public static final C2CX A00 = new C2CX();

    @Override // p000X.InterfaceC876446e
    public Uri AD7(Uri uri, C1075553i c1075553i) {
        return null;
    }

    @Override // p000X.InterfaceC876446e
    public C4IM BkR(Uri uri, ContextChain contextChain, C1075553i c1075553i, Object obj) {
        return new AnonymousClass433(AbstractC10760Rg.A0Z("Disabled:", ServerW3CShippingAddressConstants.DEFAULT));
    }

    @Override // p000X.InterfaceC876446e
    public Uri BkT(Uri uri, Object obj) {
        return uri;
    }

    @Override // p000X.InterfaceC876446e
    public C4IM BkV(ContextChain contextChain, InterfaceC84623wX interfaceC84623wX, AnonymousClass431 anonymousClass431, InterfaceC165267ne interfaceC165267ne, Object obj) {
        return new AnonymousClass433(AbstractC10760Rg.A0Z("Disabled:", "NopUriModifier"));
    }
}
