package p000X;

import com.facebook.interstitial.manager.NullInterstitialControllerPlugin;
import java.util.Random;

@Deprecated
/* renamed from: X.2nh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC59872nh {
    public static final Random A00 = new Random();

    public static Boolean A00(AbstractC63852ut abstractC63852ut, int i, int i2) {
        switch (i) {
            case 0:
                throw AbstractC10760Rg.A03("method not found: ", i2);
            case 1:
                throw AbstractC10760Rg.A03("method not found: ", i2);
            case 2:
                throw AbstractC10760Rg.A03("method not found: ", i2);
            case 3:
                if (i2 != 0) {
                    throw AbstractC10760Rg.A03("method not found: ", i2);
                }
                Object[] objArr = abstractC63852ut.A02;
                if (objArr != null) {
                    int i3 = 0;
                    while (true) {
                        int[] iArr = abstractC63852ut.A04;
                        if (i3 >= iArr.length) {
                            throw AnonymousClass001.A0P("PluginIdIdx not found.");
                        }
                        if (iArr[i3] != 0) {
                            i3 = 1;
                        } else if (objArr[i3] != null) {
                            return null;
                        }
                    }
                }
                NullInterstitialControllerPlugin nullInterstitialControllerPlugin = new NullInterstitialControllerPlugin();
                if (objArr == null) {
                    objArr = new Object[abstractC63852ut.A04.length];
                    abstractC63852ut.A02 = objArr;
                }
                int i4 = 0;
                while (true) {
                    int[] iArr2 = abstractC63852ut.A04;
                    if (i4 >= iArr2.length) {
                        throw AnonymousClass001.A0P("PluginIdIdx not found.");
                    }
                    if (iArr2[i4] == 0) {
                        objArr[i4] = nullInterstitialControllerPlugin;
                        return null;
                    }
                    i4 = 1;
                }
            case 4:
                throw AbstractC10760Rg.A03("method not found: ", i2);
            case 5:
                throw AbstractC10760Rg.A03("method not found: ", i2);
            case 6:
                throw AbstractC10760Rg.A03("method not found: ", i2);
            default:
                if (i2 == 256) {
                    return false;
                }
                throw AbstractC10760Rg.A03("method not found: ", i2);
        }
    }
}
