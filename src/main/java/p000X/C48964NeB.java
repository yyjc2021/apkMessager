package p000X;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.NeB, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48964NeB implements InterfaceC44628Kzm {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C48198Mvn A01;
    public final /* synthetic */ C36624HaZ A02;
    public final /* synthetic */ HTZ A03;
    public final /* synthetic */ InterfaceC50496OVj A04;
    public final /* synthetic */ Integer A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ Map A07;
    public final /* synthetic */ Map A08;
    public final /* synthetic */ boolean A09;

    public C48964NeB(C48198Mvn c48198Mvn, C36624HaZ c36624HaZ, HTZ htz, InterfaceC50496OVj interfaceC50496OVj, Integer num, String str, Map map, Map map2, int i, boolean z) {
        this.A06 = str;
        this.A08 = map;
        this.A07 = map2;
        this.A03 = htz;
        this.A02 = c36624HaZ;
        this.A01 = c48198Mvn;
        this.A00 = i;
        this.A04 = interfaceC50496OVj;
        this.A05 = num;
        this.A09 = z;
    }

    @Override // p000X.InterfaceC44628Kzm
    public final void ASV(Context context, C118825ig c118825ig, Integer num) {
        InterfaceC875145m interfaceC875145mA02;
        C24750yX.A0G(context, 0);
        AbstractC36523HXa abstractC36523HXa = c118825ig != null ? (AbstractC36523HXa) c118825ig.A02 : null;
        if ((abstractC36523HXa instanceof LD7) && (interfaceC875145mA02 = ((LD7) abstractC36523HXa).A02()) != null) {
            this.A01.A02 = interfaceC875145mA02;
        }
        String str = this.A06;
        Map map = this.A08;
        Map map2 = this.A07;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        HashMap mapA0w = AnonymousClass001.A0w();
        HTZ htz = this.A03;
        int iA00 = LFN.A00(htz);
        mapA0w.putAll(LFN.A06(this.A02, htz));
        L7Y.A00(context, new C49946O5f(this.A01), htz, this.A04, this.A05, str, null, arrayListA0t, mapA0w, map2, map, iA00, this.A00, this.A09);
    }
}
