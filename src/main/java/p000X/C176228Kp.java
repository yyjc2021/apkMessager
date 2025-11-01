package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.8Kp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C176228Kp extends C8r3 {
    public final Context A00;
    public final FbUserSession A01;
    public final InterfaceC22164Ags A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C176228Kp(FbUserSession fbUserSession, Context context) {
        super("FullscreenInstructionPresenter");
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(context, 2);
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A02 = new InterfaceC22164Ags() { // from class: X.91X
            @Override // p000X.InterfaceC22164Ags
            public void BSS() {
                C207059rx c207059rx;
                C176228Kp c176228Kp = this.A00;
                if (C8r3.A0T(c176228Kp)) {
                    C21219ADa c21219ADa = (C21219ADa) C8r3.A0O(c176228Kp);
                    c207059rx = new C207059rx();
                    C2N6.A06(c21219ADa);
                    c207059rx.A01 = c21219ADa.A01;
                    c207059rx.A00 = c21219ADa.A00;
                } else {
                    c207059rx = new C207059rx();
                }
                c207059rx.A01 = false;
                c207059rx.A00 = "";
                C21219ADa c21219ADa2 = new C21219ADa();
                c21219ADa2.A01 = false;
                c21219ADa2.A00 = "";
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c176228Kp.A0a(c21219ADa2);
            }

            @Override // p000X.InterfaceC22164Ags
            public void D6i(PfZ pfZ, String str) {
            }

            @Override // p000X.InterfaceC22164Ags
            public void DAE(String str, boolean z) {
                C207059rx c207059rx;
                if (z) {
                    C176228Kp c176228Kp = this.A00;
                    if (C8r3.A0T(c176228Kp)) {
                        C21219ADa c21219ADa = (C21219ADa) C8r3.A0O(c176228Kp);
                        c207059rx = new C207059rx();
                        C2N6.A06(c21219ADa);
                        c207059rx.A01 = c21219ADa.A01;
                        c207059rx.A00 = c21219ADa.A00;
                    } else {
                        c207059rx = new C207059rx();
                    }
                    c207059rx.A01 = true;
                    c207059rx.A00 = str;
                    C2N6.A07(str, "text");
                    C21219ADa c21219ADa2 = new C21219ADa();
                    c21219ADa2.A01 = c207059rx.A01;
                    String str2 = c207059rx.A00;
                    C2N6.A07(str2, "text");
                    c21219ADa2.A00 = str2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c176228Kp.A0a(c21219ADa2);
                }
            }
        };
    }
}
