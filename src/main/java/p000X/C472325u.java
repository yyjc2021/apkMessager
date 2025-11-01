package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.25u */
/* loaded from: classes2.dex */
public final class C472325u {
    public final C0K4 A02;
    public final C0K4 A03;
    public final C0M4 A01 = C271818c.A00(66247);
    public final C0M4 A00 = C271818c.A00(66246);

    public C472325u(final FbUserSession fbUserSession, final Context context) {
        this.A02 = AnonymousClass016.A01(new Function0() { // from class: X.L7L
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                FbUserSession fbUserSession2 = fbUserSession;
                Context context2 = context;
                AbstractC272018e.A05(164060);
                C18P.A1I(fbUserSession2, context2);
                C49557NqY c49557NqY = new C49557NqY();
                c49557NqY.A01 = fbUserSession2;
                c49557NqY.A00 = context2;
                c49557NqY.A02 = C273518x.A00(65574);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49557NqY;
            }
        });
        this.A03 = AnonymousClass016.A01(new C63622uN(context, 3));
    }

    public static Boolean A00() {
        return Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313287067507693L));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Boolean A01() {
        boolean z;
        if (A00().booleanValue()) {
            z = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313287069867009L);
        }
        return Boolean.valueOf(z);
    }
}
