package p000X;

import android.content.Context;
import java.util.List;
import java.util.Map;

/* renamed from: X.O1l, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49859O1l implements OXB {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ OXB A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ List A04;
    public final /* synthetic */ List A05;
    public final /* synthetic */ Map A06;

    public C49859O1l(Context context, OXB oxb, String str, String str2, List list, List list2, Map map) {
        this.A00 = context;
        this.A04 = list;
        this.A02 = str;
        this.A06 = map;
        this.A05 = list2;
        this.A03 = str2;
        this.A01 = oxb;
    }

    @Override // p000X.OXB
    public void CN7(Boolean bool, Integer num, Throwable th) {
        this.A01.CN7(bool, num, th);
    }

    @Override // p000X.OXB
    public void CN9(String str) {
        try {
            Context context = this.A00;
            List list = this.A04;
            String str2 = this.A02;
            Map map = this.A06;
            List list2 = this.A05;
            AbstractC48712NMi.A02(context, this.A01, false, "SMS_OTP", "VERIFY_FACTOR", str2, this.A03, list, list2, map);
        } catch (C46678MLg e) {
            this.A01.CN7(false, AbstractC22354AkF.A0r(), e);
        }
    }
}
