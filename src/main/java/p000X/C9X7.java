package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.util.TypedValue;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Map;

/* renamed from: X.9X7, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9X7 extends AbstractC187958sr {
    public final Context A00;
    public final Rect A01;
    public final C273418w A02;
    public final ThreadKey A03;
    public final InterfaceC22548AnS A04;
    public final InterfaceC22034AeW A05;
    public final InterfaceC875945w A06;
    public final C167677sv A07;
    public static final C03L A09 = new C03L("[\u00b9\u00b2\u00b3\u2074\u2075\u2076\u2077\u2078\u2079\u2070]+");
    public static final Map A08 = C05A.A0D(A00('\u00b9', '1'), A00('\u00b2', '2'), A00('\u00b3', '3'), A00('\u2074', '4'), A00('\u2075', '5'), A00('\u2076', '6'), A00('\u2077', '7'), A00('\u2078', '8'), A00('\u2079', '9'), A00('\u2070', '0'));

    public C9X7(Context context, ThreadKey threadKey, InterfaceC22548AnS interfaceC22548AnS, InterfaceC22034AeW interfaceC22034AeW, InterfaceC875945w interfaceC875945w) {
        C18Q.A0J(1, context, interfaceC22548AnS, threadKey, interfaceC22034AeW);
        C24750yX.A0G(interfaceC875945w, 5);
        this.A00 = context;
        this.A04 = interfaceC22548AnS;
        this.A03 = threadKey;
        this.A05 = interfaceC22034AeW;
        this.A06 = interfaceC875945w;
        this.A07 = new C167677sv();
        this.A01 = new Rect(C09670Ly.A01(TypedValue.applyDimension(1, 2.0f, C18O.A08(context))), 0, C09670Ly.A01(TypedValue.applyDimension(1, 2.0f, C18O.A08(context))), 0);
        this.A02 = C273518x.A00(131089);
    }

    public static C03R A00(Object obj, char c) {
        return new C03R(obj, Character.valueOf(c));
    }
}
