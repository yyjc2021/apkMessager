package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Base64;
import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.inject.FbInjector;
import com.facebook.proxygen.TraceFieldType;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.Orb, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class HandlerC51357Orb extends Handler {
    public boolean A00;
    public final /* synthetic */ C54264QzJ A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC51357Orb(Looper looper, C54264QzJ c54264QzJ) {
        super(looper);
        this.A01 = c54264QzJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0179  */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Exception, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.PcY] */
    /* JADX WARN: Type inference failed for: r3v13, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r3v7, types: [byte[]] */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void handleMessage(Message message) throws Exception {
        String strA0t;
        C58462jc c58462jc;
        String strA0t2;
        C52515Poi c52515Poi = (C52515Poi) message.obj;
        try {
            int i = message.what;
            if (i != 0) {
                if (i != 1) {
                    throw new RuntimeException();
                }
                C54271QzR c54271QzR = (C54271QzR) this.A01.A0A;
                String strEncodeToString = Base64.encodeToString(((C52356Plt) c52515Poi.A01).A00, 0);
                String strSubstring = c54271QzR.A01;
                if (c54271QzR.A04 && strSubstring.startsWith("GIF:")) {
                    strSubstring = strSubstring.substring(4);
                }
                C116845eL c116845eL = (C116845eL) c54271QzR.A00.A00.get();
                if (c116845eL != null) {
                    try {
                        C24750yX.A0G(strSubstring, 0);
                        C24750yX.A0G(strEncodeToString, 1);
                        C0Js c0Js = c116845eL.A00;
                        long jNow = c0Js.now();
                        FbUserSession fbUserSessionA02 = C1BN.A02();
                        try {
                            try {
                                Context contextA00 = FbInjector.A00();
                                C24750yX.A0F(contextA00);
                                C18O.A1L(fbUserSessionA02, 0, contextA00);
                                C64352vo c64352vo = new C64352vo(130);
                                c64352vo.A08("license_type", "WIDEVINE");
                                c64352vo.A08(TraceFieldType.VideoId, strSubstring);
                                c64352vo.A08("request", strEncodeToString);
                                C84793wt c84793wtA00 = C84793wt.A00(c64352vo);
                                AbstractC93754aD.A1B(c84793wtA00, false);
                                C1OB c1obA02 = C1O9.A02(fbUserSessionA02);
                                AbstractC93734aB.A1N(c84793wtA00, 900907473652242L);
                                Object obj = c1obA02.A03(c84793wtA00).get();
                                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.graphql.executor.GraphQLResult<com.facebook.video.drm.VideoLicenseModels.FBVideoLicenseQueryTreeModel>");
                                C58462jc c58462jc2 = (C58462jc) ((AbstractC1519679d) obj).A03;
                                if (c58462jc2 == null || (strA0t2 = c58462jc2.A0t(166757441)) == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                C116845eL.A00(c116845eL, strSubstring, c0Js.now() - jNow, true);
                                AbstractC103564sq.A02("DrmSessionManagerHelper", "License for video %s is %s", strSubstring, strA0t2);
                                e = Base64.decode(strA0t2, 0);
                            } catch (InterruptedException e) {
                                throw new RemoteException(e.getMessage());
                            } catch (ExecutionException e2) {
                                throw new RemoteException(e2.getMessage());
                            }
                        } catch (Throwable th) {
                            C116845eL.A00(c116845eL, strSubstring, c0Js.now() - jNow, false);
                            throw th;
                        }
                    } catch (RemoteException e3) {
                        AbstractC93734aB.A1X("Failed to get video license for %s", "DrmKeyRequestCallback", e3, new Object[]{strSubstring});
                    }
                }
                throw new Exception(AbstractC10760Rg.A0Z("Failed to get license for video ", strSubstring));
            }
            InterfaceC55516Rjh interfaceC55516Rjh = this.A01.A0A;
            C52428Pn9 c52428Pn9 = (C52428Pn9) c52515Poi.A01;
            C54271QzR c54271QzR2 = (C54271QzR) interfaceC55516Rjh;
            boolean z = c54271QzR2.A03;
            e = 0;
            String strA0k = AbstractC10760Rg.A0k(c52428Pn9.A00, "&signedRequest=", new String(c52428Pn9.A01));
            if (z) {
                Uri uri = Uri.parse(strA0k);
                C115855cd c115855cd = c54271QzR2.A00;
                String query = uri.getQuery();
                if (((C116845eL) c115855cd.A00.get()) != null) {
                    try {
                        C24750yX.A0G(query, 0);
                        FbUserSession fbUserSessionA022 = C1BN.A02();
                        try {
                            Context contextA002 = FbInjector.A00();
                            C24750yX.A0F(contextA002);
                            C24750yX.A0H(fbUserSessionA022, 0, contextA002);
                            C64352vo c64352vo2 = new C64352vo(131);
                            c64352vo2.A08("license_type", "WIDEVINE");
                            c64352vo2.A08("request", query);
                            C84793wt c84793wtA002 = C84793wt.A00(c64352vo2);
                            AbstractC93754aD.A1B(c84793wtA002, false);
                            c84793wtA002.A03.A01 = RequestPriority.INTERACTIVE;
                            C1OB c1obA022 = C1O9.A02(fbUserSessionA022);
                            AbstractC93734aB.A1N(c84793wtA002, 900907473652242L);
                            Object obj2 = c1obA022.A03(c84793wtA002).get();
                            C24750yX.A0K(obj2, "null cannot be cast to non-null type com.facebook.graphql.executor.GraphQLResult<com.facebook.video.drm.VideoLicenseProvisioningProxyModels.VideoLicenseProvisioningQueryTreeModel>");
                            Object obj3 = ((AbstractC1519679d) obj2).A03;
                            if (obj3 == null || (c58462jc = (C58462jc) obj3) == null) {
                                strA0t = "";
                                AbstractC103564sq.A02("DrmSessionManagerHelper", "Provisioning data from proxy is %s", strA0t);
                                e = strA0t.getBytes();
                            } else {
                                strA0t = c58462jc.A0t(809075735);
                                if (strA0t == null) {
                                }
                                AbstractC103564sq.A02("DrmSessionManagerHelper", "Provisioning data from proxy is %s", strA0t);
                                e = strA0t.getBytes();
                            }
                        } catch (InterruptedException e4) {
                            throw new RemoteException(e4.getMessage());
                        } catch (ExecutionException e5) {
                            throw new RemoteException(e5.getMessage());
                        }
                    } catch (RemoteException e6) {
                        AbstractC93734aB.A1X("Failed to get provisioning data. Provisioning request %s", "DrmKeyRequestCallback", e6, new Object[]{query});
                    }
                } else {
                    if (c54271QzR2.A02) {
                        throw new Exception("Failed to get provision data");
                    }
                    AbstractC93734aB.A1Y("Failed to get provision data", "DrmSessionManagerHelper", new Object[0]);
                }
            } else {
                Set set = AbstractC53960Qjw.A00;
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(strA0k).openConnection();
                    try {
                        httpURLConnection.setRequestMethod("POST");
                        httpURLConnection.setDoOutput(false);
                        httpURLConnection.setDoInput(true);
                        C0FV c0fvA00 = C0F9.A00(httpURLConnection, -522635980);
                        try {
                            e = AbstractC112445Ot.A01(c0fvA00);
                            httpURLConnection.disconnect();
                            AbstractC103564sq.A02("DrmSessionManagerHelper", "Provisioning data from http is %s", new String((byte[]) e));
                        } finally {
                            c0fvA00.close();
                        }
                    } catch (Throwable th2) {
                        if (httpURLConnection == null) {
                            throw th2;
                        }
                        httpURLConnection.disconnect();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        } catch (PcY e7) {
            e = e7;
            C52515Poi c52515Poi2 = (C52515Poi) message.obj;
            if (c52515Poi2.A02) {
                int i2 = c52515Poi2.A00 + 1;
                c52515Poi2.A00 = i2;
                int i3 = ((C132986Mz) this.A01.A0B).A00;
                if (i3 == -1) {
                    i3 = 3;
                }
                if (i2 <= i3) {
                    AtomicLong atomicLong = C6O1.A03;
                    throw AnonymousClass001.A0R("dataSpec");
                }
            }
        } catch (Exception e8) {
            e = e8;
            AbstractC116545dq.A06("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e);
        }
        C54264QzJ c54264QzJ = this.A01;
        synchronized (this) {
            if (!this.A00) {
                AbstractC93734aB.A1I(c54264QzJ.A06, Pair.create(c52515Poi.A01, e), message.what);
            }
        }
    }
}
