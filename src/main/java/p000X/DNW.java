package p000X;

/* loaded from: classes6.dex */
public final class DNW implements E9V {

    /* renamed from: $t */
    public final int f1257$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public DNW(int i, Object obj, Object obj2, Object obj3) {
        this.f1257$t = i;
        this.A02 = obj3;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.E9V
    public void CA3() {
    }

    @Override // p000X.E9V
    public void CeR(C22614AoY c22614AoY) {
        switch (this.f1257$t) {
            case 0:
                C24750yX.A0G(c22614AoY, 0);
                C24675Bjc c24675Bjc = (C24675Bjc) this.A02;
                ((C22833AsR) this.A01).A03(Long.parseLong(c22614AoY.A06), "PYMK_MESSENGER_STORY", c24675Bjc.A04.indexOf(c22614AoY), AbstractC22355AkG.A0s(c24675Bjc.A02));
                break;
            case 1:
                C24750yX.A0G(c22614AoY, 0);
                C25136Br3 c25136Br3 = (C25136Br3) this.A02;
                long jIndexOf = c25136Br3.A0B.indexOf(c22614AoY);
                C22833AsR c22833AsR = (C22833AsR) this.A01;
                c22833AsR.A03(Long.parseLong(c22614AoY.A06), "pymk_messenger_friend_requests_left_nav", jIndexOf, AbstractC22355AkG.A0s(c25136Br3.A06));
                c22833AsR.A07(c25136Br3.A01, C2KN.A08, C2KO.A0i, C2KS.A12);
                break;
        }
    }
}
