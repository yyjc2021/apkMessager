package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* loaded from: classes8.dex */
public final class JZW {
    public final Integer A00;
    public final Integer A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;

    public JZW(Integer num, Integer num2, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A04 = z;
        this.A02 = z2;
        this.A00 = num;
        this.A01 = num2;
        this.A05 = z3;
        this.A03 = z4;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JZW) {
                JZW jzw = (JZW) obj;
                if (this.A04 != jzw.A04 || this.A02 != jzw.A02 || this.A00 != jzw.A00 || this.A01 != jzw.A01 || this.A05 != jzw.A05 || this.A03 != jzw.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04;
        int iA01 = AbstractC56782gY.A01(AbstractC93734aB.A06(this.A04), this.A02);
        Integer num = this.A00;
        int iA042 = 0;
        if (num == null) {
            iA04 = 0;
        } else {
            int iIntValue = num.intValue();
            iA04 = AbstractC22353AkE.A04(1 != iIntValue ? "HORIZONTAL" : "VERTICAL", iIntValue);
        }
        int i = (iA01 + iA04) * 31;
        Integer num2 = this.A01;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            iA042 = AbstractC22353AkE.A04(1 != iIntValue2 ? "SEND_TO_CHAT_FIRST" : "ASK_META_AI_FIRST", iIntValue2);
        }
        return AbstractC93734aB.A00(AbstractC56782gY.A01((i + iA042) * 31, this.A05), this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AiLookupUIConfig(showSendToChatButton=");
        sbA0k.append(this.A04);
        sbA0k.append(", showAskMetaAiButton=");
        sbA0k.append(this.A02);
        sbA0k.append(", ctaButtonAlignment=");
        Integer num = this.A00;
        sbA0k.append(num != null ? 1 - num.intValue() != 0 ? "HORIZONTAL" : "VERTICAL" : StrictModeDI.empty);
        sbA0k.append(", ctaButtonOrder=");
        Integer num2 = this.A01;
        sbA0k.append(num2 != null ? 1 - num2.intValue() != 0 ? "SEND_TO_CHAT_FIRST" : "ASK_META_AI_FIRST" : StrictModeDI.empty);
        sbA0k.append(", underlineAddressLink=");
        sbA0k.append(this.A05);
        sbA0k.append(", showFeedbackMenu=");
        return AbstractC36440HSv.A0i(sbA0k, this.A03);
    }
}
