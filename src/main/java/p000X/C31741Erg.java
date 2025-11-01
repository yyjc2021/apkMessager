package p000X;

import com.facebook.payments.p2m.messenger.plugins.payment.ctahandler.bloksasynccontroller.P2mBloksAsyncControllerXmaHandler$ActionContentBlob$Companion;
import java.util.Map;
import kotlinx.serialization.Serializable;

@Serializable
/* renamed from: X.Erg */
/* loaded from: classes7.dex */
public final class C31741Erg extends C0JW {
    public static final C47R[] A03;
    public static final P2mBloksAsyncControllerXmaHandler$ActionContentBlob$Companion Companion = new P2mBloksAsyncControllerXmaHandler$ActionContentBlob$Companion();
    public String A00;
    public String A01;
    public Map A02;

    static {
        C5IV c5iv = C5IV.A01;
        A03 = new C47R[]{null, null, new C111075It(c5iv, c5iv)};
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ActionContentBlob(action_type=");
        sbA0k.append(this.A00);
        sbA0k.append(", entry_point=");
        sbA0k.append(this.A01);
        sbA0k.append(", extra_data=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
