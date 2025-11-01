package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import org.apache.http.client.HttpResponseException;

/* renamed from: X.N0r, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48374N0r {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public InterfaceC76673fl A05;
    public Set A06;
    public ExecutorService A07;

    public static void A00(InterfaceC50549OYa interfaceC50549OYa, C48374N0r c48374N0r, FbUserSession fbUserSession, ConcurrentLinkedQueue concurrentLinkedQueue) {
        C0M4 c0m4 = c48374N0r.A03;
        C48390N2d c48390N2d = (C48390N2d) c0m4.get();
        String strAvF = interfaceC50549OYa.AvF();
        c48390N2d.A00(AbstractC10760Rg.A0Z("start_load:", strAvF));
        interfaceC50549OYa.A83(fbUserSession);
        if (!interfaceC50549OYa.BcK()) {
            C18N.A0V(c48374N0r.A04).markerTag(2293776, strAvF);
            C4ZB c4zbAbK = interfaceC50549OYa.AbK();
            if (c4zbAbK != null) {
                concurrentLinkedQueue.add(c4zbAbK);
            }
        }
        ((C48390N2d) c0m4.get()).A00(AbstractC10760Rg.A0Z("done_load:", strAvF));
    }

    public void A01(FbUserSession fbUserSession, CallerContext callerContext, String str, Collection collection) throws ExecutionException, InterruptedException {
        C0NH c0nhA0I;
        String str2;
        Set<InterfaceC50549OYa> set = this.A06;
        if (set.isEmpty()) {
            return;
        }
        C0M4 c0m4 = this.A04;
        C18N.A0V(c0m4).markerStart(2293776);
        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        if (collection != null) {
            concurrentLinkedQueue.addAll(collection);
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (InterfaceC50549OYa interfaceC50549OYa : set) {
            if (interfaceC50549OYa.D8F()) {
                arrayListA0t.add(this.A07.submit(new OFH(interfaceC50549OYa, this, fbUserSession, callerContext, concurrentLinkedQueue)));
            }
        }
        for (InterfaceC50549OYa interfaceC50549OYa2 : set) {
            if (!interfaceC50549OYa2.D8F()) {
                A00(interfaceC50549OYa2, this, fbUserSession, concurrentLinkedQueue);
            }
        }
        C18N.A0V(c0m4).markerEnd(2293776, (short) 2);
        C0M4 c0m42 = this.A03;
        ((C48390N2d) c0m42.get()).A00("fetch_persistent_components_start");
        if (!concurrentLinkedQueue.isEmpty()) {
            C0M4 c0m43 = this.A04;
            C18N.A0V(c0m43).markerStart(2293777);
            C863740i c863740iA0T = AbstractC44812L6r.A0T();
            c863740iA0T.A01 = RequestPriority.INTERACTIVE;
            try {
                ((C43M) this.A00.get()).A00(callerContext, c863740iA0T, concurrentLinkedQueue, str);
                C18N.A0V(c0m43).markerEnd(2293777, (short) 2);
            } catch (Exception e) {
                Exception exc = e;
                Exception cause = e;
                while ((cause instanceof IOException) && !(cause instanceof HttpResponseException)) {
                    cause = cause.getCause();
                }
                if (cause != null) {
                    exc = cause;
                }
                String message = exc.getMessage();
                Preconditions.checkNotNull(message);
                String[] strArrSplit = message.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                int length = strArrSplit.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    String str3 = strArrSplit[i];
                    if (str3.contains("error_subcode") && str3.split(":").length >= 2) {
                        str3.split(":");
                        break;
                    }
                    i++;
                }
                C65652yB c65652yB = (C65652yB) this.A02.get();
                e.getCause();
                c65652yB.A00();
                C18N.A0I(this.A01).softReport("PersistentComponentManager", "BatchComponentRunner fetchPersistentComponents failure", e);
                C18N.A0V(c0m43).markerAnnotate(2293777, "error", e.getMessage());
                C18N.A0V(c0m43).markerEnd(2293777, (short) 87);
            }
        }
        ((C48390N2d) c0m42.get()).A00("fetch_persistent_components_done");
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            try {
                ((Future) it.next()).get();
            } catch (InterruptedException e2) {
                e = e2;
                AnonymousClass001.A16();
                c0nhA0I = C18N.A0I(this.A01);
                str2 = "Parallel ComponentRunner interrupt failure";
                c0nhA0I.softReport("PersistentComponentManager", str2, e);
            } catch (ExecutionException e3) {
                e = e3;
                c0nhA0I = C18N.A0I(this.A01);
                str2 = "Parallel ComponentRunner execution failure";
                c0nhA0I.softReport("PersistentComponentManager", str2, e);
            }
        }
    }
}
