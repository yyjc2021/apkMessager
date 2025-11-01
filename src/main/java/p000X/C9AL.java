package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.google.common.collect.ImmutableList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.9AL */
/* loaded from: classes5.dex */
public final class C9AL extends C4K7 {
    public View.OnClickListener A00;
    public View.OnClickListener A01;
    public ImmutableList A02;

    public static void A00(Context context, ViewGroup viewGroup) {
        LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e0118, viewGroup);
        Resources resources = context.getResources();
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190044), resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190044));
        marginLayoutParams.setMarginEnd(resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190004));
        viewGroup.setLayoutParams(marginLayoutParams);
    }

    @Override // p000X.C4K7
    public void Bro(C44C c44c, int i) {
        View.OnClickListener onClickListener;
        View view;
        C206029px c206029px;
        C24750yX.A0G(c44c, 0);
        int i2 = c44c.A01;
        if (i2 == 1) {
            String str = (String) AbstractC93744aC.A0g(this.A02, i);
            onClickListener = this.A00;
            C24750yX.A0G(str, 0);
            view = c44c.A0I;
            C24750yX.A0K(view, "null cannot be cast to non-null type com.facebook.messaging.rtc.incall.impl.chiclet.ChicletParticipantContainer");
            C0M4 c0m4 = ((C197959Vr) view).A00;
            if (c0m4 == null) {
                AbstractC165607oQ.A1C();
                throw C0RU.createAndThrow();
            }
            C176288Kx c176288Kx = (C176288Kx) c0m4.get();
            if (!str.equals(c176288Kx.A00)) {
                c176288Kx.A00 = str;
                if (C8r3.A0T(c176288Kx)) {
                    ADZ adz = (ADZ) C8r3.A0O(c176288Kx);
                    c206029px = new C206029px();
                    C2N6.A06(adz);
                    if (adz == null) {
                        throw AnonymousClass001.A0R("mParticipantId");
                    }
                    c206029px.A00 = adz.A00;
                } else {
                    c206029px = new C206029px();
                }
                c206029px.A00 = str;
                ADZ adz2 = new ADZ();
                adz2.A00 = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c176288Kx.A0a(adz2);
            }
        } else {
            if (i2 != 0) {
                return;
            }
            onClickListener = this.A01;
            view = c44c.A0I;
        }
        view.setOnClickListener(onClickListener);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Context contextA0B = AbstractC93734aB.A0B(view);
        C24750yX.A0F(layoutParams);
        layoutParams.width = contextA0B.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190044);
        layoutParams.height = contextA0B.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190044);
        view.setLayoutParams(layoutParams);
    }

    @Override // p000X.C4K7
    public C44C Byn(ViewGroup viewGroup, int i) {
        String str;
        C24750yX.A0G(viewGroup, 0);
        if (i != 0) {
            List list = C44C.A0J;
            C197959Vr c197959Vr = new C197959Vr(AbstractC93734aB.A0B(viewGroup));
            c197959Vr.A00 = C273318u.A00(68181);
            Context contextA0B = AbstractC93734aB.A0B(c197959Vr);
            c197959Vr.A01 = C27791Ba.A00(contextA0B, 66911);
            A00(contextA0B, c197959Vr);
            c197959Vr.A02 = (FbFrameLayout) c197959Vr.requireViewById(R.id._name_removed__res_0x7f0b10af);
            return new C9AQ(c197959Vr);
        }
        C197909Vm c197909Vm = new C197909Vm(AbstractC93734aB.A0B(viewGroup));
        c197909Vm.A01 = (C1930498x) AbstractC272018e.A05(66072);
        Context context = c197909Vm.getContext();
        A00(context, c197909Vm);
        c197909Vm.setImportantForAccessibility(2);
        c197909Vm.A02 = (FbFrameLayout) c197909Vm.requireViewById(R.id._name_removed__res_0x7f0b10af);
        C1930498x c1930498x = c197909Vm.A01;
        if (c1930498x == null) {
            str = "participantViewCreator";
        } else {
            C190448xy c190448xyA00 = c1930498x.A00(context, AbstractC175878It.A01(c197909Vm, "SelfParticipantChicletContainer"), 4);
            FbFrameLayout fbFrameLayout = c197909Vm.A02;
            if (fbFrameLayout != null) {
                fbFrameLayout.addView(c190448xyA00);
                c197909Vm.A00 = c190448xyA00;
                return new C9AR(c197909Vm);
            }
            str = "selfViewHolder";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A02.size();
    }

    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        return !C24750yX.areEqual(this.A02.get(i), "SELF_ID") ? 1 : 0;
    }
}
