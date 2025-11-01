package p000X;

import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.7sP */
/* loaded from: classes5.dex */
public final class C7sP implements InterfaceC165467o1 {
    public final InterfaceC21901AcL A00;
    public final C7p1 A01;
    public final InterfaceC22279Aiz A02;

    public C7sP(C206639r3 c206639r3) {
        this.A00 = EnumC149266xR.A0H;
        InterfaceC22279Aiz interfaceC22279Aiz = c206639r3.A00;
        if (interfaceC22279Aiz == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.A02 = interfaceC22279Aiz;
        this.A01 = new C7p1(new C167387sQ(), null);
    }

    public C7sP(InterfaceC22279Aiz interfaceC22279Aiz) {
        this.A00 = EnumC149266xR.A0H;
        this.A02 = interfaceC22279Aiz;
        this.A01 = new C7p1(new C167387sQ(), null);
    }

    public static void A00(InterfaceC22278Aiy interfaceC22278Aiy, InterfaceC22290AjA interfaceC22290AjA, InterfaceC22279Aiz interfaceC22279Aiz, ImmutableList.Builder builder) {
        builder.add((Object) new C168137tj(interfaceC22278Aiy, interfaceC22290AjA, AbstractC144746pK.A01, 255));
        builder.add((Object) new C7sP(interfaceC22279Aiz));
    }

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(c1gb, 2);
        C24750yX.A0G(interfaceC21908AcS, 3);
        if (!this.A01.BZY(interfaceC21908AcS, i)) {
            return c1gb;
        }
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
        C6ER c6er = c131016Ek.A01.A02;
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c44101wk, null);
        float[] fArrAgk = this.A02.Agk(c6er, ((AbstractC187088rA) interfaceC164647mX).A0F);
        C29Y c29y = C29X.A02;
        anonymousClass273A01.A2P(new C169417vu(c1gb, new C29X(null, new C61672qw(C0RG.A01, 1.0f, 1)), fArrAgk));
        return anonymousClass273A01.A00;
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }
}
