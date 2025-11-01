package p000X;

import android.net.Uri;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.resources.p103ui.FbProgressBar;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ie8 */
/* loaded from: classes8.dex */
public final class C38992Ie8 extends FbFrameLayout implements LifecycleObserver {
    public C0X0 A00;
    public LifecycleOwner A01;
    public Observer A02;
    public Observer A03;
    public RecyclerView A04;
    public C37551Hsk A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C41681s6 A0E;
    public LithoView A0F;
    public LithoView A0G;
    public ThreadKey A0H;
    public MigColorScheme A0I;
    public FbProgressBar A0J;
    public C41998JtT A0K;
    public C40731JQa A0L;
    public JS2 A0M;
    public C0K4 A0N;
    public C0K4 A0O;
    public boolean A0P;
    public boolean A0Q;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(J0S j0s, C38992Ie8 c38992Ie8) {
        boolean z;
        C39056IfS c39056IfS;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (j0s instanceof C39051IfN) {
            C39051IfN c39051IfN = (C39051IfN) j0s;
            C46408Lzd c46408Lzd = c39051IfN.A00;
            if (c46408Lzd != null) {
                FbUserSession fbUserSession = (FbUserSession) c38992Ie8.A0O.getValue();
                MigColorScheme migColorScheme = c38992Ie8.A0I;
                C18P.A1J(fbUserSession, migColorScheme);
                C45209LZt c45209LZt = new C45209LZt();
                c45209LZt.A01 = fbUserSession;
                c45209LZt.A03 = c46408Lzd;
                c45209LZt.A02 = migColorScheme;
                c45209LZt.A00 = c46408Lzd.hashCode();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(c45209LZt);
            }
            List list = c39051IfN.A01;
            if ((list instanceof Collection) && list.isEmpty()) {
                z = false;
                FbUserSession fbUserSession2 = (FbUserSession) c38992Ie8.A0O.getValue();
                ThreadKey threadKey = c38992Ie8.A0H;
                C24750yX.A0G(fbUserSession2, 1);
                C37877HzT c37877HzT = new C37877HzT();
                c37877HzT.A01 = fbUserSession2;
                c37877HzT.A03 = threadKey;
                c37877HzT.A04 = z;
                c37877HzT.A00 = AbstractC93744aC.A03(C37877HzT.class, threadKey);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(c37877HzT);
                C41790Jnc c41790Jnc = (C41790Jnc) C273418w.A0D(c38992Ie8.A0B);
                list.size();
                C37885Hzb c37885Hzb = new C37885Hzb();
                c37885Hzb.A00 = "stickers_to_render";
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c41790Jnc.A02(c37885Hzb);
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                int i = 0;
                while (r10.hasNext()) {
                }
                arrayListA0t.addAll(arrayListA0t2);
                if (c39051IfN.A03) {
                }
            } else {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((C22641Ap3) it.next()).A00 > 1) {
                        z = true;
                        break;
                    }
                }
                z = false;
                FbUserSession fbUserSession22 = (FbUserSession) c38992Ie8.A0O.getValue();
                ThreadKey threadKey2 = c38992Ie8.A0H;
                C24750yX.A0G(fbUserSession22, 1);
                C37877HzT c37877HzT2 = new C37877HzT();
                c37877HzT2.A01 = fbUserSession22;
                c37877HzT2.A03 = threadKey2;
                c37877HzT2.A04 = z;
                c37877HzT2.A00 = AbstractC93744aC.A03(C37877HzT.class, threadKey2);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(c37877HzT2);
                C41790Jnc c41790Jnc2 = (C41790Jnc) C273418w.A0D(c38992Ie8.A0B);
                list.size();
                C37885Hzb c37885Hzb2 = new C37885Hzb();
                c37885Hzb2.A00 = "stickers_to_render";
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c41790Jnc2.A02(c37885Hzb2);
                ArrayList arrayListA0t22 = AnonymousClass001.A0t();
                int i2 = 0;
                for (Object obj : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    C22641Ap3 c22641Ap3 = (C22641Ap3) obj;
                    Uri uri = c22641Ap3.A01;
                    Uri uri2 = c22641Ap3.A03;
                    Uri uri3 = c22641Ap3.A02;
                    if (uri3 != null) {
                        C39055IfR c39055IfR = new C39055IfR();
                        c39055IfR.A00 = uri3;
                        c39056IfS = c39055IfR;
                    } else if (C18P.A1Z(c38992Ie8.A0N) && uri != null) {
                        C39055IfR c39055IfR2 = new C39055IfR();
                        c39055IfR2.A00 = uri;
                        c39056IfS = c39055IfR2;
                    } else if (uri2 != null) {
                        C39056IfS c39056IfS2 = new C39056IfS();
                        c39056IfS2.A00 = uri2;
                        c39056IfS = c39056IfS2;
                    } else {
                        i2 = i3;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    CallerContext callerContext = C37879HzV.A07;
                    JQY jqy = (JQY) C273418w.A0D(c38992Ie8.A08);
                    JS2 js2 = c38992Ie8.A0M;
                    C18P.A1K(jqy, js2);
                    C37879HzV c37879HzV = new C37879HzV();
                    c37879HzV.A02 = c22641Ap3;
                    c37879HzV.A01 = i2;
                    c37879HzV.A06 = c39056IfS;
                    c37879HzV.A04 = jqy;
                    c37879HzV.A05 = js2;
                    c37879HzV.A03 = new C37947I1r(c37879HzV, 6);
                    c37879HzV.A00 = c22641Ap3.A05.A02.hashCode();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0t22.add(c37879HzV);
                    i2 = i3;
                }
                arrayListA0t.addAll(arrayListA0t22);
                if (c39051IfN.A03) {
                    arrayListA0t.add(new C37878HzU());
                }
            }
        }
        C2IO.A01(new KX0(j0s, c38992Ie8, arrayListA0t));
    }

    public static final void A01(C38992Ie8 c38992Ie8) {
        LithoView lithoView = c38992Ie8.A0F;
        C41681s6 c41681s6 = c38992Ie8.A0E;
        BZ3 bz3A05 = C25470Bx8.A05(c41681s6);
        bz3A05.A01.A00 = c38992Ie8.A0I.BCT();
        bz3A05.A2P(2132023194);
        C25470Bx8 c25470Bx8 = bz3A05.A01;
        c25470Bx8.A04 = true;
        c25470Bx8.A03 = new KT2(c38992Ie8);
        lithoView.A10(bz3A05.A2N());
        LithoView lithoView2 = c38992Ie8.A0G;
        C38353IIc c38353IIcA05 = C38689IVe.A05(c41681s6);
        FbUserSession fbUserSession = (FbUserSession) c38992Ie8.A0O.getValue();
        C38689IVe c38689IVe = c38353IIcA05.A01;
        c38689IVe.A00 = fbUserSession;
        BitSet bitSet = c38353IIcA05.A02;
        bitSet.set(0);
        c38689IVe.A01 = c38992Ie8.A0H;
        c38689IVe.A02 = C41185JdZ.A00;
        AbstractC88894Cm.A01(bitSet, c38353IIcA05.A03);
        c38353IIcA05.A0D();
        lithoView2.A10(c38353IIcA05.A01);
        J0S j0s = (J0S) c38992Ie8.A0K.A04.getValue();
        if (j0s != null) {
            A00(j0s, c38992Ie8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(C38992Ie8 c38992Ie8) {
        boolean z;
        Object objA10;
        AbstractC882949k abstractC882949k = c38992Ie8.A04.A0K;
        C24750yX.A0K(abstractC882949k, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) abstractC882949k;
        int iA1r = linearLayoutManager.A1r();
        int iA1t = linearLayoutManager.A1t();
        if (iA1r != -1) {
            C066307b c066307b = new C066307b(iA1r, iA1t);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = c066307b.iterator();
            while (it.hasNext()) {
                int iA03 = AbstractC22352AkD.A03(it);
                AbstractC56454S8e abstractC56454S8e = (AbstractC56454S8e) C273418w.A0D(c38992Ie8.A06);
                if (iA03 >= 0 && iA03 < abstractC56454S8e.getItemCount() && (objA10 = AbstractC36437HSs.A10(abstractC56454S8e, iA03)) != null) {
                    arrayListA0t.add(objA10);
                }
            }
            ArrayList<C37879HzV> arrayListA0t2 = AnonymousClass001.A0t();
            for (Object obj : arrayListA0t) {
                if (obj instanceof C37879HzV) {
                    arrayListA0t2.add(obj);
                }
            }
            for (C37879HzV c37879HzV : arrayListA0t2) {
                C40988JaI c40988JaI = (C40988JaI) C273418w.A0D(c38992Ie8.A07);
                C22641Ap3 c22641Ap3 = c37879HzV.A02;
                if (C18P.A1Z(c38992Ie8.A0N)) {
                    z = true;
                    if (c22641Ap3.A01 == null) {
                        z = false;
                    }
                }
                c40988JaI.A03(c22641Ap3, c37879HzV.A01, z, c38992Ie8.A0H.A1T());
            }
        }
    }

    public final void A03(boolean z) {
        if (z) {
            JXy jXy = (JXy) C273418w.A0D(this.A0A);
            Integer num = C0RG.A0N;
            jXy.A02(false, num);
            ((C40988JaI) C273418w.A0D(this.A07)).A05(this.A0H.A1T());
            if (!this.A0Q) {
                ((C41790Jnc) C273418w.A0D(this.A0B)).A03(C0RG.A00, num, ((C40988JaI) C273418w.A0D(this.A07)).A01(), false);
            }
            A02(this);
            this.A0Q = true;
            this.A0K.A06();
        } else if (this.A0P) {
            ((JXy) C273418w.A0D(this.A0A)).A01();
            ((C41790Jnc) C273418w.A0D(this.A0B)).A01(C37884Hza.A00);
            C40988JaI c40988JaI = (C40988JaI) C273418w.A0D(this.A07);
            this.A0O.getValue();
            c40988JaI.A04(this.A0H.A1T());
        }
        this.A0P = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-1170736331);
        super.onAttachedToWindow();
        this.A04.A1J(this.A05);
        C41998JtT c41998JtT = this.A0K;
        c41998JtT.A04.observeForever(this.A03);
        c41998JtT.A05.observeForever(this.A02);
        C0DX.A0C(1194135860, iA06);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwner = this.A01;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        this.A0K.A05();
        ((JXy) C273418w.A0D(this.A0A)).A01();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(200676928);
        super.onDetachedFromWindow();
        this.A04.A1K(this.A05);
        C41998JtT c41998JtT = this.A0K;
        c41998JtT.A04.removeObserver(this.A03);
        c41998JtT.A05.removeObserver(this.A02);
        C0DX.A0C(-1875865269, iA06);
    }
}
