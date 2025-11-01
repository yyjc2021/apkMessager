package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.widget.recyclerview.BetterRecyclerView;
import java.lang.ref.WeakReference;

/* renamed from: X.Jql, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41865Jql {
    public static final C865641e A0M = C865641e.A00();
    public Context A00;
    public View A01;
    public View A02;
    public C4CK A03;
    public C4CK A04;
    public FbUserSession A05;
    public C0M4 A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public EnumC39923Ix6 A0C;
    public C40980JaA A0D;
    public InterfaceC44438Kwg A0E;
    public InterfaceC44438Kwg A0F;
    public JYU A0G;
    public C37505Hs0 A0H;
    public JVY A0I;
    public BaseItem A0J;
    public C113475Ty A0K;
    public BetterRecyclerView A0L;

    public static final CompositionInfo A00(C41865Jql c41865Jql, BaseItem baseItem) {
        JWB jwb = (JWB) C273418w.A0D(c41865Jql.A08);
        C24750yX.A0G(baseItem, 0);
        Integer numA0W = C0RG.A0u;
        Integer num = C0RG.A0N;
        J29 j29 = jwb.A00;
        if (j29 != null) {
            WeakReference weakReference = j29.A00;
            if (weakReference.get() != null) {
                C42349K4c c42349K4c = (C42349K4c) weakReference.get();
                CallerContext callerContext = C42349K4c.A1j;
                numA0W = c42349K4c.A11.A0W();
            }
            J29 j292 = jwb.A00;
            C24750yX.A0F(j292);
            WeakReference weakReference2 = j292.A00;
            if (weakReference2.get() != null) {
                C42349K4c c42349K4c2 = (C42349K4c) weakReference2.get();
                CallerContext callerContext2 = C42349K4c.A1j;
                num = KDC.A00(c42349K4c2) ? C0RG.A01 : C0RG.A00;
            }
        }
        return new CompositionInfo(numA0W, num, baseItem.A09, null, null, null, null, null, null, null, -1, 0, 0, 0, 0, 0, -1, -1, -1, 0, -1);
    }

    public static final void A01(C39197Iiv c39197Iiv, C41865Jql c41865Jql, CompositionInfo compositionInfo, EffectItem effectItem) {
        C0M4 c0m4 = c41865Jql.A06;
        if (((AbstractC36549HYc) c0m4.get()).A06(effectItem)) {
            AbstractC36549HYc.A00(c41865Jql.A05, c0m4, c39197Iiv, effectItem);
            ((AbstractC36549HYc) c0m4.get()).A02(new C42556KCc(1, c41865Jql, compositionInfo, effectItem), effectItem);
        } else {
            ((IYt) c0m4.get()).A07(new C37805Hxn(c39197Iiv), new KCZ(c39197Iiv, c41865Jql, compositionInfo), effectItem, false);
            AbstractC36549HYc.A00(c41865Jql.A05, c0m4, c39197Iiv, effectItem);
        }
    }
}
