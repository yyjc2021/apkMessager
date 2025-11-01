package p000X;

import com.facebook.analytics.NewAnalyticsSamplingPolicyConfig;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.DexStore;
import com.facebook.flexiblesampling.SamplingPolicyConfig;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.40l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C863940l implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "AnalyticsLogsOutputStreamHttpMethod";
    public final C863640h A00;
    public final Integer A01 = C0RG.A0N;

    public C863940l(C863640h c863640h) {
        this.A00 = c863640h;
    }

    @Override // p000X.InterfaceC93664a3
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public C864740u BAG(C4ZX c4zx) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("compressed", ConstantsKt.CAMERA_ID_FRONT));
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        arrayList.add(new BasicNameValuePair("cmethod", ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314476769059295L) ? "zstd" : "gzip"));
        if (c4zx.BZN()) {
            arrayList.add(new BasicNameValuePair("multi_batch", ConstantsKt.CAMERA_ID_BACK));
        }
        String strAni = c4zx.Ani();
        if (strAni != null && !strAni.isEmpty()) {
            arrayList.add(new BasicNameValuePair("ffdb_token", strAni));
        }
        if (c4zx.D8S()) {
            arrayList.add(new BasicNameValuePair("request_debug_config", ConstantsKt.CAMERA_ID_BACK));
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new C864240o(new C864140n(fbUserSessionA06, c4zx), "cmsg"));
        C864640t c864640t = new C864640t();
        c864640t.A0D = "sendAnalyticsLog";
        c864640t.A0E = "POST";
        c864640t.A0F = "logging_client_events";
        c864640t.A03(RequestPriority.CAN_WAIT);
        c864640t.A06 = this.A01;
        c864640t.A04 = EnumC61472qa.A03;
        c864640t.A07 = C0RG.A01;
        c864640t.A0J = arrayList;
        c864640t.A0I = arrayList2;
        C864640t.A00(c864640t);
        return new C864740u(c864640t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) throws IOException {
        InterfaceC93714a9 interfaceC93714a9;
        C863640h c863640h = this.A00;
        final int i = c867842a.A00;
        Object obj2 = c867842a.A03;
        boolean z = obj2 instanceof InputStream;
        if (!z) {
            Preconditions.checkState(z, "No response input stream.");
            throw C0RU.createAndThrow();
        }
        InputStream inputStream = (InputStream) obj2;
        try {
            try {
            } catch (IOException e) {
                c863640h.A01.C4Z(e);
                interfaceC93714a9 = c863640h.A00;
            }
            if (i != 200) {
                final String strA0V = AbstractC10760Rg.A0V("Unexpected HTTP code ", i);
                throw new IOException(i, strA0V) { // from class: X.4S9
                    public final int mStatusCode;

                    {
                        super(strA0V);
                        this.mStatusCode = i;
                    }
                };
            }
            SamplingPolicyConfig samplingPolicyConfig = c863640h.A03;
            if (samplingPolicyConfig != null) {
                C4JX c4jx = c863640h.A02;
                NewAnalyticsSamplingPolicyConfig newAnalyticsSamplingPolicyConfig = (NewAnalyticsSamplingPolicyConfig) samplingPolicyConfig;
                C0M4 c0m4 = newAnalyticsSamplingPolicyConfig.A02;
                C47P c47p = (C47P) c0m4.get();
                if (inputStream == null) {
                    C47P.A06("in", inputStream);
                    throw C0RU.createAndThrow();
                }
                AbstractC38141kx abstractC38141kxA02 = C47P.A02(c47p._jsonFactory.A0I(inputStream), c47p);
                if (abstractC38141kxA02 == null) {
                    C18960nH.A0G("NewAnalyticsSamplingPolicyConfig", "No content from Http response");
                } else {
                    AbstractC38141kx abstractC38141kxA0G = abstractC38141kxA02.A0G("checksum");
                    AbstractC38141kx abstractC38141kxA0G2 = abstractC38141kxA02.A0G(DexStore.CONFIG_FILENAME);
                    if (abstractC38141kxA0G == null || abstractC38141kxA0G2 == null) {
                        C18960nH.A0P("NewAnalyticsSamplingPolicyConfig", "Incomplete response: %s", abstractC38141kxA02.toString());
                    } else {
                        AbstractC38141kx abstractC38141kxA0G3 = abstractC38141kxA02.A0G("config_owner_id");
                        C1F2 c1f2 = (C1F2) newAnalyticsSamplingPolicyConfig.A00.get();
                        String strA0L = abstractC38141kxA0G.A0L();
                        String strA0L2 = abstractC38141kxA0G2.A0L();
                        if (abstractC38141kxA02.A0G("app_data") != null) {
                            abstractC38141kxA02.A0G("app_data").A0L();
                        }
                        String strA0L3 = abstractC38141kxA0G3 != null ? abstractC38141kxA0G3.A0L() : null;
                        if (strA0L != null && strA0L.length() != 0) {
                            c1f2.A02.A00();
                            if (c1f2.A08) {
                                c1f2.A0B = strA0L;
                            }
                            C24750yX.A0C(strA0L2);
                            c1f2.A00(strA0L, strA0L2, strA0L3);
                        }
                        AbstractC38141kx abstractC38141kxA0G4 = abstractC38141kxA02.A0G("app_data");
                        if (abstractC38141kxA0G4 != null) {
                            AbstractC38141kx abstractC38141kxA0G5 = ((C47P) c0m4.get()).A0F(abstractC38141kxA0G4.A0L()).A0G("pigeon_internal");
                            if (abstractC38141kxA0G5 != null && abstractC38141kxA0G5.A0G("regenerate_deviceid") != null) {
                                C4UG c4ug = (C4UG) newAnalyticsSamplingPolicyConfig.A05.get();
                                C0M4 c0m42 = c4ug.A02.A00;
                                C30851Pw.A00((C30851Pw) c0m42.get());
                                InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C273418w.A0D(c4ug.A00);
                                C24750yX.A0G(interfaceC17960lN, 0);
                                C1QO c1qo = new C1QO(C18P.A0i(), interfaceC17960lN.now());
                                C1QO c1qo2 = new C1QO(c1qo.A01, 1262376061000L + (((Random) C273418w.A0D(c4ug.A01)).nextLong() % 86400000));
                                C30851Pw c30851Pw = (C30851Pw) c0m42.get();
                                synchronized (c30851Pw) {
                                    try {
                                        C30851Pw.A02(c1qo2, c30851Pw);
                                        c30851Pw.A02 = c1qo2;
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                FbUserSession fbUserSession = C19p.A07;
                                FbUserSession fbUserSessionA04 = C273418w.A04(c4ug.A03);
                                Iterator it = c4ug.A04.iterator();
                                while (it.hasNext()) {
                                    ((InterfaceC93294Yp) it.next()).Bu4(fbUserSessionA04, c1qo);
                                }
                                Iterator it2 = c4ug.A05.iterator();
                                while (it2.hasNext()) {
                                    ((InterfaceC93294Yp) it2.next()).Bu4(fbUserSessionA04, c1qo);
                                }
                            }
                        }
                        AbstractC38141kx abstractC38141kxA0G6 = abstractC38141kxA02.A0G("client_debug_config");
                        if (abstractC38141kxA0G6 != null) {
                            if (!abstractC38141kxA0G6.A0L().isEmpty()) {
                                abstractC38141kxA0G6 = ((C47P) c0m4.get()).A0F(abstractC38141kxA0G6.A0L());
                            }
                            AbstractC38141kx abstractC38141kxA0G7 = abstractC38141kxA0G6.A0G("debug_token");
                            AbstractC38141kx abstractC38141kxA0G8 = abstractC38141kxA0G6.A0G("uid");
                            String strA0L4 = abstractC38141kxA0G8 != null ? abstractC38141kxA0G8.A0L() : "";
                            if (!strA0L4.equals("") && !strA0L4.equals(ConstantsKt.CAMERA_ID_FRONT)) {
                                c4jx.CyJ(strA0L4);
                                c4jx.D4f();
                            }
                            if (abstractC38141kxA0G7 != null) {
                                String strA0L5 = abstractC38141kxA0G7.A0L();
                                if (!c4jx.Ani().equals(strA0L5)) {
                                    c4jx.Cyx(strA0L5);
                                }
                            }
                        }
                    }
                }
            }
            interfaceC93714a9 = c863640h.A00;
            interfaceC93714a9.BiU();
            c863640h.A01.onSuccess();
            if (interfaceC93714a9.BRZ()) {
                interfaceC93714a9.unlock();
            }
            inputStream.close();
            return null;
        } catch (Throwable th2) {
            InterfaceC93714a9 interfaceC93714a92 = c863640h.A00;
            if (interfaceC93714a92.BRZ()) {
                interfaceC93714a92.unlock();
            }
            inputStream.close();
            throw th2;
        }
    }
}
