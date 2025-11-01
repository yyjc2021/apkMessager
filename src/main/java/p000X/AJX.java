package p000X;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes5.dex */
public final class AJX implements ComposerEvent {
    public static volatile String A03;
    public static volatile List A04;
    public static volatile Map A05;
    public long A00;
    public String A01;
    public Set A02;

    private String A00() {
        if (this.A02.contains("messageSendTrigger")) {
            return null;
        }
        if (A03 == null) {
            synchronized (this) {
                if (A03 == null) {
                    A03 = AbstractC147366u7.A00(C0RG.A01);
                }
            }
        }
        return A03;
    }

    private List A01() {
        if (this.A02.contains("blockedByOtids")) {
            return null;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    A04 = C17700kr.A00;
                }
            }
        }
        return A04;
    }

    private Map A02() {
        if (this.A02.contains("messageMetadataMap")) {
            return null;
        }
        if (A05 == null) {
            synchronized (this) {
                if (A05 == null) {
                    A05 = C05A.A0E();
                }
            }
        }
        return A05;
    }

    @Override // p000X.InterfaceC89144Dq
    public /* synthetic */ String A3X() {
        throw AnonymousClass001.A0P(AbstractC93724aA.A00(274));
    }

    @Override // p000X.InterfaceC872644c
    public /* synthetic */ List B4S() {
        return null;
    }

    @Override // com.facebook.xapp.messaging.composer.event.ComposerEvent
    public /* synthetic */ boolean B9X() {
        return false;
    }

    @Override // com.facebook.xapp.messaging.composer.event.ComposerEvent
    public /* synthetic */ boolean BAe() {
        return false;
    }

    @Override // com.facebook.xapp.messaging.composer.event.ComposerEvent
    public String BKa() {
        return this.A01;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AJX) {
                AJX ajx = (AJX) obj;
                if (!C24750yX.areEqual(A01(), ajx.A01()) || !C24750yX.areEqual(A02(), ajx.A02()) || !C24750yX.areEqual(A00(), ajx.A00()) || this.A00 != ajx.A00 || !C24750yX.areEqual(this.A01, ajx.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A01(C2N6.A04(A00(), C2N6.A04(A02(), C2N6.A03(A01()))) * 31, this.A00));
    }
}
