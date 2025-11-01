package p000X;

import android.content.res.Resources;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Od, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196599Od extends LithoView implements LifecycleObserver, InterfaceC22306AjT {
    public C1GB A00;
    public C197359Ri A01;
    public boolean A02;

    @Override // p000X.InterfaceC21975AdY
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        C21225ADg c21225ADg = (C21225ADg) interfaceC21880Abz;
        C24750yX.A0G(c21225ADg, 0);
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(getContext());
        boolean z = c21225ADg.A0C;
        CLC clc = c21225ADg.A04;
        boolean z2 = c21225ADg.A0A;
        boolean z3 = c21225ADg.A0B;
        C197359Ri c197359Ri = this.A01;
        BOE boe = c21225ADg.A03;
        int i = c21225ADg.A01;
        int i2 = c21225ADg.A00;
        List list = c21225ADg.A08;
        Integer num = c21225ADg.A05;
        Integer num2 = c21225ADg.A06;
        C1GB c1gb = this.A00;
        boolean z4 = c21225ADg.A09;
        boolean z5 = this.A02;
        C18O.A1O(fbUserSessionA0G, 1, c197359Ri);
        C24852BmT c24852BmT = new C24852BmT();
        c24852BmT.A02 = fbUserSessionA0G;
        c24852BmT.A0D = z;
        c24852BmT.A06 = clc;
        c24852BmT.A0B = z2;
        c24852BmT.A0C = z3;
        c24852BmT.A05 = c197359Ri;
        c24852BmT.A04 = boe;
        c24852BmT.A01 = i;
        c24852BmT.A00 = i2;
        c24852BmT.A09 = list;
        c24852BmT.A07 = num;
        c24852BmT.A08 = num2;
        c24852BmT.A03 = c1gb;
        c24852BmT.A0E = z5;
        c24852BmT.A0A = z4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A10(c24852BmT);
    }

    @Override // com.facebook.litho.BaseMountingView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(341943731);
        super.onAttachedToWindow();
        Object context = getContext();
        if (context instanceof LifecycleOwner) {
            C24750yX.A0K(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            ((LifecycleOwner) context).getLifecycle().addObserver(this);
        }
        this.A01.A0Z(this);
        C0DX.A0C(2048964300, iA06);
    }

    @Override // com.facebook.litho.BaseMountingView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1694347709);
        Object context = getContext();
        if (context instanceof LifecycleOwner) {
            C24750yX.A0K(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            ((LifecycleOwner) context).getLifecycle().removeObserver(this);
        }
        this.A01.A0X();
        A0y();
        super.onDetachedFromWindow();
        C0DX.A0C(-378850922, iA06);
    }
}
