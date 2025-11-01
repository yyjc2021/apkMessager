package p000X;

import android.content.Context;
import android.os.Looper;
import android.util.SparseArray;
import com.facebook.orca.R;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LD5 implements InterfaceC50491OVd {
    public final Context A02;
    public final SparseArray A03;
    public final InterfaceC44480KxM A05;
    public final AbstractC36793HdN A06;
    public final Map A07;
    public final Map A08;
    public final LD8 A04 = new LD8(Looper.getMainLooper(), new LDB(this));
    public final AtomicBoolean A09 = AbstractC36435HSq.A1K(false);
    public final AtomicReference A0A = new AtomicReference();
    public C36768Hcy A01 = null;
    public volatile boolean A0B = false;
    public AbstractC36771Hd1 A00 = null;

    public LD5(Context context, SparseArray sparseArray, HYD hyd, InterfaceC44480KxM interfaceC44480KxM, Map map, Map map2) {
        this.A05 = interfaceC44480KxM;
        this.A02 = context;
        this.A03 = sparseArray;
        this.A06 = hyd != null ? new C36795HdP(hyd, LDG.A02) : null;
        this.A08 = map;
        this.A07 = map2;
    }

    public static void A00(LD5 ld5, int i) {
        InterfaceC50440OSt interfaceC50440OSt = (InterfaceC50440OSt) ld5.A0A.get();
        if (interfaceC50440OSt != null) {
            AbstractC40851qU.A01(AbstractC10760Rg.A0V("BloksSurface_notify_on_render_surface_", i));
            try {
                interfaceC50440OSt.CPG(i);
            } finally {
                AbstractC40851qU.A00();
            }
        }
    }

    public static void A01(final LD5 ld5, C36795HdP c36795HdP, int i, final int i2) {
        A00(ld5, 10);
        Runnable runnable = new Runnable() { // from class: X.LD6
            public static final String __redex_internal_original_name = "BloksSurface$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                LD5 ld52 = this.A01;
                int i3 = i2;
                if (i3 != -1) {
                    LD5.A00(ld52, i3);
                }
            }
        };
        AbstractC40851qU.A01("BloksSurface_create_bloks_hosting_component");
        try {
            Map map = ld5.A08;
            map.putAll(c36795HdP.A02);
            Context context = ld5.A02;
            HYD hyd = c36795HdP.A00;
            InterfaceC44480KxM interfaceC44480KxM = ld5.A05;
            new SparseArray();
            Map map2 = ld5.A07;
            SparseArray sparseArrayClone = ld5.A03.clone();
            sparseArrayClone.put(R.id._name_removed__res_0x7f0b026d, runnable);
            LBR.A00(context);
            LBR.A00(hyd);
            LBR.A00(interfaceC44480KxM);
            C36768Hcy c36768Hcy = new C36768Hcy(context, sparseArrayClone, hyd, interfaceC44480KxM, map, map2);
            AbstractC40851qU.A00();
            LD9 ld9 = new LD9(c36768Hcy, i);
            LD8 ld8 = ld5.A04;
            ld8.A00(ld8.obtainMessage(1, ld9));
        } catch (Throwable th) {
            AbstractC40851qU.A00();
            throw th;
        }
    }

    private void A02(JT1 jt1, Map map) {
        if (jt1 != null) {
            A00(this, 11);
            LD8 ld8 = this.A04;
            C24750yX.A0G(map, 2);
            LN5 ln5 = new LN5("BloksSurface_process_async_actions");
            ln5.A01 = jt1;
            ln5.A02 = map;
            ln5.A00 = 7;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ld8.A00(ld8.obtainMessage(2, ln5));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0022  */
    @Override // p000X.InterfaceC50491OVd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CQ4(AbstractC36793HdN abstractC36793HdN) {
        int i;
        int i2 = abstractC36793HdN.A00.A00;
        int i3 = 4;
        if (i2 == 4 || i2 == 5) {
            return;
        }
        boolean z = false;
        if (i2 == 3) {
            z = true;
            i3 = 5;
        }
        A00(this, i3);
        if (z) {
            return;
        }
        A00(this, 6);
        if (i2 == 0 || i2 == 1) {
            i = 9;
        } else {
            i = -1;
            if (i2 == 2) {
            }
        }
        if (!(abstractC36793HdN instanceof C36795HdP)) {
            if (abstractC36793HdN instanceof C39371Ins) {
                C39371Ins c39371Ins = (C39371Ins) abstractC36793HdN;
                A02(c39371Ins.A00, c39371Ins.A02);
                return;
            }
            return;
        }
        C36795HdP c36795HdP = (C36795HdP) abstractC36793HdN;
        if (this.A0B) {
            return;
        }
        A01(this, c36795HdP, 7, i);
        this.A0B = true;
    }
}
