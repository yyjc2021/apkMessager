package p000X;

import android.content.res.AssetManager;
import java.util.List;

/* renamed from: X.J6o, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40251J6o {
    public C36828Hdx A01(String str) {
        List list;
        List list2;
        C272118f.A01(115072);
        EnumC99894lW enumC99894lW = EnumC99894lW.A07;
        EnumC99894lW enumC99894lWA00 = AbstractC152447Bc.A00(str);
        if (enumC99894lWA00 == null || (list = enumC99894lWA00.supportedVariableAxes) == null || list.isEmpty() || enumC99894lWA00.assetFontName == null || (list2 = enumC99894lWA00.supportedVariableAxes) == null || list2.isEmpty()) {
            return null;
        }
        try {
            AssetManager assets = C18P.A0H().getResources().getAssets();
            C24750yX.A0C(assets);
            String strA0Z = AbstractC10760Rg.A0Z("fonts/", enumC99894lWA00.assetFontName);
            List list3 = enumC99894lWA00.supportedVariableAxes;
            C24750yX.A0G(strA0Z, 1);
            return C36542HXv.A00(assets, strA0Z, list3);
        } catch (RuntimeException unused) {
            return null;
        }
    }
}
