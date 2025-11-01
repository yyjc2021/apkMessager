package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.highlightstab.model.ChatWithFriendsRecViewModel;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import java.util.LinkedHashMap;

/* renamed from: X.DcU */
/* loaded from: classes6.dex */
public final class C28540DcU implements InterfaceC44383Kvl {
    public Context A00;
    public FbUserSession A01;
    public InterfaceC17960lN A02;
    public C0Js A03;
    public GLS A04;

    @Override // p000X.InterfaceC44383Kvl
    public void ASW(C36509HWk c36509HWk, HUH huh) {
        String strA00;
        boolean zA0Q = C24750yX.A0Q(0, c36509HWk, huh);
        C23908BQl c23908BQl = (C23908BQl) c36509HWk.A03;
        if (c23908BQl == null || (strA00 = c23908BQl.A00()) == null) {
            return;
        }
        long jNow = this.A03.now();
        int iIntValue = huh.A03(c36509HWk).intValue();
        if (iIntValue == 0) {
            c23908BQl.A08 = this.A02.now();
            Object obj = c23908BQl.A09;
            if ((obj instanceof HighlightsFeedContent) || (obj instanceof EGI) || !(obj instanceof ChatWithFriendsRecViewModel)) {
                c23908BQl.A00();
            }
            this.A04.A04(Integer.valueOf((int) (huh.A02(c36509HWk) * 100.0f)), Integer.valueOf((int) (AbstractC22363AkO.A00(c36509HWk, huh) * 100.0f)), Long.valueOf(jNow), c23908BQl, strA00);
            return;
        }
        if (iIntValue != zA0Q) {
            c23908BQl.A07 = this.A04.A01(Long.valueOf(jNow), c23908BQl, strA00);
            Object obj2 = c23908BQl.A09;
            if ((obj2 instanceof HighlightsFeedContent) || (obj2 instanceof EGI) || !(obj2 instanceof ChatWithFriendsRecViewModel)) {
                c23908BQl.A00();
            }
            C27307CsN c27307CsN = (C27307CsN) AbstractC29061Hl.A06(this.A01, 83100);
            Object obj3 = c23908BQl.A09;
            if ((obj3 instanceof HighlightsFeedContent) || (obj3 instanceof ChatWithFriendsRecViewModel)) {
                String strA002 = AbstractC26423CdE.A00(c23908BQl);
                if (C18960nH.A01.BYv(5) && c27307CsN.A04.get(strA002) == null) {
                    C18960nH.A0F("SeenItemsCache", AbstractC10760Rg.A0Z("Expected pending item for ", strA002));
                }
                c27307CsN.A04.remove(strA002);
                LinkedHashMap linkedHashMapA00 = C27307CsN.A00(c23908BQl, c27307CsN, C0RG.A01);
                if (linkedHashMapA00 != null) {
                    c27307CsN.A03.add(linkedHashMapA00);
                }
            }
            c23908BQl.A05 = 0;
            c23908BQl.A04 = 0;
            return;
        }
        C36513HWp c36513HWp = (C36513HWp) huh.A03.get(c36509HWk.A00);
        long j = c36513HWp == null ? 0L : huh.A00 - c36513HWp.A00;
        float fA02 = huh.A02(c36509HWk);
        float fA00 = AbstractC22363AkO.A00(c36509HWk, huh);
        c23908BQl.A07 = j;
        int i = (int) (fA02 * 100.0f);
        c23908BQl.A03 = i;
        int i2 = (int) (fA00 * 100.0f);
        c23908BQl.A01 = i2;
        c23908BQl.A05 = Math.max(i, c23908BQl.A05);
        c23908BQl.A04 = Math.max(i2, c23908BQl.A04);
        this.A04.A04(Integer.valueOf(i), Integer.valueOf(i2), Long.valueOf(jNow), c23908BQl, strA00);
        C27307CsN c27307CsN2 = (C27307CsN) AbstractC29061Hl.A06(this.A01, 83100);
        Object obj4 = c23908BQl.A09;
        if ((obj4 instanceof HighlightsFeedContent) || (obj4 instanceof ChatWithFriendsRecViewModel)) {
            String strA003 = AbstractC26423CdE.A00(c23908BQl);
            if (C18960nH.A01.BYv(3) && c27307CsN2.A04.get(strA003) == null) {
                C0RG.A00.intValue();
                AbstractC26423CdE.A00(c23908BQl);
            }
            c27307CsN2.A04.put(strA003, c23908BQl);
        }
    }
}
