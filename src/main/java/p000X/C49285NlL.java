package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.tigon.tigonhuc.HucClient;
import java.io.File;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: X.NlL */
/* loaded from: classes9.dex */
public final class C49285NlL implements InterfaceC162087iA {
    public final C273418w A01 = AbstractC93734aB.A0X();
    public final Context A00 = C18N.A0D();

    private final void A00(String str, String str2) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A01), "fb_path_monitor_event");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("monitor_event", str);
            c62112rgA0A.A7f("path", str2);
            c62112rgA0A.Beo();
        }
    }

    @Override // p000X.InterfaceC162087iA
    public boolean CtB(C51K c51k) throws IOException {
        File[] fileArrListFiles;
        C24750yX.A0G(c51k, 0);
        if (!c51k.A01()) {
            return false;
        }
        FbUserSession fbUserSessionA00 = c51k.A00();
        C24750yX.A0C(fbUserSessionA00);
        File fileA0G = AnonymousClass001.A0G(this.A00.getApplicationInfo().dataDir);
        C48169MvB c48169MvB = (C48169MvB) C1C7.A05(fbUserSessionA00, 131726);
        C28061Ce c28061Ce = C48169MvB.A06;
        HashSet hashSetA0y = C18N.A0y((Collection) c48169MvB.A04.getValue());
        boolean zExists = fileA0G.exists();
        HashSet hashSetA0x = AnonymousClass001.A0x();
        if (zExists) {
            ArrayDeque arrayDeque = new ArrayDeque();
            arrayDeque.push(fileA0G);
            while (!arrayDeque.isEmpty()) {
                try {
                    File file = (File) arrayDeque.pop();
                    C24750yX.A0F(file);
                    File fileA0F = file;
                    C24750yX.A0G(file, 0);
                    if (file.getParent() != null) {
                        File parentFile = file.getParentFile();
                        if (parentFile == null) {
                            throw AnonymousClass001.A0O();
                        }
                        fileA0F = AnonymousClass001.A0F(parentFile.getCanonicalFile(), file.getName());
                    }
                    if (!(!C24750yX.areEqual(fileA0F.getCanonicalFile(), fileA0F.getAbsoluteFile()))) {
                        String canonicalPath = file.getCanonicalPath();
                        C48169MvB c48169MvB2 = (C48169MvB) C1C7.A05(fbUserSessionA00, 131726);
                        C24750yX.A0F(canonicalPath);
                        C24750yX.A0G(canonicalPath, 0);
                        File fileA0G2 = AnonymousClass001.A0G(canonicalPath);
                        int iHashCode = AbstractC10760Rg.A0Z(AbstractC44813L6s.A0d(c48169MvB2.A01), canonicalPath).hashCode() % HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
                        if (iHashCode < 0) {
                            iHashCode += HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
                        }
                        if (iHashCode < C18N.A0B(AbstractC93744aC.A0L(c48169MvB2.A03), 36592584491140103L)) {
                            try {
                                Iterator it = AbstractC44813L6s.A0n(c48169MvB2.A05).iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        String strA0h = AnonymousClass001.A0h(it);
                                        Context context = c48169MvB2.A00;
                                        C24750yX.A0G(context, 0);
                                        if (C24750yX.A0W(strA0h, 1, C24750yX.A04(AbstractC93734aB.A18(canonicalPath, AnonymousClass001.A0G(context.getApplicationInfo().dataDir).getCanonicalPath().length())))) {
                                            break;
                                        }
                                    } else if (fileA0G2.exists() && fileA0G2.isDirectory() && (fileArrListFiles = fileA0G2.listFiles()) != null) {
                                        C09U c09u = new C09U(fileArrListFiles);
                                        while (true) {
                                            if (!c09u.hasNext()) {
                                                break;
                                            }
                                            if (((File) c09u.next()).isFile()) {
                                                hashSetA0x.add(canonicalPath);
                                                break;
                                            }
                                        }
                                    }
                                }
                            } catch (IOException e) {
                                C18960nH.A0H("FBMonitoringPathProvider", "isBlackListed errors", e);
                            }
                        }
                        File[] fileArrListFiles2 = file.listFiles();
                        if (fileArrListFiles2 != null) {
                            C09U c09u2 = new C09U(fileArrListFiles2);
                            while (c09u2.hasNext()) {
                                arrayDeque.push(c09u2.next());
                            }
                        }
                    }
                } catch (IOException e2) {
                    C18960nH.A0H("UpdateMonitoringPathsConditionalWorker", "Exception happens when trying to traverse file tree", e2);
                }
            }
        }
        C27N c27nA03 = C27C.A03(hashSetA0y, hashSetA0x);
        C27N c27nA032 = C27C.A03(hashSetA0x, hashSetA0y);
        Iterator<E> it2 = c27nA03.iterator();
        while (it2.hasNext()) {
            String strA0h2 = AnonymousClass001.A0h(it2);
            C48169MvB c48169MvB3 = (C48169MvB) C1C7.A05(fbUserSessionA00, 131726);
            C24750yX.A0G(strA0h2, 0);
            if (AbstractC44813L6s.A0n(c48169MvB3.A04).contains(strA0h2)) {
                AbstractC44813L6s.A0n(c48169MvB3.A04).remove(strA0h2);
                C48c c48cA0A = C273418w.A0A(c48169MvB3.A02);
                c48cA0A.Co4(C48169MvB.A06.A06(strA0h2));
                c48cA0A.commit();
            }
            A00("stop_monitoring", strA0h2);
        }
        Iterator<E> it3 = c27nA032.iterator();
        while (it3.hasNext()) {
            String strA0h3 = AnonymousClass001.A0h(it3);
            C48169MvB c48169MvB4 = (C48169MvB) C1C7.A05(fbUserSessionA00, 131726);
            C24750yX.A0G(strA0h3, 0);
            if (!AbstractC44813L6s.A0n(c48169MvB4.A04).contains(strA0h3)) {
                AbstractC44813L6s.A0n(c48169MvB4.A04).add(strA0h3);
                long jCurrentTimeMillis = System.currentTimeMillis();
                C48c c48cA0A2 = C273418w.A0A(c48169MvB4.A02);
                c48cA0A2.CkB(C48169MvB.A06.A06(strA0h3), jCurrentTimeMillis);
                c48cA0A2.commit();
            }
            A00("start_monitoring", strA0h3);
        }
        return true;
    }
}
