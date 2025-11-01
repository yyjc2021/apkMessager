package p000X;

import java.util.HashMap;

/* renamed from: X.8zR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C191288zR implements InterfaceC22017AeF {

    /* renamed from: $t */
    public final int f599$t;
    public final Object A00;

    public C191288zR(Object obj, int i) {
        this.f599$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC22017AeF
    public void AAc() {
        String str;
        int i;
        switch (this.f599$t) {
            case 0:
                C176178Kg.A01((C176178Kg) this.A00);
                return;
            case 1:
                C176168Kf.A03((C176168Kf) this.A00);
                return;
            default:
                C8BY c8by = (C8BY) this.A00;
                boolean z = false;
                C40531pn c40531pn = c8by.A1W;
                if (c40531pn.BVJ(false) && c40531pn.A0V && ((i = c40531pn.A00) == 4 || i == 3)) {
                    z = true;
                }
                if (z && !C18N.A1X(C1CO.A08(), 36325162647312562L)) {
                    InterfaceC186898qn interfaceC186898qn = c8by.A06;
                    if (interfaceC186898qn == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    interfaceC186898qn.DGC();
                }
                InterfaceC186898qn interfaceC186898qn2 = c8by.A06;
                if (interfaceC186898qn2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C8C9 c8c9AhZ = interfaceC186898qn2.AhZ();
                HashMap mapA09 = C8BY.A09(c8c9AhZ, c8by);
                C191188zH c191188zH = (C191188zH) c8by.A1R;
                C24750yX.A0G(c8c9AhZ, 0);
                int iOrdinal = c8c9AhZ.ordinal();
                if (iOrdinal == 0) {
                    str = "EARPIECE";
                } else if (iOrdinal == 2) {
                    str = "BLUETOOTH";
                } else if (iOrdinal == 3) {
                    str = "HEADSET";
                } else {
                    if (iOrdinal != 1) {
                        throw C18N.A16();
                    }
                    str = "SPEAKERPHONE";
                }
                C191188zH.A03(c191188zH, "AUDIO_OUTPUT", str, mapA09);
                C8BY.A0K(c8by);
                return;
        }
    }
}
