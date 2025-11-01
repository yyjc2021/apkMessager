package p000X;

import android.net.Uri;
import com.facebook.businessintegrity.cloakingdetection.browserresourceextractor.logging.CloakingDetectionFeaturesLogger;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class OGH implements Runnable {
    public static final String __redex_internal_original_name = "CloakingDetectionBrowserResourceExtractor$2";
    public final /* synthetic */ O6D A00;
    public final /* synthetic */ C48694NKw A01;
    public final /* synthetic */ ListenableFuture A02;

    public OGH(O6D o6d, C48694NKw c48694NKw, ListenableFuture listenableFuture) {
        this.A01 = c48694NKw;
        this.A02 = listenableFuture;
        this.A00 = o6d;
    }

    public static final boolean A00(List list) {
        if (list != null && !list.isEmpty() && (!(list instanceof Collection) || !list.isEmpty())) {
            for (Object obj : list) {
                if (obj != null && obj != C48179MvP.A07) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0053 A[Catch: InterruptedException | ExecutionException -> 0x03c4, TryCatch #0 {InterruptedException | ExecutionException -> 0x03c4, blocks: (B:2:0x0000, B:6:0x0025, B:9:0x002b, B:11:0x0035, B:13:0x003d, B:16:0x0045, B:19:0x004b, B:23:0x0053, B:25:0x0069, B:25:0x0069, B:27:0x00b9, B:27:0x00b9, B:29:0x00bd, B:29:0x00bd, B:31:0x00c1, B:31:0x00c1, B:33:0x00c5, B:33:0x00c5, B:139:0x039c, B:139:0x039c, B:35:0x00c9, B:35:0x00c9, B:37:0x00f1, B:37:0x00f1, B:42:0x00fa, B:42:0x00fa, B:44:0x00fe, B:44:0x00fe, B:45:0x0111, B:45:0x0111, B:47:0x0117, B:47:0x0117, B:48:0x011b, B:48:0x011b, B:49:0x012e, B:49:0x012e, B:51:0x0134, B:51:0x0134, B:53:0x013a, B:53:0x013a, B:54:0x014f, B:54:0x014f, B:56:0x0156, B:56:0x0156, B:58:0x015a, B:58:0x015a, B:60:0x015e, B:60:0x015e, B:61:0x016c, B:61:0x016c, B:63:0x0172, B:63:0x0172, B:64:0x0176, B:64:0x0176, B:65:0x018d, B:65:0x018d, B:67:0x0193, B:67:0x0193, B:69:0x0199, B:69:0x0199, B:70:0x01b3, B:70:0x01b3, B:72:0x01bb, B:72:0x01bb, B:74:0x01c1, B:74:0x01c1, B:75:0x01c9, B:75:0x01c9, B:77:0x01cf, B:77:0x01cf, B:79:0x01de, B:79:0x01de, B:80:0x01f6, B:80:0x01f6, B:82:0x01fc, B:82:0x01fc, B:83:0x0200, B:83:0x0200, B:84:0x0213, B:84:0x0213, B:86:0x0219, B:86:0x0219, B:87:0x021d, B:87:0x021d, B:89:0x0226, B:89:0x0226, B:91:0x0232, B:91:0x0232, B:96:0x023e, B:96:0x023e, B:98:0x0248, B:98:0x0248, B:99:0x0259, B:99:0x0259, B:100:0x025c, B:100:0x025c, B:101:0x025f, B:101:0x025f, B:106:0x0296, B:106:0x0296, B:107:0x029c, B:107:0x029c, B:102:0x026a, B:102:0x026a, B:104:0x0283, B:104:0x0283, B:105:0x028f, B:105:0x028f, B:109:0x02a0, B:109:0x02a0, B:110:0x02c0, B:110:0x02c0, B:112:0x02c8, B:112:0x02c8, B:114:0x02cc, B:114:0x02cc, B:115:0x02d4, B:115:0x02d4, B:117:0x02da, B:117:0x02da, B:119:0x02e9, B:119:0x02e9, B:120:0x02f7, B:120:0x02f7, B:122:0x02fd, B:122:0x02fd, B:123:0x0301, B:123:0x0301, B:124:0x031d, B:124:0x031d, B:126:0x0323, B:126:0x0323, B:127:0x0327, B:127:0x0327, B:129:0x034c, B:129:0x034c, B:130:0x0358, B:130:0x0358, B:131:0x035d, B:131:0x035d, B:138:0x0399, B:138:0x0399, B:137:0x0381, B:137:0x0381, B:142:0x03aa, B:142:0x03aa, B:144:0x03b9, B:144:0x03b9), top: B:147:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f6  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        C48121Mu6 c48121Mu6;
        C48121Mu6 c48121Mu62;
        List<C48179MvP> list;
        C48121Mu6 c48121Mu63;
        C48121Mu6 c48121Mu64;
        try {
            CloakingDetectionFeaturesLogger cloakingDetectionFeaturesLogger = (CloakingDetectionFeaturesLogger) this.A01.A01.get();
            C48132MuK c48132MuK = (C48132MuK) this.A02.get();
            O6D o6d = this.A00;
            String str = o6d.originalUrl;
            String str2 = o6d.trackingCodes;
            if (c48132MuK != null && str != null && str2 != null) {
                String str3 = o6d.clickedUrl;
                if (str3 == null) {
                    str3 = "";
                }
                List list2 = c48132MuK.A04;
                C48179MvP c48179MvP = C48179MvP.A07;
                if (A00(list2) && A00(c48132MuK.A03)) {
                    C48121Mu6 c48121Mu65 = c48132MuK.A00;
                    C48121Mu6 c48121Mu66 = C48121Mu6.A04;
                    if ((c48121Mu65 != null && c48121Mu65 != c48121Mu66) || (((c48121Mu63 = c48132MuK.A01) != null && c48121Mu63 != c48121Mu66) || ((c48121Mu64 = c48132MuK.A02) != null && c48121Mu64 != c48121Mu66))) {
                    }
                } else {
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(cloakingDetectionFeaturesLogger.A00), C18M.A00(1025));
                    if (c62112rgA0A.isSampled()) {
                        try {
                            c62112rgA0A.A7f("source_url", str);
                            c62112rgA0A.A6X(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, 7L);
                            String str4 = o6d.userAgent;
                            String str5 = o6d.pageTitle;
                            String str6 = o6d.pageText;
                            List listUnmodifiableList = Collections.unmodifiableList(o6d._redirectChain);
                            C24750yX.A0C(listUnmodifiableList);
                            c62112rgA0A.A7f("clicked_url", str3);
                            c62112rgA0A.A7u("tracking_codes", Arrays.asList(str2));
                            c62112rgA0A.A7f("user_agent", str4);
                            c62112rgA0A.A7f("page_title", str5);
                            c62112rgA0A.A7f("page_body_text", str6);
                            c62112rgA0A.A7u("redirection_chain", listUnmodifiableList);
                            C48121Mu6 c48121Mu67 = c48132MuK.A00;
                            if (c48121Mu67 != null || c48132MuK.A04 != null || c48132MuK.A03 != null || c48132MuK.A01 != null || c48132MuK.A02 != null) {
                                Boolean bool = o6d._isE2EE;
                                Boolean bool2 = o6d._isEPD;
                                AbstractC09640Lv c45077LNu = new C45077LNu();
                                AbstractC09640Lv c45076LNt = new C45076LNt();
                                AbstractC09640Lv c45078LNv = new C45078LNv();
                                AbstractC09640Lv c45082LNz = new C45082LNz();
                                AbstractC09640Lv c45080LNx = new C45080LNx();
                                Preconditions.checkNotNull(c48121Mu67);
                                C48121Mu6 c48121Mu68 = C48121Mu6.A04;
                                if (c48121Mu67 != null) {
                                    boolean z = c48121Mu67 == C48121Mu6.A04;
                                    List<C48179MvP> list3 = null;
                                    if (z) {
                                        c48121Mu6 = null;
                                    } else {
                                        c48121Mu6 = c48132MuK.A00;
                                        if (c48121Mu6 != null) {
                                            c45076LNt.A07(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, c48121Mu6.A00);
                                            List listA09 = AbstractC061004r.A09(c48121Mu6.A03);
                                            ArrayList arrayListA1R = AnonymousClass177.A1R(listA09);
                                            Iterator it = listA09.iterator();
                                            while (it.hasNext()) {
                                                AbstractC44815L6u.A1Q(arrayListA1R, it);
                                            }
                                            c45076LNt.A08("scores", arrayListA1R);
                                            List listA092 = AbstractC061004r.A09(c48121Mu6.A02);
                                            ArrayList arrayListA1R2 = AnonymousClass177.A1R(listA092);
                                            Iterator it2 = listA092.iterator();
                                            while (it2.hasNext()) {
                                                AbstractC44815L6u.A1Q(arrayListA1R2, it2);
                                            }
                                            c45076LNt.A08("embeddings", arrayListA1R2);
                                            c45076LNt.A07("meta_data", C24750yX.A03(c48121Mu6.A01));
                                            c45077LNu.A02(c45076LNt, "bytedoc");
                                        }
                                    }
                                    C48121Mu6 c48121Mu69 = c48132MuK.A01;
                                    Preconditions.checkNotNull(c48121Mu69);
                                    if (c48121Mu69 == null || c48121Mu69 == C48121Mu6.A04) {
                                        c48121Mu62 = null;
                                    } else {
                                        c48121Mu62 = c48132MuK.A01;
                                        if (c48121Mu62 != null) {
                                            List listA093 = AbstractC061004r.A09(c48121Mu62.A02);
                                            ArrayList arrayListA1R3 = AnonymousClass177.A1R(listA093);
                                            Iterator it3 = listA093.iterator();
                                            while (it3.hasNext()) {
                                                AbstractC44815L6u.A1Q(arrayListA1R3, it3);
                                            }
                                            ArrayList arrayListA01 = CloakingDetectionFeaturesLogger.A01(arrayListA1R3);
                                            c45078LNv.A07(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, c48121Mu62.A00);
                                            List listA094 = AbstractC061004r.A09(c48121Mu62.A03);
                                            ArrayList arrayListA1R4 = AnonymousClass177.A1R(listA094);
                                            Iterator it4 = listA094.iterator();
                                            while (it4.hasNext()) {
                                                AbstractC44815L6u.A1Q(arrayListA1R4, it4);
                                            }
                                            c45078LNv.A08("scores", arrayListA1R4);
                                            c45078LNv.A08("embeddings", arrayListA01);
                                            c45078LNv.A07("meta_data", C24750yX.A03(c48121Mu62.A01));
                                            c45077LNu.A02(c45078LNv, "phishing_bytedoc");
                                        }
                                    }
                                    if (A00(c48132MuK.A04)) {
                                        list = null;
                                    } else {
                                        List list4 = c48132MuK.A04;
                                        list = list4;
                                        if (list4 != null) {
                                            HashMap mapA0w = AnonymousClass001.A0w();
                                            for (C48179MvP c48179MvP2 : list) {
                                                C45081LNy c45081LNy = new C45081LNy();
                                                Uri uri = c48179MvP2.A00;
                                                if (uri != null) {
                                                    c45081LNy.A07("url", uri.toString());
                                                    List listA095 = AbstractC061004r.A09(c48179MvP2.A06);
                                                    ArrayList arrayListA1R5 = AnonymousClass177.A1R(listA095);
                                                    Iterator it5 = listA095.iterator();
                                                    while (it5.hasNext()) {
                                                        AbstractC44815L6u.A1Q(arrayListA1R5, it5);
                                                    }
                                                    c45081LNy.A08("scores", arrayListA1R5);
                                                    List listA096 = AbstractC061004r.A09(c48179MvP2.A05);
                                                    ArrayList arrayListA1R6 = AnonymousClass177.A1R(listA096);
                                                    Iterator it6 = listA096.iterator();
                                                    while (it6.hasNext()) {
                                                        AbstractC44815L6u.A1Q(arrayListA1R6, it6);
                                                    }
                                                    c45081LNy.A08("embeddings", arrayListA1R6);
                                                    String strA03 = c48179MvP2.A02;
                                                    if (strA03 == null) {
                                                        float[] fArr = c48179MvP2.A05;
                                                        C24750yX.A0G(fArr, 0);
                                                        int length = fArr.length;
                                                        if (length % 8 != 0) {
                                                            throw AnonymousClass001.A0L("Size of embedding must be multiple of 8");
                                                        }
                                                        byte[] bArr = new byte[length / 8];
                                                        for (int i = 0; i < length; i += 8) {
                                                            for (int i2 = 0; i2 < 8; i2++) {
                                                                if (fArr[i + i2] > 0.0f) {
                                                                    int i3 = (i + i2) / 8;
                                                                    bArr[i3] = (byte) (bArr[i3] | (1 << ((8 - i2) - 1)));
                                                                }
                                                            }
                                                        }
                                                        strA03 = AbstractC29151Hw.A02.A03(bArr);
                                                        C24750yX.A0C(strA03);
                                                        c48179MvP2.A02 = strA03;
                                                    }
                                                    c45081LNy.A07("itq_output", strA03);
                                                    c45081LNy.A07("meta_data", C24750yX.A03(c48179MvP2.A04));
                                                    c45081LNy.A07(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, c48179MvP2.A03);
                                                    String strA00 = c48179MvP2.A01;
                                                    if (strA00 == null) {
                                                        strA00 = C0DI.A00(String.valueOf(c48179MvP2.A00));
                                                        c48179MvP2.A01 = strA00;
                                                    }
                                                    mapA0w.put(strA00, c45081LNy);
                                                }
                                            }
                                            c45082LNz.A09("images", mapA0w);
                                            c45082LNz.A07(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, ((C48179MvP) list.get(0)).A03);
                                            c45077LNu.A02(c45082LNz, "xray_v3_itq");
                                        }
                                    }
                                    if (!A00(c48132MuK.A03) && (list3 = c48132MuK.A03) != null) {
                                        HashMap mapA0w2 = AnonymousClass001.A0w();
                                        for (C48179MvP c48179MvP3 : list3) {
                                            C45079LNw c45079LNw = new C45079LNw();
                                            Uri uri2 = c48179MvP3.A00;
                                            if (uri2 != null) {
                                                List listA097 = AbstractC061004r.A09(c48179MvP3.A05);
                                                ArrayList arrayListA1R7 = AnonymousClass177.A1R(listA097);
                                                Iterator it7 = listA097.iterator();
                                                while (it7.hasNext()) {
                                                    AbstractC44815L6u.A1Q(arrayListA1R7, it7);
                                                }
                                                ArrayList arrayListA012 = CloakingDetectionFeaturesLogger.A01(arrayListA1R7);
                                                c45079LNw.A07("url", uri2.toString());
                                                List listA098 = AbstractC061004r.A09(c48179MvP3.A06);
                                                ArrayList arrayListA1R8 = AnonymousClass177.A1R(listA098);
                                                Iterator it8 = listA098.iterator();
                                                while (it8.hasNext()) {
                                                    AbstractC44815L6u.A1Q(arrayListA1R8, it8);
                                                }
                                                c45079LNw.A08("scores", arrayListA1R8);
                                                c45079LNw.A08("embeddings", arrayListA012);
                                                c45079LNw.A07("itq_output", "");
                                                c45079LNw.A07("meta_data", C24750yX.A03(c48179MvP3.A04));
                                                c45079LNw.A07(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, c48179MvP3.A03);
                                                String strA002 = c48179MvP3.A01;
                                                if (strA002 == null) {
                                                    strA002 = C0DI.A00(String.valueOf(c48179MvP3.A00));
                                                    c48179MvP3.A01 = strA002;
                                                }
                                                mapA0w2.put(strA002, c45079LNw);
                                            }
                                        }
                                        c45080LNx.A09("images", mapA0w2);
                                        c45080LNx.A07(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, ((C48179MvP) list3.get(0)).A03);
                                        c45077LNu.A02(c45080LNx, "phishing_fbnet");
                                    }
                                    if (c48121Mu6 != null || c48121Mu62 != null || list != null || list3 != null) {
                                        c45077LNu.A07(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, "iab_models:0");
                                        c45077LNu.A03("is_e2ee", bool);
                                        c45077LNu.A03("is_epd", bool2);
                                        c62112rgA0A.A7h(c45077LNu, "iab_models");
                                    }
                                    c62112rgA0A.Beo();
                                }
                            }
                            C18N.A0V(cloakingDetectionFeaturesLogger.A01).markerEnd(48889857, (short) 2);
                            return;
                        } catch (JSONException e) {
                            AbstractC44813L6s.A12(cloakingDetectionFeaturesLogger.A01, 48889857);
                            C18960nH.A0H("com.facebook.businessintegrity.cloakingdetection.browserresourceextractor.logging.CloakingDetectionFeaturesLogger", "error while parsing jsonobject", e);
                            return;
                        }
                    }
                }
            }
            C18N.A0V(cloakingDetectionFeaturesLogger.A01).markerEnd(48889857, (short) 33);
        } catch (InterruptedException | ExecutionException unused) {
        }
    }
}
