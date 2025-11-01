package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import com.facebook.payments.confirmation.ConfirmationCommonParams;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;

/* loaded from: classes9.dex */
public final class LM6 extends C4K7 {
    public Context A00;
    public InterfaceC76673fl A01;
    public ConfirmationCommonParams A02;
    public AbstractC48678NGv A03;
    public ImmutableList A04;

    public static final LM6 A00(C45U c45u) {
        LM6 lm6 = new LM6();
        lm6.A00 = ECH.A03();
        lm6.A04 = ImmutableList.m410of();
        lm6.A01 = c45u.BBz();
        return lm6;
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) throws Resources.NotFoundException {
        LMA lma = (LMA) c44c;
        lma.A0B(this.A03);
        lma.A0A(ECI.A0F(this.A01), (InterfaceC44120KrQ) this.A04.get(i));
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        C47796MoP c47796MoP = (C47796MoP) C28231Dh.A01(this.A00, 115466);
        EnumC46578MGf enumC46578MGf = this.A02.A02.A01;
        ImmutableMap immutableMap = c47796MoP.A00;
        if (!immutableMap.containsKey(enumC46578MGf)) {
            enumC46578MGf = EnumC46578MGf.SIMPLE;
        }
        Object obj = immutableMap.get(enumC46578MGf);
        Preconditions.checkNotNull(obj);
        LMA lmaByp = ((OUB) ((MVA) obj).A02.get()).Byp(viewGroup, ECI.A0F(this.A01), (L6M) this.A04.get(i));
        lmaByp.A07(false);
        return lmaByp;
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A04.size();
    }

    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        return i;
    }
}
