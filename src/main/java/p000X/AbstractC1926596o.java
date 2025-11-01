package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.96o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC1926596o {
    public InterfaceC22003Ae0 A00;
    public ThreadKey A01;
    public final Map A03 = C18N.A10();
    public AbstractC198739aD A02 = C1926496n.A00;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r4v0 X.96o) */
    public static final synchronized void A00(C206209qJ c206209qJ, AbstractC1926596o abstractC1926596o, String str) {
        InterfaceC22001Ady interfaceC22001Ady;
        synchronized (abstractC1926596o) {
            Map map = abstractC1926596o.A03;
            C206209qJ c206209qJ2 = (C206209qJ) map.get(str);
            if (!C24750yX.areEqual(c206209qJ, c206209qJ2) && c206209qJ2 != null && (interfaceC22001Ady = (InterfaceC22001Ady) c206209qJ2.A00.element) != null) {
                interfaceC22001Ady.cancel();
            }
            if (c206209qJ == null) {
                map.remove(str);
            } else {
                map.put(str, c206209qJ);
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.96o) */
    public static final synchronized void A01(AbstractC1926596o abstractC1926596o) {
        synchronized (abstractC1926596o) {
            Map map = abstractC1926596o.A03;
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                InterfaceC22001Ady interfaceC22001Ady = (InterfaceC22001Ady) ((C206209qJ) AnonymousClass001.A13(itA12).getValue()).A00.element;
                if (interfaceC22001Ady != null) {
                    interfaceC22001Ady.cancel();
                }
            }
            map.clear();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002d A[Catch: all -> 0x0032, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0007, B:12:0x0022, B:13:0x0029, B:15:0x002d, B:11:0x001f, B:6:0x0010, B:8:0x0014), top: B:21:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void A03() {
        boolean zIsEmpty;
        C183648ka c183648ka;
        InterfaceC22003Ae0 interfaceC22003Ae0;
        AbstractC198739aD abstractC198739aD = this.A02;
        if (abstractC198739aD instanceof C197489Rw) {
            zIsEmpty = ((C197489Rw) abstractC198739aD).A00.isEmpty();
        } else {
            if (abstractC198739aD instanceof C197479Rv) {
                zIsEmpty = ((C197479Rv) abstractC198739aD).A00.isEmpty();
            }
            interfaceC22003Ae0 = this.A00;
            if (interfaceC22003Ae0 != null) {
                interfaceC22003Ae0.Cbf(c183648ka);
            }
        }
        c183648ka = !zIsEmpty ? new C183648ka(this.A02) : C183648ka.A01;
        interfaceC22003Ae0 = this.A00;
        if (interfaceC22003Ae0 != null) {
        }
    }

    public final synchronized void A04(FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC22002Adz interfaceC22002Adz, InterfaceC22172Ah0 interfaceC22172Ah0, String str, String str2) {
        C24750yX.A0G(interfaceC22002Adz, 6);
        if (!this.A03.containsKey(str)) {
            if (this.A00 == null) {
                interfaceC22172Ah0.Cbc(null);
            } else {
                A2F a2f = (A2F) AbstractC272018e.A05(69321);
                C2M9 c2m9 = threadKey.A06;
                C24750yX.A0B(c2m9);
                a2f.A01(c2m9, str);
                C273418w c273418wA00 = C273518x.A00(66247);
                C03G c03g = new C03G();
                A00(new C206209qJ(c03g), this, str);
                interfaceC22172Ah0.Cbd();
                c03g.element = interfaceC22002Adz.CrC(str, str2, new C21748AZj(interfaceC22172Ah0, a2f, c273418wA00, this, fbUserSession, str, 6), threadKey.A04);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034 A[Catch: all -> 0x003b, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x000f, B:7:0x0015, B:12:0x002c, B:14:0x0034, B:8:0x001e, B:10:0x0022, B:15:0x0037), top: B:21:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void A05(ThreadKey threadKey, InterfaceC22003Ae0 interfaceC22003Ae0) {
        boolean zIsEmpty;
        C24750yX.A0G(interfaceC22003Ae0, 0);
        this.A00 = interfaceC22003Ae0;
        if (!threadKey.equals(this.A01)) {
            AbstractC198739aD abstractC198739aD = this.A02;
            if (abstractC198739aD instanceof C197489Rw) {
                zIsEmpty = ((C197489Rw) abstractC198739aD).A00.isEmpty();
            } else {
                if (abstractC198739aD instanceof C197479Rv) {
                    zIsEmpty = ((C197479Rv) abstractC198739aD).A00.isEmpty();
                }
                if (!this.A03.isEmpty()) {
                    A07();
                }
            }
            if (zIsEmpty) {
                if (!this.A03.isEmpty()) {
                }
            }
        }
        this.A01 = threadKey;
    }

    public final synchronized void A06(AbstractC198739aD abstractC198739aD) {
        this.A02 = abstractC198739aD;
    }

    public synchronized void A07() {
        this.A02 = C1926496n.A00;
        A01(this);
        A03();
    }
}
