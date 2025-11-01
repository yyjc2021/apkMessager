package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Optional;
import com.google.common.collect.EvictingQueue;
import com.google.common.collect.ImmutableMap;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.3ke */
/* loaded from: classes3.dex */
public final class C78423ke extends C4N0 implements InterfaceC876346d, OXY {
    public Optional A00;

    @Override // p000X.OXY
    public ImmutableMap And(FbUserSession fbUserSession) {
        HashSet hashSet;
        C4N0.A01(this, "--------- BUG REPORT INVOKED HERE ---------------");
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Object obj = this.A03;
        synchronized (obj) {
            hashSet = new HashSet(this.A05);
        }
        Iterator it = hashSet.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            Object next = it.next();
            C24750yX.A0C(next);
            Map mapCih = ((C4AN) next).Cih();
            Iterator it2 = mapCih.keySet().iterator();
            while (it2.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it2);
                sbA0k.append(strA0h);
                sbA0k.append(": ");
                sbA0k.append(AnonymousClass001.A0c(strA0h, mapCih));
                sbA0k.append("\n");
            }
        }
        synchronized (obj) {
            super.A00 = sbA0k.toString();
        }
        return null;
    }

    @Override // p000X.OXY
    public ImmutableMap Ane() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x001e  */
    @Override // p000X.InterfaceC876346d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws IOException {
        boolean z;
        Object obj = this.A03;
        synchronized (obj) {
            String str = super.A00;
            if (str == null || str.length() == 0) {
                EvictingQueue evictingQueueA00 = C4N0.A00(this);
                if (evictingQueueA00 != null) {
                    if (evictingQueueA00.isEmpty()) {
                        A02();
                        z = false;
                    } else {
                        z = true;
                    }
                }
            }
        }
        if (!z) {
            return new LVO("No RTC log data available");
        }
        PrintWriter printWriter = new PrintWriter(new OutputStreamWriter(new FileOutputStream(file)));
        try {
            synchronized (obj) {
                try {
                    String str2 = super.A00;
                    if (str2 != null && str2.length() != 0) {
                        printWriter.println(str2);
                        printWriter.println("------------------------");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            A02();
            synchronized (obj) {
                try {
                    EvictingQueue evictingQueueA002 = C4N0.A00(this);
                    if (evictingQueueA002 != null) {
                        Iterator it = evictingQueueA002.iterator();
                        while (it.hasNext()) {
                            printWriter.println(AnonymousClass001.A0h(it));
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            printWriter.close();
            return LVP.A00;
        } catch (Throwable th3) {
            printWriter.close();
            throw th3;
        }
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "rtc_app_log.txt";
    }

    @Override // p000X.OXY
    public String getName() {
        return "RtcAppBugReportLogger";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        return !C18N.A1X(AbstractC76803hP.A0B(C18Q.A09()), 36310581235024522L);
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "RtcAppBugReportLogger";
    }

    @Override // p000X.InterfaceC876346d
    public boolean isMemoryIntensive() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public boolean isUserIdentifiable() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public void prepareDataForWriting(FbUserSession fbUserSession) {
    }
}
