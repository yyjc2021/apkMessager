package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import java.util.Collections;
import java.util.List;

/* renamed from: X.7r4, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C7r4 {
    /* JADX WARN: Removed duplicated region for block: B:6:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C207499t2 c207499t2, C140626hx c140626hx, boolean z) {
        boolean z2;
        final InterfaceC90084Ig interfaceC90084IgAr1 = c140626hx.Ar1();
        InterfaceC22181AhA interfaceC22181AhA = new InterfaceC22181AhA(interfaceC90084IgAr1) { // from class: X.7r5
            public final InterfaceC90084Ig A00;

            {
                C24750yX.A0G(interfaceC90084IgAr1, 2);
                this.A00 = interfaceC90084IgAr1;
            }

            @Override // p000X.InterfaceC22181AhA
            public int AX0(InterfaceC21908AcS interfaceC21908AcS) {
                return 0;
            }

            @Override // p000X.InterfaceC22181AhA
            public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
                return ((C40691qE) C272118f.A01(16691)).A06("play_audio_interstitial");
            }

            @Override // p000X.InterfaceC22181AhA
            public void Bud(Context context, View view, InterfaceC21908AcS interfaceC21908AcS) {
                C24750yX.A0I(context, view);
                FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
                C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSessionA08, 49369);
                C9W1 c9w1 = (C9W1) view.findViewById(R.id._name_removed__res_0x7f0b0178);
                C8tG c8tG = (C8tG) view.findViewById(R.id._name_removed__res_0x7f0b017a);
                C0X0 c0x0BjJ = this.A00.BjJ();
                if (c0x0BjJ != null) {
                    if (c8tG == null && c9w1 == null) {
                        return;
                    }
                    ((C137946dB) C273418w.A0D(c273418wA02)).A02(c0x0BjJ, new AB9(fbUserSessionA08, c9w1, c8tG), null, null, "play_audio_interstitial");
                }
            }
        };
        boolean zA06 = ((C40691qE) C272118f.A01(16691)).A06("play_audio_interstitial");
        List listSingletonList = Collections.singletonList(new C7r6(interfaceC22181AhA, null, zA06, zA06, false));
        C24750yX.A0C(listSingletonList);
        C149256xQ c149256xQ = (C149256xQ) c140626hx.A07;
        final MigColorScheme migColorSchemeAf6 = c149256xQ.Af6();
        if (z) {
            z2 = ((MobileConfigUnsafeContext) c140626hx.A06()).Ac4(36317410237690364L);
        }
        C149536xs c149536xs = new C149536xs(C7r9.A00);
        C0K4 c0k4AzV = c149256xQ.AzV();
        C149536xs c149536xs2 = new C149536xs(C7rA.A00);
        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341122009471523L);
        boolean zAc42 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341122009602597L);
        C24750yX.A0G(migColorSchemeAf6, 1);
        C24750yX.A0G(c0k4AzV, 5);
        c140626hx.A0C(new C187368rf(c140626hx, migColorSchemeAf6, c149536xs, c0k4AzV, c149536xs2, c207499t2, 1, z2, zAc4, zAc42));
        c140626hx.A0B(new C22400Al0(26, c140626hx, listSingletonList, true));
        new C137926d9(false);
        InterfaceC22349AkA interfaceC22349AkA = c149256xQ.A0W;
        if (interfaceC22349AkA.BIw().A1J()) {
            return;
        }
        final FbUserSession fbUserSessionAo4 = interfaceC22349AkA.Ao4();
        C24750yX.A0G(fbUserSessionAo4, 0);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36318544103487429L)) {
            final C4H5 c4h5Adn = c140626hx.Adn();
            c140626hx.A08.add(new InterfaceC22149AgZ(fbUserSessionAo4, migColorSchemeAf6, c4h5Adn) { // from class: X.7rB
                public final FbUserSession A00;
                public final MigColorScheme A01;
                public final C4H5 A02;

                {
                    C24750yX.A0G(c4h5Adn, 2);
                    this.A00 = fbUserSessionAo4;
                    this.A02 = c4h5Adn;
                    this.A01 = migColorSchemeAf6;
                }

                @Override // p000X.InterfaceC22149AgZ
                public C1GB AfM(FbUserSession fbUserSession, C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
                    C24750yX.A0G(fbUserSession, 0);
                    C24750yX.A0G(interfaceC21908AcS, 4);
                    return new C8tZ(fbUserSession, this.A01, this.A02, ((C131016Ek) interfaceC21908AcS).A00);
                }

                @Override // p000X.InterfaceC22149AgZ
                public boolean BVM(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
                    C24750yX.A0G(fbUserSession, 0);
                    C24750yX.A0G(interfaceC21908AcS, 1);
                    InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                    new C137926d9(false);
                    return (interfaceC164647mX instanceof C6BT) && !((AbstractC187088rA) interfaceC164647mX).A0F && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36318544103487429L);
                }
            });
        }
    }
}
