package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.p116ui.media.externalmedia.ExternalMediaGraphQLResult;
import com.facebook.stickers.model.Sticker;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes8.dex */
public final class K5X implements InterfaceC44507Kxp {
    public int A00;
    public int A01;
    public FbUserSession A02;
    public J8U A03;
    public Object A04;
    public String A05;
    public List A06;
    public List A07;
    public Executor A08;
    public Executor A09;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Iterable, java.util.List] */
    public static final void A00(K5X k5x) {
        synchronized (k5x.A04) {
            if (k5x.A07 != null) {
                if (k5x.A06 != null) {
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    ?? A0t = AnonymousClass001.A0t();
                    synchronized (k5x.A04) {
                        List<Sticker> list = k5x.A07;
                        List<Sticker> list2 = k5x.A06;
                        if (list == null || list2 == null) {
                            A0t = C17700kr.A00;
                        } else {
                            HashSet hashSetA0x2 = AnonymousClass001.A0x();
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                hashSetA0x2.add(((Sticker) it.next()).A0D);
                            }
                            for (Sticker sticker : list) {
                                if (A0t.size() < k5x.A00) {
                                    String str = sticker.A0D;
                                    if (hashSetA0x2.contains(str)) {
                                        hashSetA0x.add(str);
                                        A0t.add(sticker);
                                    }
                                }
                            }
                            for (Sticker sticker2 : list2) {
                                if (A0t.size() < k5x.A00 && !hashSetA0x.contains(sticker2.A0D)) {
                                    A0t.add(sticker2);
                                }
                            }
                        }
                    }
                    ArrayList arrayListA1R = AnonymousClass177.A1R(A0t);
                    for (Sticker sticker3 : A0t) {
                        C5VS c5vs = new C5VS();
                        c5vs.A0h = sticker3.A0E;
                        Uri uri = sticker3.A08;
                        c5vs.A0D = uri;
                        c5vs.A03(uri);
                        c5vs.A0x = EnumC118355hZ.A08.value;
                        c5vs.A02();
                        int i = k5x.A01;
                        c5vs.A04 = i;
                        c5vs.A00 = i;
                        arrayListA1R.add(new ExternalMediaGraphQLResult(sticker3, null, EnumC39774Iuh.A04, ImmutableList.m411of((Object) AbstractC93734aB.A0p(c5vs)), k5x.A05, sticker3.A0D));
                    }
                    k5x.A09.execute(new KVG(k5x.A03, C18N.A0d(arrayListA1R)));
                }
            }
        }
    }

    @Override // p000X.InterfaceC44507Kxp
    public void BeW() {
    }

    @Override // p000X.InterfaceC44507Kxp
    public void C1Z() {
        this.A09.execute(new KTC(this));
    }

    @Override // p000X.InterfaceC44507Kxp
    public void CWi(TriState triState, List list) {
        C24750yX.A0G(list, 1);
        List listA0p = AbstractC12100Xa.A0p(list, this.A00);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : listA0p) {
            if (((C22641Ap3) obj).A00 <= 1) {
                arrayListA0t.add(obj);
            }
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(((C22641Ap3) it.next()).A06);
        }
        synchronized (this.A04) {
            this.A06 = arrayListA1R;
        }
        A00(this);
    }
}
