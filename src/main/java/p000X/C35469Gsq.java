package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.Future;

/* renamed from: X.Gsq, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35469Gsq implements InterfaceC36319HNu {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public AbstractC32578FQc A05;
    public InterfaceC36315HNq A06;
    public InterfaceC36404HRe A07;
    public C32830Fcx A08;
    public GC2 A09;
    public InterfaceC36320HNv A0A;
    public SettableFuture A0B;
    public SettableFuture A0C;
    public InterfaceC12750aj A0D;

    @Override // p000X.InterfaceC36319HNu
    public void BeS(EnumC32463FLf enumC32463FLf) {
        C32830Fcx c32830Fcx = this.A08;
        Future future = c32830Fcx.A0I;
        if (future != null && !future.isDone()) {
            AbstractC22356AkH.A1W(c32830Fcx.A0I);
        }
        c32830Fcx.A0B = ImmutableList.builder();
        HD3 hd3 = new HD3(enumC32463FLf, c32830Fcx);
        C273418w.A0G(c32830Fcx.A04);
        c32830Fcx.A0I = ECH.A0p(C18N.A1X(C1CO.A0A(c32830Fcx.A01), 36323144012681169L) ? c32830Fcx.A05 : c32830Fcx.A02).submit(hd3);
    }
}
