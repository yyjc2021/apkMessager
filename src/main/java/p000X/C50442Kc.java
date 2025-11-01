package p000X;

import android.net.Uri;
import android.os.SystemClock;
import com.facebook.common.dextricks.Constants;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.2Kc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C50442Kc implements InterfaceC88784By {
    public final C2DU A00;
    public final C2EG A01;
    public final C4GP A02;

    public C50442Kc(C2DU c2du, C2EG c2eg, C4GP c4gp) {
        this.A01 = c2eg;
        this.A00 = c2du;
        this.A02 = c4gp;
    }

    public static void A00(C3La c3La, C54172bG c54172bG, InterfaceC877346o interfaceC877346o, C4Hb c4Hb, String str, int i) throws Throwable {
        C2D2 c2d2A03 = C2D2.A03(c54172bG.A00());
        try {
            C2CF c2cf = new C2CF(c2d2A03);
            try {
                c2cf.A08 = c3La;
                c2cf.Ck4("smart_query", str);
                c2cf.A07();
                c4Hb.Ck4("encoded_size", Integer.valueOf(c2cf.A05()));
                C2CF.A03(c2cf);
                c4Hb.Ck4("encoded_width", Integer.valueOf(c2cf.A05));
                C2CF.A03(c2cf);
                c4Hb.Ck4("encoded_height", Integer.valueOf(c2cf.A01));
                c4Hb.Ck4("smart_query", str);
                interfaceC877346o.CHQ(c2cf, i);
                c2cf.close();
                C2D2.A04(c2d2A03);
            } catch (Throwable th) {
                th = th;
                c2cf.close();
                C2D2.A04(c2d2A03);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // p000X.InterfaceC88784By
    public void CjS(InterfaceC877346o interfaceC877346o, C4Hb c4Hb) {
        ((C46J) c4Hb).A05.CMi(c4Hb, "NetworkFetchProducer");
        C4GP c4gp = this.A02;
        final C4N3 c4n3A07 = c4gp.A07(interfaceC877346o, c4Hb);
        c4gp.A0A(c4n3A07, new InterfaceC55861RrF() { // from class: X.430
            @Override // p000X.InterfaceC55861RrF
            public void BtI() {
                C4N3 c4n3 = c4n3A07;
                C4Hb c4Hb2 = c4n3.A03;
                ((C46J) c4Hb2).A05.CMc(c4Hb2, "NetworkFetchProducer");
                c4n3.A02.BtI();
            }

            /* JADX WARN: Removed duplicated region for block: B:52:0x0124  */
            /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
            @Override // p000X.InterfaceC55861RrF
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void CQ5(InputStream inputStream, int i) throws IOException {
                C54172bG c54172bG;
                Uri uriA00;
                String query;
                Uri uriA002;
                String query2;
                if (C2B6.A00().Bc3()) {
                    C2B6.A03("NetworkFetcher->onResponse");
                }
                C50442Kc c50442Kc = this;
                C4N3 c4n3 = c4n3A07;
                C2EG c2eg = c50442Kc.A01;
                if (i > 0) {
                    c54172bG = new C54172bG(c2eg.A01, i);
                } else {
                    C4GQ c4gq = c2eg.A01;
                    c54172bG = new C54172bG(c4gq, c4gq.A00[0]);
                }
                C2DU c2du = c50442Kc.A00;
                byte[] bArr = (byte[]) c2du.get(Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET);
                while (true) {
                    try {
                        int i2 = inputStream.read(bArr);
                        if (i2 < 0) {
                            break;
                        }
                        if (i2 > 0) {
                            c54172bG.write(bArr, 0, i2);
                            C4Hb c4Hb2 = c4n3.A03;
                            C46J c46j = (C46J) c4Hb2;
                            InterfaceC878947p interfaceC878947pB7r = c46j.A04.B7r();
                            if (interfaceC878947pB7r != null && interfaceC878947pB7r.AN7() && c4Hb2.BYd() && c50442Kc.A02.A0B()) {
                                long jUptimeMillis = SystemClock.uptimeMillis();
                                if (jUptimeMillis - c4n3.A00 >= 100) {
                                    c4n3.A00 = jUptimeMillis;
                                    c46j.A05.CMa(c4Hb2);
                                    C3La c3La = c4n3.A01;
                                    InterfaceC877346o interfaceC877346o2 = c4n3.A02;
                                    if (c4n3 instanceof C42z) {
                                        Uri uri = ((C42z) c4n3).A02;
                                        if (uri != null) {
                                            uriA002 = C0CU.A00(uri);
                                        } else {
                                            query2 = null;
                                            C50442Kc.A00(c3La, c54172bG, interfaceC877346o2, c4Hb2, query2, 0);
                                        }
                                    } else {
                                        uriA002 = c4n3.A00();
                                    }
                                    query2 = uriA002.getQuery();
                                    C50442Kc.A00(c3La, c54172bG, interfaceC877346o2, c4Hb2, query2, 0);
                                }
                            }
                            c4n3.A02.CMz(i > 0 ? c54172bG.A00 / i : 1.0f - ((float) Math.exp((-r0) / 50000.0d)));
                        }
                    } catch (Throwable th) {
                        c2du.Cml(bArr);
                        c54172bG.close();
                        throw th;
                    }
                }
                C4GP c4gp2 = c50442Kc.A02;
                c4gp2.A09(c4n3, c54172bG.A00);
                int i3 = c54172bG.A00;
                C4Hb c4Hb3 = c4n3.A03;
                C46J c46j2 = (C46J) c4Hb3;
                InterfaceC90394Jt interfaceC90394Jt = c46j2.A05;
                interfaceC90394Jt.CMg(c4Hb3, "NetworkFetchProducer", !interfaceC90394Jt.Crj(c4Hb3, "NetworkFetchProducer") ? null : c4gp2.A08(c4n3, i3));
                interfaceC90394Jt.Cbu(c4Hb3, "NetworkFetchProducer", true);
                c46j2.CkD("network", "default");
                C3La c3La2 = c4n3.A01;
                InterfaceC877346o interfaceC877346o3 = c4n3.A02;
                if (c4n3 instanceof C42z) {
                    Uri uri2 = ((C42z) c4n3).A02;
                    if (uri2 == null) {
                        query = null;
                        C50442Kc.A00(c3La2, c54172bG, interfaceC877346o3, c4Hb3, query, 1);
                        c2du.Cml(bArr);
                        c54172bG.close();
                        if (C2B6.A00().Bc3()) {
                            return;
                        }
                        C2B6.A02();
                        return;
                    }
                    uriA00 = C0CU.A00(uri2);
                } else {
                    uriA00 = c4n3.A00();
                }
                query = uriA00.getQuery();
                C50442Kc.A00(c3La2, c54172bG, interfaceC877346o3, c4Hb3, query, 1);
                c2du.Cml(bArr);
                c54172bG.close();
                if (C2B6.A00().Bc3()) {
                }
            }

            @Override // p000X.InterfaceC55861RrF
            public void onFailure(Throwable th) {
                C4N3 c4n3 = c4n3A07;
                C4Hb c4Hb2 = c4n3.A03;
                C46J c46j = (C46J) c4Hb2;
                InterfaceC90394Jt interfaceC90394Jt = c46j.A05;
                interfaceC90394Jt.CMe(c4Hb2, "NetworkFetchProducer", th, null);
                interfaceC90394Jt.Cbu(c4Hb2, "NetworkFetchProducer", false);
                c46j.CkD("network", "default");
                c4n3.A02.onFailure(th);
            }
        });
    }
}
