package p000X;

import android.os.Parcelable;
import com.facebook.messaging.tray.model.metadata.notes.TrayListItemNotesMetadata;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.1gf */
/* loaded from: classes2.dex */
public final class C35811gf {
    public static final C35821gg A00() {
        C08540Fu c08540FuA0E = C05A.A0E();
        C24750yX.A0G(c08540FuA0E, 1);
        C35821gg c35821gg = new C35821gg();
        c35821gg.A01 = c08540FuA0E;
        return c35821gg;
    }

    public static final C35821gg A01(HeterogeneousMap heterogeneousMap) {
        C24750yX.A0G(heterogeneousMap, 0);
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        Map map = heterogeneousMap.A00;
        C24750yX.A0G(map, 1);
        C35821gg c35821gg = new C35821gg();
        c35821gg.A01 = map;
        return c35821gg;
    }

    public static final HeterogeneousMap A02() {
        return HeterogeneousMap.A02;
    }

    public static void A03(AbstractCollection abstractCollection, Iterator it) {
        NoteWithUserInfo noteWithUserInfo = (NoteWithUserInfo) it.next();
        C56452fc c56452fc = new C56452fc();
        c56452fc.A00(noteWithUserInfo.A01);
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        C35821gg c35821ggA00 = A00();
        c35821ggA00.A01(TrayListItemNotesMetadata.A01, new TrayListItemNotesMetadata(noteWithUserInfo.A00));
        c56452fc.A01(c35821ggA00.A00());
        abstractCollection.add(new C56462fd(c56452fc));
    }

    public final HeterogeneousMap A04(C03R c03r) {
        C35821gg c35821ggA00 = A00();
        c35821ggA00.A01((AnonymousClass289) c03r.first, c03r.second);
        return c35821ggA00.A00();
    }
}
