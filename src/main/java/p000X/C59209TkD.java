package p000X;

import com.facebook.proxygen.TraceFieldType;
import java.io.Serializable;

/* renamed from: X.TkD, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59209TkD implements InterfaceC36431HSl, Serializable, Cloneable {
    public String hostIpAddress;
    public String hostName;
    public Integer port;
    public static final C58942lE A01 = ECF.A0z("hostName", (byte) 11, 1);
    public static final C58942lE A02 = ECF.A0z(TraceFieldType.Port, (byte) 8, 2);
    public static final C58942lE A00 = ECK.A0w("hostIpAddress", (byte) 11);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.hostName != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.hostName);
        }
        if (this.port != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.port);
        }
        if (this.hostIpAddress != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.hostIpAddress);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59209TkD) {
                    C59209TkD c59209TkD = (C59209TkD) obj;
                    String str = this.hostName;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = c59209TkD.hostName;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        Integer num = this.port;
                        boolean zA1S2 = AnonymousClass001.A1S(num);
                        Integer num2 = c59209TkD.port;
                        if (GTE.A0A(num, num2, zA1S2, AnonymousClass001.A1S(num2))) {
                            String str3 = this.hostIpAddress;
                            boolean zA1S3 = AnonymousClass001.A1S(str3);
                            String str4 = c59209TkD.hostIpAddress;
                            if (!GTE.A0D(str3, str4, zA1S3, AnonymousClass001.A1S(str4))) {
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
        return ECK.A06(this.hostName, this.port, this.hostIpAddress);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
