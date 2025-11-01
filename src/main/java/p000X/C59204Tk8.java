package p000X;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Tk8, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59204Tk8 implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("enabled", (byte) 2, 1);
    public static final C58942lE A01 = ECF.A0z("irisSeqId", (byte) 10, 1000);
    public static final C58942lE A02 = AbstractC56226RyZ.A0a();
    public Boolean enabled;
    public Long irisSeqId;
    public List irisTags;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.enabled != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.enabled);
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.irisSeqId);
        }
        if (this.irisTags != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0W(abstractC30253EFc, this.irisTags);
            Iterator it = this.irisTags.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it);
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59204Tk8) {
                    C59204Tk8 c59204Tk8 = (C59204Tk8) obj;
                    Boolean bool = this.enabled;
                    boolean zA1S = AnonymousClass001.A1S(bool);
                    Boolean bool2 = c59204Tk8.enabled;
                    if (GTE.A07(bool, bool2, zA1S, AnonymousClass001.A1S(bool2))) {
                        Long l = this.irisSeqId;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = c59204Tk8.irisSeqId;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            List list = this.irisTags;
                            boolean zA1S3 = AnonymousClass001.A1S(list);
                            List list2 = c59204Tk8.irisTags;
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
        return ECK.A06(this.enabled, this.irisSeqId, this.irisTags);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
