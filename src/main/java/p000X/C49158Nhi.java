package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.model.ARAssetType;
import com.facebook.cameracore.ardelivery.model.ARModelMetadataRequest;
import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import com.facebook.common.stringformat.StringFormatUtil;
import java.io.File;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.Nhi */
/* loaded from: classes9.dex */
public final class C49158Nhi implements OXZ {
    public C48188Mva A00;
    public C48188Mva A01;

    public C49158Nhi(int i) {
    }

    public static final void A00(StringBuilder sb, List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        synchronized (list) {
            Iterator it = list.iterator();
            sb.append(AnonymousClass001.A0h(it));
            while (it.hasNext()) {
                sb.append(" | ");
                sb.append(AnonymousClass001.A0h(it));
            }
        }
    }

    @Override // p000X.OXZ
    public Map getExtraFileFromWorkerThread(File file, FbUserSession fbUserSession) throws IOException {
        HashMap mapA0n = AbstractC44815L6u.A0n(file);
        if (this.A01 == null) {
            C48188Mva c48188Mva = new C48188Mva();
            this.A01 = c48188Mva;
            this.A00 = c48188Mva;
        }
        if (this.A00 == null) {
            throw AnonymousClass001.A0P("DebugInfoController need to be set");
        }
        C38161kz c38161kz = new C38161kz(file, "ar_delivery_debug.txt");
        try {
            PrintWriter printWriter = new PrintWriter(new OutputStreamWriter(c38161kz.BP7()));
            try {
                C48188Mva c48188Mva2 = this.A00;
                C24750yX.A0F(c48188Mva2);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                synchronized (c48188Mva2.A01) {
                    sbA0k.append("operation id: ");
                    sbA0k.append(c48188Mva2.A00);
                    sbA0k.append("\n");
                    Map map = c48188Mva2.A08;
                    Set<ARModelMetadataRequest> setKeySet = map.keySet();
                    synchronized (map) {
                        try {
                            for (ARModelMetadataRequest aRModelMetadataRequest : setKeySet) {
                                sbA0k.append("Model name: ");
                                sbA0k.append(aRModelMetadataRequest.mCapability.toServerValue());
                                sbA0k.append(StringFormatUtil.formatStrLocaleSafe("\nModel version min/preferred: %d/%d", Integer.valueOf(aRModelMetadataRequest.mMinVersion), Integer.valueOf(aRModelMetadataRequest.mPreferredVersion)));
                                sbA0k.append("\nModel states: ");
                                A00(sbA0k, AbstractC44810L6p.A0y(aRModelMetadataRequest, map));
                                Map map2 = (Map) c48188Mva2.A06.get(aRModelMetadataRequest);
                                if (map2 != null) {
                                    Iterator itA12 = AnonymousClass001.A12(map2);
                                    while (itA12.hasNext()) {
                                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                        sbA0k.append(StringFormatUtil.formatStrLocaleSafe("\n%s: %s", entryA13.getKey(), entryA13.getValue()));
                                    }
                                }
                                MMH mmh = (MMH) c48188Mva2.A07.get(aRModelMetadataRequest);
                                if (mmh != null) {
                                    sbA0k.append("\nEffect load exception: ");
                                    sbA0k.append(mmh.A00());
                                }
                                sbA0k.append("\n\n");
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    Map map3 = c48188Mva2.A05;
                    Set<ARRequestAsset> setKeySet2 = map3.keySet();
                    synchronized (map3) {
                        try {
                            for (ARRequestAsset aRRequestAsset : setKeySet2) {
                                LBB lbb = aRRequestAsset.A02;
                                sbA0k.append("Asset name: ");
                                sbA0k.append(lbb.A0B);
                                sbA0k.append("\nCache key: ");
                                sbA0k.append(lbb.A08);
                                String str = lbb.A0A;
                                if (str != null && str.length() != 0) {
                                    sbA0k.append("\nInstance id: ");
                                    sbA0k.append(str);
                                }
                                sbA0k.append("\nAsset type: ");
                                ARAssetType aRAssetType = lbb.A02;
                                Object obj = aRAssetType;
                                if (aRAssetType == ARAssetType.SUPPORT) {
                                    obj = lbb.A00;
                                } else if (aRAssetType == ARAssetType.EFFECT) {
                                    obj = lbb.A04;
                                }
                                sbA0k.append(obj);
                                if (aRAssetType == ARAssetType.EFFECT) {
                                    sbA0k.append("\nRequired SDK Version: ");
                                    sbA0k.append(lbb.A0C);
                                }
                                sbA0k.append("\nCompression method: ");
                                sbA0k.append(lbb.A03);
                                sbA0k.append("\nAsset states: ");
                                A00(sbA0k, AbstractC44810L6p.A0y(aRRequestAsset, map3));
                                Map map4 = (Map) c48188Mva2.A03.get(aRRequestAsset);
                                if (map4 != null) {
                                    Iterator itA0v = C18O.A0v(map4);
                                    while (itA0v.hasNext()) {
                                        Object next = itA0v.next();
                                        sbA0k.append(StringFormatUtil.formatStrLocaleSafe("\n%s: %s", next, map4.get(next)));
                                    }
                                }
                                MMH mmh2 = (MMH) c48188Mva2.A04.get(aRRequestAsset);
                                if (mmh2 != null) {
                                    sbA0k.append("\nAsset load exception: ");
                                    sbA0k.append(mmh2.A00());
                                }
                                sbA0k.append("\n");
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                printWriter.print(C24750yX.A03(sbA0k));
                printWriter.close();
            } finally {
            }
        } catch (IOException unused) {
            c38161kz = null;
        }
        if (c38161kz != null) {
            AbstractC93744aC.A1M(Uri.fromFile(c38161kz), c38161kz.getName(), mapA0n);
        }
        return mapA0n;
    }

    @Override // p000X.OXZ
    public String getName() {
        return "FbARDeliveryLog";
    }

    @Override // p000X.OXZ
    public boolean shouldSendAsync() {
        return false;
    }

    public C49158Nhi() {
    }
}
