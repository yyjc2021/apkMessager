package p000X;

import android.net.Uri;
import android.util.LruCache;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.models.ModelAssetMetadata;
import com.facebook.models.ModelMetadata;
import com.facebook.smartcapture.download.FbVoltronAndNmlModulesDownloader;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.EnumMap;
import java.util.function.Consumer;

/* loaded from: classes10.dex */
public final class REF implements C4LW {

    /* renamed from: $t */
    public final int f3189$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public REF(int i, Object obj, Object obj2, Object obj3) {
        this.f3189$t = i;
        this.A02 = obj2;
        this.A00 = obj;
        this.A01 = obj3;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) throws NumberFormatException {
        String str;
        long j;
        switch (this.f3189$t) {
            case 0:
                C24750yX.A0G(th, 0);
                FbVoltronAndNmlModulesDownloader.A02((FbVoltronAndNmlModulesDownloader) this.A02, (InterfaceC55811Rq6) this.A01, th);
                break;
            case 1:
                C24750yX.A0G(th, 0);
                C51056OjJ c51056OjJ = (C51056OjJ) this.A01;
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c51056OjJ.A0b), C18M.A00(610));
                if (c62112rgA0A.isSampled() && (str = c51056OjJ.A0K) != null) {
                    C51057OjK c51057OjK = (C51057OjK) this.A02;
                    PlayerOrigin playerOriginB6J = c51056OjJ.B6J();
                    try {
                        j = Long.parseLong(str);
                    } catch (NumberFormatException unused) {
                        j = 0;
                    }
                    AbstractC50864Ofz.A1M(c62112rgA0A, j);
                    c62112rgA0A.A7f("reason", th.getMessage());
                    String strA02 = c51057OjK.A02();
                    AbstractC44810L6p.A1J(strA02);
                    C51056OjJ.A02(c62112rgA0A, playerOriginB6J, c51056OjJ, "video_url", strA02);
                }
                ((C51057OjK) this.A02).A01.A0I = null;
                break;
            case 2:
                String str2 = ((C139376fn) this.A00).A0D.A0K;
                if (str2 != null) {
                    ((R9Q) this.A02).A00.remove(str2);
                    break;
                }
                break;
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws NumberFormatException {
        long j;
        C139376fn c139376fn;
        C131986Jb c131986Jb;
        switch (this.f3189$t) {
            case 0:
                ModelMetadata modelMetadata = (ModelMetadata) obj;
                if (modelMetadata != null) {
                    ModelAssetMetadata assetMetadata = modelMetadata.getAssetMetadata("det_model_");
                    ModelAssetMetadata assetMetadata2 = modelMetadata.getAssetMetadata("rcg_model_");
                    ModelAssetMetadata assetMetadata3 = modelMetadata.getAssetMetadata("ocr_config_");
                    if (assetMetadata != null && assetMetadata2 != null && assetMetadata3 != null) {
                        EnumMap enumMap = new EnumMap(PeG.class);
                        enumMap.put((EnumMap) PeG.A03, (PeG) assetMetadata.path);
                        enumMap.put((EnumMap) PeG.A04, (PeG) assetMetadata2.path);
                        enumMap.put((EnumMap) PeG.A02, (PeG) assetMetadata3.path);
                        ((InterfaceC55811Rq6) this.A01).C1m(enumMap);
                        break;
                    }
                }
                FbVoltronAndNmlModulesDownloader.A02((FbVoltronAndNmlModulesDownloader) this.A02, (InterfaceC55811Rq6) this.A01, null);
                break;
            case 1:
                C200639fN c200639fN = (C200639fN) obj;
                C51056OjJ c51056OjJ = (C51056OjJ) this.A01;
                String str = c51056OjJ.A0K;
                if (str != null) {
                    C51057OjK c51057OjK = (C51057OjK) this.A02;
                    FbUserSession fbUserSession = (FbUserSession) this.A00;
                    if (str.equals(c200639fN != null ? c200639fN.A03 : null)) {
                        Uri uri = c200639fN.A00;
                        uri.toString();
                        String strA02 = c51057OjK.A02();
                        c51057OjK.A03(uri, fbUserSession, null, c200639fN.A02, "magenta");
                        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c51056OjJ.A0b), C18M.A00(611));
                        if (c62112rgA0A.isSampled()) {
                            PlayerOrigin playerOriginB6J = c51056OjJ.B6J();
                            String str2 = c51056OjJ.A0K;
                            AbstractC44810L6p.A1J(str2);
                            try {
                                j = Long.parseLong(str2);
                            } catch (NumberFormatException unused) {
                                j = 0;
                            }
                            AbstractC50864Ofz.A1M(c62112rgA0A, j);
                            c62112rgA0A.A7f(AbstractC165597oP.A00(647), uri.toString());
                            C51056OjJ.A02(c62112rgA0A, playerOriginB6J, c51056OjJ, AbstractC165597oP.A00(665), strA02);
                        }
                    }
                }
                ((C51057OjK) this.A02).A01.A0I = null;
                break;
            case 2:
                C200639fN c200639fN2 = (C200639fN) obj;
                if (c200639fN2 != null && (c131986Jb = (c139376fn = (C139376fn) this.A00).A0D) != null) {
                    String str3 = c131986Jb.A0K;
                    String str4 = c200639fN2.A03;
                    if (C24750yX.areEqual(str3, str4)) {
                        String str5 = c200639fN2.A02;
                        Uri uri2 = c200639fN2.A00;
                        uri2.toString();
                        C131986Jb c131986Jb2 = c139376fn.A0D;
                        C131986Jb c131986Jb3 = new C131986Jb();
                        c131986Jb3.A02 = -1;
                        c131986Jb3.A0J = null;
                        c131986Jb3.A0F = null;
                        c131986Jb3.A06 = c131986Jb2.A06;
                        c131986Jb3.A0F = c131986Jb2.A0F;
                        c131986Jb3.A0J = c131986Jb2.A0J;
                        c131986Jb3.A0K = c131986Jb2.A0K;
                        c131986Jb3.A0B = c131986Jb2.A0B;
                        c131986Jb3.A0I = c131986Jb2.A0I;
                        c131986Jb3.A0M = c131986Jb2.A0M;
                        c131986Jb3.A05 = c131986Jb2.A05;
                        c131986Jb3.A0C = c131986Jb2.A0C;
                        c131986Jb3.A0D = c131986Jb2.A0D;
                        c131986Jb3.A0E = c131986Jb2.A0E;
                        c131986Jb3.A08 = c131986Jb2.A08;
                        c131986Jb3.A03 = c131986Jb2.A03;
                        c131986Jb3.A04 = c131986Jb2.A04;
                        c131986Jb3.A01 = c131986Jb2.A01;
                        c131986Jb3.A0R = c131986Jb2.A0R;
                        c131986Jb3.A0V = c131986Jb2.A0V;
                        c131986Jb3.A0H = c131986Jb2.A0H;
                        c131986Jb3.A0N = c131986Jb2.A0N;
                        c131986Jb3.A0T = c131986Jb2.A0T;
                        c131986Jb3.A0U = c131986Jb2.A0U;
                        c131986Jb3.A0O = c131986Jb2.A0O;
                        c131986Jb3.A0S = c131986Jb2.A0S;
                        c131986Jb3.A0P = c131986Jb2.A0P;
                        c131986Jb3.A0G = c131986Jb2.A0G;
                        c131986Jb3.A0Q = c131986Jb2.A0Q;
                        c131986Jb3.A07 = c131986Jb2.A07;
                        c131986Jb3.A09 = c131986Jb2.A09;
                        c131986Jb3.A00 = c131986Jb2.A00;
                        c131986Jb3.A0A = c131986Jb2.A0A;
                        c131986Jb3.A0W = c131986Jb2.A0W;
                        c131986Jb3.A0L = c131986Jb2.A0L;
                        c131986Jb3.A02 = c131986Jb2.A02;
                        c131986Jb3.A06 = uri2;
                        c131986Jb3.A0B = str5;
                        C139376fn c139376fn2 = new C139376fn(c139376fn);
                        c139376fn2.A0D = c131986Jb3;
                        LruCache lruCache = AbstractC53311QBs.A00;
                        BTR btr = new BTR(uri2, str5, 22);
                        C24750yX.A0G(str4, 0);
                        AbstractC53311QBs.A00.put(str4, btr);
                        ((Consumer) this.A01).accept(c139376fn2);
                        ((R9Q) this.A02).A00.remove(str4);
                        break;
                    }
                }
                break;
        }
    }
}
