package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.BitSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* renamed from: X.MYv */
/* loaded from: classes9.dex */
public final class C46976MYv {
    public Context A00;
    public FbUserSession A01;
    public C48403N2z A02;
    public C30841Pv A03;
    public MV5 A04;

    public final void A00(EnumC131656Hr enumC131656Hr, Function0 function0) {
        String strA04 = this.A03.A04(C1QL.A2h);
        Context context = this.A00;
        HYA hyaA00 = AbstractC40364JBh.A00(context, null, true);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        MV5 mv5 = this.A04;
        mv5.A05 = true;
        N02 n02 = mv5.A04;
        int iA00 = n02.A00();
        long jA00 = C273418w.A00(n02.A01);
        C48c c48cA0A = C273418w.A0A(n02.A02);
        C28061Ce c28061Ce = N02.A03;
        C28081Cg c28081Cg = C28061Ce.A01;
        c48cA0A.Ck8(AbstractC22356AkH.A0a(c28081Cg, c28061Ce, n02.A00), iA00 + 1);
        c48cA0A.CkB(AbstractC22356AkH.A0a(c28081Cg, N02.A04, n02.A00), jA00);
        c48cA0A.commit();
        linkedHashMapA10.put("hide_navbar", false);
        bitSetA1D.set(1);
        linkedHashMapA10.put("is_ccu_enable", Boolean.valueOf(this.A02.A02()));
        bitSetA1D.set(2);
        if (strA04 == null) {
            strA04 = "";
        }
        linkedHashMapA10.put("family_device_id", strA04);
        bitSetA1D.set(0);
        linkedHashMapA10.put(Property.SYMBOL_Z_ORDER_SOURCE, "messenger_contextual_ci");
        bitSetA1D.set(4);
        linkedHashMapA10.put("entry_point", enumC131656Hr.mValue);
        linkedHashMapA10.put("on_exit", new C36871Heg(new C50238OHy(new C22832AsQ(function0, 13), 1)));
        bitSetA1D.set(3);
        if (bitSetA1D.nextClearBit(0) < 5) {
            throw AnonymousClass001.A0P("Missing required params");
        }
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, AbstractC48940Ndk.A00);
        }
        C48944Ndo c48944Ndo = new C48944Ndo(true, "com.bloks.www.messenger.bloks.contact_import_query", null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 0L, true);
        LFO lfo = new LFO(null, null, null, null, null, false);
        C24750yX.A0G(context, 0);
        c48944Ndo.A01(context, lfo, hyaA00);
    }

    public final boolean A01() {
        MV5 mv5 = this.A04;
        if (mv5.A01.A02() || mv5.A05 || mv5.A04.A00() >= C18N.A08(C37601jo.A00((C37601jo) C273418w.A0D(mv5.A03)), 36604460079324365L)) {
            return false;
        }
        N02 n02 = mv5.A04;
        if (C273418w.A00(mv5.A02) - C18O.A06(C273418w.A0B(n02.A02), AbstractC22356AkH.A0a(C28061Ce.A01, N02.A04, n02.A00)) >= C065606s.A04(AbstractC065506r.A02(C06q.A02, C18N.A08(C37601jo.A00((C37601jo) C273418w.A0D(mv5.A03)), 36604460079389902L)))) {
            return C18N.A1X(C37601jo.A00((C37601jo) C272118f.A01(66943)), 36322985102560921L);
        }
        return false;
    }
}
