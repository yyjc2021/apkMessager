package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.facebook.inject.FbInjector;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;

/* renamed from: X.DLb */
/* loaded from: classes6.dex */
public final class C28081DLb implements InterfaceC76463fM {
    public final Context A00 = FbInjector.A00();

    private C79693n5 A00(EnumC34131dQ enumC34131dQ, MigColorScheme migColorScheme, String str) throws Resources.NotFoundException {
        ColorDrawable colorDrawableA06 = AbstractC22352AkD.A06(migColorScheme.BHB());
        ImmutableList immutableListM410of = ImmutableList.m410of();
        ImmutableList immutableListM410of2 = ImmutableList.m410of();
        Integer num = C0RG.A01;
        int iB7S = migColorScheme.B7S();
        float dimension = this.A00.getResources().getDimension(C2IH.A04.textSizeResId);
        Drawable drawableA0A = enumC34131dQ == null ? null : ((C45761zk) AbstractC22354AkF.A0u()).A0A(enumC34131dQ, migColorScheme.CsG(EnumC45781zm.A0H));
        Preconditions.checkNotNull(str);
        return new C79693n5(colorDrawableA06, drawableA0A, immutableListM410of2, immutableListM410of, str, num, dimension, 0, iB7S);
    }

    @Override // p000X.InterfaceC76463fM
    public C79693n5 AYV(MigColorScheme migColorScheme) throws Resources.NotFoundException {
        return A00(EnumC34131dQ.A0A, migColorScheme, this.A00.getResources().getString(2132018531));
    }

    @Override // p000X.InterfaceC76463fM
    public C79693n5 Ae8(MigColorScheme migColorScheme) throws Resources.NotFoundException {
        return A00(EnumC34131dQ.A7t, migColorScheme, this.A00.getResources().getString(2132020715));
    }

    @Override // p000X.InterfaceC76463fM
    public C79693n5 Afv(MigColorScheme migColorScheme) {
        return A00(null, migColorScheme, this.A00.getResources().getString(2132020711));
    }

    @Override // p000X.InterfaceC76463fM
    public C79693n5 Afx(MigColorScheme migColorScheme) throws Resources.NotFoundException {
        Context context = this.A00;
        String string = context.getResources().getString(2132020048);
        AbstractC93744aC.A17(context);
        return A00(null, migColorScheme, string);
    }

    @Override // p000X.InterfaceC76463fM
    public C79693n5 B26(MigColorScheme migColorScheme, boolean z) throws Resources.NotFoundException {
        Context context = this.A00;
        AbstractC93744aC.A17(context);
        if (z) {
            return AYV(migColorScheme);
        }
        return A00(EnumC34131dQ.A7t, migColorScheme, context.getResources().getString(2132029133));
    }

    @Override // p000X.InterfaceC76463fM
    public C79693n5 BOT(MigColorScheme migColorScheme) {
        return A00(null, migColorScheme, this.A00.getResources().getString(2132020048));
    }
}
