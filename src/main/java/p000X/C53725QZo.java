package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.models.ModelLoader;
import com.facebook.smartcapture.download.FbVoltronAndNmlModulesDownloader;
import com.facebook.smartcapture.logging.IdCaptureLogger;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* renamed from: X.QZo, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53725QZo {
    public FbVoltronAndNmlModulesDownloader A00;
    public C54506R8o A01;
    public C54506R8o A02;
    public C54504R8m A03;
    public C54505R8n A04;
    public IdCaptureLogger A05;
    public WeakReference A06;
    public WeakReference A07;
    public Map A08;
    public Map A09;
    public Set A0A;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r5v0 X.QZo) */
    public static final synchronized void A00(C53725QZo c53725QZo) {
        C53397QFo c53397QFo;
        synchronized (c53725QZo) {
            if (c53725QZo.A03() && (c53397QFo = (C53397QFo) c53725QZo.A07.get()) != null) {
                Map mapUnmodifiableMap = Collections.unmodifiableMap(c53725QZo.A08);
                C24750yX.A0C(mapUnmodifiableMap);
                R8C r8c = c53397QFo.A00;
                r8c.A05.initJNI(false, r8c.A0N, mapUnmodifiableMap);
                r8c.A05();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0026, code lost:
    
        if (r0 == null) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0028, code lost:
    
        r2 = r0.A00;
        r2.A04 = com.facebook.smartcapture.docauth.CaptureState.DOWNLOAD_FAILED;
        p000X.R8C.A02(null, r2, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
    
        r0 = (p000X.C53397QFo) r3.A07.get();
     */
    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.QZo) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final synchronized void A01(C53725QZo c53725QZo) {
        synchronized (c53725QZo) {
            Iterator it = c53725QZo.A0A.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (c53725QZo.A09.get((EnumC52175Pef) it.next()) == PeH.A04) {
                    break;
                }
            }
        }
    }

    public final synchronized void A02() {
        FbVoltronAndNmlModulesDownloader fbVoltronAndNmlModulesDownloader;
        String str;
        C60942pY c60942pYA00;
        Executor executor;
        C49835O0n c49835O0n;
        ListenableFuture listenableFutureLoad;
        C4LW ref;
        Executor executor2;
        for (EnumC52175Pef enumC52175Pef : this.A0A) {
            if (this.A09.get(enumC52175Pef) != PeH.A02) {
                Context context = (Context) this.A06.get();
                if (context != null && (fbVoltronAndNmlModulesDownloader = this.A00) != null) {
                    Map map = this.A09;
                    PeH peH = PeH.A04;
                    map.put(enumC52175Pef, peH);
                    switch (enumC52175Pef.ordinal()) {
                        case 0:
                            C54506R8o c54506R8o = this.A02;
                            C24750yX.A0G(c54506R8o, 1);
                            FbVoltronAndNmlModulesDownloader.A00(AbstractC93764aE.A08(context), fbVoltronAndNmlModulesDownloader);
                            C60842pM c60842pM = fbVoltronAndNmlModulesDownloader.A02;
                            if (c60842pM != null) {
                                C2pS c2pS = new C2pS(c60842pM, EnumC60882pR.A04);
                                c2pS.A01("iddetectorpytorch");
                                c60942pYA00 = c2pS.A00();
                                executor = fbVoltronAndNmlModulesDownloader.A03;
                                if (executor != null) {
                                    c49835O0n = new C49835O0n(c54506R8o, fbVoltronAndNmlModulesDownloader, 2);
                                    c60942pYA00.A06(c49835O0n, executor);
                                    break;
                                } else {
                                    str = "executor";
                                }
                            } else {
                                str = "appModuleManager";
                            }
                            C24750yX.A0O(str);
                            throw C0RU.createAndThrow();
                        case 1:
                            C54504R8m c54504R8m = this.A03;
                            C24750yX.A0G(c54504R8m, 1);
                            FbVoltronAndNmlModulesDownloader.A00(AbstractC93764aE.A08(context), fbVoltronAndNmlModulesDownloader);
                            ModelLoader modelLoader = fbVoltronAndNmlModulesDownloader.A00;
                            if (modelLoader != null) {
                                listenableFutureLoad = modelLoader.load("id_detector_pt", 1L);
                                ref = new REE(fbVoltronAndNmlModulesDownloader, c54504R8m, 5);
                                executor2 = fbVoltronAndNmlModulesDownloader.A03;
                                if (executor2 == null) {
                                    str = "executor";
                                }
                                C1E6.A0E(ref, listenableFutureLoad, executor2);
                                break;
                            } else {
                                str = "modelLoader";
                            }
                            C24750yX.A0O(str);
                            throw C0RU.createAndThrow();
                        case 2:
                            C54506R8o c54506R8o2 = this.A01;
                            C24750yX.A0G(c54506R8o2, 1);
                            FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
                            EnumC60882pR enumC60882pR = EnumC60882pR.A04;
                            FbVoltronAndNmlModulesDownloader.A00(fbUserSessionA08, fbVoltronAndNmlModulesDownloader);
                            C60842pM c60842pM2 = fbVoltronAndNmlModulesDownloader.A02;
                            if (c60842pM2 != null) {
                                C2pS c2pS2 = new C2pS(c60842pM2, enumC60882pR);
                                c2pS2.A01("creditcardscanner");
                                c60942pYA00 = c2pS2.A00();
                                executor = fbVoltronAndNmlModulesDownloader.A03;
                                if (executor != null) {
                                    c49835O0n = new C49835O0n(c54506R8o2, fbVoltronAndNmlModulesDownloader, 1);
                                    c60942pYA00.A06(c49835O0n, executor);
                                    break;
                                } else {
                                    str = "executor";
                                }
                            } else {
                                str = "appModuleManager";
                            }
                            C24750yX.A0O(str);
                            throw C0RU.createAndThrow();
                        case 3:
                        case 4:
                        case 5:
                            PeH peH2 = (PeH) map.get(EnumC52175Pef.A06);
                            PeH peH3 = (PeH) map.get(EnumC52175Pef.A07);
                            PeH peH4 = (PeH) map.get(EnumC52175Pef.A05);
                            if (peH2 != peH || peH3 != peH || peH4 != peH) {
                                C54505R8n c54505R8n = this.A04;
                                C24750yX.A0G(c54505R8n, 1);
                                FbUserSession fbUserSessionA082 = AbstractC93764aE.A08(context);
                                FbVoltronAndNmlModulesDownloader.A00(fbUserSessionA082, fbVoltronAndNmlModulesDownloader);
                                ModelLoader modelLoader2 = fbVoltronAndNmlModulesDownloader.A00;
                                if (modelLoader2 != null) {
                                    listenableFutureLoad = modelLoader2.load("ocr2go_credit_card_models", 2L);
                                    ref = new REF(0, fbUserSessionA082, fbVoltronAndNmlModulesDownloader, c54505R8n);
                                    executor2 = fbVoltronAndNmlModulesDownloader.A03;
                                    if (executor2 == null) {
                                        str = "executor";
                                    }
                                    C1E6.A0E(ref, listenableFutureLoad, executor2);
                                    break;
                                } else {
                                    str = "modelLoader";
                                }
                                C24750yX.A0O(str);
                                throw C0RU.createAndThrow();
                            }
                            break;
                            break;
                        default:
                            throw C18N.A16();
                    }
                }
            }
        }
    }

    public final synchronized boolean A03() {
        Iterator it = this.A0A.iterator();
        while (it.hasNext()) {
            if (((PeH) this.A09.get((EnumC52175Pef) it.next())) != PeH.A02) {
                return false;
            }
        }
        return true;
    }
}
