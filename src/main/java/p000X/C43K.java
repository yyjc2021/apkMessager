package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.util.TriState;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.List;
import java.util.Set;

/* renamed from: X.43K */
/* loaded from: classes3.dex */
public final class C43K implements InterfaceC50549OYa, OWB {
    public List A00;
    public final C1GO A01;
    public final C0M4 A02;
    public final FbSharedPreferences A03;
    public final Set A04;
    public final C1A9 A05;
    public final C1A9 A06;
    public final InterfaceC12750aj A07;

    public C43K() {
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
        C271918d c271918d = new C271918d(32923);
        Set setA0A = AbstractC272018e.A0A(88);
        C1GO c1go = (C1GO) C272118f.A01(65725);
        C90884Ma c90884Ma = new C90884Ma(this, 2);
        C1A9 c1a9 = (C1A9) AbstractC272018e.A05(66221);
        C1A9 c1a92 = (C1A9) C272118f.A01(66220);
        this.A03 = fbSharedPreferences;
        this.A02 = c271918d;
        this.A04 = setA0A;
        this.A01 = c1go;
        this.A07 = c90884Ma;
        this.A06 = c1a9;
        this.A05 = c1a92;
    }

    @Override // p000X.InterfaceC50549OYa
    public void A83(AnonymousClass473 anonymousClass473) {
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) ((FbUserSession) anonymousClass473);
        if (fbUserSessionImpl.A04) {
            return;
        }
        C1A9 c1a9 = this.A06;
        String str = fbUserSessionImpl.A00;
        C1A8 c1a8 = c1a9.A07;
        if (c1a8 != null) {
            C1AD c1ad = new C1AD(c1a8.A00.B2l());
            C19Y c19yA00 = C1A8.A00(c1a8, str);
            if (c19yA00 != null) {
                c19yA00.A02(c1ad);
            }
            synchronized (c1a9) {
                C1AD c1ad2 = c1a9.A04;
                TriState[] triStateArr = c1ad.A02;
                int length = triStateArr.length;
                TriState[] triStateArr2 = c1ad2.A02;
                int length2 = triStateArr2.length;
                AnonymousClass066.A04(AnonymousClass001.A1P(length, length2));
                for (int i = 0; i < length2; i++) {
                    triStateArr2[i] = triStateArr[i];
                    c1ad2.A01[i] = c1ad.A01[i];
                    c1ad2.A00[i] = c1ad.A00[i];
                }
            }
        }
    }

    @Override // p000X.InterfaceC50549OYa
    public void AB9(AnonymousClass473 anonymousClass473) {
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) ((FbUserSession) anonymousClass473);
        boolean z = fbUserSessionImpl.A04;
        C1A9 c1a9 = this.A06;
        if (!z) {
            String str = fbUserSessionImpl.A00;
            C1A8 c1a8 = c1a9.A07;
            if (c1a8 != null) {
                C1AD c1ad = c1a9.A04;
                C19Y c19yA00 = C1A8.A00(c1a8, str);
                if (c19yA00 != null) {
                    c19yA00.A03(c1ad);
                }
            }
        }
        c1a9.A05();
    }

    @Override // p000X.InterfaceC50549OYa
    public C4ZB AbK() {
        return new C43L(this);
    }

    @Override // p000X.OWB
    public C4ZB AbL(FbUserSession fbUserSession) {
        return new C43L(this);
    }

    @Override // p000X.InterfaceC50549OYa
    public String AvF() {
        return "GkConfigurationComponent";
    }

    @Override // p000X.OWB
    public long B0X() {
        return AnonymousClass001.A07(this.A07.get());
    }

    @Override // p000X.InterfaceC50549OYa
    public boolean BcK() {
        C1AD c1ad = this.A05.A04;
        synchronized (c1ad) {
            int length = c1ad.A02.length;
            for (int i = 0; i < length; i++) {
                if (!TriState.UNSET.equals(c1ad.A00[i])) {
                    return true;
                }
            }
            return false;
        }
    }

    @Override // p000X.InterfaceC50549OYa
    public boolean D8F() {
        return false;
    }
}
