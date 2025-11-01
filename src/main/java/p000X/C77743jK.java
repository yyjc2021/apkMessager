package p000X;

import com.facebook.common.util.TriState;
import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.List;

/* renamed from: X.3jK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C77743jK extends C48U {
    public final TriState A00;
    public final EnumC77733jJ A01;
    public final ThreadSummary A02;
    public final ImmutableList A03;
    public final String A04;
    public final long A05;
    public final long A06;

    @NeverInline
    public C77743jK(TriState triState, StaticUnitConfig staticUnitConfig, EnumC77733jJ enumC77733jJ, ThreadSummary threadSummary, String str, List list, long j, long j2) {
        super(null, staticUnitConfig);
        this.A01 = enumC77733jJ;
        this.A02 = threadSummary;
        this.A03 = ImmutableList.copyOf((Collection) list);
        this.A04 = str;
        this.A05 = j;
        this.A06 = j2;
        this.A00 = triState;
    }

    public boolean A03() {
        return !this.A03.isEmpty() || this.A05 > this.A06;
    }

    @Override // p000X.InterfaceC877646s
    public C29L Auj() {
        return this.A01.itemType;
    }

    @Override // p000X.InterfaceC877646s
    public String BO4() {
        return this.A01.inboxItemViewType;
    }

    @Override // p000X.InterfaceC877646s
    public boolean Baq(InterfaceC877646s interfaceC877646s) {
        if (!(interfaceC877646s instanceof C77743jK)) {
            return false;
        }
        C77743jK c77743jK = (C77743jK) interfaceC877646s;
        return c77743jK.A01 == this.A01 && c77743jK.A03() == A03() && c77743jK.A03.equals(this.A03) && c77743jK.A02 == this.A02 && c77743jK.A05 == this.A05 && c77743jK.A06 == this.A06 && c77743jK.A00 == this.A00;
    }
}
