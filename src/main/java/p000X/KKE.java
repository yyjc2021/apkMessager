package p000X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.meta.foa.cds.bottomsheet.MsgCdsBottomSheetFragment;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KKE implements InterfaceC50568OZd, InterfaceC50496OVj {
    public static final AtomicInteger A0B = new AtomicInteger();
    public Context A00;
    public FrameLayout A01;
    public C0X0 A02;
    public FrameLayout A03;
    public AbstractC37438Hqe A04;
    public final int A05;
    public final EnumC46564MFr A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final Function0 A0A;

    public KKE(Context context, Bundle bundle, C0X0 c0x0, Function0 function0) {
        C24750yX.A0G(function0, 4);
        this.A00 = context;
        this.A02 = c0x0;
        this.A0A = function0;
        this.A01 = AbstractC22352AkD.A08(context);
        String strValueOf = String.valueOf(A0B.incrementAndGet());
        C24750yX.A0G(strValueOf, 1);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = View.generateViewId();
        this.A09 = AbstractC10760Rg.A0Z("contentFragmentTag", strValueOf);
        this.A04 = (AbstractC37438Hqe) function0.invoke();
        bundle.putString("screen_id", strValueOf);
        this.A04.setArguments(bundle);
        this.A08 = strValueOf;
        this.A07 = this.A04.A0A();
        this.A06 = EnumC46564MFr.A03;
    }

    @Override // p000X.InterfaceC50568OZd
    public boolean A8F() {
        return true;
    }

    @Override // p000X.InterfaceC50568OZd
    public void ANz() {
        C0X0 c0x0 = this.A02;
        if (!c0x0.A0B && !c0x0.A1S()) {
            C0A7 c0a7 = new C0A7(c0x0);
            c0a7.A0L(this.A04);
            c0a7.A08();
        }
        FrameLayout frameLayout = this.A03;
        if (frameLayout == null) {
            throw AnonymousClass001.A0O();
        }
        frameLayout.removeAllViews();
    }

    @Override // p000X.InterfaceC50568OZd
    public String AYv() {
        return this.A07;
    }

    @Override // p000X.InterfaceC50568OZd
    public String Abw() {
        return this.A08;
    }

    @Override // p000X.InterfaceC50568OZd
    public View AgT(Context context) {
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(context);
        frameLayoutA08.setId(this.A05);
        this.A03 = frameLayoutA08;
        C0X0 c0x0 = this.A02;
        if (!c0x0.A0B && !c0x0.A1S()) {
            String str = this.A09;
            if (c0x0.A0a(str) != null) {
                C0A7 c0a7 = new C0A7(this.A02);
                c0a7.A0L(this.A04);
                c0a7.A08();
            }
            C0A7 c0a72 = new C0A7(this.A02);
            c0a72.A0H(frameLayoutA08, this.A04, str);
            c0a72.A08();
        }
        return frameLayoutA08;
    }

    @Override // p000X.InterfaceC50568OZd
    public /* bridge */ /* synthetic */ View ArK() {
        return this.A01;
    }

    @Override // p000X.InterfaceC50568OZd
    public EnumC46564MFr B5v() {
        return this.A06;
    }

    @Override // p000X.InterfaceC50568OZd
    public View BO0(Context context) {
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(context);
        frameLayoutA08.setId(this.A05);
        this.A03 = frameLayoutA08;
        return frameLayoutA08;
    }

    @Override // p000X.InterfaceC50496OVj
    public boolean Bqo() {
        return this.A04.A0C();
    }

    @Override // p000X.InterfaceC50568OZd
    public void Bts() {
        FrameLayout frameLayout = this.A03;
        if (frameLayout == null) {
            throw AnonymousClass001.A0O();
        }
        frameLayout.removeAllViews();
    }

    @Override // p000X.InterfaceC50568OZd
    public void C33() {
    }

    @Override // p000X.InterfaceC50568OZd
    public void C3x(boolean z) {
    }

    @Override // p000X.InterfaceC50568OZd
    public void Ce8(C36809Hdd c36809Hdd) {
    }

    @Override // p000X.InterfaceC50568OZd
    public boolean Clf(Context context, int i) {
        List listA02;
        Object next;
        Activity activityA00 = LBN.A00(context);
        if (!(activityA00 instanceof FragmentActivity) || (listA02 = LBN.A02(activityA00)) == null) {
            return false;
        }
        Iterator it = listA02.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            LifecycleOwner lifecycleOwner = (Fragment) next;
            if ((lifecycleOwner instanceof InterfaceC50494OVh) && ((MsgCdsBottomSheetFragment) ((InterfaceC50494OVh) lifecycleOwner)).A00 == i) {
                break;
            }
        }
        Fragment fragment = (Fragment) next;
        if (fragment == null) {
            return false;
        }
        this.A00 = context;
        this.A02 = fragment.getChildFragmentManager();
        AbstractC37438Hqe abstractC37438Hqe = this.A04;
        Bundle bundleA0G = C18N.A0G();
        abstractC37438Hqe.A0B(bundleA0G);
        AbstractC37438Hqe abstractC37438Hqe2 = (AbstractC37438Hqe) this.A0A.invoke();
        this.A04 = abstractC37438Hqe2;
        abstractC37438Hqe2.setArguments(bundleA0G);
        this.A01 = AbstractC22352AkD.A08(context);
        return true;
    }

    @Override // p000X.InterfaceC50568OZd
    public void Clp() {
    }

    @Override // p000X.InterfaceC50568OZd
    public void DHo(int i) {
        AbstractC37438Hqe abstractC37438Hqe = this.A04;
        InterfaceC44164Ks8 interfaceC44164Ks8A08 = abstractC37438Hqe.A08();
        InterfaceC44164Ks8 interfaceC44164Ks8 = (InterfaceC44164Ks8) AbstractC42008Jth.A01(i);
        if (interfaceC44164Ks8 == null || interfaceC44164Ks8.equals(interfaceC44164Ks8A08)) {
            return;
        }
        abstractC37438Hqe.A01 = interfaceC44164Ks8;
    }

    @Override // p000X.InterfaceC50568OZd
    public void destroy() {
    }

    @Override // p000X.InterfaceC50568OZd
    public Context getContext() {
        return this.A00;
    }

    @Override // p000X.InterfaceC50568OZd
    public void stop() {
    }
}
