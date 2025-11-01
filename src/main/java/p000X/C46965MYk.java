package p000X;

import com.facebook.models.ModelAssetMetadata;
import com.facebook.models.ModelMetadata;
import com.facebook.models.interfaces.ModelLoaderBase;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import java.io.File;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.MYk */
/* loaded from: classes9.dex */
public final class C46965MYk {
    public OWZ A00;
    public C46776MPi A01;

    /* JADX WARN: Removed duplicated region for block: B:97:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C46107LqW A00(String str) {
        C50396OQg c50396OQg;
        C46107LqW c46107LqWA0I;
        C48151Muk c48151Muk;
        OWZ owz = this.A00;
        QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
        if (qPLInstance == null) {
            throw AnonymousClass001.A0O();
        }
        C5GU c5gu = new C5GU(qPLInstance, 122955679);
        c5gu.A00();
        boolean z = false;
        if (!owz.BMM().BVf()) {
            return AbstractC44810L6p.A0P(false, "Blocklist is not enabled", false);
        }
        if (this.A01 == null) {
            c46107LqWA0I = AbstractC44810L6p.A0P(false, "Blocklist is not initialized", false);
        } else {
            c5gu.A02("text_length", str.length());
            C46776MPi c46776MPi = this.A01;
            if (c46776MPi != null) {
                String strA0O = AbstractC10760Rg.A0O(str, ' ', ' ');
                C46819MRj c46819MRj = c46776MPi.A00;
                C47878Mpn c47878Mpn = c46819MRj.A01;
                C48151Muk c48151Muk2 = c46819MRj.A00;
                int i = 0;
                while (true) {
                    if (i >= strA0O.length()) {
                        c50396OQg = null;
                        break;
                    }
                    char cCharAt = strA0O.charAt(i);
                    if (c47878Mpn.A00) {
                        cCharAt = Character.toLowerCase(cCharAt);
                    }
                    Character chValueOf = Character.valueOf(cCharAt);
                    while (true) {
                        c48151Muk = (C48151Muk) c48151Muk2.A01.get(chValueOf);
                        if (c48151Muk != null || (c48151Muk = c48151Muk2.A04) != null) {
                            break;
                        }
                        c48151Muk2 = c48151Muk2.A03;
                    }
                    c48151Muk2 = c48151Muk;
                    Collection collectionEmptyList = c48151Muk.A02;
                    if ((collectionEmptyList != null || (collectionEmptyList = Collections.emptyList()) != null) && !collectionEmptyList.isEmpty()) {
                        Iterator it = collectionEmptyList.iterator();
                        if (it.hasNext()) {
                            String str2 = ((O6H) it.next()).A00;
                            int length = (i - str2.length()) + 1;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c50396OQg = new C50396OQg();
                            c50396OQg.A01 = length;
                            ((OJZ) c50396OQg).A00 = i;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c50396OQg.A00 = str2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            break;
                        }
                    }
                    i++;
                }
                if (c50396OQg == null) {
                }
                c46107LqWA0I = AbstractC44811L6q.A0I(Boolean.valueOf(z), c50396OQg != null ? c50396OQg.toString() : null);
            } else {
                c50396OQg = null;
            }
            z = true;
            c46107LqWA0I = AbstractC44811L6q.A0I(Boolean.valueOf(z), c50396OQg != null ? c50396OQg.toString() : null);
        }
        c5gu.A04(c46107LqWA0I.A02, c46107LqWA0I.A01);
        return c46107LqWA0I;
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01() {
        MP7 mp7A00;
        C46107LqW c46107LqWA0f;
        String str;
        String str2;
        ModelMetadata modelMetadata;
        ModelAssetMetadata assetMetadata;
        boolean z;
        QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
        if (qPLInstance == null) {
            throw AnonymousClass001.A0O();
        }
        C5GU c5gu = new C5GU(qPLInstance, 122955850);
        c5gu.A00();
        OWZ owz = this.A00;
        InterfaceC50835Of5 interfaceC50835Of5BMM = owz.BMM();
        C46107LqW c46107LqWA0P = !interfaceC50835Of5BMM.Ba9() ? AbstractC44810L6p.A0P(C0Es.A00, "Prediction is not enabled", false) : owz.B2z().A01(C24750yX.A07(interfaceC50835Of5BMM));
        c5gu.A01("dependency_download_end");
        if (c46107LqWA0P.A02) {
            OWZ owz2 = this.A00;
            InterfaceC50835Of5 interfaceC50835Of5BMM2 = owz2.BMM();
            if (interfaceC50835Of5BMM2.BVf()) {
                N25 n25B2z = owz2.B2z();
                String strAbl = interfaceC50835Of5BMM2.Abl();
                String strB0q = interfaceC50835Of5BMM2.B0q();
                long jB0s = interfaceC50835Of5BMM2.B0s();
                int iB0r = interfaceC50835Of5BMM2.B0r();
                C24750yX.A0G(strB0q, 1);
                C48197Mvm c48197Mvm = n25B2z.A00;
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
                } else {
                    try {
                        c46107LqWA0f = jB0s == -1 ? AbstractC44810L6p.A0P(modelLoaderBase2.load(strB0q).get(), null, true) : AbstractC44810L6p.A0P(modelLoaderBase2.load(strB0q, jB0s).get(), null, true);
                    } catch (Throwable th) {
                        c46107LqWA0f = AbstractC44812L6r.A0f(null, th);
                    }
                }
                str = "";
                if (!c46107LqWA0f.A02 || (modelMetadata = (ModelMetadata) c46107LqWA0f.A00) == null || (assetMetadata = modelMetadata.getAssetMetadata(strAbl)) == null || (str2 = assetMetadata.path) == null) {
                    str2 = "";
                }
                int length = str2.length();
                if (length > 0) {
                    N25.A00(interfaceC50835Of5BMM2, n25B2z, strAbl, str2);
                    File fileA0G = AnonymousClass001.A0G(str2);
                    if (fileA0G.exists() && fileA0G.canRead()) {
                        N1f n1f = new N1f();
                        n1f.A00.A01.A00 = true;
                        try {
                            C0KJ.A02(fileA0G, AnonymousClass062.A05, new C29977E3s(n1f, 0));
                            c46107LqWA0P = AbstractC44810L6p.A0P(n1f.A00(), null, true);
                        } catch (Exception e) {
                            c46107LqWA0P = AbstractC44812L6r.A0f(null, e);
                        }
                        c5gu.A01("create_blocklist_end");
                        z = c46107LqWA0P.A02;
                        if (z) {
                            this.A01 = (C46776MPi) c46107LqWA0P.A00;
                        }
                    } else {
                        str = "Blocklist file does not exist or is not readable";
                    }
                } else if (length == 0) {
                    str = "no asset";
                }
            } else {
                str = "Blocklist is not enabled";
            }
            c46107LqWA0P = AbstractC44810L6p.A0P(null, str, false);
            c5gu.A01("create_blocklist_end");
            z = c46107LqWA0P.A02;
            if (z) {
            }
        } else {
            z = false;
        }
        c5gu.A04(z, c46107LqWA0P.A01);
    }
}
