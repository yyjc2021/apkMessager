package p000X;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class EY2 extends FFw {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public boolean A03;

    /* JADX WARN: Removed duplicated region for block: B:59:0x0091 A[Catch: Exception -> 0x00c6, TryCatch #0 {Exception -> 0x00c6, blocks: (B:47:0x0001, B:49:0x0013, B:51:0x001c, B:52:0x001e, B:61:0x0095, B:63:0x009b, B:68:0x00aa, B:69:0x00ac, B:71:0x00b4, B:67:0x00a7, B:73:0x00be, B:53:0x0022, B:54:0x0027, B:56:0x0065, B:58:0x0084, B:59:0x0091), top: B:78:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ImmutableList A09(String str, boolean z) {
        InterfaceC36432HSm interfaceC36432HSmA02;
        try {
            ImmutableList.Builder builder = ImmutableList.builder();
            boolean z2 = this.A03;
            C100924nV c100924nV = (C100924nV) C273418w.A0D(this.A02);
            FbUserSession fbUserSession = this.A01;
            if (z2) {
                Cursor cursorA00 = c100924nV.A03.A00(fbUserSession, str, false);
                interfaceC36432HSmA02 = cursorA00 == null ? InterfaceC36432HSm.A00 : C100924nV.A00(cursorA00, fbUserSession);
            } else {
                C101154nt c101154nt = new C101154nt();
                AbstractC93744aC.A1C(c101154nt, "folder", EnumC28011By.A0M.dbName);
                c101154nt.A03(AbstractC105354x7.A01(new EYO("name", AbstractC10760Rg.A0Z(str, "%")), new EYO("name", AbstractC10760Rg.A0k("% ", str, "%"))));
                c101154nt.A01();
                SQLiteDatabase sQLiteDatabaseA06 = AbstractC93764aE.A06(fbUserSession);
                if (sQLiteDatabaseA06.isOpen()) {
                    Cursor cursorA05 = ((C7E4) C1C7.A04(fbUserSession, 115501)).A05(sQLiteDatabaseA06, c101154nt.A01(), AbstractC93724aA.A00(1648), C100924nV.A04, c101154nt.A02());
                    interfaceC36432HSmA02 = cursorA05 != null ? c100924nV.A00.A02(cursorA05, fbUserSession, AbstractC93724aA.A00(1647)) : InterfaceC36432HSm.A00;
                }
            }
            C24750yX.A0F(interfaceC36432HSmA02);
            int i = 0;
            while (true) {
                ThreadSummary threadSummaryBlU = interfaceC36432HSmA02.BlU();
                if (threadSummaryBlU == null) {
                    break;
                }
                if (threadSummaryBlU.A1B.size() >= 3) {
                    InterfaceC36419HRz interfaceC36419HRzAJL = ((FFw) this).A00.AJL(z ? AbstractC33636Fsv.A01 : AbstractC33636Fsv.A06, threadSummaryBlU);
                    if (interfaceC36419HRzAJL != null) {
                        C2P5.A07(threadSummaryBlU);
                        builder.add((Object) interfaceC36419HRzAJL);
                        i++;
                        if (i >= 6) {
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
            ImmutableList immutableListA01 = C1C4.A01(builder);
            immutableListA01.size();
            return immutableListA01;
        } catch (Exception e) {
            C18960nH.A06(EY2.class, "exception with filtering groups", e);
            return null;
        }
    }
}
