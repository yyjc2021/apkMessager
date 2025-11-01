package p000X;

import java.io.Serializable;

/* loaded from: classes11.dex */
public final class Tk6 implements InterfaceC36431HSl, Serializable, Cloneable {
    public String open_graph_url;
    public String share_content;
    public String target_description;
    public static final C58942lE A01 = ECF.A0z("share_content", (byte) 11, 1);
    public static final C58942lE A00 = ECK.A0v("open_graph_url", (byte) 11);
    public static final C58942lE A02 = ECK.A0w("target_description", (byte) 11);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.share_content != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.share_content);
        }
        if (this.open_graph_url != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.open_graph_url);
        }
        if (this.target_description != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.target_description);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof Tk6) {
                    Tk6 tk6 = (Tk6) obj;
                    String str = this.share_content;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = tk6.share_content;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        String str3 = this.open_graph_url;
                        boolean zA1S2 = AnonymousClass001.A1S(str3);
                        String str4 = tk6.open_graph_url;
                        if (GTE.A0D(str3, str4, zA1S2, AnonymousClass001.A1S(str4))) {
                            String str5 = this.target_description;
                            boolean zA1S3 = AnonymousClass001.A1S(str5);
                            String str6 = tk6.target_description;
                            if (!GTE.A0D(str5, str6, zA1S3, AnonymousClass001.A1S(str6))) {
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
        return ECK.A06(this.share_content, this.open_graph_url, this.target_description);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
