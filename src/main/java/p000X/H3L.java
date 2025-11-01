package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes7.dex */
public final class H3L implements InterfaceC36431HSl, Serializable, Cloneable {
    public String androidPackageName;
    public String attributionAppIconURI;
    public Long attributionAppId;
    public String attributionAppName;
    public String attributionMetadata;
    public Long attributionType;
    public String customReplyAction;
    public Long iOSStoreId;
    public Map otherUserAppScopedFbIds;
    public EnumC32556FPg replyActionType;
    public C35788H2e visibility;
    public static final C58942lE A02 = ECF.A0z("attributionAppId", (byte) 10, 1);
    public static final C58942lE A04 = ECF.A0z("attributionMetadata", (byte) 11, 2);
    public static final C58942lE A03 = ECK.A0w("attributionAppName", (byte) 11);
    public static final C58942lE A01 = ECH.A0X("attributionAppIconURI", (byte) 11);
    public static final C58942lE A00 = ECH.A0Y("androidPackageName", (byte) 11);
    public static final C58942lE A07 = ECH.A0Z("iOSStoreId", (byte) 10);
    public static final C58942lE A08 = ECF.A0z("otherUserAppScopedFbIds", DalvikInternals.IOPRIO_CLASS_SHIFT, 7);
    public static final C58942lE A0A = ECF.A0z("visibility", (byte) 12, 8);
    public static final C58942lE A09 = ECH.A0b("replyActionType", (byte) 8);
    public static final C58942lE A06 = ECF.A0z("customReplyAction", (byte) 11, 10);
    public static final C58942lE A05 = ECF.A0z("attributionType", (byte) 10, 11);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.attributionAppId == null) {
            throw FEj.A01(this, "Required field 'attributionAppId' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.attributionAppId != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.attributionAppId);
        }
        if (this.attributionMetadata != null) {
            abstractC30253EFc.A0y(A04);
            abstractC30253EFc.A12(this.attributionMetadata);
        }
        if (this.attributionAppName != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.attributionAppName);
        }
        if (this.attributionAppIconURI != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.attributionAppIconURI);
        }
        if (this.androidPackageName != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.androidPackageName);
        }
        if (this.iOSStoreId != null) {
            abstractC30253EFc.A0y(A07);
            C18Q.A0T(abstractC30253EFc, this.iOSStoreId);
        }
        if (this.otherUserAppScopedFbIds != null) {
            abstractC30253EFc.A0y(A08);
            abstractC30253EFc.A10(new C56341S1p((byte) 10, (byte) 10, this.otherUserAppScopedFbIds.size()));
            Iterator itA12 = AnonymousClass001.A12(this.otherUserAppScopedFbIds);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                C18Q.A0T(abstractC30253EFc, (Number) entryA13.getKey());
                C18Q.A0T(abstractC30253EFc, (Number) entryA13.getValue());
            }
        }
        if (this.visibility != null) {
            abstractC30253EFc.A0y(A0A);
            this.visibility.DM3(abstractC30253EFc);
        }
        if (this.replyActionType != null) {
            abstractC30253EFc.A0y(A09);
            EnumC32556FPg enumC32556FPg = this.replyActionType;
            abstractC30253EFc.A0w(enumC32556FPg == null ? 0 : enumC32556FPg.value);
        }
        if (this.customReplyAction != null) {
            abstractC30253EFc.A0y(A06);
            abstractC30253EFc.A12(this.customReplyAction);
        }
        if (this.attributionType != null) {
            abstractC30253EFc.A0y(A05);
            C18Q.A0T(abstractC30253EFc, this.attributionType);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H3L) {
                    H3L h3l = (H3L) obj;
                    Long l = this.attributionAppId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = h3l.attributionAppId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        String str = this.attributionMetadata;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = h3l.attributionMetadata;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            String str3 = this.attributionAppName;
                            boolean zA1S3 = AnonymousClass001.A1S(str3);
                            String str4 = h3l.attributionAppName;
                            if (GTE.A0D(str3, str4, zA1S3, AnonymousClass001.A1S(str4))) {
                                String str5 = this.attributionAppIconURI;
                                boolean zA1S4 = AnonymousClass001.A1S(str5);
                                String str6 = h3l.attributionAppIconURI;
                                if (GTE.A0D(str5, str6, zA1S4, AnonymousClass001.A1S(str6))) {
                                    String str7 = this.androidPackageName;
                                    boolean zA1S5 = AnonymousClass001.A1S(str7);
                                    String str8 = h3l.androidPackageName;
                                    if (GTE.A0D(str7, str8, zA1S5, AnonymousClass001.A1S(str8))) {
                                        Long l3 = this.iOSStoreId;
                                        boolean zA1S6 = AnonymousClass001.A1S(l3);
                                        Long l4 = h3l.iOSStoreId;
                                        if (GTE.A0B(l3, l4, zA1S6, AnonymousClass001.A1S(l4))) {
                                            Map map = this.otherUserAppScopedFbIds;
                                            boolean zA1S7 = AnonymousClass001.A1S(map);
                                            Map map2 = h3l.otherUserAppScopedFbIds;
                                            if (GTE.A0F(map, map2, zA1S7, AnonymousClass001.A1S(map2))) {
                                                C35788H2e c35788H2e = this.visibility;
                                                boolean zA1S8 = AnonymousClass001.A1S(c35788H2e);
                                                C35788H2e c35788H2e2 = h3l.visibility;
                                                if (GTE.A05(c35788H2e, c35788H2e2, zA1S8, AnonymousClass001.A1S(c35788H2e2))) {
                                                    EnumC32556FPg enumC32556FPg = this.replyActionType;
                                                    boolean zA1S9 = AnonymousClass001.A1S(enumC32556FPg);
                                                    EnumC32556FPg enumC32556FPg2 = h3l.replyActionType;
                                                    if (GTE.A06(enumC32556FPg, enumC32556FPg2, zA1S9, AnonymousClass001.A1S(enumC32556FPg2))) {
                                                        String str9 = this.customReplyAction;
                                                        boolean zA1S10 = AnonymousClass001.A1S(str9);
                                                        String str10 = h3l.customReplyAction;
                                                        if (GTE.A0D(str9, str10, zA1S10, AnonymousClass001.A1S(str10))) {
                                                            Long l5 = this.attributionType;
                                                            boolean zA1S11 = AnonymousClass001.A1S(l5);
                                                            Long l6 = h3l.attributionType;
                                                            if (!GTE.A0B(l5, l6, zA1S11, AnonymousClass001.A1S(l6))) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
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
        return Arrays.deepHashCode(new Object[]{this.attributionAppId, this.attributionMetadata, this.attributionAppName, this.attributionAppIconURI, this.androidPackageName, this.iOSStoreId, this.otherUserAppScopedFbIds, this.visibility, this.replyActionType, this.customReplyAction, this.attributionType});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
