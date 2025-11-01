package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;

/* renamed from: X.651, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass651 implements CallerContextable {
    public static final String __redex_internal_original_name = "MarkFolderSeenHelper";
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public boolean A06;

    public final void A00(EnumC28011By enumC28011By) {
        if (this.A06) {
            return;
        }
        C36611i3 c36611i3 = (C36611i3) this.A04.A00.get();
        c36611i3.A00.get();
        if (((InterfaceC90534Kk) c36611i3.A03.get()).ApG(enumC28011By).A01 != 0) {
            this.A06 = true;
            C273418w.A07(this.A01).A08(new OBT(this, enumC28011By), 2000L);
        }
    }
}
