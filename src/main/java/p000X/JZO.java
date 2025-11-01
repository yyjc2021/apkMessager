package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JZO {
    public InterfaceC44389Kvs A00;
    public Integer A01;
    public Integer A02;
    public boolean A03;
    public boolean A04;

    public static final JZO A00(InterfaceC44389Kvs interfaceC44389Kvs, Integer num, Integer num2, boolean z, boolean z2) {
        JZO jzo = new JZO();
        jzo.A00 = interfaceC44389Kvs;
        jzo.A04 = z;
        jzo.A03 = z2;
        jzo.A01 = num;
        jzo.A02 = num2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return jzo;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JZO) {
                JZO jzo = (JZO) obj;
                if (!C24750yX.areEqual(this.A00, jzo.A00) || this.A04 != jzo.A04 || this.A03 != jzo.A03 || this.A01 != jzo.A01 || this.A02 != jzo.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04;
        int iA01 = AbstractC56782gY.A01(AbstractC56782gY.A01(C18N.A06(this.A00), this.A04), this.A03);
        Integer num = this.A01;
        int iA042 = 0;
        if (num == null) {
            iA04 = 0;
        } else {
            int iIntValue = num.intValue();
            iA04 = AbstractC22353AkE.A04(1 != iIntValue ? "HORIZONTAL" : "VERTICAL", iIntValue);
        }
        int i = (iA01 + iA04) * 31;
        Integer num2 = this.A02;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            iA042 = AbstractC22353AkE.A04(1 != iIntValue2 ? "SEND_TO_CHAT_FIRST" : "ASK_META_AI_FIRST", iIntValue2);
        }
        return i + iA042;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("UIState(aiLookupResponseBodyState=");
        sbA0k.append(this.A00);
        sbA0k.append(", showSendToChatButton=");
        sbA0k.append(this.A04);
        sbA0k.append(", showAskMetaAiButton=");
        sbA0k.append(this.A03);
        sbA0k.append(", ctaButtonAlignment=");
        Integer num = this.A01;
        sbA0k.append(num != null ? 1 - num.intValue() != 0 ? "HORIZONTAL" : "VERTICAL" : StrictModeDI.empty);
        sbA0k.append(", ctaButtonOrder=");
        Integer num2 = this.A02;
        return AbstractC22360AkL.A0t(num2 != null ? 1 - num2.intValue() != 0 ? "SEND_TO_CHAT_FIRST" : "ASK_META_AI_FIRST" : StrictModeDI.empty, sbA0k);
    }
}
