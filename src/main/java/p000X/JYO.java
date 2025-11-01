package p000X;

import android.content.Context;
import com.google.common.collect.ImmutableMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JYO {
    public Context A00;
    public C40308J9d A01;
    public C58462jc A02;
    public C58462jc A03;
    public HTL A04;
    public HTL A05;
    public C32650FTk A06;
    public InterfaceC44136Krg A07;
    public C41615JkV A08;
    public J2P A09;
    public C42011Jtk A0A;
    public K4S A0B;
    public L0R A0C;
    public ImmutableMap A0D;

    public JYO() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public void A00(EnumC39887IwW enumC39887IwW) {
        ((K51) this.A0D.get(EnumC40012Iyb.CANCELLED)).A00 = enumC39887IwW;
        C40308J9d c40308J9d = this.A01;
        c40308J9d.A01(EnumC40000IyP.CANCEL);
        c40308J9d.A01(EnumC40000IyP.NEXT);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0015 A[PHI: r4
      0x0015: PHI (r4v2 X.J9d) = (r4v0 X.J9d), (r4v3 X.J9d) binds: [B:12:0x002f, B:5:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A01(InterfaceC44136Krg interfaceC44136Krg) {
        EnumC40000IyP enumC40000IyP;
        ImmutableMap immutableMap = this.A0D;
        EnumC40012Iyb enumC40012Iyb = EnumC40012Iyb.INTRO;
        if (immutableMap.containsKey(enumC40012Iyb)) {
            C40308J9d c40308J9d = this.A01;
            if (c40308J9d.A00 == immutableMap.get(enumC40012Iyb)) {
                enumC40000IyP = EnumC40000IyP.NEXT;
                c40308J9d.A02(enumC40000IyP);
            } else {
                c40308J9d = this.A01;
                if (c40308J9d.A00 != immutableMap.get(EnumC40012Iyb.END)) {
                    if (c40308J9d.A00 != immutableMap.get(EnumC40012Iyb.OUTRO)) {
                        if (interfaceC44136Krg instanceof KH3) {
                            C4GG it = ((KH3) interfaceC44136Krg).A01.iterator();
                            boolean zA02 = true;
                            while (it.hasNext()) {
                                AbstractC40188J4c abstractC40188J4c = (AbstractC40188J4c) it.next();
                                if (abstractC40188J4c instanceof AbstractC39072Ifi) {
                                    zA02 &= ((AbstractC39072Ifi) abstractC40188J4c).A02();
                                }
                            }
                            if (!zA02) {
                                return false;
                            }
                        }
                        c40308J9d.A01(EnumC40000IyP.NEXT);
                        if (this.A07 == null) {
                            enumC40000IyP = EnumC40000IyP.COMPLETE;
                        }
                    }
                    c40308J9d.A02(enumC40000IyP);
                }
            }
        }
        return true;
    }
}
