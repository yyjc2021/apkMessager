package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import com.facebook.inject.FbInjector;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;

/* renamed from: X.DLc */
/* loaded from: classes6.dex */
public final class C28082DLc implements InterfaceC76463fM {
    public final Context A00 = FbInjector.A00();

    public static C79693n5 A00(Resources resources, C28082DLc c28082DLc, MigColorScheme migColorScheme, int i) throws Resources.NotFoundException {
        String string = resources.getString(i);
        ImmutableList.m410of();
        ImmutableList.m410of();
        Integer num = C0RG.A01;
        int iBCT = migColorScheme.BCT();
        float dimension = c28082DLc.A00.getResources().getDimension(C2IH.A04.textSizeResId);
        ColorDrawable colorDrawable = new ColorDrawable(migColorScheme.BHB());
        ImmutableList immutableListM410of = ImmutableList.m410of();
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) 0);
        Preconditions.checkNotNull(string);
        return new C79693n5(colorDrawable, null, immutableListM411of, immutableListM410of, string, num, dimension, 0, iBCT);
    }

    @Override // p000X.InterfaceC76463fM
    public C79693n5 AYV(MigColorScheme migColorScheme) throws Resources.NotFoundException {
        String string = this.A00.getResources().getString(2132018531);
        ColorDrawable colorDrawableA06 = AbstractC22352AkD.A06(migColorScheme.BHB());
        ImmutableList.m410of();
        ImmutableList.m410of();
        Integer num = C0RG.A01;
        int iAmk = migColorScheme.Amk();
        float dimension = this.A00.getResources().getDimension(C2IH.A04.textSizeResId);
        ImmutableList immutableListM410of = ImmutableList.m410of();
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) 0);
        Preconditions.checkNotNull(string);
        return new C79693n5(colorDrawableA06, null, immutableListM411of, immutableListM410of, string, num, dimension, 0, iAmk);
    }

    @Override // p000X.InterfaceC76463fM
    public C79693n5 Ae8(MigColorScheme migColorScheme) throws Resources.NotFoundException {
        Context context = this.A00;
        String string = context.getResources().getString(2132020712);
        String string2 = context.getResources().getString(2132020713);
        ImmutableList.m410of();
        ImmutableList.m410of();
        Integer num = C0RG.A01;
        int color = context.getResources().getColor(C01872._name_removed__res_0x7f1800d8, null);
        float dimension = this.A00.getResources().getDimension(C2IH.A04.textSizeResId);
        ColorDrawable colorDrawableA06 = AbstractC22352AkD.A06(migColorScheme.BHB());
        Integer numA10 = AbstractC93734aB.A10();
        ImmutableList immutableListM410of = string2 == null ? ImmutableList.m410of() : ImmutableList.m411of((Object) string2);
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) numA10);
        int iAjM = migColorScheme.AjM();
        Preconditions.checkNotNull(string);
        return new C79693n5(colorDrawableA06, null, immutableListM411of, immutableListM410of, string, num, dimension, iAjM, color);
    }

    @Override // p000X.InterfaceC76463fM
    public C79693n5 Afv(MigColorScheme migColorScheme) {
        return A00(this.A00.getResources(), this, migColorScheme, 2132020711);
    }

    @Override // p000X.InterfaceC76463fM
    public C79693n5 Afx(MigColorScheme migColorScheme) {
        return A00(this.A00.getResources(), this, migColorScheme, 2132035391);
    }

    @Override // p000X.InterfaceC76463fM
    public C79693n5 B26(MigColorScheme migColorScheme, boolean z) throws Resources.NotFoundException {
        String string = this.A00.getResources().getString(2132029133);
        ColorDrawable colorDrawableA06 = AbstractC22352AkD.A06(migColorScheme.BHB());
        ImmutableList immutableListM410of = ImmutableList.m410of();
        ImmutableList immutableListM410of2 = ImmutableList.m410of();
        Integer num = C0RG.A01;
        int iAmk = migColorScheme.Amk();
        float dimension = this.A00.getResources().getDimension(C2IH.A04.textSizeResId);
        Preconditions.checkNotNull(string);
        return new C79693n5(colorDrawableA06, null, immutableListM410of2, immutableListM410of, string, num, dimension, 0, iAmk);
    }

    @Override // p000X.InterfaceC76463fM
    public C79693n5 BOT(MigColorScheme migColorScheme) throws Resources.NotFoundException {
        String string = this.A00.getResources().getString(2132035391);
        ImmutableList immutableListM410of = ImmutableList.m410of();
        ImmutableList immutableListM410of2 = ImmutableList.m410of();
        Integer num = C0RG.A01;
        int iBCT = migColorScheme.BCT();
        float dimension = this.A00.getResources().getDimension(C2IH.A04.textSizeResId);
        ColorDrawable colorDrawableA06 = AbstractC22352AkD.A06(migColorScheme.BHB());
        Preconditions.checkNotNull(string);
        return new C79693n5(colorDrawableA06, null, immutableListM410of2, immutableListM410of, string, num, dimension, 0, iBCT);
    }
}
