package p000X;

import android.content.Context;
import android.view.MotionEvent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.reactions.sendbar.colorstrategy.ReactionsBarColorStrategyParams;
import com.facebook.xapp.messaging.reactions.sendbar.fragment.ReactionsBarParams;
import java.util.EnumMap;
import java.util.LinkedHashSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.ALd */
/* loaded from: classes5.dex */
public final class C21397ALd implements E91 {
    public final /* synthetic */ int A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ MotionEvent A02;
    public final /* synthetic */ C0X0 A03;
    public final /* synthetic */ FbUserSession A04;
    public final /* synthetic */ C21384AKk A05;
    public final /* synthetic */ InterfaceC164647mX A06;
    public final /* synthetic */ InterfaceC21908AcS A07;
    public final /* synthetic */ Integer A08;
    public final /* synthetic */ C03G A09;
    public final /* synthetic */ boolean A0A;

    public C21397ALd(Context context, MotionEvent motionEvent, C0X0 c0x0, FbUserSession fbUserSession, C21384AKk c21384AKk, InterfaceC164647mX interfaceC164647mX, InterfaceC21908AcS interfaceC21908AcS, Integer num, C03G c03g, int i, boolean z) {
        this.A09 = c03g;
        this.A05 = c21384AKk;
        this.A06 = interfaceC164647mX;
        this.A0A = z;
        this.A02 = motionEvent;
        this.A00 = i;
        this.A01 = context;
        this.A04 = fbUserSession;
        this.A08 = num;
        this.A03 = c0x0;
        this.A07 = interfaceC21908AcS;
    }

    @Override // p000X.E91
    public final void BwT(boolean z, boolean z2) {
        EnumMap enumMap = new EnumMap(C9Y6.class);
        enumMap.put((EnumMap) C9Y6.A03, (C9Y6) Boolean.valueOf(z2));
        List list = (List) this.A09.element;
        C21384AKk c21384AKk = this.A05;
        InterfaceC164647mX interfaceC164647mX = this.A06;
        LinkedHashSet linkedHashSetA00 = C21384AKk.A00(interfaceC164647mX, this.A0A);
        int rawY = this.A00 + ((int) this.A02.getRawY());
        String str = ((AbstractC187088rA) interfaceC164647mX).A08;
        boolean z3 = c21384AKk.A0O;
        InterfaceC22143AgT interfaceC22143AgT = c21384AKk.A0E;
        Context context = this.A01;
        C24750yX.A0G(interfaceC22143AgT, 0);
        int iB8l = interfaceC22143AgT.B8l(context);
        int iBCq = interfaceC22143AgT.BCq(context);
        ReactionsBarColorStrategyParams reactionsBarColorStrategyParams = new ReactionsBarColorStrategyParams();
        reactionsBarColorStrategyParams.A00 = iB8l;
        reactionsBarColorStrategyParams.A01 = iBCq;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C273418w.A0G(c21384AKk.A03);
        FbUserSession fbUserSession = this.A04;
        C21384AKk.A01(this.A03, c21384AKk, new ReactionsBarParams(reactionsBarColorStrategyParams, this.A08, str, enumMap, list, linkedHashSetA00, rawY, 0, z3, C165767og.A00(fbUserSession, true), ((C166507qN) C273418w.A0D(c21384AKk.A02)).A02(fbUserSession)), this.A07);
    }
}
