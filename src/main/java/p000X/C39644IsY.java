package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* renamed from: X.IsY */
/* loaded from: classes8.dex */
public final class C39644IsY extends AbstractC39424Ioo {
    public static final String __redex_internal_original_name = "CreationLauncherFragment";
    public C39012Iek A00;
    public Function1 A01;
    public Function1 A02;
    public Function1 A03;
    public final C41688Jlp A04;
    public final String A05 = __redex_internal_original_name;
    public final C0K4 A06;
    public final C0K4 A07;
    public final C0K4 A08;
    public final C0K4 A09;
    public final C0K4 A0A;
    public final C0K4 A0B;
    public final C0K4 A0C;
    public final C0K4 A0D;
    public final C0K4 A0E;
    public final C0K4 A0F;
    public final C09a A0G;

    public C39644IsY() {
        C43747KkV c43747KkV = new C43747KkV(this, 5);
        Integer num = C0RG.A0C;
        this.A06 = C43747KkV.A00(num, c43747KkV, 16);
        C09a c09aA00 = C09a.A00();
        C24750yX.A0C(c09aA00);
        this.A0G = c09aA00;
        this.A04 = new C41688Jlp(LifecycleOwnerKt.getLifecycleScope(this));
        this.A0E = C43747KkV.A00(num, new C43747KkV(this, 13), 17);
        this.A0B = C43747KkV.A00(num, new C43747KkV(this, 10), 18);
        this.A08 = C43747KkV.A00(num, new C43747KkV(this, 7), 19);
        this.A0F = C43747KkV.A00(num, new C43747KkV(this, 14), 20);
        this.A0C = C43747KkV.A00(num, new C43747KkV(this, 11), 21);
        this.A09 = C43747KkV.A00(num, new C43747KkV(this, 8), 22);
        this.A0A = C43747KkV.A00(num, new C43747KkV(this, 9), 23);
        this.A0D = C43747KkV.A00(num, new C43747KkV(this, 12), 24);
        this.A07 = C43747KkV.A00(num, new C43747KkV(this, 6), 15);
        C43334Kdb.A04(this, LifecycleOwnerKt.getLifecycleScope(this), 33);
    }

    @NeverInline
    public static final void A02(C39644IsY c39644IsY, Function1 function1) {
        View view = c39644IsY.mView;
        if (view != null) {
            new C40846JUy().A00(null, view, function1);
        }
    }

    @Override // p000X.AbstractC39424Ioo, p000X.AbstractC37438Hqe
    public boolean A0C() {
        if (super.A0C()) {
            return true;
        }
        getChildFragmentManager().A1T();
        if (getChildFragmentManager().A0T() == 0) {
            return super.A0C();
        }
        return true;
    }

    @Override // p000X.AbstractC37438Hqe, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-1575165963);
        super.onDestroy();
        if (this.A00 != null) {
            Context context = getContext();
            if (context != null) {
                context.unregisterReceiver(this.A00);
            }
            this.A00 = null;
        }
        C0DX.A08(-811855980, iA02);
    }

    @Override // p000X.AbstractC39424Ioo, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        if (this.A00 == null) {
            this.A00 = new C39012Iek(new C43346Kdu(this, 3));
            C23940wd.A04(getContext(), this.A00);
        }
        getChildFragmentManager().A1J(new C36868Hed(this, 4));
        AbstractC36439HSu.A16(null, AbstractC22360AkL.A0H(this), C39615Is5.class);
    }
}
