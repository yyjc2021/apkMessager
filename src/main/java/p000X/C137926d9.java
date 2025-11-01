package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.6d9 */
/* loaded from: classes4.dex */
public final class C137926d9 {
    public final long A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final long A06;
    public final long A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final C273418w A0F;

    public C137926d9(boolean z) {
        this.A08 = z;
        this.A0F = C273518x.A00(131089);
        this.A09 = ((MobileConfigUnsafeContext) A00(this)).Ac4(z ? 72341109124110867L : 72341109124176404L);
        this.A05 = ((MobileConfigUnsafeContext) A00(this)).AxI(72622584100947036L);
        this.A07 = ((MobileConfigUnsafeContext) A00(this)).AxI(72622584101012573L);
        this.A01 = ((MobileConfigUnsafeContext) A00(this)).AxI(72622584101078110L);
        this.A00 = ((MobileConfigUnsafeContext) A00(this)).AxI(72622584101143647L);
        this.A02 = ((MobileConfigUnsafeContext) A00(this)).AxI(72622584101209184L);
        this.A0A = ((MobileConfigUnsafeContext) A00(this)).Ac4(2378184118338263573L);
        this.A0B = ((MobileConfigUnsafeContext) A00(this)).Ac4(2378184118338329110L);
        this.A03 = ((MobileConfigUnsafeContext) A00(this)).AxI(72622584101405793L);
        this.A04 = ((MobileConfigUnsafeContext) A00(this)).AxI(72622584101471330L);
        this.A0D = ((MobileConfigUnsafeContext) A00(this)).Ac4(72341109124897303L);
        this.A06 = ((MobileConfigUnsafeContext) A00(this)).AxI(72622584101733476L);
        this.A0E = ((MobileConfigUnsafeContext) A00(this)).Ac4(72341109125224986L);
        this.A0C = ((MobileConfigUnsafeContext) A00(this)).Ac4(72341109125356059L);
    }

    public static final C4A5 A00(C137926d9 c137926d9) {
        return (C4A5) c137926d9.A0F.A00.get();
    }

    public final boolean A01(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(this.A08 ? 36318544103290819L : 36318544103225282L);
    }

    public final boolean A02(ThreadKey threadKey) {
        if (threadKey.A16() || threadKey.A1D()) {
            return false;
        }
        return C18N.A1X(C1CO.A08(), this.A08 ? 36321645069420281L : 36321645069092597L);
    }

    public C137926d9() {
        this(false);
    }
}
