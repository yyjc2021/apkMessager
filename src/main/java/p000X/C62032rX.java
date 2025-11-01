package p000X;

import android.text.format.DateUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenSendMessageParamsMetadata;
import kotlin.jvm.functions.Function1;

/* renamed from: X.2rX */
/* loaded from: classes2.dex */
public final class C62032rX extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f135$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C62032rX(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, String str, int i) {
        super(1);
        this.f135$t = i;
        this.A04 = obj;
        this.A03 = obj2;
        this.A05 = str;
        this.A02 = obj3;
        this.A01 = obj4;
        this.A00 = obj5;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        if (this.f135$t != 0) {
            C2Ng c2Ng = (C2Ng) this.A04;
            if (c2Ng.A07) {
                C35171fR c35171fR = (C35171fR) this.A03;
                String str = this.A05;
                FbUserSession fbUserSession = c2Ng.A03;
                EnumC28021Bz enumC28021Bz = c2Ng.A04;
                C0X0 c0x0 = c2Ng.A02;
                C2Ng.A06(C41681s6.A00(((C479229a) this.A02).A06), c0x0, fbUserSession, c2Ng, c35171fR, enumC28021Bz, (OnThreadOpenSendMessageParamsMetadata) this.A01, EnumC25905CJd.A02, str, true);
                C2J8 c2j8 = (C2J8) this.A00;
                C24750yX.A0G(fbUserSession, 0);
                C2J8.A0C(C2ON.A0M, null, c2j8, str, 7, 50);
            }
            return AnonymousClass001.A0K();
        }
        C2J8 c2j82 = (C2J8) this.A00;
        FbUserSession fbUserSession2 = ((C2Ng) this.A04).A03;
        String str2 = this.A05;
        C2ON c2on = C2ON.A0M;
        C24750yX.A0G(fbUserSession2, 0);
        C2J8.A04(c2on, null, null, null, null, c2j82, null, str2, null, null, null, null, null, null, 1, 50, Integer.MIN_VALUE);
        if (((C35171fR) this.A03).A01 == C2OO.SUMMARIZE_INBOX_FNF_MESSAGES) {
            C2J8 c2j83 = ((C2O0) this.A01).A00;
            C2ON c2on2 = C2ON.A0C;
            C62112rg c62112rgA0A = C18O.A0A(C2J8.A00(c2j83), "messenger_contextual_awareness_impression");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A0H("action_type");
                C62112rg.A07(c62112rgA0A, "view_name", 50);
                c62112rgA0A.A5q(c2on2, "entry_point");
                c62112rgA0A.A7f("selected_item", null);
                c62112rgA0A.Beo();
            }
            C45401z8 c45401z8 = ((C50932Nd) C273418w.A0D((C273418w) this.A02)).A00;
            long jA06 = C18O.A06(C45401z8.A03(c45401z8), C45401z8.A05(c45401z8).A00("inbox_summary_fab_flyout_impression_timestamp"));
            int iAtr = 1;
            if (DateUtils.isToday(jA06)) {
                iAtr = C45401z8.A03(c45401z8).Atr(C45401z8.A04(c45401z8, "inbox_summary_fab_flyout_impression_count"), 0) + 1;
            } else {
                jA06 = C273418w.A01(c45401z8.A01);
            }
            C48c c48cA02 = C45401z8.A02(c45401z8);
            c48cA02.Ck8(C45401z8.A04(c45401z8, "inbox_summary_fab_flyout_impression_count"), iAtr);
            c48cA02.commit();
            C45401z8.A08(c45401z8, "inbox_summary_fab_flyout_impression_timestamp", jA06);
        }
        return C0Es.A00;
    }
}
