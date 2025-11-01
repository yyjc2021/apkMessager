package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.common.AiBotPickerEntryPointResolver;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class C07 extends CZN {
    public final Context A00;
    public final C0X0 A01;
    public final FbUserSession A02;
    public final InterfaceC875145m A03;
    public final C273418w A04;
    public final AiBotPickerEntryPointResolver A05;
    public final E9H A06;
    public final C27847D9o A07;
    public final C22367AkT A08;
    public final String A09;
    public final C0K4 A0A;
    public final C0K4 A0B;

    public C07(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, AiBotPickerEntryPointResolver aiBotPickerEntryPointResolver, E9H e9h, D9J d9j, String str, String str2) {
        C24750yX.A0G(c0x0, 5);
        super.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = context;
        this.A02 = fbUserSession;
        this.A09 = str2;
        this.A01 = c0x0;
        this.A03 = interfaceC875145m;
        this.A05 = aiBotPickerEntryPointResolver;
        this.A06 = e9h;
        this.A04 = C273318u.A00(49277);
        Integer num = C0RG.A0C;
        this.A0B = AnonymousClass016.A00(num, new C22532AnB(30, d9j, this));
        this.A0A = C22424AlO.A00(num, this, 13);
        this.A07 = new C27847D9o(context, c0x0, fbUserSession, interfaceC875145m);
        this.A08 = C18O.A0G();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C07(Context context, C0X0 c0x0, C2ON c2on, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, E9H e9h, D9J d9j, String str, String str2) {
        this(context, c0x0, fbUserSession, interfaceC875145m, new AiBotPickerEntryPointResolver(c2on, null), e9h, d9j, str, str2);
        C18O.A1O(fbUserSession, 2, interfaceC875145m);
    }
}
