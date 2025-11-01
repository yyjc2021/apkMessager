package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.proxygen.TraceFieldType;
import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.G8m */
/* loaded from: classes7.dex */
public final class C34135G8m {
    public final C273418w A00 = C273318u.A00(100604);

    public final EU2 A00(FOX fox, FOI foi, EnumC32520FNw enumC32520FNw, FbUserSession fbUserSession, ThreadKey threadKey, String str) {
        EU2 eu2 = new EU2();
        if (foi == null && (foi = ((GBl) C273418w.A0D(this.A00)).A01(fbUserSession, threadKey).A00()) == null) {
            foi = FOI.EMPTY_THREAD;
        }
        ECH.A1D(foi, fox, eu2, Property.SYMBOL_Z_ORDER_SOURCE);
        AbstractC165607oQ.A1I(eu2, "source_owner", 0);
        eu2.A07(TraceFieldType.RequestID, str);
        eu2.A01(enumC32520FNw, "source_type");
        return eu2;
    }
}
