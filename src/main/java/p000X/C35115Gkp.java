package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.messaging.livelocation.params.LiveLocationParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.lang.ref.WeakReference;

/* renamed from: X.Gkp */
/* loaded from: classes7.dex */
public final class C35115Gkp implements InterfaceC164217lm {
    @Override // p000X.InterfaceC164217lm
    public C62082rd AnQ(Parcelable parcelable) {
        return AnT(parcelable, null);
    }

    @Override // p000X.InterfaceC164217lm
    public EnumC32538FOo AnS() {
        return EnumC32538FOo.A0H;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC164217lm
    public C62082rd AnT(Parcelable parcelable, WeakReference weakReference) {
        C37785HxR c37785HxR;
        LiveLocationParams liveLocationParams = (LiveLocationParams) parcelable;
        if (liveLocationParams == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ThreadKey threadKey = liveLocationParams.A00;
        if (threadKey == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        boolean zA15 = threadKey.A15();
        String str = liveLocationParams.A01;
        if (zA15) {
            Bundle bundleA00 = AbstractC071909t.A00(AbstractC22356AkH.A1b(Property.SYMBOL_Z_ORDER_SOURCE, str, C18N.A17("thread_key", threadKey)));
            C37786HxS c37786HxS = new C37786HxS();
            c37786HxS.setArguments(bundleA00);
            c37786HxS.A0A = weakReference != null ? (JNP) weakReference.get() : null;
            c37785HxR = c37786HxS;
        } else {
            Bundle bundleA0A = AbstractC22359AkK.A0A(threadKey);
            if (str != null) {
                bundleA0A.putString(Property.SYMBOL_Z_ORDER_SOURCE, str);
            }
            C37785HxR c37785HxR2 = new C37785HxR();
            c37785HxR2.setArguments(bundleA0A);
            c37785HxR2.A0B = weakReference;
            c37785HxR = c37785HxR2;
        }
        return c37785HxR;
    }
}
