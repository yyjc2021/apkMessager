package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;

/* renamed from: X.AUo, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21642AUo implements Runnable {
    public static final String __redex_internal_original_name = "RtcExpressionCircularEffectsAdapter$onBindViewHolder$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ EffectItem A01;
    public final /* synthetic */ C9AM A02;
    public final /* synthetic */ boolean A03;

    public RunnableC21642AUo(EffectItem effectItem, C9AM c9am, int i, boolean z) {
        this.A02 = c9am;
        this.A01 = effectItem;
        this.A03 = z;
        this.A00 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x003e  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        C9AM c9am = this.A02;
        FbUserSession fbUserSession = c9am.A03;
        Context context = c9am.A01;
        C175488Hc c175488Hc = (C175488Hc) AbstractC29061Hl.A04(context, fbUserSession, 67691);
        EffectItem effectItem = this.A01;
        EnumC39817IvO enumC39817IvOA05 = c175488Hc.A05(effectItem);
        C175468Ha c175468Ha = (C175468Ha) AbstractC29061Hl.A04(context, fbUserSession, 66472);
        if (!this.A03) {
            long jA01 = effectItem.A01();
            z = (C175468Ha.A00(c175468Ha, jA01).isEmpty() || C175468Ha.A00(c175468Ha, jA01).iterator().next() == null) ? false : true;
        }
        C209659yG c209659yG = (C209659yG) C273418w.A0D(c9am.A09);
        CallerContext callerContextA06 = CallerContext.A06(C9AM.class);
        int i = this.A00;
        String string = enumC39817IvOA05.toString();
        C18O.A1M(fbUserSession, 0, string);
        if (c209659yG.A07(effectItem)) {
            return;
        }
        String strValueOf = String.valueOf(effectItem.A01());
        String str = null;
        if (!c209659yG.A08(effectItem)) {
            str = strValueOf;
        }
        String str2 = c209659yG.A08(effectItem) ? null : effectItem.A0X;
        A1f a1f = c209659yG.A02;
        String strA03 = c209659yG.A03();
        EnumC44898LAw enumC44898LAw = effectItem.A0G;
        if (enumC44898LAw == null || enumC44898LAw.ordinal() != 0) {
            throw C18N.A16();
        }
        String strA032 = ((BaseItem) effectItem).A04.A03();
        C24750yX.A0C(strA032);
        boolean zA06 = c209659yG.A06();
        C24750yX.A0G(strA03, 1);
        C2R7 c2r7 = new C2R7(C18M.A00(2087));
        c2r7.A0E("class", callerContextA06.A0G());
        c2r7.A0E("local_call_id", strA03);
        c2r7.A0E("rtc_expression_type", "kMNMediaFilterTypeMSQRDMask");
        c2r7.A0E("rtc_expression_name", str2);
        c2r7.A0E("rtc_expression_id", str);
        c2r7.A0E("rtc_expression_intent", strA032);
        c2r7.A0C("pos", i);
        c2r7.A0E("dl", string);
        c2r7.A0G("b", z);
        c2r7.A0G("is_e2ee", zA06);
        A1f.A00(c2r7, a1f);
    }
}
