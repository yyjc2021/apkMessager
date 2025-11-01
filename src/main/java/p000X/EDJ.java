package p000X;

import android.os.Parcelable;
import com.facebook.messaging.extensions.common.ExtensionIconModel;
import com.facebook.messaging.extensions.common.ExtensionParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public abstract class EDJ {
    public static ExtensionParams A00(Parcelable parcelable) {
        return A02(parcelable, null, EnumC32436FKd.A03, EnumC32538FOo.A09, null, null, null, -1, -1, 2132031144, false, false, true);
    }

    public static ExtensionParams A01(Parcelable parcelable, ExtensionIconModel extensionIconModel) {
        return A02(parcelable, extensionIconModel, EnumC32436FKd.A03, EnumC32538FOo.A0F, null, null, null, -1, -1, 2132021742, false, false, true);
    }

    public static ExtensionParams A02(Parcelable parcelable, ExtensionIconModel extensionIconModel, EnumC32436FKd enumC32436FKd, EnumC32538FOo enumC32538FOo, ThreadKey threadKey, ThreadViewColorScheme threadViewColorScheme, String str, int i, int i2, int i3, boolean z, boolean z2, boolean z3) {
        if (extensionIconModel != null && i2 != -1) {
            throw AnonymousClass001.A0P("Both icon resource and model supplied, please only use the extension icon model to follow design system guidelines.");
        }
        ExtensionParams extensionParams = new ExtensionParams();
        extensionParams.A06 = enumC32538FOo;
        extensionParams.A01 = i2;
        extensionParams.A02 = i3;
        extensionParams.A00 = i;
        extensionParams.A03 = parcelable;
        extensionParams.A05 = enumC32436FKd;
        extensionParams.A07 = threadKey;
        extensionParams.A0A = z;
        extensionParams.A0C = z3;
        extensionParams.A09 = str;
        extensionParams.A0B = z2;
        extensionParams.A08 = threadViewColorScheme;
        extensionParams.A04 = extensionIconModel;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return extensionParams;
    }

    public static ExtensionParams A03(Parcelable parcelable, ExtensionIconModel extensionIconModel, EnumC32538FOo enumC32538FOo, int i) {
        return A02(parcelable, extensionIconModel, EnumC32436FKd.A03, enumC32538FOo, null, null, null, -1, -1, i, false, false, true);
    }

    public static ExtensionParams A04(Parcelable parcelable, ExtensionParams extensionParams, ThreadKey threadKey) {
        C24750yX.A0G(extensionParams, 0);
        EnumC32538FOo enumC32538FOo = extensionParams.A06;
        int i = extensionParams.A01;
        int i2 = extensionParams.A02;
        int i3 = extensionParams.A00;
        EnumC32436FKd enumC32436FKd = extensionParams.A05;
        boolean z = extensionParams.A0A;
        boolean z2 = extensionParams.A0C;
        String str = extensionParams.A09;
        boolean z3 = extensionParams.A0B;
        return A02(parcelable, extensionParams.A04, enumC32436FKd, enumC32538FOo, threadKey, extensionParams.A08, str, i3, i, i2, z, z3, z2);
    }
}
