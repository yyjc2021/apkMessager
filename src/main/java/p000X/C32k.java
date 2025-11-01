package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.facebook.proxygen.LigerSamplePolicy;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.32k */
/* loaded from: classes2.dex */
public abstract class C32k extends AbstractC878046y {
    public static final C1MK A00() throws NumberFormatException, IOException {
        C1MK c58782Tca;
        final C44818L6z c44818L6z = new C44818L6z(C273318u.A01(C18N.A0D(), 65552), 4);
        final C28511Ez c28511Ez = (C28511Ez) C272118f.A01(16485);
        C4Vv c4Vv = null;
        if (!C18N.A1X(A01(c44818L6z), 36310564057383366L)) {
            return null;
        }
        Context contextA0D = C18N.A0D();
        C30851Pw c30851Pw = (C30851Pw) C272118f.A01(114698);
        C273418w c273418wA00 = C273518x.A00(16458);
        final C273418w c273418wA002 = C273318u.A00(132868);
        C1LI c1li = (C1LI) AbstractC272018e.A05(16562);
        InterfaceC80933pM interfaceC80933pM = (InterfaceC80933pM) C272118f.A01(16521);
        String str = C30851Pw.A00(c30851Pw).A01;
        C48X c48x = new C48X() { // from class: X.3T0
            @Override // p000X.C48X
            public final String AWO() {
                String string = ((C98974jq) C273418w.A0D(c273418wA002)).A00.getString("phone_id", null);
                return string == null ? "" : string;
            }
        };
        long j = Long.parseLong(c1li.A01());
        C0M4 c0m4 = c1li.A00;
        c0m4.get();
        C58410TDq c58410TDq = new C58410TDq(interfaceC80933pM, c48x, str, c1li.A00(), j);
        C273418w c273418wA003 = C273518x.A00(67309);
        C29861Lc c29861Lc = new C29861Lc(c273418wA003, new K99(c28511Ez, 1), c44818L6z, false);
        C29861Lc c29861Lc2 = new C29861Lc(c273418wA003, new K99(c28511Ez, 0), c44818L6z, true);
        C4J7 c4j7 = (C4J7) C272118f.A01(16525);
        C3G9 c3g9 = new C3G9(new C94924cR(new InterfaceC881148p() { // from class: X.3Nh
            @Override // p000X.InterfaceC881148p
            public final boolean AWW() {
                return C18P.A1P(16528);
            }
        }, c29861Lc, c29861Lc2, c4j7.B8v(), c4j7.B9G(), c4j7.Avh()));
        Handler handlerA00 = ((C1BC) C273418w.A0D(c273418wA00)).A00(EnumC275419y.A06, "one_fabric_event_handler");
        final C273418w c273418wA004 = C273518x.A00(16566);
        InterfaceC93304Yq interfaceC93304Yq = new InterfaceC93304Yq() { // from class: X.3Ps
            @Override // p000X.InterfaceC93304Yq
            public void DLE() {
                c44818L6z.get();
                if (C18N.A1X(C1CO.A08(), 36310564058890706L)) {
                    try {
                        ((AbstractC88854Ci) C273418w.A0D(c273418wA004)).A00(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                    } catch (InterruptedException unused) {
                        AnonymousClass001.A16();
                    }
                }
            }
        };
        C3JM c3jm = new C3JM(c28511Ez, C273518x.A00(16565), c44818L6z);
        if (C18N.A1X(A01(c44818L6z), 36310564058628561L)) {
            String strA01 = c1li.A01();
            c1li.A01.get();
            c4Vv = new C4Vv(AbstractC10760Rg.A0b(strA01, AnonymousClass000.A00(8), '|'));
        }
        C273418w c273418wA005 = C18N.A1X(A01(c44818L6z), 36310564059218391L) ? C273518x.A00(65550) : null;
        c44818L6z.get();
        C273418w c273418wA006 = C1CO.A0C(36310564059218391L) ? C273518x.A00(16527) : null;
        String strA012 = c1li.A01();
        c0m4.get();
        c1li.A01.get();
        String strA00 = AbstractC77293iO.A00(contextA0D, c1li.A02());
        C24750yX.A0C(strA00);
        Object obj = c44818L6z.get();
        C24750yX.A0C(obj);
        AnonymousClass473 anonymousClass473 = (AnonymousClass473) obj;
        C24750yX.A0G(anonymousClass473, 0);
        C24750yX.A0C(C18P.A0H());
        C58395TCw c58395TCw = new C58395TCw(strA012, strA00, new C44818L6z(AbstractC29061Hl.A02(anonymousClass473, 16851), 13));
        File file = new File(AbstractC14970eT.A00(contextA0D, 1543572765), "fflogger");
        file.mkdirs();
        String path = file.getPath();
        C24750yX.A0C(path);
        C4VJ c4vj = new C4VJ(path, C18N.A08(A01(c44818L6z), 36592039035273561L), C18N.A1X(A01(c44818L6z), 36310564058038730L), C18N.A1X(A01(c44818L6z), 36310564058300878L), C18N.A1X(A01(c44818L6z), 36310564059152854L));
        if (C18N.A1X(A01(c44818L6z), 36310564059415002L)) {
            C51281OpF c51281OpFA00 = C3KY.A00();
            C273418w c273418wA007 = C273318u.A00(16979);
            c44818L6z.get();
            boolean zA0C = C1CO.A0C(36310564059218391L);
            int iA08 = C18N.A08(A01(c44818L6z), 36592039033307475L);
            c58782Tca = new C58783Tcb(contextA0D, c273418wA005 != null ? (C1F2) C273418w.A0D(c273418wA005) : null, c58410TDq, c4Vv, c58395TCw, c4vj, c51281OpFA00, c273418wA007, iA08, C18N.A08(A01(c44818L6z), 36592039035142488L), C18N.A08(A01(c44818L6z), 36592039035404634L), C18N.A08(A01(c44818L6z), 36592039035470171L), C18N.A08(A01(c44818L6z), 36592039035535708L), zA0C, C18N.A1X(A01(c44818L6z), 2342153573273174491L), C18N.A1X(A01(c44818L6z), 36310564058956243L), C18N.A1X(A01(c44818L6z), 36310564059021780L), C18N.A1X(A01(c44818L6z), 36310564059087317L), C18N.A1X(A01(c44818L6z), 36310564059349465L));
        } else {
            C51281OpF c51281OpFA002 = C3KY.A00();
            C273418w c273418wA008 = C273318u.A00(16979);
            c44818L6z.get();
            boolean zA0C2 = C1CO.A0C(36310564059218391L);
            Looper looper = handlerA00.getLooper();
            C24750yX.A0C(looper);
            C1F2 c1f2 = c273418wA005 != null ? (C1F2) C273418w.A0D(c273418wA005) : null;
            boolean zA1X = C18N.A1X(A01(c44818L6z), 2342153573273174491L);
            int iA082 = C18N.A08(A01(c44818L6z), 36592039035142488L);
            boolean zA1X2 = C18N.A1X(A01(c44818L6z), 2342153573271929293L);
            Set setEmptySet = Collections.emptySet();
            C24750yX.A0C(setEmptySet);
            boolean zA1X3 = C18N.A1X(A01(c44818L6z), 36310564058956243L);
            int iA083 = C18N.A08(A01(c44818L6z), 36592039035404634L);
            int iA084 = C18N.A08(A01(c44818L6z), 36592039035470171L);
            int iA085 = C18N.A08(A01(c44818L6z), 36592039035535708L);
            boolean zA1X4 = C18N.A1X(A01(c44818L6z), 36310564059021780L);
            boolean zA1X5 = C18N.A1X(A01(c44818L6z), 36310564059087317L);
            boolean zA1X6 = C18N.A1X(A01(c44818L6z), 36310564059349465L);
            InterfaceC09680Lz interfaceC09680Lz = c273418wA006 != null ? (InterfaceC09680Lz) C273418w.A0D(c273418wA006) : null;
            c44818L6z.get();
            c58782Tca = new C58782Tca(contextA0D, looper, c1f2, c3g9, c3jm, c58410TDq, c4Vv, c58395TCw, c4vj, interfaceC93304Yq, interfaceC09680Lz, c51281OpFA002, setEmptySet, c273418wA008, iA082, iA083, iA084, iA085, zA0C2, zA1X, zA1X2, zA1X3, zA1X4, zA1X5, zA1X6, C1CO.A0C(36310564058628561L));
        }
        return c58782Tca;
    }

    public static InterfaceC90164Io A01(C44818L6z c44818L6z) {
        c44818L6z.get();
        return C1CO.A08();
    }
}
