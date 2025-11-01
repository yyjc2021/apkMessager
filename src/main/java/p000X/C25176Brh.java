package p000X;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.note.music.lyrics.LyricsEntry;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Brh */
/* loaded from: classes6.dex */
public final class C25176Brh extends C1H4 {
    public long A00;
    public MigColorScheme A01;
    public LyricsEntry A02;
    public List A03;
    public Function2 A04;
    public Function2 A05;
    public boolean A06;

    public static final int A05(LyricsEntry lyricsEntry, C25176Brh c25176Brh) {
        Object next;
        List list = c25176Brh.A03;
        Iterator it = AbstractC16250gj.A1J(list).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Object obj = list.get(AnonymousClass001.A01(next));
            if (lyricsEntry != null) {
                if (C24750yX.areEqual(obj, lyricsEntry)) {
                    break;
                }
            } else if (((LyricsEntry) obj).A00 > c25176Brh.A00) {
                break;
            }
        }
        Number number = (Number) next;
        return number != null ? number.intValue() : AbstractC22353AkE.A05(list, 1);
    }

    @NeverInline
    public static final void A06(C120855mo c120855mo, int i) {
        RecyclerView recyclerViewA00 = c120855mo.A00();
        if (recyclerViewA00 != null) {
            AbstractC882949k abstractC882949k = recyclerViewA00.A0K;
            if (!(abstractC882949k instanceof LinearLayoutManager) || abstractC882949k == null) {
                return;
            }
            C51532Ouw c51532Ouw = new C51532Ouw(recyclerViewA00.getContext(), recyclerViewA00, 2);
            ((C4O7) c51532Ouw).A00 = i;
            abstractC882949k.A11(c51532Ouw);
        }
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C29504Dth.A00);
        C1075453g c1075453gA002 = C5EN.A00(c479229a, C29505Dti.A00);
        C1075453g c1075453gA003 = C5EN.A00(c479229a, C29507Dtk.A00);
        Object objA00 = C2J4.A00(c479229a, C29681Dwa.A01(c1075453gA002, 27), new Object[]{c1075453gA002});
        List list = this.A03;
        Object objA002 = C2J4.A00(c479229a, C29681Dwa.A01(this, 28), new Object[]{list});
        C120855mo c120855moA00 = AbstractC120835mm.A00(c479229a);
        C4FC c4fc = (C4FC) C2J4.A00(c479229a, new C22534AnD(22, objA00, c1075453gA002, objA002, this, c1075453gA003), new Object[]{c1075453gA002, objA00, list, this.A02, this.A05, this.A04});
        C4CK c4ck = (C4CK) C2J4.A00(c479229a, C29506Dtj.A00, new Object[0]);
        C2JI.A00(c479229a, C29681Dwa.A01(c1075453gA00, 26), new Object[]{list});
        Long lValueOf = Long.valueOf(this.A00);
        Boolean boolValueOf = Boolean.valueOf(this.A06);
        C2JI.A00(c479229a, new C22534AnD(21, c1075453gA00, c1075453gA002, c1075453gA003, this, c120855moA00), new Object[]{lValueOf, boolValueOf});
        C2JI.A00(c479229a, C29679DwY.A00(this, c1075453gA002, 37), new Object[]{boolValueOf});
        C51932Rw c51932RwA0P = AbstractC22359AkK.A0P("lyrics_key");
        c51932RwA0P.A01(0.0f);
        AbstractC22358AkJ.A14(new C43511vg(), c479229a, c51932RwA0P, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, C29978E3t.A00(objA00, c1075453gA002, 23));
        Function1 function1A012 = AbstractC76923hg.A01(c479229a, new C22428AlS(12, objA00, c1075453gA002, c120855moA00, this));
        C29Y c29y = C29X.A02;
        C41681s6 c41681s6 = c479229a.A06;
        C29X c29xA01 = C61692qy.A01(AbstractC22355AkG.A0L(new C123305rI(c41681s6, EnumC51922Rv.LOCAL, "lyrics_key")), C0RG.A04, function1A01, 2);
        long jA0D = AbstractC165627oS.A0D();
        E54 e54 = new E54(c1075453gA00, 5);
        C2H6 c2h6A0f = AbstractC22352AkD.A0f(jA0D);
        long jA04 = AbstractC165617oR.A04();
        EnumC44251wz enumC44251wz = EnumC44251wz.A04;
        C4FK c4fk = C120885mr.A0S;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6);
        AnonymousClass655.A02(anonymousClass655A0Y, AbstractC16250gj.A1J(list), new C29977E3s(this, 36), new C22608AoS(27, objA002, this, function1A012));
        return new C120995n2(c4fk, c4ck, null, null, null, c29xA01, null, AnonymousClass657.A04(null, c41681s6, c77983jn, c4fc, enumC44251wz, null, 1, Integer.MIN_VALUE, AbstractC165617oR.A02(c479229a, jA04), false, false, z), anonymousClass655A0Y.A01, c120855moA00, null, null, null, null, null, c2h6A0f, null, null, null, null, null, null, null, null, null, null, e54, true, true, true, true, true, false, false);
    }
}
