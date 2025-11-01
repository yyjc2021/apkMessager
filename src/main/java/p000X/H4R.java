package p000X;

import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H4R implements InterfaceC36431HSl, Serializable, Cloneable {
    public String assetUri;
    public Long fbid;
    public String name;
    public String version;
    public static final C58942lE A01 = ECK.A0j();
    public static final C58942lE A02 = ECF.A0z("name", (byte) 11, 2);
    public static final C58942lE A03 = ECK.A0w(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, (byte) 11);
    public static final C58942lE A00 = ECH.A0X("assetUri", (byte) 11);

    public static void A00(H4R h4r) {
        if (h4r.fbid == null) {
            throw FEj.A02(h4r, "Required field 'fbid' was not present! Struct: ");
        }
        if (h4r.name == null) {
            throw FEj.A02(h4r, "Required field 'name' was not present! Struct: ");
        }
        if (h4r.version == null) {
            throw FEj.A02(h4r, "Required field 'version' was not present! Struct: ");
        }
        if (h4r.assetUri == null) {
            throw FEj.A02(h4r, "Required field 'assetUri' was not present! Struct: ");
        }
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        A00(this);
        abstractC30253EFc.A0r();
        if (this.fbid != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.fbid);
        }
        if (this.name != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.name);
        }
        if (this.version != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.version);
        }
        if (this.assetUri != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.assetUri);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H4R) {
                    H4R h4r = (H4R) obj;
                    Long l = this.fbid;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = h4r.fbid;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        String str = this.name;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = h4r.name;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            String str3 = this.version;
                            boolean zA1S3 = AnonymousClass001.A1S(str3);
                            String str4 = h4r.version;
                            if (GTE.A0D(str3, str4, zA1S3, AnonymousClass001.A1S(str4))) {
                                String str5 = this.assetUri;
                                boolean zA1S4 = AnonymousClass001.A1S(str5);
                                String str6 = h4r.assetUri;
                                if (!GTE.A0D(str5, str6, zA1S4, AnonymousClass001.A1S(str6))) {
                                }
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
        return ECK.A07(this.fbid, this.name, this.version, this.assetUri);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
