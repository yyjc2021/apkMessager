package p000X;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.R9h */
/* loaded from: classes10.dex */
public final class C54520R9h implements InterfaceC55709RnA {
    public final /* synthetic */ C53506QKr A00;
    public final /* synthetic */ Set A01;

    public C54520R9h(C53506QKr c53506QKr, Set set) {
        this.A00 = c53506QKr;
        this.A01 = set;
    }

    @Override // p000X.InterfaceC55709RnA
    public void BQV(String str, byte[] bArr, long j) {
        C52540Pp9 c52540Pp9;
        if ("/video_rt_pipe_res".equals(str)) {
            try {
                C53506QKr c53506QKr = this.A00;
                AbstractC38141kx abstractC38141kxA0G = ((C47P) C273418w.A0D(c53506QKr.A06)).A0G(bArr);
                AbstractC38141kx abstractC38141kxA0G2 = abstractC38141kxA0G.A0G(MDp.__redex_internal_original_name);
                if (abstractC38141kxA0G2 == null || !abstractC38141kxA0G2.A0V() || (c52540Pp9 = (C52540Pp9) c53506QKr.A07.remove(Integer.valueOf(abstractC38141kxA0G2.A06()))) == null) {
                    return;
                }
                AbstractC38141kx abstractC38141kxA0G3 = abstractC38141kxA0G.A0G(MDo.__redex_internal_original_name);
                QMe qMe = c52540Pp9.A02;
                long j2 = j - c52540Pp9.A01;
                String strA0L = abstractC38141kxA0G3 != null ? abstractC38141kxA0G3.A0L() : null;
                P5B p5b = qMe.A00;
                P5A p5a = (P5A) p5b;
                p5a.A01.get();
                if (C18N.A1X(C1CO.A0B(p5a.A00, 0), 36311015025805340L)) {
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "cvc_v3_mqtt_event");
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A7f("name", "mqtt_response_received");
                        c62112rgA0A.A6X("duration_ms", Long.valueOf(j2));
                        c62112rgA0A.Beo();
                    }
                }
                try {
                    C37991kY c37991kYA00 = C37991kY.A00();
                    if (strA0L == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    AbstractC38141kx abstractC38141kxA0F = c37991kYA00.A0F(strA0L);
                    if (abstractC38141kxA0F == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C52383PmL c52383PmL = new C52383PmL();
                    AbstractC38141kx abstractC38141kxA0G4 = abstractC38141kxA0F.A0G("vd");
                    if (abstractC38141kxA0G4 != null && abstractC38141kxA0G4.A0U()) {
                        ArrayList arrayListA0u = AnonymousClass001.A0u(abstractC38141kxA0G4.A08());
                        Iterator it = abstractC38141kxA0G4.iterator();
                        C24750yX.A0C(it);
                        while (it.hasNext()) {
                            AbstractC38141kx abstractC38141kx = (AbstractC38141kx) it.next();
                            C24750yX.A0G(abstractC38141kx, 1);
                            C52647Pqu c52647Pqu = new C52647Pqu();
                            String strA01 = QT8.A01(abstractC38141kx, "vi", "-");
                            if (strA01 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            c52647Pqu.A04 = strA01;
                            String strA012 = QT8.A01(abstractC38141kx, "si", "-");
                            if (strA012 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            c52647Pqu.A02 = strA012;
                            c52647Pqu.A03 = QT8.A01(abstractC38141kx, "tk", null);
                            AbstractC38141kx abstractC38141kxA0G5 = abstractC38141kx.A0G("d");
                            if (abstractC38141kxA0G5 != null) {
                                C52382PmK c52382PmK = new C52382PmK();
                                c52382PmK.A00 = abstractC38141kxA0G5;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c52647Pqu.A01 = c52382PmK;
                            }
                            AbstractC38141kx abstractC38141kxA0G6 = abstractC38141kx.A0G("a");
                            if (abstractC38141kxA0G6 != null) {
                                C52459Pnj c52459Pnj = new C52459Pnj();
                                c52459Pnj.A01 = QT8.A01(abstractC38141kxA0G6, "t", null);
                                c52459Pnj.A00 = QT8.A00(abstractC38141kxA0G6, "pi");
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c52647Pqu.A00 = c52459Pnj;
                            }
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0u.add(c52647Pqu);
                        }
                        c52383PmL.A00 = arrayListA0u;
                    }
                    C273418w.A0E(p5a.A03).execute(new RRP(p5b, c52383PmL));
                } catch (IOException e) {
                    C18960nH.A0H("CVCSubscriptionManagerWithResponse", "Error parsing json payload", e);
                    p5a.A01.get();
                    if (C18N.A1X(C1CO.A0B(p5a.A00, 0), 36311015025805340L)) {
                        C62112rg c62112rgA0A2 = C18O.A0A(AbstractC187008qz.A00(), "cvc_v3_mqtt_event");
                        if (c62112rgA0A2.isSampled()) {
                            c62112rgA0A2.A7f("name", "mqtt_response_bad");
                            c62112rgA0A2.A6X("duration_ms", Long.valueOf(j2));
                            c62112rgA0A2.A7f("error_msg", "Error parsing json payload");
                            c62112rgA0A2.Beo();
                        }
                    }
                }
            } catch (IOException unused) {
            }
        }
    }
}
