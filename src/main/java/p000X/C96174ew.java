package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.4ew, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C96174ew extends C0RQ implements Function0 {
    public static final C96174ew A00 = new C96174ew();

    public C96174ew() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        Context applicationContext = FbInjector.A00().getApplicationContext();
        C24750yX.A0C(applicationContext);
        C96204f0 c96204f0 = new C96204f0(applicationContext);
        c96204f0.A00 = AbstractC96244f4.A00(C18N.A0D(), new C96224f2(C0RG.A01, "android_device"));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c96204f0;
    }
}
