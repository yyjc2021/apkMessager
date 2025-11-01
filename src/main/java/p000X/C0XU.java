package p000X;

import android.content.Context;
import com.facebook.common.dextricks.fallback.FallbackDexLoader;
import redex.C$StoreFenceHelper;

/* renamed from: X.0XU, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0XU {
    public final synchronized AnonymousClass023 A00(Context context, InterfaceC12750aj interfaceC12750aj) {
        AnonymousClass023 anonymousClass023;
        anonymousClass023 = AnonymousClass023.A00;
        if (anonymousClass023 == null) {
            C02I c02iA00 = C02I.A05.A00(context, AnonymousClass026.A00(context), AnonymousClass025.A01.A00(context));
            anonymousClass023 = new AnonymousClass023();
            anonymousClass023.A05 = AnonymousClass001.A0x();
            anonymousClass023.A02 = AnonymousClass001.A0S();
            anonymousClass023.A04 = new ThreadLocal() { // from class: X.0X9
                @Override // java.lang.ThreadLocal
                public /* bridge */ /* synthetic */ Object initialValue() {
                    return AnonymousClass001.A0x();
                }
            };
            anonymousClass023.A03 = new ThreadLocal();
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            anonymousClass023.A00 = context;
            anonymousClass023.A01 = c02iA00;
            anonymousClass023.A06 = interfaceC12750aj;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AnonymousClass023.A00 = anonymousClass023;
        }
        anonymousClass023.A06 = interfaceC12750aj;
        FallbackDexLoader.A00 = anonymousClass023;
        return anonymousClass023;
    }
}
