package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.NoteLoadEnd;
import com.facebook.messaging.tray.plugins.loader.notes.TrayNotesLoaderImpl;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.presence.note.loader.C0205x99b32dc9;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.1hO */
/* loaded from: classes2.dex */
public final class C36221hO {
    public HOJ A00;
    public ListenableFuture A01;
    public final Context A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;

    public C36221hO(Context context) {
        C24750yX.A0G(context, 1);
        this.A02 = context;
        this.A06 = C273318u.A00(68418);
        this.A04 = C273518x.A00(131160);
        this.A03 = C273518x.A00(16422);
        this.A05 = C273518x.A00(67028);
    }

    public static final void A00(FbUserSession fbUserSession, C3HV c3hv, C36221hO c36221hO) {
        RunnableC476127p runnableC476127p = new Runnable() { // from class: X.27p
            public static final String __redex_internal_original_name = "NotesLoader$fetchNotes$runnable$1";
            public final /* synthetic */ C3HV A01;
            public final /* synthetic */ C36221hO A02;

            public RunnableC476127p(C3HV c3hv2, C36221hO c36221hO2) {
                c36221hO = c36221hO2;
                c3hv = c3hv2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                FbUserSession fbUserSession2 = fbUserSession;
                AbstractC42681u7.A02(null, new C0205x99b32dc9(CoroutineExceptionHandler.Key, fbUserSession2), new C61732r2(fbUserSession2, c36221hO, c3hv, null, 1), AbstractC43061un.A01(AbstractC43031uk.A02(C0RG.A00)), 2);
            }
        };
        c36221hO2.A06.A00.get();
        if (!((MobileConfigUnsafeContext) C1CO.A03()).AcD(C1DO.A0A, 72340576551114251L)) {
            runnableC476127p.run();
            return;
        }
        C1I7 c1i7A0M = C18P.A0M();
        C1IT c1it = (C1IT) C273418w.A0D(c36221hO2.A05);
        c1i7A0M.A01 = runnableC476127p;
        c36221hO2.A01 = c1it.A03(C1I7.A00(c1i7A0M, "NotesFetch"), "None");
    }

    public static final void A01(FbUserSession fbUserSession, C3HV c3hv, C36221hO c36221hO, List list) {
        ((AnonymousClass214) AbstractC29061Hl.A06(fbUserSession, 66117)).A02("NotesLoader", AbstractC10760Rg.A0V("notes fetched for inbox tray. Length: ", list.size()), new Object[0]);
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            NoteWithUserInfo noteWithUserInfo = (NoteWithUserInfo) it.next();
            Note note = noteWithUserInfo.A00;
            if (note.A03((InterfaceC17960lN) c36221hO.A04.A00.get())) {
                map.put(Long.valueOf(note.A06), noteWithUserInfo);
            }
        }
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) map);
        C24750yX.A0C(immutableMapCopyOf);
        TrayNotesLoaderImpl trayNotesLoaderImpl = c3hv.A01;
        if (((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) trayNotesLoaderImpl.A03.A00.get())).Ac4(72340009613922154L) && C24750yX.areEqual(trayNotesLoaderImpl.A01, immutableMapCopyOf)) {
            return;
        }
        ((C56682gM) C273418w.A0D(trayNotesLoaderImpl.A06)).A05(trayNotesLoaderImpl.A01, immutableMapCopyOf);
        trayNotesLoaderImpl.A01 = immutableMapCopyOf;
        C31941Xh c31941Xh = (C31941Xh) C273418w.A0D(trayNotesLoaderImpl.A05);
        synchronized (c31941Xh) {
            C31941Xh.A01(c31941Xh, "rich_status_load_end", "load_status_end");
        }
        C1ON.A00().Cjl(new NoteLoadEnd());
        C35881gm c35881gm = c3hv.A00;
        Collection collectionValues = immutableMapCopyOf.values();
        C24750yX.A0C(collectionValues);
        List listA0m = AbstractC12100Xa.A0m(collectionValues);
        ArrayList arrayListA1R = AnonymousClass177.A1R(listA0m);
        Iterator it2 = listA0m.iterator();
        while (it2.hasNext()) {
            C35811gf.A03(arrayListA1R, it2);
        }
        c35881gm.A00(arrayListA1R, "NOTES");
    }
}
