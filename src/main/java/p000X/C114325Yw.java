package p000X;

import androidx.lifecycle.Lifecycle;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.jvm.functions.Function1;

/* renamed from: X.5Yw */
/* loaded from: classes4.dex */
public final class C114325Yw {
    public Lifecycle A00;
    public InterfaceC75783dc A01;
    public final ImmutableList A02;
    public final C114315Yv A03;

    public C114325Yw(Lifecycle lifecycle, InterfaceC75783dc interfaceC75783dc, C114315Yv c114315Yv, ImmutableList immutableList) {
        C24750yX.A0G(c114315Yv, 1);
        this.A03 = c114315Yv;
        this.A02 = immutableList;
        this.A01 = interfaceC75783dc;
        this.A00 = lifecycle;
    }

    public final ListenableFuture A00() {
        ListenableFuture listenableFutureA02;
        C114335Yx c114335Yx = new C114335Yx(this.A00, this.A01, this.A02);
        C114315Yv c114315Yv = this.A03;
        ImmutableList immutableList = c114335Yx.A02;
        if (immutableList.size() == 0) {
            ImmutableList immutableListM410of = ImmutableList.m410of();
            C24750yX.A0C(immutableListM410of);
            listenableFutureA02 = new C1FJ(new C2C1(immutableListM410of));
        } else {
            InterfaceC75783dc interfaceC75783dc = c114335Yx.A01;
            if (interfaceC75783dc == null) {
                InterfaceC76673fl interfaceC76673fl = c114315Yv.A00.A00.A00;
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A09(interfaceC76673fl, 65552);
                FbUserSession fbUserSession = C19p.A07;
                interfaceC75783dc = (InterfaceC75783dc) AbstractC29061Hl.A05(interfaceC76673fl, C1BN.A06(interfaceC90234Iy), 66232);
            }
            listenableFutureA02 = C2AA.A02(new C187318rZ((Function1) new C186668qQ(13, c114335Yx, immutableList), 9), interfaceC75783dc.ATJ(immutableList), C26G.A01);
        }
        Lifecycle lifecycle = c114335Yx.A00;
        return !C24750yX.areEqual(lifecycle, C2BG.A00) ? AbstractC33076FjY.A00(lifecycle, listenableFutureA02) : listenableFutureA02;
    }

    public final void A01(U9W u9w) {
        C8s2 c8s2 = new C8s2(this, 3);
        C4E6 c4e6A03 = C4E6.A03(A00());
        C24750yX.A0C(c4e6A03);
        C1E6.A0E(new C56271RzN(u9w, 2), c4e6A03, c8s2);
    }
}
