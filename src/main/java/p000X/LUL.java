package p000X;

import android.os.Bundle;
import com.facebook.browser.lite.ipc.BrowserLiteJSBridgeCall;
import com.facebook.browser.lite.ipc.BrowserLiteJSBridgeCallback;
import java.util.Map;

/* loaded from: classes9.dex */
public final class LUL extends AbstractC47658Mm4 {

    /* renamed from: $t */
    public final int f2728$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LUL(Bundle bundle, NOT not, Map map, int i) {
        super(not);
        this.f2728$t = i;
        this.A00 = not;
        this.A01 = map;
        this.A02 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LUL(NOT not, BrowserLiteJSBridgeCall browserLiteJSBridgeCall, BrowserLiteJSBridgeCallback browserLiteJSBridgeCallback) {
        super(not);
        this.f2728$t = 3;
        this.A00 = not;
        this.A02 = browserLiteJSBridgeCall;
        this.A01 = browserLiteJSBridgeCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LUL(Bundle bundle, NOT not, long[] jArr) {
        super(not);
        this.f2728$t = 0;
        this.A00 = not;
        this.A01 = jArr;
        this.A02 = bundle;
    }
}
