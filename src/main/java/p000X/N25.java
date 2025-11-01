package p000X;

import com.facebook.models.ModelAssetMetadata;
import com.facebook.models.ModelMetadata;
import com.facebook.models.interfaces.ModelLoaderBase;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class N25 {
    public C48197Mvm A00;
    public C5GU A01;
    public MR2 A02;

    public static final void A00(OY6 oy6, N25 n25, String str, String str2) {
        String strA01 = N67.A01(oy6, str);
        MR2 mr2 = n25.A02;
        C24750yX.A0G(strA01, 0);
        C06F c06fAQD = mr2.A00.AQD();
        String str3 = mr2.A01;
        C24750yX.A0G(str3, 0);
        c06fAQD.A0A(AbstractC10760Rg.A0b(str3, strA01, '_'), str2);
        c06fAQD.A0D();
        C5GU c5gu = n25.A01;
        c5gu.A01.markerPoint(c5gu.A00, "asset_saved", AbstractC10760Rg.A13("assetName: ", str, " path: ", str2, " assetKey: ", strA01));
    }

    public final synchronized C46107LqW A01(List list) {
        ArrayList arrayListA0t;
        MP7 mp7A00;
        C46107LqW c46107LqWA0f;
        Object obj;
        arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            OY6 oy6 = (OY6) it.next();
            String strB0q = oy6.B0q();
            long jB0s = oy6.B0s();
            int iB0r = oy6.B0r();
            C24750yX.A0G(strB0q, 1);
            C48197Mvm c48197Mvm = this.A00;
            if (iB0r == 0) {
                ModelLoaderBase modelLoaderBase = (ModelLoaderBase) AbstractC29061Hl.A06(c48197Mvm.A01, 131258);
                mp7A00 = new MP7();
                mp7A00.A00 = modelLoaderBase;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                File fileA01 = c48197Mvm.A07.A01(c48197Mvm.A01, iB0r > 0 ? iB0r : 1702616264);
                if (C18N.A1X(((C46809MQz) C273418w.A0D(c48197Mvm.A05)).A01, 2378185226439434684L)) {
                    Map map = c48197Mvm.A0A;
                    String absolutePath = fileA01.getAbsolutePath();
                    Object objA00 = map.get(absolutePath);
                    if (objA00 == null) {
                        objA00 = C48197Mvm.A00(c48197Mvm, fileA01);
                        map.put(absolutePath, objA00);
                    }
                    mp7A00 = (MP7) objA00;
                } else {
                    mp7A00 = C48197Mvm.A00(c48197Mvm, fileA01);
                }
            }
            ModelLoaderBase modelLoaderBase2 = mp7A00.A00;
            if (modelLoaderBase2 == null) {
                c46107LqWA0f = AbstractC44810L6p.A0P(null, "model loader is null", false);
            } else if (jB0s == -1) {
                try {
                    c46107LqWA0f = AbstractC44810L6p.A0P(modelLoaderBase2.load(strB0q).get(), null, true);
                } catch (Throwable th) {
                    c46107LqWA0f = AbstractC44812L6r.A0f(null, th);
                }
            } else {
                c46107LqWA0f = AbstractC44810L6p.A0P(modelLoaderBase2.load(strB0q, jB0s).get(), null, true);
            }
            C5GU c5gu = this.A01;
            String strA0V = AbstractC10760Rg.A0V("model_downloaded_", i);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(N67.A00(oy6));
            sbA0k.append(' ');
            boolean z = c46107LqWA0f.A02;
            sbA0k.append(z);
            sbA0k.append(' ');
            String str = c46107LqWA0f.A01;
            String strA0e = AnonymousClass001.A0e(str, sbA0k);
            C24750yX.A0G(strA0V, 0);
            c5gu.A01.markerPoint(c5gu.A00, strA0V, strA0e);
            if (z && (obj = c46107LqWA0f.A00) != null) {
                List<ModelAssetMetadata> allAssetMetadatas = ((ModelMetadata) obj).getAllAssetMetadatas();
                if (allAssetMetadatas == null) {
                    allAssetMetadatas = C17700kr.A00;
                }
                for (ModelAssetMetadata modelAssetMetadata : allAssetMetadatas) {
                    String str2 = modelAssetMetadata.name;
                    C24750yX.A0B(str2);
                    String str3 = modelAssetMetadata.path;
                    C24750yX.A0B(str3);
                    A00(oy6, this, str2, str3);
                }
            } else if (str != null) {
                arrayListA0t.add(str);
            }
            i = i2;
        }
        return arrayListA0t.isEmpty() ? AbstractC44811L6q.A0I(C0Es.A00, null) : AbstractC44810L6p.A0P(C0Es.A00, C18O.A0j("; ", arrayListA0t, null), false);
    }

    public final String A02(OY6 oy6) {
        MR2 mr2 = this.A02;
        String strA01 = N67.A01(oy6, oy6.B0m());
        C24750yX.A0G(strA01, 0);
        InterfaceC056402f interfaceC056402f = mr2.A00;
        String str = mr2.A01;
        C24750yX.A0G(str, 0);
        String string = interfaceC056402f.getString(AbstractC10760Rg.A0b(str, strA01, '_'), "");
        C24750yX.A0C(string);
        return string;
    }
}
