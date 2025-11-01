package p000X;

import com.facebook.messaging.sharedalbum.viewstate.SharedAlbumViewState;
import com.facebook.messaging.sharedalbum.viewstate.SharedAlbumsViewState;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class E1T extends C0RQ implements Function1 {
    public static final E1T A00 = new E1T();

    public E1T() {
        super(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        ?? A1R;
        BTS bts = (BTS) obj;
        C24750yX.A0G(bts, 0);
        Integer num = (Integer) bts.A01;
        AbstractCollection abstractCollection = (AbstractCollection) bts.A00;
        if (abstractCollection != null) {
            A1R = AnonymousClass177.A1R(abstractCollection);
            Iterator it = abstractCollection.iterator();
            while (it.hasNext()) {
                C23886BPn c23886BPn = (C23886BPn) it.next();
                String str = c23886BPn.A05;
                long j = c23886BPn.A01;
                long j2 = c23886BPn.A04;
                long j3 = c23886BPn.A02;
                long j4 = c23886BPn.A03;
                List list = c23886BPn.A06;
                int i = c23886BPn.A00;
                C18O.A1O(str, 1, list);
                SharedAlbumViewState sharedAlbumViewState = new SharedAlbumViewState();
                sharedAlbumViewState.A05 = str;
                sharedAlbumViewState.A02 = j;
                sharedAlbumViewState.A04 = j2;
                sharedAlbumViewState.A01 = j3;
                sharedAlbumViewState.A03 = j4;
                sharedAlbumViewState.A06 = list;
                sharedAlbumViewState.A00 = i;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                A1R.add(sharedAlbumViewState);
            }
        } else {
            A1R = C17700kr.A00;
        }
        C18P.A1I(num, A1R);
        SharedAlbumsViewState sharedAlbumsViewState = new SharedAlbumsViewState();
        sharedAlbumsViewState.A00 = num;
        sharedAlbumsViewState.A01 = A1R;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return sharedAlbumsViewState;
    }
}
