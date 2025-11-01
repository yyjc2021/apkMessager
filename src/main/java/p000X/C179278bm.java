package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextUtils;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.8bm */
/* loaded from: classes5.dex */
public final class C179278bm implements InterfaceC22171Agz {
    public InterfaceC141096ir A00;
    public final C273418w A05 = C273518x.A00(100955);
    public final C273418w A02 = C273518x.A00(65663);
    public final C273418w A04 = C273518x.A00(66068);
    public final C273418w A03 = C273518x.A00(16710);
    public final C273418w A01 = C273518x.A00(68133);

    @Override // p000X.InterfaceC22171Agz
    public C1GB ALE(C0X0 c0x0, FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, InterfaceC141096ir interfaceC141096ir, C181488gO c181488gO) throws Resources.NotFoundException {
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0W(fbUserSession, c181488gO, interfaceC187048r6);
        this.A00 = interfaceC141096ir;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A2U();
        anonymousClass273A01.A2S(EnumC49622Gn.FLEX_END);
        int iCsG = interfaceC187048r6.B0P().CsG(EnumC45781zm.A0N);
        Drawable drawableA0A = AbstractC165617oR.A0D(this.A03).A0A(EnumC34131dQ.A50, iCsG);
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        C0M4 c0m4 = this.A04.A00;
        if (C18N.A1X(C1CO.A09(c0m4), 36326386713254977L)) {
            iCsG = interfaceC187048r6.B0P().CsG(C29V.A07);
        }
        c2ggA05.A2P(iCsG);
        c2ggA05.A2T(drawableA0A);
        c2ggA05.A2U(ImageView.ScaleType.FIT_END);
        c2ggA05.A0p(20.0f);
        c2ggA05.A0a(20.0f);
        anonymousClass273A01.A2P(AbstractC165617oR.A0C(c2ggA05));
        C3LW c3lw = (C3LW) AbstractC272018e.A05(67245);
        EnumC25969CLp enumC25969CLp = EnumC25969CLp.A08;
        FbSharedPreferences fbSharedPreferencesA00 = C3LW.A00(c3lw);
        C28061Ce c28061Ce = C23A.A0h;
        int iAtr = fbSharedPreferencesA00.Atr(c28061Ce.A06(enumC25969CLp.storageKey), 0) + 1;
        C48c c48cEdit = C3LW.A00(c3lw).edit();
        c48cEdit.Ck8(c28061Ce.A06(enumC25969CLp.storageKey), iAtr);
        c48cEdit.commit();
        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6);
        c0m4.get();
        String string = resourcesA09.getString(C1CO.A0C(36326386713254977L) ? 2132032590 : 2132032589);
        C29T c29t = C29T.A04;
        c0m4.get();
        anonymousClass273A01.A2P(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, AbstractC165607oQ.A0b(new C22549AnT(49, fbUserSession, c181488gO, this)), null, null, EnumC49722Gy.A04, C1CO.A0C(36326386713254977L) ? C29V.A07 : C29V.A0B, null, c29t, AbstractC93734aB.A0m(interfaceC187048r6), null, string, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        anonymousClass273A01.A1z(AnonymousClass277.END, C01882._name_removed__res_0x7f190040);
        C178898b0 c178898b0A05 = C178888az.A05(c41681s6);
        c178898b0A05.A01.A00 = c178898b0A05.A02.A01(20.0f);
        c178898b0A05.A0L();
        c178898b0A05.A0D();
        anonymousClass273A01.A2P(c178898b0A05.A01);
        c26uA01.A2O(anonymousClass273A01);
        return c26uA01.A00;
    }

    @Override // p000X.InterfaceC22171Agz
    public void BgH(FbUserSession fbUserSession, C181488gO c181488gO) {
        C24750yX.A0G(fbUserSession, 0);
        C273418w.A0G(this.A05);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_business_save_reply_inline_nux_impression");
        if (c62112rgA0A.isSampled()) {
            C62112rg.A06(c62112rgA0A, ECE.A00(56));
            c62112rgA0A.A7h(new C9BP(), "event_data");
            c62112rgA0A.A6X("page_id", C34419GQl.A00(fbUserSession));
            c62112rgA0A.Beo();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0171  */
    @Override // p000X.InterfaceC22171Agz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean D8m(FbUserSession fbUserSession, C181488gO c181488gO) {
        boolean z;
        boolean z2;
        Message message;
        String str;
        ThreadKey threadKey;
        String strValueOf;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(c181488gO, 1);
        C3LW c3lw = (C3LW) AbstractC272018e.A05(67245);
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) this.A02.A00.get();
        C28051Cd c28051Cd = C23A.A0G;
        C24750yX.A0D(c28051Cd);
        boolean z3 = false;
        boolean zAc7 = fbSharedPreferences.Ac7(c28051Cd, false);
        C0M4 c0m4 = this.A04.A00;
        c0m4.get();
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326386713320514L)) {
            z = zAc7 ? false : true;
        }
        c0m4.get();
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326386713320514L)) {
            EnumC25969CLp enumC25969CLp = EnumC25969CLp.A08;
            int iAtr = C3LW.A00(c3lw).Atr(C23A.A0h.A06(enumC25969CLp.storageKey), 0);
            long jAxM = C3LW.A00(c3lw).AxM(C23A.A0i.A06(enumC25969CLp.storageKey), 0L);
            long jLongValue = ((Number) enumC25969CLp.maxImpressionCountQuery.invoke(C1CO.A08())).longValue();
            long jDoubleValue = jAxM + (((long) ((Number) enumC25969CLp.coolDownTimeSecQuery.invoke(C1CO.A08())).doubleValue()) * 1000);
            c3lw.A00.A00.get();
            z2 = jDoubleValue <= System.currentTimeMillis() || ((long) iAtr) < jLongValue;
        }
        if (z || z2) {
            ThreadSummary threadSummary = c181488gO.A05;
            if (threadSummary != null && (threadKey = threadSummary.A0i) != null && (strValueOf = String.valueOf(threadKey.A0w())) != null) {
                this.A01.A00.get();
                if (!strValueOf.equals("272444046603812")) {
                }
            } else if (!C2TH.A04(threadSummary) && c181488gO.A0a && c181488gO.A0d && !c181488gO.A0Z && (message = c181488gO.A03) != null && (str = message.A0F().A00) != null && str.length() >= 21 && ((C2AO) c0m4.get()).A0C()) {
                z3 = true;
            }
        }
        EnumC25969CLp enumC25969CLp2 = EnumC25969CLp.A08;
        long jDoubleValue2 = ((long) ((Number) enumC25969CLp2.coolDownTimeSecQuery.invoke(C1CO.A08())).doubleValue()) * 1000;
        FbSharedPreferences fbSharedPreferencesA00 = C3LW.A00(c3lw);
        C28061Ce c28061Ce = C23A.A0i;
        long jAxM2 = fbSharedPreferencesA00.AxM(c28061Ce.A06(enumC25969CLp2.storageKey), 0L) + jDoubleValue2;
        C0M4 c0m42 = c3lw.A00.A00;
        c0m42.get();
        if (jAxM2 <= System.currentTimeMillis()) {
            C48c c48cEdit = C3LW.A00(c3lw).edit();
            c48cEdit.Ck8(C23A.A0h.A06(enumC25969CLp2.storageKey), 0);
            C28061Ce c28061CeA06 = c28061Ce.A06(enumC25969CLp2.storageKey);
            c0m42.get();
            c48cEdit.CkB(c28061CeA06, System.currentTimeMillis());
            c48cEdit.commit();
        }
        return z3;
    }
}
