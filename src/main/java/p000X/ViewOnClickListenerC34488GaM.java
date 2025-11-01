package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.fury.context.ReqContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.nativepagereply.plugins.core.integrity.threadsettingsrow.ThreadSettingsPageBanRow;
import com.facebook.messaging.nativepagereply.spam.plugins.spamfolder.topsheet.MoveToSpamInstructionComposerTopSheet;
import com.facebook.messaging.omnipicker.datamodel.M4OmnipickerParam;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function0;

/* renamed from: X.GaM */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC34488GaM implements View.OnClickListener {

    /* renamed from: $t */
    public final int f1791$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    public ViewOnClickListenerC34488GaM(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        this.f1791$t = i;
        this.A00 = obj;
        this.A04 = obj6;
        this.A02 = obj5;
        this.A05 = obj4;
        this.A03 = obj2;
        this.A01 = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException, NumberFormatException {
        int iA05;
        int i;
        switch (this.f1791$t) {
            case 0:
                iA05 = C0DX.A05(-2135054166);
                HRX hrx = (HRX) AbstractC165617oR.A0o(this.A03);
                Context context = (Context) this.A00;
                ImmutableList immutableListA0y = AbstractC93734aB.A0y(this.A04);
                M4OmnipickerParam m4OmnipickerParam = (M4OmnipickerParam) this.A02;
                Intent intentB3A = hrx.B3A(context, m4OmnipickerParam, immutableListA0y);
                C78643l3 c78643l3 = (C78643l3) AbstractC165617oR.A0o(this.A01);
                FNk fNk = FNk.START_GROUP_CREATION;
                FO5 fo5 = FO5.THREAD_DETAILS;
                FLD fld = m4OmnipickerParam.A01;
                C24750yX.A0C(fld);
                c78643l3.A06(AbstractC33234FmA.A00(fld), fo5, fNk, (ThreadKey) this.A05, null, null);
                AbstractC22359AkK.A16(context, intentB3A);
                i = -1611327734;
                break;
            case 1:
                iA05 = C0DX.A05(-1142446076);
                GDP gdp = (GDP) this.A03;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                if (C18P.A1Q(98344)) {
                    UserFlowLogger userFlowLogger = gdp.A01;
                    long jGenerateNewFlowId = userFlowLogger.generateNewFlowId(338831669);
                    gdp.A00 = jGenerateNewFlowId;
                    UserFlowConfig userFlowConfig = new UserFlowConfig("stop_communication_click", false);
                    userFlowConfig.mTtlMs = 600000L;
                    userFlowLogger.flowStart(jGenerateNewFlowId, userFlowConfig);
                    userFlowLogger.flowAnnotate(gdp.A00, "page_id", ((FbUserSessionImpl) fbUserSession).A00);
                }
                C34424GQq c34424GQq = ((ThreadSettingsPageBanRow) this.A00).A00;
                User user = (User) this.A04;
                c34424GQq.A07((C0X0) this.A02, fbUserSession, (ThreadSummary) this.A05, FNA.A0c, user);
                i = -1738582448;
                break;
            case 2:
                iA05 = C0DX.A05(1048948300);
                MoveToSpamInstructionComposerTopSheet moveToSpamInstructionComposerTopSheet = (MoveToSpamInstructionComposerTopSheet) this.A05;
                Context contextA03 = AbstractC22354AkF.A03(this.A00);
                FbUserSession fbUserSession2 = (FbUserSession) this.A02;
                MigColorScheme migColorScheme = (MigColorScheme) this.A03;
                EBB ebb = (EBB) this.A01;
                ThreadKey threadKey = (ThreadKey) this.A04;
                ((G6k) AbstractC29061Hl.A06(fbUserSession2, 69107)).A00(contextA03, moveToSpamInstructionComposerTopSheet.A00, fbUserSession2, EnumC28011By.A0M, migColorScheme, threadKey.A02);
                ebb.BSc(AbstractC93724aA.A00(1013));
                i = 1939032756;
                break;
            case 3:
                iA05 = C0DX.A05(-1406586972);
                FbUserSession fbUserSession3 = (FbUserSession) this.A04;
                C41681s6 c41681s6 = (C41681s6) this.A02;
                MigColorScheme migColorScheme2 = (MigColorScheme) this.A03;
                C6Y4 c6y4 = (C6Y4) this.A01;
                C6YA c6ya = (C6YA) this.A00;
                ImmutableList.Builder builder = ImmutableList.builder();
                C27334Css c27334Css = c6ya.A05;
                if (c27334Css != null) {
                    builder.add((Object) c27334Css);
                }
                C27334Css c27334Css2 = c6ya.A06;
                if (c27334Css2 != null) {
                    builder.add((Object) c27334Css2);
                }
                C27334Css c27334Css3 = c6ya.A04;
                if (c27334Css3 != null) {
                    builder.add((Object) c27334Css3);
                }
                ImmutableList immutableList = c6ya.A07;
                if (immutableList != null) {
                    builder.addAll(immutableList);
                }
                ImmutableList immutableListA01 = C1C4.A01(builder);
                CharSequence charSequence = c6ya.A09;
                if (charSequence == null || charSequence.length() == 0) {
                    charSequence = c6ya.A0A;
                }
                C24750yX.A0F(charSequence);
                AbstractC33402Fp2.A00((View.OnClickListener) this.A05, fbUserSession3, c41681s6, c6y4, migColorScheme2, charSequence, C0RG.A01, immutableListA01);
                i = 594491036;
                break;
            case 4:
                iA05 = C0DX.A05(-1442657108);
                C34678GdW c34678GdW = (C34678GdW) C273418w.A0D(((C32822Fcp) this.A05).A07);
                FbUserSession fbUserSession4 = (FbUserSession) this.A02;
                c34678GdW.A02((C0X0) this.A03, fbUserSession4, new C35143GlI(2), (ThreadSummary) this.A04, null);
                AbstractC22352AkD.A1R(this.A01);
                ((GLQ) this.A00).A05();
                i = 1611997459;
                break;
            default:
                iA05 = C0DX.A05(2070386430);
                ReqContext reqContextA04 = C03H.A04("GroupThreadRestrictWarningCardModelGenerator", 0);
                C32762Fb8 c32762Fb8 = (C32762Fb8) this.A05;
                FbUserSession fbUserSession5 = (FbUserSession) this.A02;
                ThreadSummary threadSummary = (ThreadSummary) this.A04;
                FOX fox = (FOX) this.A01;
                C0X0 c0x0 = (C0X0) this.A03;
                Function0 function0 = (Function0) this.A00;
                try {
                    GSk gSk = (GSk) C273418w.A0D(c32762Fb8.A01);
                    ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
                    C24750yX.A0G(fox, 2);
                    C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(AbstractC187008qz.A01(), C18M.A00(1779)), 144);
                    if (C0JZ.A00(c56332fOA0I)) {
                        ETR etr = new ETR();
                        String strA01 = GSk.A01(etr, threadKeyA0b, null);
                        ETQ etq = new ETQ();
                        ECG.A1E(etq, strA01, -1L);
                        ECJ.A0u(c56332fOA0I, GSk.A00(fox, null, fbUserSession5, threadKeyA0b, gSk, ""), etr, etq);
                    }
                    ((C34678GdW) C273418w.A0D(c32762Fb8.A03)).A02(c0x0, fbUserSession5, new C35146GlL(2, fox, fbUserSession5, threadSummary, c32762Fb8), threadSummary, null);
                    function0.invoke();
                    if (reqContextA04 != null) {
                        reqContextA04.close();
                    }
                    i = -346345096;
                    break;
                } finally {
                }
        }
        C0DX.A0B(i, iA05);
    }
}
