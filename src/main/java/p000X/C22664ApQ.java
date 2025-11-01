package p000X;

import com.facebook.messaging.montage.model.MontageUser;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.ApQ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22664ApQ implements HQ6 {
    public final /* synthetic */ C2JG A00;
    public final /* synthetic */ String A01;

    public C22664ApQ(C2JG c2jg, String str) {
        this.A00 = c2jg;
        this.A01 = str;
    }

    @Override // p000X.HQ6
    public void CNr() {
    }

    @Override // p000X.HQ6
    public void CNs(List list) {
    }

    @Override // p000X.HQ6
    public void CNt(List list) {
        if (list.isEmpty()) {
            return;
        }
        String str = this.A01;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list) {
            if (!C24750yX.areEqual(((MontageUser) obj).A01.f3830id, str)) {
                arrayListA0t.add(obj);
            }
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(((MontageUser) it.next()).A01);
        }
        this.A00.A03(arrayListA1R);
    }
}
