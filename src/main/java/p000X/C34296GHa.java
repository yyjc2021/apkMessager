package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.inject.FbInjector;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.Set;

/* renamed from: X.GHa */
/* loaded from: classes7.dex */
public final class C34296GHa {
    public final Context A00 = FbInjector.A00();

    public static ImmutableList A00(C34296GHa c34296GHa, C33774FvV c33774FvV, MigColorScheme migColorScheme, String str, String str2, Set set) throws Resources.NotFoundException {
        AnonymousClass576 anonymousClass576A00;
        AnonymousClass576 anonymousClass576A002;
        if (set.contains(C18N.A0a(str))) {
            EnumC34141dR enumC34141dR = EnumC34141dR.A14;
            C2JK c2jk = C2JK.SIZE_32;
            anonymousClass576A00 = DAC.A03(enumC34141dR, c2jk, migColorScheme);
            anonymousClass576A002 = DAC.A03(EnumC34141dR.A0t, c2jk, migColorScheme);
        } else {
            Context context = c34296GHa.A00;
            String string = context.getResources().getString(2132024536);
            String string2 = context.getResources().getString(2132024535);
            EnumC34141dR enumC34141dR2 = EnumC34141dR.A14;
            C2JK c2jk2 = C2JK.SIZE_32;
            anonymousClass576A00 = DAC.A00(enumC34141dR2, c2jk2, new GwA(c34296GHa, c33774FvV, str, str2, 0), migColorScheme, string);
            anonymousClass576A002 = DAC.A00(EnumC34141dR.A0t, c2jk2, new GwA(c34296GHa, c33774FvV, str, str2, 1), migColorScheme, string2);
        }
        return ImmutableList.m412of((Object) anonymousClass576A00, (Object) anonymousClass576A002);
    }
}
