package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;

/* renamed from: X.4aX */
/* loaded from: classes4.dex */
public final class C93934aX extends AbstractC88894Cm {
    public C41681s6 A00;
    public C93914aV A01;
    public final BitSet A02;
    public final String[] A03;

    public C93934aX(C41681s6 c41681s6, C93914aV c93914aV) {
        super(c93914aV, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme"};
        BitSet bitSet = new BitSet(1);
        this.A02 = bitSet;
        this.A01 = c93914aV;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C93914aV A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 1);
        C93914aV c93914aV = this.A01;
        C52052Sj c52052SjNewEventTrigger = c93914aV.A02;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(this.A00, c93914aV, -1786156681);
        }
        c93914aV.A02 = c52052SjNewEventTrigger;
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return c93914aV;
    }

    public final void A2P() {
        A2U(EnumC34121dP.A02);
    }

    public final void A2Q() {
        A2U(EnumC34121dP.A03);
    }

    public void A2R(int i) {
        this.A01.A00 = i;
    }

    public void A2S(int i) {
        this.A01.A0A = super.A02.A0C(i);
    }

    public void A2T(MigColorScheme migColorScheme) {
        this.A01.A04 = migColorScheme;
        this.A02.set(0);
    }

    public void A2U(EnumC34121dP enumC34121dP) {
        this.A01.A06 = enumC34121dP;
    }

    public void A2V(InterfaceC36401HRb interfaceC36401HRb) {
        this.A01.A08 = interfaceC36401HRb;
    }

    public void A2W(AbstractC93944aY abstractC93944aY) {
        if (abstractC93944aY != null) {
            C93914aV c93914aV = this.A01;
            List arrayList = c93914aV.A0B;
            if (arrayList == Collections.EMPTY_LIST) {
                arrayList = new ArrayList();
                c93914aV.A0B = arrayList;
            }
            arrayList.add(abstractC93944aY);
        }
    }

    public void A2X(CharSequence charSequence) {
        this.A01.A0A = charSequence;
    }

    public void A2Y(List list) {
        if (list != null) {
            C93914aV c93914aV = this.A01;
            if (c93914aV.A0B.isEmpty()) {
                c93914aV.A0B = list;
            } else {
                c93914aV.A0B.addAll(list);
            }
        }
    }

    public void A2Z(boolean z) {
        this.A01.A0C = z;
    }

    public void A2a(boolean z) {
        this.A01.A0D = z;
    }

    public void A2b(boolean z) {
        this.A01.A0E = z;
    }

    public void A2c(boolean z) {
        this.A01.A0F = z;
    }
}
