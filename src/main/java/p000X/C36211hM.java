package p000X;

import android.os.Parcelable;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.tray.model.metadata.ranklogging.TrayListItemRankLoggingMetadata;
import com.facebook.messaging.tray.plugins.loader.presence.TrayPresenceLoaderImpl;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.1hM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C36211hM {
    public final /* synthetic */ C36141hF A00;
    public final /* synthetic */ C36201hL A01;

    public C36211hM(C36141hF c36141hF, C36201hL c36201hL) {
        this.A00 = c36141hF;
        this.A01 = c36201hL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A00() {
        User user;
        C36141hF c36141hF = this.A00;
        C36161hH c36161hH = c36141hF.A05;
        C77123i4 c77123i4 = C77123i4.A01;
        ((C46M) c36161hH.A0F.get()).BZJ();
        C77123i4 c77123i42 = new C77123i4(c36161hH.A01);
        C31941Xh c31941Xh = (C31941Xh) c36141hF.A02.get();
        C36171hI c36171hI = c77123i42.A00;
        ImmutableList immutableList = c36171hI.A00;
        int size = immutableList.size();
        synchronized (c31941Xh) {
            C31941Xh.A02(c31941Xh, "prepare_view_model_start", new String[0], -1);
            if (!c31941Xh.A06 && ((C21G) c31941Xh.A0B.A00.get()).A02() && size != 0) {
                c31941Xh.A06 = true;
                C31941Xh.A01(c31941Xh, "msys_prepare_view_model_start", "msys_prepare_view_model_start");
            }
        }
        ((AnonymousClass214) c36141hF.A01.get()).A02("InboxActiveNowOnlyLoader", "InboxActiveNowController.Listener.onResultChanged(%d)", Integer.valueOf(immutableList.size()));
        C36201hL c36201hL = this.A01;
        TrayPresenceLoaderImpl trayPresenceLoaderImpl = c36201hL.A01;
        ((C56442fb) trayPresenceLoaderImpl.A03.A00.get()).A01 = true;
        if (((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) trayPresenceLoaderImpl.A01.A00.get())).Ac4(72340009613987691L) && C24750yX.areEqual(trayPresenceLoaderImpl.A00, c36171hI)) {
            return;
        }
        C56682gM c56682gM = (C56682gM) trayPresenceLoaderImpl.A02.A00.get();
        ImmutableList immutableList2 = trayPresenceLoaderImpl.A00.A00;
        C24750yX.A0B(immutableList2);
        synchronized (c56682gM) {
            ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(immutableList, 10));
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                arrayList.add(((User) ((C61622qr) it.next()).A01).A17);
            }
            Set setA0x = AbstractC12100Xa.A0x(arrayList);
            ArrayList arrayList2 = new ArrayList();
            Iterator<E> it2 = immutableList2.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (!setA0x.contains(((User) ((C61622qr) next).A01).A17)) {
                    arrayList2.add(next);
                }
            }
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayList2);
            C24750yX.A0C(immutableListCopyOf);
            ((InterfaceC17960lN) c56682gM.A0D.A00.get()).now();
            C4GG it3 = immutableListCopyOf.iterator();
            C24750yX.A0C(it3);
            while (it3.hasNext()) {
                C61622qr c61622qr = (C61622qr) it3.next();
                C56692gN c56692gNA04 = c56682gM.A04(String.valueOf((c61622qr == null || (user = (User) c61622qr.A01) == null) ? null : user.A17));
                if (c56692gNA04 != null) {
                    if (false != c56692gNA04.A0U) {
                        c56692gNA04.A0X = true;
                    }
                    c56692gNA04.A0U = false;
                    if (-1 != c56692gNA04.A0F) {
                        c56692gNA04.A0X = true;
                    }
                    c56692gNA04.A0F = -1L;
                    c56692gNA04.A0X = true;
                    c56692gNA04.A0V = true;
                    C56692gN.A00(c56692gNA04);
                }
            }
            C4GG it4 = immutableList.iterator();
            C24750yX.A0C(it4);
            while (it4.hasNext()) {
                C56682gM.A02((C61622qr) it4.next(), null, c56682gM, null, null, null, null);
            }
        }
        trayPresenceLoaderImpl.A00 = c36171hI;
        C35881gm c35881gm = c36201hL.A00;
        ImmutableList immutableList3 = c36171hI.A01;
        ArrayList arrayList3 = new ArrayList(AnonymousClass177.A1Q(immutableList, 10));
        Iterator<E> it5 = immutableList.iterator();
        int i = 0;
        while (it5.hasNext()) {
            Object next2 = it5.next();
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            C56452fc c56452fc = new C56452fc();
            c56452fc.A00((User) ((C61622qr) next2).A01);
            Parcelable.Creator creator = HeterogeneousMap.CREATOR;
            C35821gg c35821ggA00 = C35811gf.A00();
            AnonymousClass289 anonymousClass289 = TrayListItemRankLoggingMetadata.A01;
            E e = immutableList3.get(i);
            C24750yX.A0C(e);
            c35821ggA00.A01(anonymousClass289, new TrayListItemRankLoggingMetadata((RankingLoggingItem) e));
            c56452fc.A01(c35821ggA00.A00());
            arrayList3.add(new C56462fd(c56452fc));
            i = i2;
        }
        c35881gm.A00(arrayList3, "ACTIVENOW");
    }
}
