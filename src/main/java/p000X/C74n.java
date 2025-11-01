package p000X;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.74n */
/* loaded from: classes4.dex */
public final class C74n implements ComposerEvent {
    public static volatile String A06;
    public static volatile List A07;
    public static volatile Map A08;
    public final long A00;
    public final CharSequence A01;
    public final String A02;
    public final List A03;
    public final Map A04;
    public final Set A05;

    public C74n(CharSequence charSequence, String str, List list, Map map, Set set, long j) {
        this.A03 = list;
        this.A04 = map;
        this.A02 = str;
        this.A01 = charSequence;
        this.A00 = j;
        this.A05 = Collections.unmodifiableSet(set);
    }

    @NeverInline
    public String A00() {
        if (this.A05.contains("messageSendTrigger")) {
            return this.A02;
        }
        if (A06 == null) {
            synchronized (this) {
                if (A06 == null) {
                    A06 = AbstractC147366u7.A00(C0RG.A01);
                }
            }
        }
        return A06;
    }

    @NeverInline
    public List A01() {
        if (this.A05.contains("blockedByOtids")) {
            return this.A03;
        }
        if (A07 == null) {
            synchronized (this) {
                if (A07 == null) {
                    A07 = C17700kr.A00;
                }
            }
        }
        return A07;
    }

    @NeverInline
    public Map A02() {
        if (this.A05.contains("messageMetadataMap")) {
            return this.A04;
        }
        if (A08 == null) {
            synchronized (this) {
                if (A08 == null) {
                    A08 = C05A.A0E();
                }
            }
        }
        return A08;
    }

    @Override // p000X.InterfaceC89144Dq
    public /* synthetic */ String A3X() {
        throw AnonymousClass001.A0P("STUB!\nIf you've reached this, something went wrong, but this method is not the problem.\nThe generatedid compiler plugin probably was not run on this class, or failed to find\nthe @GenerateId annotation on it.");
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
        return "SendTextEvent";
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C74n) {
                C74n c74n = (C74n) obj;
                if (C24750yX.areEqual(A01(), c74n.A01()) && C24750yX.areEqual(A02(), c74n.A02()) && C24750yX.areEqual(A00(), c74n.A00()) && C24750yX.areEqual(this.A01, c74n.A01) && this.A00 == c74n.A00) {
                    "SendTextEvent".equals("SendTextEvent");
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07("SendTextEvent", C2N6.A01(C2N6.A04(this.A01, C2N6.A04(A00(), C2N6.A04(A02(), C2N6.A03(A01())))), this.A00) * 31);
    }
}
