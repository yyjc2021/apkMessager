package p000X;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.MenuItem;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.cowatch.intent.model.CowatchShareModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.nativepagereply.savedreplies.model.SavedReplyItem;
import com.facebook.messaging.wellbeing.harmfulcontent.forward.ratelimit.common.data.ForwardRateLimitInfo;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GwE implements S2B {

    /* renamed from: $t */
    public final int f1943$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    public GwE(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        this.f1943$t = i;
        this.A05 = obj6;
        this.A02 = obj3;
        this.A00 = obj;
        this.A03 = obj5;
        this.A01 = obj4;
        this.A04 = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v10, types: [boolean, int] */
    @Override // p000X.S2B
    public final void onClick(View view) {
        EOX eoxA01;
        InterfaceC44202Ksk tyb;
        switch (this.f1943$t) {
            case 0:
                C24750yX.A0G(view, 0);
                C41681s6 c41681s6 = (C41681s6) this.A02;
                MigColorScheme migColorScheme = (MigColorScheme) this.A01;
                ThreadSummary threadSummary = (ThreadSummary) this.A05;
                CallerContext callerContext = (CallerContext) this.A00;
                C0X0 c0x0 = (C0X0) this.A04;
                FbUserSession fbUserSession = (FbUserSession) this.A03;
                eoxA01 = ((GQ3) AbstractC272018e.A05(68400)).A01(view, migColorScheme);
                K2O k2o = eoxA01.A04;
                C24750yX.A0C(k2o);
                T9y t9y = (T9y) C1Y5.A00("com_facebook_messaging_communitymessaging_plugins_interfaces_manageinboxitemactions_ManageInboxItemActionsInterfaceSpec", "ActionItems", new Object[]{c41681s6.A0C, AbstractC44921yC.A00(view), c0x0, threadSummary, callerContext, fbUserSession});
                SeC seC = new SeC();
                seC.A00 = t9y;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                TLO tlo = t9y.A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                C1YE c1ye = tlo.A0A;
                c1ye.A05("messaging.communitymessaging.manageinboxitemactions.ManageInboxItemActionsInterfaceSpec", "getManageChannelItems");
                try {
                    int i = tlo.A00;
                    int i2 = i;
                    if (i == -1) {
                        ?? A1N = AnonymousClass001.A1N(TLO.A01(tlo) ? 1 : 0);
                        int i3 = A1N;
                        if (TLO.A00(tlo)) {
                            i3 = A1N + 1;
                        }
                        tlo.A00 = i3;
                        i2 = i3;
                    }
                    ArrayList arrayListA0u = AnonymousClass001.A0u(i2);
                    if (TLO.A01(tlo)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04(AbstractC56223RyW.A00(175), "getManageChannelItems");
                        try {
                            try {
                                String string = tlo.A08.A00.getString(2132021910);
                                C2N6.A07(string, "title");
                                FgI fgI = new FgI();
                                fgI.A01 = null;
                                fgI.A00 = 1;
                                C2N6.A07(string, "title");
                                fgI.A02 = string;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0u.add(fgI);
                                C18P.A18(c1ye);
                            } finally {
                                C18P.A18(c1ye);
                            }
                        } catch (Exception e) {
                            throw e;
                        }
                    }
                    if (TLO.A00(tlo)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04(AbstractC56223RyW.A00(174), "getManageChannelItems");
                        String string2 = tlo.A07.A00.getString(2132021530);
                        C2N6.A07(string2, "title");
                        EnumC84673wg enumC84673wg = EnumC84673wg.A08;
                        FgI fgI2 = new FgI();
                        fgI2.A01 = enumC84673wg;
                        fgI2.A00 = 2;
                        C2N6.A07(string2, "title");
                        fgI2.A02 = string2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0u.add(fgI2);
                    }
                    while (true) {
                        int size = arrayListA0u.size();
                        int i4 = tlo.A00;
                        int i5 = i4;
                        if (i4 == -1) {
                            ?? A1N2 = AnonymousClass001.A1N(TLO.A01(tlo) ? 1 : 0);
                            int i6 = A1N2;
                            if (TLO.A00(tlo)) {
                                i6 = A1N2 + 1;
                            }
                            tlo.A00 = i6;
                            i5 = i6;
                        }
                        if (size >= i5) {
                            c1ye.A00();
                            Iterator it = arrayListA0u.iterator();
                            while (it.hasNext()) {
                                FgI fgI3 = (FgI) it.next();
                                String str = fgI3.A02;
                                C24750yX.A0C(str);
                                U9Q u9q = fgI3.A01;
                                if (u9q != null) {
                                    SpannableString spannableString = new SpannableString(str);
                                    spannableString.setSpan(new ForegroundColorSpan(migColorScheme.CsG(u9q)), 0, str.length(), 18);
                                    str = spannableString;
                                }
                                MenuItem menuItemAdd = k2o.add(0, fgI3.A00, 0, str);
                                C24750yX.A0F(menuItemAdd);
                                CharSequence title = menuItemAdd.getTitle();
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append((Object) title);
                                menuItemAdd.setContentDescription(AnonymousClass001.A0e(" Button", sbA0k));
                            }
                            tyb = new TYB(seC, 0);
                            break;
                        } else {
                            arrayListA0u.add(null);
                        }
                    }
                } catch (Throwable th) {
                    c1ye.A00();
                    throw th;
                }
            case 1:
                C24750yX.A0G(view, 0);
                Object obj = this.A01;
                Object obj2 = this.A02;
                Object obj3 = this.A03;
                Object obj4 = this.A04;
                MigColorScheme migColorScheme2 = (MigColorScheme) this.A00;
                Object obj5 = this.A05;
                AbstractC272018e.A05(68400);
                eoxA01 = GQ3.A00(view, migColorScheme2, 5);
                eoxA01.A02().inflate(R.menu._name_removed__res_0x7f0f0010, eoxA01.A04);
                tyb = new C27944DFr(1, obj, obj3, obj2, obj4, obj5);
                break;
            case 2:
                C31969EwZ c31969EwZ = (C31969EwZ) this.A05;
                InterfaceC881248q interfaceC881248q = (InterfaceC881248q) this.A03;
                long j = ((SavedReplyItem) this.A00).A00;
                Object obj6 = this.A01;
                Object obj7 = this.A04;
                AbstractC272018e.A05(68401);
                Context contextA00 = C41681s6.A00(interfaceC881248q.AgU());
                MigColorScheme migColorScheme3 = c31969EwZ.A03;
                C24750yX.A0I(contextA00, migColorScheme3);
                C23061AwO c23061AwO = new C23061AwO(contextA00, migColorScheme3);
                c23061AwO.A04();
                c23061AwO.A0M(2132034620);
                c23061AwO.A05(2132025970);
                c23061AwO.A0D(new GTY(1, j, obj7, obj6), 2132021600);
                c23061AwO.A07(GU4.A00);
                c23061AwO.A03();
                ((C27506CwL) this.A02).A00();
                return;
            case 3:
                FZ1 fz1 = (FZ1) C273418w.A0D(((C32891FeB) this.A05).A02);
                FbUserSession fbUserSession2 = (FbUserSession) this.A02;
                Object obj8 = this.A00;
                ThreadKey threadKey = (ThreadKey) this.A03;
                String str2 = ((CowatchShareModel) this.A01).A03;
                Object obj9 = this.A04;
                C24750yX.A0G(str2, 3);
                FWy fWy = (FWy) C273418w.A0D(fz1.A02);
                String strA0g = C18O.A0g(threadKey);
                ED8 ed8A00 = ED8.A00(obj9, obj8, 15);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str2, "media_id");
                C06T.A00(c06tA0Q, "fb", AbstractC44809L6o.A00(2));
                C06T.A00(c06tA0Q, strA0g, "thread_id");
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
                C1E6.A0C(fWy.A01, ed8A00, ECI.A0p(C1O9.A02(fbUserSession2), C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C30898Edn.class, "CoWatchSendXmaMutation", null, "input", "fbandroid", -1420751544, 32, 2256237713L, 2256237713L, false, true)), 1055339481777596L));
                return;
            default:
                C34133G8k c34133G8k = (C34133G8k) AbstractC272018e.A05(99881);
                FbUserSession fbUserSession3 = (FbUserSession) this.A03;
                ForwardRateLimitInfo forwardRateLimitInfo = (ForwardRateLimitInfo) this.A04;
                long j2 = forwardRateLimitInfo.A00;
                ThreadKey threadKey2 = (ThreadKey) this.A05;
                C1NF c1nf = (C1NF) C273418w.A03(c34133G8k.A00);
                C1OD c1od = C1OD.A02;
                C56332fO c56332fOA0I = ECF.A0I(C1NF.A00(c1nf, c1od, "mwb_forwarding_limit_reached_disabled_send_button_tapped"), 171);
                if (C0JZ.A00(c56332fOA0I)) {
                    ECL.A0H(c56332fOA0I, threadKey2, j2);
                }
                C34054G2e c34054G2e = (C34054G2e) AbstractC165617oR.A0o(this.A02);
                Context context = (Context) this.A01;
                MigColorScheme migColorScheme4 = (MigColorScheme) this.A00;
                String strA0t = C18N.A0t(context, 2132022852);
                String str3 = forwardRateLimitInfo.A01;
                String str4 = forwardRateLimitInfo.A02;
                C273418w.A0G(c34054G2e.A02);
                C23061AwO c23061AwO2 = new C23061AwO(context, migColorScheme4);
                c23061AwO2.A0P(strA0t);
                c23061AwO2.A0J(str3);
                c23061AwO2.A0G(new DBY(1, j2, fbUserSession3, c34054G2e, threadKey2), context.getString(android.R.string.ok));
                c23061AwO2.A0E(new DialogInterfaceOnClickListenerC34451GTf(context, fbUserSession3, threadKey2, c34054G2e, str4, j2), context.getString(2132035522));
                c23061AwO2.A03();
                C56332fO c56332fOA0I2 = ECF.A0I(AbstractC93734aB.A0K(c1od, C273418w.A03(((C34133G8k) C273418w.A0D(c34054G2e.A00)).A00), "mwb_forwarding_limit_reached_dialog_shown"), 170);
                if (C0JZ.A00(c56332fOA0I2)) {
                    ECL.A0H(c56332fOA0I2, threadKey2, j2);
                    return;
                }
                return;
        }
        eoxA01.A01 = tyb;
        eoxA01.A01();
    }
}
