package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.stash.core.FileStash;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Level;

/* loaded from: classes10.dex */
public final class RVJ implements Runnable {
    public static final String __redex_internal_original_name = "MusicLibraryDownloadHelper$downloadMusic$downloadMusicFuture$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ InterfaceC55799Rpt A01;
    public final /* synthetic */ Qm2 A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public RVJ(FbUserSession fbUserSession, InterfaceC55799Rpt interfaceC55799Rpt, Qm2 qm2, String str, String str2) {
        this.A02 = qm2;
        this.A03 = str;
        this.A00 = fbUserSession;
        this.A04 = str2;
        this.A01 = interfaceC55799Rpt;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x00b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean zContains;
        StringBuilder sbA0k;
        String str;
        RK6 rk6A00;
        Object th;
        Qm2 qm2 = this.A02;
        String str2 = this.A03;
        synchronized (qm2.A05) {
            zContains = qm2.A06.contains(str2);
        }
        if (zContains) {
            return;
        }
        FileStash fileStashA01 = Qm2.A01(this.A00, qm2);
        File file = fileStashA01.getFile(str2);
        if (file != null) {
            AbstractC93754aD.A0I(qm2.A04).post(new RunnableC54859RQk(this.A01, file));
            return;
        }
        synchronized (qm2.A05) {
            qm2.A06.add(str2);
        }
        Map mapEmptyMap = Collections.emptyMap();
        QQW qqw = new QQW();
        String strA0e = this.A04;
        int i = 3;
        if (!strA0e.regionMatches(true, 0, "ws:", 0, 3)) {
            i = 4;
            if (strA0e.regionMatches(true, 0, "wss:", 0, 4)) {
                sbA0k = AnonymousClass001.A0k();
                str = "https:";
            }
            C53604QRe c53604QRe = new C53604QRe();
            c53604QRe.A02(strA0e, null);
            C54056QnG c54056QnGA00 = c53604QRe.A00();
            if (mapEmptyMap.isEmpty()) {
                mapEmptyMap = C18N.A10();
            }
            mapEmptyMap.put(Object.class, Object.class.cast(str2));
            rk6A00 = RK6.A00((RK7) C273418w.A0D(qm2.A02), new QON("GET", mapEmptyMap, qqw, c54056QnGA00, null), false);
            C53553QNt c53553QNt = new C53553QNt(this.A01, qm2, fileStashA01, str2);
            synchronized (rk6A00) {
                if (rk6A00.A03) {
                    throw AnonymousClass001.A0P("Already Executed");
                }
                rk6A00.A03 = true;
            }
            QSD qsd = rk6A00.A02;
            C53944QjW c53944QjW = C53944QjW.A01;
            if (c53944QjW instanceof C55489Rij) {
                C52572Ppf c52572Ppf = ((C55489Rij) c53944QjW).A05;
                Method method = c52572Ppf.A00;
                if (method != null) {
                    try {
                        th = method.invoke(null, null);
                        c52572Ppf.A01.invoke(th, "response.body().close()");
                    } catch (Exception unused) {
                    }
                } else {
                    th = null;
                }
            } else {
                th = C53944QjW.A00.isLoggable(Level.FINE) ? new Throwable("response.body().close()") : null;
            }
            qsd.A00 = th;
            C53703QYe c53703QYe = rk6A00.A00.A0G;
            C55473RiT c55473RiT = new C55473RiT(c53553QNt, rk6A00);
            synchronized (c53703QYe) {
                Deque<C55473RiT> deque = c53703QYe.A01;
                deque.add(c55473RiT);
                RK6 rk6 = c55473RiT.A02;
                if (!rk6.A04) {
                    String str3 = rk6.A01.A03.A02;
                    Iterator it = c53703QYe.A02.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            c55473RiT = (C55473RiT) it.next();
                            if (c55473RiT.A02.A01.A03.A02.equals(str3)) {
                                break;
                            }
                        } else {
                            for (C55473RiT c55473RiT2 : deque) {
                                if (c55473RiT2.A02.A01.A03.A02.equals(str3)) {
                                }
                            }
                        }
                    }
                    c55473RiT.A01 = c55473RiT2.A01;
                }
            }
            C53703QYe.A00(c53703QYe);
            return;
        }
        sbA0k = AnonymousClass001.A0k();
        str = "http:";
        sbA0k.append(str);
        strA0e = AnonymousClass001.A0e(strA0e.substring(i), sbA0k);
        C53604QRe c53604QRe2 = new C53604QRe();
        c53604QRe2.A02(strA0e, null);
        C54056QnG c54056QnGA002 = c53604QRe2.A00();
        if (mapEmptyMap.isEmpty()) {
        }
        mapEmptyMap.put(Object.class, Object.class.cast(str2));
        rk6A00 = RK6.A00((RK7) C273418w.A0D(qm2.A02), new QON("GET", mapEmptyMap, qqw, c54056QnGA002, null), false);
        C53553QNt c53553QNt2 = new C53553QNt(this.A01, qm2, fileStashA01, str2);
        synchronized (rk6A00) {
        }
    }
}
