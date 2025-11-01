package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.H4a, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35836H4a implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long fbid;
    public String keyframeAssetUri;
    public String reactionEmoji;
    public String reactionName;
    public Map staticAssetUriMap;
    public static final C58942lE A00 = ECK.A0j();
    public static final C58942lE A03 = ECK.A11("reactionName", HIL.A00(50), (byte) 11);
    public static final C58942lE A02 = ECK.A12("reactionEmoji", HIL.A00(51), (byte) 11);
    public static final C58942lE A01 = ECH.A0X("keyframeAssetUri", (byte) 11);
    public static final C58942lE A04 = ECF.A0z("staticAssetUriMap", DalvikInternals.IOPRIO_CLASS_SHIFT, 5);

    public static void A00(C35836H4a c35836H4a) {
        if (c35836H4a.fbid == null) {
            throw FEj.A02(c35836H4a, "Required field 'fbid' was not present! Struct: ");
        }
        if (c35836H4a.reactionName == null) {
            throw FEj.A02(c35836H4a, "Required field 'reactionName' was not present! Struct: ");
        }
        if (c35836H4a.reactionEmoji == null) {
            throw FEj.A02(c35836H4a, "Required field 'reactionEmoji' was not present! Struct: ");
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
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.fbid);
        }
        if (this.reactionName != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.reactionName);
        }
        if (this.reactionEmoji != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.reactionEmoji);
        }
        if (this.keyframeAssetUri != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.keyframeAssetUri);
        }
        if (this.staticAssetUriMap != null) {
            abstractC30253EFc.A0y(A04);
            AbstractC30253EFc.A0a(abstractC30253EFc, this.staticAssetUriMap);
            Iterator itA12 = AnonymousClass001.A12(this.staticAssetUriMap);
            while (itA12.hasNext()) {
                AbstractC30253EFc.A0T(abstractC30253EFc, itA12);
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35836H4a) {
                    C35836H4a c35836H4a = (C35836H4a) obj;
                    Long l = this.fbid;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c35836H4a.fbid;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        String str = this.reactionName;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = c35836H4a.reactionName;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            String str3 = this.reactionEmoji;
                            boolean zA1S3 = AnonymousClass001.A1S(str3);
                            String str4 = c35836H4a.reactionEmoji;
                            if (GTE.A0D(str3, str4, zA1S3, AnonymousClass001.A1S(str4))) {
                                String str5 = this.keyframeAssetUri;
                                boolean zA1S4 = AnonymousClass001.A1S(str5);
                                String str6 = c35836H4a.keyframeAssetUri;
                                if (GTE.A0D(str5, str6, zA1S4, AnonymousClass001.A1S(str6))) {
                                    Map map = this.staticAssetUriMap;
                                    boolean zA1S5 = AnonymousClass001.A1S(map);
                                    Map map2 = c35836H4a.staticAssetUriMap;
                                    if (!GTE.A0F(map, map2, zA1S5, AnonymousClass001.A1S(map2))) {
                                    }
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
        return ECK.A08(this.fbid, this.reactionName, this.reactionEmoji, this.keyframeAssetUri, this.staticAssetUriMap);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
