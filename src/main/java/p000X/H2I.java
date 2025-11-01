package p000X;

import com.facebook.profilo.provider.qpl.QplEventsProvider;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes7.dex */
public final class H2I implements InterfaceC36431HSl, Serializable, Cloneable {
    public C5GA checkpointId;
    public List tags;
    public String traceOrRequestId;
    public static final C58942lE A02 = ECF.A0z("traceOrRequestId", (byte) 11, 1);
    public static final C58942lE A00 = ECF.A0z("checkpointId", (byte) 8, 2);
    public static final C58942lE A01 = ECF.A0z(QplEventsProvider.TAG_IDENTIFIER, (byte) 15, 3);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.traceOrRequestId != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.traceOrRequestId);
        }
        if (this.checkpointId != null) {
            abstractC30253EFc.A0y(A00);
            C5GA c5ga = this.checkpointId;
            abstractC30253EFc.A0w(c5ga == null ? 0 : c5ga.value);
        }
        if (this.tags != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0U(abstractC30253EFc, this.tags);
            for (EnumC32575FPz enumC32575FPz : this.tags) {
                abstractC30253EFc.A0w(enumC32575FPz == null ? 0 : enumC32575FPz.value);
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H2I) {
                    H2I h2i = (H2I) obj;
                    String str = this.traceOrRequestId;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = h2i.traceOrRequestId;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        C5GA c5ga = this.checkpointId;
                        boolean zA1S2 = AnonymousClass001.A1S(c5ga);
                        C5GA c5ga2 = h2i.checkpointId;
                        if (GTE.A06(c5ga, c5ga2, zA1S2, AnonymousClass001.A1S(c5ga2))) {
                            List list = this.tags;
                            boolean zA1S3 = AnonymousClass001.A1S(list);
                            List list2 = h2i.tags;
                            if (!GTE.A0E(list, list2, zA1S3, AnonymousClass001.A1S(list2))) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A06(this.traceOrRequestId, this.checkpointId, this.tags);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
