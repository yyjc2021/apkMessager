package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class KKK implements InterfaceC50855OfR, InterfaceC44490KxX, InterfaceC44498Kxf {
    public Fragment A00;
    public final Context A02;
    public final C44944LDo A03;
    public final AnonymousClass473 A04;
    public final boolean A05;
    public InterfaceC44164Ks8 A01 = this;
    public final C0K4 A06 = AnonymousClass016.A00(C0RG.A0C, new C50368OOe(this, 43));

    public KKK(Context context, C44944LDo c44944LDo, AnonymousClass473 anonymousClass473, boolean z) {
        this.A02 = context;
        this.A04 = anonymousClass473;
        this.A03 = c44944LDo;
        this.A05 = z;
    }

    public final View A00() {
        Fragment fragment = this.A00;
        if (fragment != null) {
            return fragment.mView;
        }
        return null;
    }

    public final Fragment A01() {
        Fragment fragment = this.A00;
        if (fragment != null) {
            return fragment;
        }
        throw AnonymousClass001.A0P("Not attached to a fragment!");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A02(Drawable drawable) {
        C36830Hdz c36830Hdz;
        Thread threadA15 = AbstractC36437HSs.A15();
        Thread threadCurrentThread = Thread.currentThread();
        if (threadA15 != threadCurrentThread) {
            throw C18O.A0W("This function operates on Views and must run on the main thread, but it is running on ", threadCurrentThread.getName());
        }
        LDY ldy = this.A03.A01.A03;
        if (ldy != null) {
            if (drawable == null) {
                C36830Hdz c36830Hdz2 = ldy.A07;
                if (c36830Hdz2 != null) {
                    c36830Hdz2.setVisibility(0);
                }
                ImageView imageView = ldy.A06;
                if (imageView == 0) {
                    return;
                }
                imageView.setImageDrawable(null);
                c36830Hdz = imageView;
            } else {
                ImageView imageView2 = ldy.A06;
                if (imageView2 != null) {
                    imageView2.setImageDrawable(drawable);
                }
                ImageView imageView3 = ldy.A06;
                if (imageView3 != null) {
                    imageView3.setVisibility(0);
                }
                C36830Hdz c36830Hdz3 = ldy.A07;
                c36830Hdz = c36830Hdz3;
                if (c36830Hdz3 == null) {
                    return;
                }
            }
            c36830Hdz.setVisibility(8);
        }
    }

    public final void A03(InterfaceC30062E6z interfaceC30062E6z, Function1 function1) {
        JR0 jr0 = new JR0();
        jr0.A00 = null;
        jr0.A01 = null;
        Context context = this.A02;
        C0X0 childFragmentManager = A01().getChildFragmentManager();
        C24750yX.A0C(childFragmentManager);
        KKE kke = new KKE(context, AbstractC37438Hqe.A0A.A00(interfaceC30062E6z, this.A01, this.A04), childFragmentManager, HUP.A00(function1, jr0, 17));
        this.A03.A02(kke, new C44933LDb(C44943LDn.A00(null, null, null, jr0.A01, kke, null, null, null), new C44935LDd(jr0.A00)));
    }

    public final void A04(final Function0 function0) {
        if (this.A00 == null) {
            C28901Gt.A01(C1HA.A03, AbstractC44809L6o.A00(230), "Fragment is null when trying to close bottom sheet", null);
        } else {
            this.A03.AOr(new MEY(null), function0 != null ? new Runnable() { // from class: X.KTn
                public static final String __redex_internal_original_name = "FoaGenericContainerKt$sam$java_lang_Runnable$0";

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    function0.invoke();
                }
            } : null);
        }
    }

    public final void A05(Function1 function1) {
        C41580Jjw c41580Jjw;
        if (function1 != null) {
            c41580Jjw = new C41580Jjw();
            c41580Jjw.A00 = null;
            function1.invoke(c41580Jjw);
        } else {
            c41580Jjw = null;
        }
        C44944LDo c44944LDo = this.A03;
        EnumC36980HgU enumC36980HgU = c41580Jjw != null ? c41580Jjw.A00 : null;
        C49954O5r c49954O5r = c44944LDo.A04;
        c49954O5r.A00.A0D((Context) c49954O5r.A02.invoke(), enumC36980HgU);
    }

    @Override // p000X.InterfaceC44498Kxf
    public void A7y(InterfaceC44565Kyl interfaceC44565Kyl) {
        C24750yX.A0G(interfaceC44565Kyl, 0);
        C36809Hdd c36809Hdd = this.A03.A01.A0C;
        if (c36809Hdd == null) {
            throw AnonymousClass001.A0P("In order to use window insets animation callback, you need to set a KeyboardMode to the container");
        }
        c36809Hdd.A06.A00.add(interfaceC44565Kyl);
    }

    @Override // p000X.InterfaceC50855OfR
    public void AAW(Fragment fragment) {
        this.A00 = fragment;
    }

    @Override // p000X.InterfaceC50855OfR
    public void AO2() {
        this.A00 = null;
    }

    @Override // p000X.InterfaceC50855OfR
    public void AUM(String str) {
        this.A03.A03(str);
    }

    @Override // p000X.InterfaceC44490KxX
    public void CAu() {
        LEK lek = this.A03.A01.A07;
        if (lek != null) {
            lek.A0A.A0H = false;
        }
    }

    @Override // p000X.InterfaceC44490KxX
    public void CAv() {
        LEK lek = this.A03.A01.A07;
        if (lek != null) {
            lek.A0A.A0H = true;
        }
    }

    @Override // p000X.InterfaceC50855OfR
    public void CfG(MZX mzx) {
        InterfaceC30062E6z interfaceC30062E6z = mzx.A00;
        Function0 function0 = mzx.A03;
        Integer num = mzx.A02;
        Context context = this.A02;
        C0X0 childFragmentManager = A01().getChildFragmentManager();
        C24750yX.A0C(childFragmentManager);
        KKE kke = new KKE(context, AbstractC37438Hqe.A0A.A00(interfaceC30062E6z, this.A01, this.A04), childFragmentManager, function0);
        C44944LDo.A00(this.A03, C44943LDn.A01(kke, num), kke, new C44935LDd(null));
    }

    @Override // p000X.InterfaceC44498Kxf
    public void Cpk(InterfaceC44565Kyl interfaceC44565Kyl) {
        C24750yX.A0G(interfaceC44565Kyl, 0);
        C36809Hdd c36809Hdd = this.A03.A01.A0C;
        if (c36809Hdd == null) {
            throw AnonymousClass001.A0P("In order to use window insets animation callback, you need to set a KeyboardMode to the container");
        }
        c36809Hdd.A06.A00.remove(interfaceC44565Kyl);
    }
}
