package p000X;

import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.storagemanagement.mediamanager.model.MediaItem;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class D9E {
    public int A00;
    public MutableLiveData A01;
    public MutableLiveData A02;
    public MutableLiveData A03;
    public MutableLiveData A04;
    public MutableLiveData A05;
    public FbUserSession A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public Long A0C;
    public Long A0D;
    public String A0E;
    public List A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;

    public static C27606CyT A00(D9E d9e) {
        return (C27606CyT) d9e.A09.A00.get();
    }

    public static final void A01(Context context, D9E d9e, List list) {
        C27606CyT c27606CyTA00 = A00(d9e);
        FbUserSession fbUserSession = d9e.A06;
        int size = list.size();
        Iterator it = list.iterator();
        long j = 0;
        while (it.hasNext()) {
            j += ((MediaItem) it.next()).A05;
        }
        C24750yX.A0G(fbUserSession, 0);
        int i = c27606CyTA00.A01 + size;
        c27606CyTA00.A01 = i;
        c27606CyTA00.A03 += j;
        Long l = c27606CyTA00.A04;
        if (l != null) {
            AbstractC93744aC.A0O(c27606CyTA00.A05).flowAnnotate(l.longValue(), "NUM_ATTACHMENTS_SAVED", i);
        }
        long j2 = c27606CyTA00.A03;
        Long l2 = c27606CyTA00.A04;
        if (l2 != null) {
            AbstractC93744aC.A0O(c27606CyTA00.A05).flowAnnotate(l2.longValue(), "TOTAL_DOWNLOADED_BYTES", j2);
        }
        E1Z e1z = E1Z.A00;
        ArrayList<MediaItem> arrayListA0v = AbstractC22355AkG.A0v(e1z, 3);
        ArrayList<MediaItem> arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list) {
            MediaItem mediaItem = (MediaItem) obj;
            C24750yX.A0G(mediaItem, 0);
            if (C24750yX.areEqual(mediaItem.A0F, "video/mp4")) {
                arrayListA0v.add(obj);
            } else {
                arrayListA0t.add(obj);
            }
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
        for (MediaItem mediaItem2 : arrayListA0t) {
            String str = mediaItem2.A0E;
            C24750yX.A0C(str);
            arrayListA1R.add(new C23927BRe(str, mediaItem2.A0F, mediaItem2.A0D));
        }
        C41996JtR c41996JtR = (C41996JtR) AbstractC272018e.A05(115537);
        for (MediaItem mediaItem3 : arrayListA0v) {
            String str2 = mediaItem3.A0E;
            C24750yX.A0C(str2);
            c41996JtR.A04(context, Uri.parse(str2), null, mediaItem3.A0D, e1z, false);
        }
        ((C41996JtR) AbstractC272018e.A05(115537)).A07(context, null, arrayListA1R, e1z, false);
    }

    public static final void A02(D9E d9e, Function0 function0, Function0 function02) {
        MutableLiveData mutableLiveData = d9e.A04;
        List list = (List) mutableLiveData.getValue();
        if (list == null) {
            list = C17700kr.A00;
        }
        ArrayList arrayListA1S = AnonymousClass177.A1S(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA1S.add(((MediaItem) it.next()).A0E);
        }
        List list2 = (List) mutableLiveData.getValue();
        if (list2 == null) {
            list2 = C17700kr.A00;
        }
        ArrayList arrayListA1S2 = AnonymousClass177.A1S(list2);
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            C18N.A1R(arrayListA1S2, ((MediaItem) it2.next()).A06);
        }
        C27853DAg c27853DAg = (C27853DAg) C273418w.A0D(d9e.A08);
        SettableFuture settableFutureA0f = C18N.A0f();
        ArrayList arrayListA1S3 = AnonymousClass177.A1S(arrayListA1S);
        Iterator it3 = arrayListA1S.iterator();
        while (it3.hasNext()) {
            String path = Uri.parse(AnonymousClass001.A0h(it3)).getPath();
            if (path == null) {
                throw AnonymousClass001.A0O();
            }
            arrayListA1S3.add(path);
        }
        C22570Anp c22570Anp = new C22570Anp(45, arrayListA1S3, c27853DAg, settableFutureA0f);
        MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c27853DAg.A01);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(mailboxFeatureA0Z);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0I);
        C18P.A19(mailboxFutureImplA04, interfaceExecutorC879147rA0I, new C56253Rz5(1, mailboxFeatureA0Z, mailboxFutureImplA04, arrayListA1S2));
        mailboxFutureImplA04.addResultCallback(c22570Anp);
        C273418w.A0J(d9e.A0A, new C28520DcA(10, function02, d9e, function0), settableFutureA0f);
    }

    public final int A03() {
        C273418w.A0G(this.A0B);
        if (!C18N.A1X(C1CO.A0A(this.A06), 36323852683662089L)) {
            return 100;
        }
        int iA08 = C18N.A08(C273418w.A09(this.A0B), 36605327660424794L);
        if (iA08 == 0) {
            return Integer.MAX_VALUE;
        }
        return iA08;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A04(Function0 function0) {
        SettableFuture settableFutureA00;
        this.A00 = 0;
        this.A0G = false;
        AbstractC22357AkI.A0G(this.A07).A00(this.A05, CKC.A05);
        AbstractC22357AkI.A0G(this.A07).A00(this.A04, AnonymousClass001.A0t());
        InterfaceC17960lN interfaceC17960lNA0P = C18P.A0P();
        Long l = this.A0D;
        if (l == null || l.longValue() < 0) {
            EnumC25947CKt enumC25947CKt = (EnumC25947CKt) this.A01.getValue();
            if (enumC25947CKt == null) {
                settableFutureA00 = C27853DAg.A00((C27853DAg) C273418w.A0D(this.A08), this.A0C, 0, A03());
            } else {
                int iOrdinal = enumC25947CKt.ordinal();
                if (iOrdinal == 1) {
                    settableFutureA00 = C27853DAg.A03((C27853DAg) C273418w.A0D(this.A08), this.A0C, 0, A03(), interfaceC17960lNA0P.now(), false);
                } else if (iOrdinal == 2) {
                    settableFutureA00 = C27853DAg.A03((C27853DAg) C273418w.A0D(this.A08), this.A0C, 0, A03(), interfaceC17960lNA0P.now(), true);
                }
            }
        } else {
            EnumC25947CKt enumC25947CKt2 = (EnumC25947CKt) this.A01.getValue();
            if (enumC25947CKt2 == null) {
                settableFutureA00 = C27853DAg.A01((C27853DAg) C273418w.A0D(this.A08), this.A0C, 0, A03(), l.longValue());
            } else {
                int iOrdinal2 = enumC25947CKt2.ordinal();
                if (iOrdinal2 == 1) {
                    settableFutureA00 = C27853DAg.A02((C27853DAg) C273418w.A0D(this.A08), this.A0C, 0, A03(), l.longValue(), interfaceC17960lNA0P.now(), false);
                } else if (iOrdinal2 == 2) {
                    settableFutureA00 = C27853DAg.A02((C27853DAg) C273418w.A0D(this.A08), this.A0C, 0, A03(), l.longValue(), interfaceC17960lNA0P.now(), true);
                }
            }
        }
        C273418w.A0J(this.A0A, new C28533DcN(function0, this, 25), settableFutureA00);
    }

    public final boolean A05() {
        List list;
        List list2 = (List) this.A04.getValue();
        Integer numValueOf = list2 != null ? Integer.valueOf(list2.size()) : null;
        MutableLiveData mutableLiveData = this.A03;
        List list3 = (List) mutableLiveData.getValue();
        return C24750yX.areEqual(numValueOf, list3 != null ? Integer.valueOf(list3.size()) : null) && (list = (List) mutableLiveData.getValue()) != null && list.size() > 0;
    }
}
