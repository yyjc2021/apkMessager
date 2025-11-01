package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.TkQ, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59222TkQ implements InterfaceC36431HSl, Serializable, Cloneable {
    public Map appSpecificInfo;
    public String clientIdentifier;
    public C59226TkU clientInfo;
    public List combinedPublishes;
    public List getDiffsRequests;
    public String password;
    public C59209TkD phpOverride;
    public List proxygenInfo;
    public AbstractC59178Tjg tokenBindingMessage;
    public String willMessage;
    public String willTopic;
    public String zeroRatingTokenHash;
    public static final C58942lE A01 = ECF.A0z("clientIdentifier", (byte) 11, 1);
    public static final C58942lE A0A = ECK.A0v("willTopic", (byte) 11);
    public static final C58942lE A09 = ECK.A0w("willMessage", (byte) 11);
    public static final C58942lE A02 = ECF.A0z("clientInfo", (byte) 12, 4);
    public static final C58942lE A05 = ECH.A0Y("password", (byte) 11);
    public static final C58942lE A04 = ECF.A0z("getDiffsRequests", (byte) 15, 6);
    public static final C58942lE A07 = ECH.A0a("proxygenInfo", (byte) 15);
    public static final C58942lE A03 = ECF.A0z("combinedPublishes", (byte) 15, 8);
    public static final C58942lE A0B = ECH.A0b("zeroRatingTokenHash", (byte) 11);
    public static final C58942lE A00 = ECF.A0z("appSpecificInfo", DalvikInternals.IOPRIO_CLASS_SHIFT, 10);
    public static final C58942lE A06 = ECF.A0z("phpOverride", (byte) 12, 11);
    public static final C58942lE A08 = new C58942lE("tokenBindingMessage", (byte) 12, 12);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.clientIdentifier != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.clientIdentifier);
        }
        if (this.willTopic != null) {
            abstractC30253EFc.A0y(A0A);
            abstractC30253EFc.A12(this.willTopic);
        }
        if (this.willMessage != null) {
            abstractC30253EFc.A0y(A09);
            abstractC30253EFc.A12(this.willMessage);
        }
        if (this.clientInfo != null) {
            abstractC30253EFc.A0y(A02);
            this.clientInfo.DM3(abstractC30253EFc);
        }
        if (this.password != null) {
            abstractC30253EFc.A0y(A05);
            abstractC30253EFc.A12(this.password);
        }
        if (this.getDiffsRequests != null) {
            abstractC30253EFc.A0y(A04);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.getDiffsRequests, (byte) 11);
            Iterator it = this.getDiffsRequests.iterator();
            while (it.hasNext()) {
                abstractC30253EFc.A15((byte[]) it.next());
            }
        }
        if (this.proxygenInfo != null) {
            abstractC30253EFc.A0y(A07);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.proxygenInfo, (byte) 12);
            Iterator it2 = this.proxygenInfo.iterator();
            if (it2.hasNext()) {
                it2.next();
                throw AnonymousClass001.A0R("write");
            }
        }
        if (this.combinedPublishes != null) {
            abstractC30253EFc.A0y(A03);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.combinedPublishes, (byte) 12);
            Iterator it3 = this.combinedPublishes.iterator();
            if (it3.hasNext()) {
                it3.next();
                throw AnonymousClass001.A0R("write");
            }
        }
        if (this.zeroRatingTokenHash != null) {
            abstractC30253EFc.A0y(A0B);
            abstractC30253EFc.A12(this.zeroRatingTokenHash);
        }
        if (this.appSpecificInfo != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A10(new C56341S1p((byte) 11, (byte) 11, this.appSpecificInfo.size()));
            Iterator itA12 = AnonymousClass001.A12(this.appSpecificInfo);
            while (itA12.hasNext()) {
                AbstractC30253EFc.A0P(abstractC30253EFc, itA12);
            }
        }
        if (this.phpOverride != null) {
            abstractC30253EFc.A0y(A06);
            this.phpOverride.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59222TkQ) {
                    C59222TkQ c59222TkQ = (C59222TkQ) obj;
                    String str = this.clientIdentifier;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = c59222TkQ.clientIdentifier;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        String str3 = this.willTopic;
                        boolean zA1S2 = AnonymousClass001.A1S(str3);
                        String str4 = c59222TkQ.willTopic;
                        if (GTE.A0D(str3, str4, zA1S2, AnonymousClass001.A1S(str4))) {
                            String str5 = this.willMessage;
                            boolean zA1S3 = AnonymousClass001.A1S(str5);
                            String str6 = c59222TkQ.willMessage;
                            if (GTE.A0D(str5, str6, zA1S3, AnonymousClass001.A1S(str6))) {
                                C59226TkU c59226TkU = this.clientInfo;
                                boolean zA1S4 = AnonymousClass001.A1S(c59226TkU);
                                C59226TkU c59226TkU2 = c59222TkQ.clientInfo;
                                if (GTE.A05(c59226TkU, c59226TkU2, zA1S4, AnonymousClass001.A1S(c59226TkU2))) {
                                    String str7 = this.password;
                                    boolean zA1S5 = AnonymousClass001.A1S(str7);
                                    String str8 = c59222TkQ.password;
                                    if (GTE.A0D(str7, str8, zA1S5, AnonymousClass001.A1S(str8))) {
                                        List list = this.getDiffsRequests;
                                        boolean zA1S6 = AnonymousClass001.A1S(list);
                                        List list2 = c59222TkQ.getDiffsRequests;
                                        if (!(AnonymousClass001.A1S(list2) ^ zA1S6) && (!zA1S6 || (list != null && list.equals(list2)))) {
                                            List list3 = this.proxygenInfo;
                                            boolean zA1S7 = AnonymousClass001.A1S(list3);
                                            List list4 = c59222TkQ.proxygenInfo;
                                            if (GTE.A0E(list3, list4, zA1S7, AnonymousClass001.A1S(list4))) {
                                                List list5 = this.combinedPublishes;
                                                boolean zA1S8 = AnonymousClass001.A1S(list5);
                                                List list6 = c59222TkQ.combinedPublishes;
                                                if (GTE.A0E(list5, list6, zA1S8, AnonymousClass001.A1S(list6))) {
                                                    String str9 = this.zeroRatingTokenHash;
                                                    boolean zA1S9 = AnonymousClass001.A1S(str9);
                                                    String str10 = c59222TkQ.zeroRatingTokenHash;
                                                    if (GTE.A0D(str9, str10, zA1S9, AnonymousClass001.A1S(str10))) {
                                                        Map map = this.appSpecificInfo;
                                                        boolean zA1S10 = AnonymousClass001.A1S(map);
                                                        Map map2 = c59222TkQ.appSpecificInfo;
                                                        if (GTE.A0F(map, map2, zA1S10, AnonymousClass001.A1S(map2))) {
                                                            C59209TkD c59209TkD = this.phpOverride;
                                                            boolean zA1S11 = AnonymousClass001.A1S(c59209TkD);
                                                            C59209TkD c59209TkD2 = c59222TkQ.phpOverride;
                                                            if (!GTE.A05(c59209TkD, c59209TkD2, zA1S11, AnonymousClass001.A1S(c59209TkD2))) {
                                                                return false;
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
        return Arrays.deepHashCode(new Object[]{this.clientIdentifier, this.willTopic, this.willMessage, this.clientInfo, this.password, this.getDiffsRequests, this.proxygenInfo, this.combinedPublishes, this.zeroRatingTokenHash, this.appSpecificInfo, this.phpOverride, null});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
