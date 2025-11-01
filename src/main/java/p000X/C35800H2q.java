package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.H2q, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35800H2q implements InterfaceC36431HSl, Serializable, Cloneable {
    public String callId;
    public Integer durationMs;
    public Boolean isVoicemail;
    public H5G messageVoiceTranscription;
    public Integer samplingFrequencyHz;
    public String url;
    public List waveformData;
    public static final C58942lE A02 = ECF.A0z("isVoicemail", (byte) 2, 1);
    public static final C58942lE A00 = ECF.A0z("callId", (byte) 11, 2);
    public static final C58942lE A05 = ECK.A0w("url", (byte) 11);
    public static final C58942lE A01 = ECF.A0z("durationMs", (byte) 8, 4);
    public static final C58942lE A04 = ECH.A0Y("samplingFrequencyHz", (byte) 8);
    public static final C58942lE A06 = ECF.A0z("waveformData", (byte) 15, 6);
    public static final C58942lE A03 = ECF.A0z("messageVoiceTranscription", (byte) 12, 7);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.isVoicemail != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.isVoicemail);
        }
        if (this.callId != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.callId);
        }
        if (this.url != null) {
            abstractC30253EFc.A0y(A05);
            abstractC30253EFc.A12(this.url);
        }
        if (this.durationMs != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.durationMs);
        }
        if (this.samplingFrequencyHz != null) {
            abstractC30253EFc.A0y(A04);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.samplingFrequencyHz);
        }
        if (this.waveformData != null) {
            abstractC30253EFc.A0y(A06);
            abstractC30253EFc.A0z(new C83453u7(this.waveformData.size(), (byte) 19));
            Iterator it = this.waveformData.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0I(abstractC30253EFc, (Number) it.next());
            }
        }
        if (this.messageVoiceTranscription != null) {
            abstractC30253EFc.A0y(A03);
            this.messageVoiceTranscription.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35800H2q) {
                    C35800H2q c35800H2q = (C35800H2q) obj;
                    Boolean bool = this.isVoicemail;
                    boolean zA1S = AnonymousClass001.A1S(bool);
                    Boolean bool2 = c35800H2q.isVoicemail;
                    if (GTE.A07(bool, bool2, zA1S, AnonymousClass001.A1S(bool2))) {
                        String str = this.callId;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = c35800H2q.callId;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            String str3 = this.url;
                            boolean zA1S3 = AnonymousClass001.A1S(str3);
                            String str4 = c35800H2q.url;
                            if (GTE.A0D(str3, str4, zA1S3, AnonymousClass001.A1S(str4))) {
                                Integer num = this.durationMs;
                                boolean zA1S4 = AnonymousClass001.A1S(num);
                                Integer num2 = c35800H2q.durationMs;
                                if (GTE.A0A(num, num2, zA1S4, AnonymousClass001.A1S(num2))) {
                                    Integer num3 = this.samplingFrequencyHz;
                                    boolean zA1S5 = AnonymousClass001.A1S(num3);
                                    Integer num4 = c35800H2q.samplingFrequencyHz;
                                    if (GTE.A0A(num3, num4, zA1S5, AnonymousClass001.A1S(num4))) {
                                        List list = this.waveformData;
                                        boolean zA1S6 = AnonymousClass001.A1S(list);
                                        List list2 = c35800H2q.waveformData;
                                        if (GTE.A0E(list, list2, zA1S6, AnonymousClass001.A1S(list2))) {
                                            H5G h5g = this.messageVoiceTranscription;
                                            boolean zA1S7 = AnonymousClass001.A1S(h5g);
                                            H5G h5g2 = c35800H2q.messageVoiceTranscription;
                                            if (!GTE.A05(h5g, h5g2, zA1S7, AnonymousClass001.A1S(h5g2))) {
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
        return Arrays.deepHashCode(new Object[]{this.isVoicemail, this.callId, this.url, this.durationMs, this.samplingFrequencyHz, this.waveformData, this.messageVoiceTranscription});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
