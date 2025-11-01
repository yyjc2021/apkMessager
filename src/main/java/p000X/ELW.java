package p000X;

import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes7.dex */
public final class ELW implements InterfaceC22197AhV {
    public final C0M4 A02 = AbstractC93744aC.A0H();
    public Set A00 = AnonymousClass001.A0x();
    public final C0M4 A01 = AbstractC22352AkD.A0J(AbstractC272018e.A00(), 98470);

    @NeverInline
    public ELW() {
    }

    @Override // p000X.InterfaceC22197AhV
    public void BTR(ImmutableList immutableList) {
        String str;
        long jA07;
        immutableList.size();
        long jA0D = C18P.A0D(this.A02);
        ImmutableMap.Builder builderA15 = ECF.A15();
        HashSet hashSetA0x = AnonymousClass001.A0x();
        C0M4 c0m4 = this.A01;
        ImmutableMap immutableMapA01 = ((ELX) c0m4.get()).A01();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            EffectItem effectItem = (EffectItem) it.next();
            if (effectItem.A0p && (str = ((BaseItem) effectItem).A09) != null) {
                if (immutableMapA01.containsKey(str)) {
                    jA07 = AnonymousClass001.A07(immutableMapA01.get(str));
                } else {
                    builderA15.put(str, Long.valueOf(jA0D));
                    jA07 = jA0D;
                }
                if ((jA0D - jA07) / 86400000 <= 3) {
                    hashSetA0x.add(effectItem);
                }
            }
        }
        builderA15.putAll(immutableMapA01);
        this.A00 = hashSetA0x;
        ELX elx = (ELX) c0m4.get();
        Long lValueOf = elx.A01;
        if (lValueOf == null) {
            elx.A03.get();
            lValueOf = Long.valueOf(C18O.A06(C18N.A0Q(elx.A05), AbstractC103204s7.A0j));
            elx.A01 = lValueOf;
        }
        if (lValueOf.longValue() <= jA0D) {
            this.A00.isEmpty();
        }
        ELX elx2 = (ELX) c0m4.get();
        elx2.A00 = builderA15.build();
        AbstractC93744aC.A17(C18P.A0H());
        ELX.A00(elx2, elx2.A00);
    }

    @Override // p000X.InterfaceC22197AhV
    public void C2R() {
        ELX elx = (ELX) this.A01.get();
        elx.A01 = Long.valueOf(C18P.A0D(this.A02));
        elx.A03.get();
        C28051Cd c28051Cd = AbstractC103204s7.A0j;
        C48c c48cA0V = C18P.A0V(elx.A05);
        c48cA0V.CkB(c28051Cd, elx.A01.longValue());
        c48cA0V.commit();
    }

    @Override // p000X.InterfaceC22197AhV
    public void C2T(EffectItem effectItem) {
        ELX elx = (ELX) this.A01.get();
        HashMap map = new HashMap(elx.A01());
        map.put(((BaseItem) effectItem).A09, -1L);
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) map);
        elx.A00 = immutableMapCopyOf;
        ELX.A00(elx, immutableMapCopyOf);
        this.A00.remove(effectItem);
    }

    @Override // p000X.InterfaceC22197AhV
    public boolean D8g(EffectItem effectItem) {
        return this.A00.contains(effectItem);
    }
}
