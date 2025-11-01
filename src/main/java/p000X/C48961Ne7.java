package p000X;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.Ne7, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48961Ne7 implements InterfaceC44628Kzm {
    public final /* synthetic */ C36624HaZ A00;
    public final /* synthetic */ HTZ A01;
    public final /* synthetic */ HTZ A02;
    public final /* synthetic */ Integer A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ C03G A05;

    public C48961Ne7(C36624HaZ c36624HaZ, HTZ htz, HTZ htz2, Integer num, String str, C03G c03g) {
        this.A02 = htz;
        this.A00 = c36624HaZ;
        this.A01 = htz2;
        this.A04 = str;
        this.A05 = c03g;
        this.A03 = num;
    }

    @Override // p000X.InterfaceC44628Kzm
    public final void ASV(Context context, C118825ig c118825ig, Integer num) {
        InterfaceC875145m interfaceC875145mA02;
        C24750yX.A0G(context, 0);
        AbstractC36523HXa abstractC36523HXa = c118825ig != null ? (AbstractC36523HXa) c118825ig.A02 : null;
        HTZ htz = this.A02;
        C36624HaZ c36624HaZ = this.A00;
        C48198Mvn c48198MvnA00 = AbstractC47011Mae.A00(c36624HaZ, htz);
        c48198MvnA00.A07 = AbstractC44978LFp.A04(c36624HaZ, this.A01);
        if ((abstractC36523HXa instanceof LD7) && (interfaceC875145mA02 = ((LD7) abstractC36523HXa).A02()) != null) {
            c48198MvnA00.A02 = interfaceC875145mA02;
        }
        String str = this.A04;
        Map map = (Map) this.A05.element;
        C08540Fu c08540FuA0E = C05A.A0E();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        HashMap mapA0w = AnonymousClass001.A0w();
        int iA00 = LFN.A00(htz);
        mapA0w.putAll(LFN.A06(c36624HaZ, htz));
        L7Y.A00(context, new C49946O5f(c48198MvnA00), htz, null, this.A03, str, null, arrayListA0t, mapA0w, c08540FuA0E, map, iA00, 32, false);
    }
}
