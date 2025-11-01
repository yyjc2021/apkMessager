package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;

/* renamed from: X.4ad */
/* loaded from: classes4.dex */
public final class C93994ad extends AbstractC88894Cm {
    public C41681s6 A00;
    public C93974ab A01;
    public final BitSet A02;
    public final String[] A03;

    public C93994ad(C41681s6 c41681s6, C93974ab c93974ab) {
        super(c93974ab, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme", "fbUserSession"};
        BitSet bitSet = new BitSet(2);
        this.A02 = bitSet;
        this.A01 = c93974ab;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C93974ab A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 2);
        C93974ab c93974ab = this.A01;
        C52052Sj c52052SjNewEventTrigger = c93974ab.A05;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(this.A00, c93974ab, -1671105658);
        }
        c93974ab.A05 = c52052SjNewEventTrigger;
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return c93974ab;
    }

    public void A2P(FbUserSession fbUserSession) {
        this.A01.A03 = fbUserSession;
        this.A02.set(1);
    }

    public void A2Q(C1GB c1gb) {
        this.A01.A04 = c1gb == null ? null : c1gb.makeShallowCopy();
    }

    public void A2R(MigColorScheme migColorScheme) {
        this.A01.A07 = migColorScheme;
        this.A02.set(0);
    }

    public void A2S(EnumC34121dP enumC34121dP) {
        this.A01.A08 = enumC34121dP;
    }

    public void A2T(InterfaceC36401HRb interfaceC36401HRb) {
        this.A01.A0A = interfaceC36401HRb;
    }

    public void A2U(AbstractC93944aY abstractC93944aY) {
        if (abstractC93944aY != null) {
            C93974ab c93974ab = this.A01;
            List listA0t = c93974ab.A0B;
            if (listA0t == Collections.EMPTY_LIST) {
                listA0t = AnonymousClass001.A0t();
                c93974ab.A0B = listA0t;
            }
            listA0t.add(abstractC93944aY);
        }
    }

    public void A2V(List list) {
        if (list != null) {
            C93974ab c93974ab = this.A01;
            if (c93974ab.A0B.isEmpty()) {
                c93974ab.A0B = list;
            } else {
                c93974ab.A0B.addAll(list);
            }
        }
    }

    public void A2W(boolean z) {
        this.A01.A0D = z;
    }
}
