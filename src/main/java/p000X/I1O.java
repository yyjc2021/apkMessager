package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class I1O extends AbstractC37926I0w {
    public I1O(C41681s6 c41681s6) {
        super(c41681s6);
        ((AbstractC37926I0w) this).A05 = c41681s6;
        this.A0A = true;
        ((AbstractC37926I0w) this).A01 = new C26736Cij();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.AbstractC37926I0w, p000X.AbstractC37931I1b
    public AbstractC88894Cm A0S(C40334JAd c40334JAd) {
        C41797Jnk c41797Jnk = new C41797Jnk();
        C03G c03gA0x = AbstractC22352AkD.A0x();
        return AbstractC36436HSr.A0i(new KWD(c41797Jnk, this, c03gA0x), "fds_pressed_state_experimental_render", c03gA0x);
    }
}
