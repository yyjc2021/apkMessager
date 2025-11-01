package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.zero.sdk.fb4a.ZeroSDKServiceProvider;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.4jW */
/* loaded from: classes4.dex */
public final class C98784jW implements C46a {
    public final C0M4 A01 = new C271818c(16582);
    public final C0M4 A00 = new C271818c(49161);

    @NeverInline
    public C98784jW() {
    }

    private TE0 A00(InterfaceC78003jp interfaceC78003jp) {
        return new TE0(((C58412TDu) interfaceC78003jp.getState()).A01.A00);
    }

    public static Boolean A01(C98784jW c98784jW) {
        Object objA0N;
        long j;
        C97454hG c97454hG = (C97454hG) c98784jW.A00.get();
        if (AbstractC93754aD.A1W(c97454hG.A00)) {
            objA0N = C1CO.A08();
            j = 2342158722933073896L;
        } else {
            objA0N = C18N.A0N(c97454hG.A01);
            j = 2324144328718559214L;
        }
        C1DO c1doA02 = AbstractC62132rj.A02();
        ((AbstractC62132rj) c1doA02).A00 = true;
        return Boolean.valueOf(C18N.A1V(c1doA02.A02(), objA0N, j));
    }

    public static Boolean A02(C98784jW c98784jW) {
        Object objA0N;
        long j;
        C97454hG c97454hG = (C97454hG) c98784jW.A00.get();
        if (AbstractC93754aD.A1W(c97454hG.A00)) {
            objA0N = C1CO.A08();
            j = 36315713719314407L;
        } else {
            objA0N = C18N.A0N(c97454hG.A01);
            j = 18301319504799725L;
        }
        C1DO c1doA02 = AbstractC62132rj.A02();
        ((AbstractC62132rj) c1doA02).A00 = true;
        return Boolean.valueOf(C18N.A1V(c1doA02.A02(), objA0N, j));
    }

    @Override // p000X.C46a
    public int Afn() {
        return -1;
    }

    @Override // p000X.C46a
    public void Bwy(int i) {
        TE0 te0A00;
        InterfaceC78003jp interfaceC78003jp = ((ZeroSDKServiceProvider) this.A01.get()).A00;
        if (interfaceC78003jp != null) {
            AbstractC93764aE.A0i();
            if (i == 86559) {
                te0A00 = A00(interfaceC78003jp);
                te0A00.A09 = C18N.A1V(C1DO.A07, C1CO.A08(), 2342168734501722858L);
            } else if (i == 23594) {
                te0A00 = A00(interfaceC78003jp);
                te0A00.A0D = C18N.A1V(C1DO.A07, C1CO.A08(), 36314137466314872L);
            } else if (i == 23668) {
                te0A00 = A00(interfaceC78003jp);
                te0A00.A0E = C18N.A1V(C1DO.A07, C1CO.A08(), 36314158941151358L);
            } else if (i == 5745) {
                te0A00 = A00(interfaceC78003jp);
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                C1DO c1do = C1DO.A07;
                te0A00.A03 = ((MobileConfigUnsafeContext) interfaceC90164IoA08).BGU(c1do, 36874231266541896L);
                te0A00.A04 = ((MobileConfigUnsafeContext) C1CO.A08()).BGU(c1do, 36874231266607433L);
                te0A00.A02 = ((MobileConfigUnsafeContext) C1CO.A08()).BGU(c1do, 36874231266672970L);
                te0A00.A05 = ((MobileConfigUnsafeContext) C1CO.A08()).BGU(c1do, 36874231266476359L);
            } else if (i == 29711) {
                te0A00 = A00(interfaceC78003jp);
                te0A00.A08 = C18N.A1V(C1DO.A07, C1CO.A08(), 36314244840497329L);
            } else if (i == 29710) {
                te0A00 = A00(interfaceC78003jp);
                te0A00.A0A = C18N.A1V(C1DO.A07, C1CO.A08(), 36314240545530032L);
            } else if (i == 36716) {
                te0A00 = A00(interfaceC78003jp);
                te0A00.A07 = false;
            } else {
                if (i != 36464 && i != 36465) {
                    return;
                }
                te0A00 = A00(interfaceC78003jp);
                te0A00.A0C = A02(this).booleanValue();
                te0A00.A0B = A01(this).booleanValue();
            }
            boolean z = te0A00.A09;
            boolean z2 = te0A00.A0D;
            boolean z3 = te0A00.A0F;
            boolean z4 = te0A00.A0E;
            String str = te0A00.A03;
            String str2 = te0A00.A04;
            String str3 = te0A00.A02;
            String str4 = te0A00.A05;
            boolean z5 = te0A00.A0A;
            boolean z6 = te0A00.A08;
            boolean z7 = te0A00.A07;
            boolean z8 = te0A00.A0B;
            int i2 = te0A00.A01;
            int i3 = te0A00.A00;
            boolean z9 = te0A00.A0C;
            boolean z10 = te0A00.A06;
            C58414TDz c58414TDz = new C58414TDz();
            c58414TDz.A09 = z;
            c58414TDz.A0D = z2;
            c58414TDz.A0F = z3;
            c58414TDz.A0E = z4;
            c58414TDz.A03 = str;
            c58414TDz.A04 = str2;
            c58414TDz.A02 = str3;
            c58414TDz.A05 = str4;
            c58414TDz.A0A = z5;
            c58414TDz.A08 = z6;
            c58414TDz.A07 = z7;
            c58414TDz.A0B = z8;
            c58414TDz.A01 = i2;
            c58414TDz.A00 = i3;
            c58414TDz.A0C = z9;
            c58414TDz.A06 = z10;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            SND snd = new SND();
            snd.A00 = c58414TDz;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC78003jp.AOu(snd);
        }
    }
}
