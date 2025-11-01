package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.messages.Message;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.apache.http.client.HttpResponseException;
import redex.C$StoreFenceHelper;

/* renamed from: X.5fX */
/* loaded from: classes4.dex */
public final class C117425fX implements C4H3 {
    public final InterfaceC50553OYf A01;
    public final InterfaceC50553OYf A02;
    public final FbUserSession A04;
    public final C4EB A05;
    public final C49Y A06;
    public final C101054ni A09;
    public final C117445fZ A0B;
    public final C117435fY A0A = (C117435fY) C272118f.A01(132643);
    public final C5RA A07 = (C5RA) C272118f.A01(65736);
    public final C0M4 A08 = new C271818c(16424);
    public final AnonymousClass469 A03 = (AnonymousClass469) C272118f.A01(16948);
    public Capabilities A00 = C5TE.A06;

    public C117425fX(FbUserSession fbUserSession) {
        this.A04 = fbUserSession;
        C49Y c49y = (C49Y) C28231Dh.A01(FbInjector.A00(), 65619);
        C29561Jx c29561Jx = (C29561Jx) C272118f.A01(67657);
        this.A09 = (C101054ni) C1C7.A04(fbUserSession, 49185);
        this.A0B = (C117445fZ) C1C7.A04(fbUserSession, 132644);
        c29561Jx.A00(this);
        C31701Wa c31701Wa = new C31701Wa();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c31701Wa.A05(2073600000L, timeUnit);
        this.A01 = c31701Wa.A02();
        C31701Wa c31701Wa2 = new C31701Wa();
        c31701Wa2.A05(2073600000L, timeUnit);
        this.A02 = c31701Wa2.A02();
        this.A06 = c49y;
        C1Dq c1Dq = new C1Dq((C4DX) c49y);
        c1Dq.A05(new C44854L8q(this, 2), "com.facebook.orca.ACTION_MESSAGE_SENT");
        C28301Dr c28301DrA02 = c1Dq.A02();
        this.A05 = c28301DrA02;
        c28301DrA02.Cm1();
    }

    public static void A00(C117425fX c117425fX, Message message) {
        Map map;
        C160007ej c160007ej;
        C160007ej c160007ej2;
        boolean zA1U;
        int i;
        String str = message.A1q;
        InterfaceC50553OYf interfaceC50553OYf = c117425fX.A02;
        Boolean bool = (Boolean) interfaceC50553OYf.AsH(str);
        if (bool != null && bool.booleanValue()) {
            String str2 = message.A1f;
            C117445fZ c117445fZ = c117425fX.A0B;
            C160007ej c160007ej3 = new C160007ej();
            c160007ej3.mMessageId = str2;
            c160007ej3.mMaxRetryCount = 10;
            c160007ej3.retryCount = 0;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            synchronized (c117445fZ) {
                map = c117445fZ.A01;
                map.put(str2, c160007ej3);
            }
            C117445fZ.A00(c117445fZ);
            c117425fX.A08.get();
            long jMin = 100;
            try {
                try {
                    synchronized (c117445fZ) {
                        c160007ej = (C160007ej) map.get(str2);
                    }
                    if (c160007ej != null) {
                        while (c160007ej.retryCount < c160007ej.mMaxRetryCount) {
                            try {
                                synchronized (c117445fZ) {
                                    try {
                                        c160007ej2 = (C160007ej) map.get(str2);
                                    } catch (Throwable th) {
                                        th = th;
                                    }
                                }
                                if (c160007ej2 != null && (i = c160007ej2.retryCount) < c160007ej2.mMaxRetryCount) {
                                    c160007ej2.retryCount = i + 1;
                                    C117445fZ.A00(c117445fZ);
                                }
                                if (message.A2C) {
                                    Message messageA09 = c117425fX.A09.A09(str);
                                    if (messageA09 == null) {
                                        th = C18O.A0W("can't fetch message from DB offlineThreadingId:", str);
                                    } else if (messageA09.A2C) {
                                        th = AnonymousClass001.A0P(AbstractC10760Rg.A0x("non authoritative message: message id:", messageA09.A1f, " offlineThreadingId:", str));
                                    } else {
                                        C5RA c5ra = c117425fX.A07;
                                        C117435fY c117435fY = c117425fX.A0A;
                                        long jA0w = messageA09.A0V.A0w();
                                        String str3 = messageA09.A1f;
                                        C7Q9 c7q9 = new C7Q9();
                                        c7q9.A00 = jA0w;
                                        c7q9.A01 = str3;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        zA1U = AnonymousClass001.A1U(c5ra.A00(c117435fY, null, c7q9));
                                    }
                                    throw th;
                                }
                                C5RA c5ra2 = c117425fX.A07;
                                C117435fY c117435fY2 = c117425fX.A0A;
                                long jA0w2 = message.A0V.A0w();
                                C7Q9 c7q92 = new C7Q9();
                                c7q92.A00 = jA0w2;
                                c7q92.A01 = str2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                zA1U = AnonymousClass001.A1U(c5ra2.A00(c117435fY2, null, c7q92));
                            } catch (HttpResponseException e) {
                                if (e.getStatusCode() == 400) {
                                    break;
                                }
                            } catch (Exception e2) {
                                AbstractC19000nL.A01(C117425fX.class, "Exception during message update retry", e2);
                                Thread.sleep(jMin);
                                jMin = Math.min(jMin << 1, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                            }
                            if (zA1U) {
                                break;
                            }
                            Thread.sleep(jMin);
                            jMin = Math.min(jMin << 1, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                        }
                    }
                } catch (Exception e3) {
                    AbstractC19000nL.A01(C117425fX.class, "Exception during delta replace message sending", e3);
                }
            } finally {
                c117425fX.A01.BUV(str);
                interfaceC50553OYf.BUV(str);
            }
        }
    }

    @Override // p000X.C4H3
    public void AG0() {
        C4EB c4eb = this.A05;
        if (c4eb != null) {
            c4eb.DGl();
        }
    }
}
