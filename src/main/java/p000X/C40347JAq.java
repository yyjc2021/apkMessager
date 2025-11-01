package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import kotlin.jvm.functions.Function1;

/* renamed from: X.JAq */
/* loaded from: classes8.dex */
public final class C40347JAq {
    public Integer A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public Function1 A06;
    public Function1 A07;
    public boolean A08;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40347JAq) {
                C40347JAq c40347JAq = (C40347JAq) obj;
                if (!C24750yX.areEqual(this.A01, c40347JAq.A01) || this.A00 != c40347JAq.A00 || !C24750yX.areEqual(this.A04, c40347JAq.A04) || !C24750yX.areEqual(this.A05, c40347JAq.A05) || this.A08 != c40347JAq.A08 || !C24750yX.areEqual(this.A02, c40347JAq.A02) || !C24750yX.areEqual(this.A03, c40347JAq.A03) || !C24750yX.areEqual(this.A07, c40347JAq.A07) || !C24750yX.areEqual(this.A06, c40347JAq.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A06, AnonymousClass002.A03(this.A07, AnonymousClass001.A04(this.A03, AnonymousClass001.A04(this.A02, AbstractC56782gY.A01(AnonymousClass001.A04(this.A05, AnonymousClass001.A04(this.A04, (AbstractC93734aB.A03(this.A01) + 2375953 + this.A00.intValue()) * 31)), this.A08)))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AiMediaParams(imageUrl=");
        sbA0k.append(this.A01);
        sbA0k.append(", surface=");
        sbA0k.append(this.A00 != null ? "MSGR" : StrictModeDI.empty);
        sbA0k.append(", taskName=");
        sbA0k.append(this.A04);
        sbA0k.append(", threadId=");
        sbA0k.append(this.A05);
        sbA0k.append(", isGroup=");
        sbA0k.append(this.A08);
        sbA0k.append(", metagenRequestId=");
        AbstractC36440HSv.A1P(sbA0k, this.A02);
        sbA0k.append(this.A03);
        sbA0k.append(", onSendToChatTapped=");
        sbA0k.append(this.A07);
        sbA0k.append(", onDownloadImageTapped=");
        return AnonymousClass001.A0a(this.A06, sbA0k);
    }
}
