package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.TkR, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59223TkR implements InterfaceC36431HSl, Serializable, Cloneable {
    public SYC appFamily;
    public Boolean batchPollingRequests;
    public String dasmSchemaVersion;
    public Long delayInitialPollBySec;
    public Long desiredPollingIntervalS;
    public List initialAdditionalContacts;
    public List initialPresenceData;
    public SY4 lifecycleMode;
    public SYG pollingMode;
    public C59230TkY presenceReportingRequest;
    public SY6 publishEncoding;
    public Long timeToLiveInSec;
    public static final C58942lE A08 = ECF.A0z("pollingMode", (byte) 8, 1);
    public static final C58942lE A04 = ECF.A0z("desiredPollingIntervalS", (byte) 10, 2);
    public static final C58942lE A00 = ECK.A0w("appFamily", (byte) 8);
    public static final C58942lE A0A = ECH.A0X("publishEncoding", (byte) 8);
    public static final C58942lE A05 = ECF.A0z("initialAdditionalContacts", (byte) 15, 5);
    public static final C58942lE A02 = ECF.A0z("dasmSchemaVersion", (byte) 11, 6);
    public static final C58942lE A01 = ECH.A0a("batchPollingRequests", (byte) 2);
    public static final C58942lE A09 = ECF.A0z("presenceReportingRequest", (byte) 12, 8);
    public static final C58942lE A07 = ECH.A0b("lifecycleMode", (byte) 8);
    public static final C58942lE A0B = new C58942lE("timeToLiveInSec", (byte) 10, 10);
    public static final C58942lE A03 = ECF.A0z("delayInitialPollBySec", (byte) 10, 11);
    public static final C58942lE A06 = ECF.A0z("initialPresenceData", (byte) 15, 12);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.pollingMode != null) {
            abstractC30253EFc.A0y(A08);
            SYG syg = this.pollingMode;
            abstractC30253EFc.A0w(syg == null ? 0 : syg.value);
        }
        if (this.desiredPollingIntervalS != null) {
            abstractC30253EFc.A0y(A04);
            C18Q.A0T(abstractC30253EFc, this.desiredPollingIntervalS);
        }
        if (this.appFamily != null) {
            abstractC30253EFc.A0y(A00);
            SYC syc = this.appFamily;
            abstractC30253EFc.A0w(syc == null ? 0 : syc.value);
        }
        if (this.publishEncoding != null) {
            abstractC30253EFc.A0y(A0A);
            SY6 sy6 = this.publishEncoding;
            abstractC30253EFc.A0w(sy6 == null ? 0 : sy6.value);
        }
        if (this.initialAdditionalContacts != null) {
            abstractC30253EFc.A0y(A05);
            AbstractC30253EFc.A0V(abstractC30253EFc, this.initialAdditionalContacts);
            Iterator it = this.initialAdditionalContacts.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0Q(abstractC30253EFc, it);
            }
        }
        if (this.dasmSchemaVersion != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.dasmSchemaVersion);
        }
        if (this.batchPollingRequests != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.batchPollingRequests);
        }
        if (this.presenceReportingRequest != null) {
            abstractC30253EFc.A0y(A09);
            this.presenceReportingRequest.DM3(abstractC30253EFc);
        }
        if (this.lifecycleMode != null) {
            abstractC30253EFc.A0y(A07);
            SY4 sy4 = this.lifecycleMode;
            abstractC30253EFc.A0w(sy4 != null ? sy4.value : 0);
        }
        if (this.timeToLiveInSec != null) {
            abstractC30253EFc.A0y(A0B);
            C18Q.A0T(abstractC30253EFc, this.timeToLiveInSec);
        }
        if (this.delayInitialPollBySec != null) {
            abstractC30253EFc.A0y(A03);
            C18Q.A0T(abstractC30253EFc, this.delayInitialPollBySec);
        }
        if (this.initialPresenceData != null) {
            abstractC30253EFc.A0y(A06);
            AbstractC30253EFc.A0X(abstractC30253EFc, this.initialPresenceData);
            Iterator it2 = this.initialPresenceData.iterator();
            while (it2.hasNext()) {
                ((C72263Ts) it2.next()).DM3(abstractC30253EFc);
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59223TkR) {
                    C59223TkR c59223TkR = (C59223TkR) obj;
                    SYG syg = this.pollingMode;
                    boolean zA1S = AnonymousClass001.A1S(syg);
                    SYG syg2 = c59223TkR.pollingMode;
                    if (GTE.A06(syg, syg2, zA1S, AnonymousClass001.A1S(syg2))) {
                        Long l = this.desiredPollingIntervalS;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = c59223TkR.desiredPollingIntervalS;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            SYC syc = this.appFamily;
                            boolean zA1S3 = AnonymousClass001.A1S(syc);
                            SYC syc2 = c59223TkR.appFamily;
                            if (GTE.A06(syc, syc2, zA1S3, AnonymousClass001.A1S(syc2))) {
                                SY6 sy6 = this.publishEncoding;
                                boolean zA1S4 = AnonymousClass001.A1S(sy6);
                                SY6 sy62 = c59223TkR.publishEncoding;
                                if (GTE.A06(sy6, sy62, zA1S4, AnonymousClass001.A1S(sy62))) {
                                    List list = this.initialAdditionalContacts;
                                    boolean zA1S5 = AnonymousClass001.A1S(list);
                                    List list2 = c59223TkR.initialAdditionalContacts;
                                    if (GTE.A0E(list, list2, zA1S5, AnonymousClass001.A1S(list2))) {
                                        String str = this.dasmSchemaVersion;
                                        boolean zA1S6 = AnonymousClass001.A1S(str);
                                        String str2 = c59223TkR.dasmSchemaVersion;
                                        if (GTE.A0D(str, str2, zA1S6, AnonymousClass001.A1S(str2))) {
                                            Boolean bool = this.batchPollingRequests;
                                            boolean zA1S7 = AnonymousClass001.A1S(bool);
                                            Boolean bool2 = c59223TkR.batchPollingRequests;
                                            if (GTE.A07(bool, bool2, zA1S7, AnonymousClass001.A1S(bool2))) {
                                                C59230TkY c59230TkY = this.presenceReportingRequest;
                                                boolean zA1S8 = AnonymousClass001.A1S(c59230TkY);
                                                C59230TkY c59230TkY2 = c59223TkR.presenceReportingRequest;
                                                if (GTE.A05(c59230TkY, c59230TkY2, zA1S8, AnonymousClass001.A1S(c59230TkY2))) {
                                                    SY4 sy4 = this.lifecycleMode;
                                                    boolean zA1S9 = AnonymousClass001.A1S(sy4);
                                                    SY4 sy42 = c59223TkR.lifecycleMode;
                                                    if (GTE.A06(sy4, sy42, zA1S9, AnonymousClass001.A1S(sy42))) {
                                                        Long l3 = this.timeToLiveInSec;
                                                        boolean zA1S10 = AnonymousClass001.A1S(l3);
                                                        Long l4 = c59223TkR.timeToLiveInSec;
                                                        if (GTE.A0B(l3, l4, zA1S10, AnonymousClass001.A1S(l4))) {
                                                            Long l5 = this.delayInitialPollBySec;
                                                            boolean zA1S11 = AnonymousClass001.A1S(l5);
                                                            Long l6 = c59223TkR.delayInitialPollBySec;
                                                            if (GTE.A0B(l5, l6, zA1S11, AnonymousClass001.A1S(l6))) {
                                                                List list3 = this.initialPresenceData;
                                                                boolean zA1S12 = AnonymousClass001.A1S(list3);
                                                                List list4 = c59223TkR.initialPresenceData;
                                                                if (!GTE.A0E(list3, list4, zA1S12, AnonymousClass001.A1S(list4))) {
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
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.deepHashCode(new Object[]{this.pollingMode, this.desiredPollingIntervalS, this.appFamily, this.publishEncoding, this.initialAdditionalContacts, this.dasmSchemaVersion, this.batchPollingRequests, this.presenceReportingRequest, this.lifecycleMode, this.timeToLiveInSec, this.delayInitialPollBySec, this.initialPresenceData});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
