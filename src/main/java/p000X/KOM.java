package p000X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.aibot.promptsheet.event.MetaAiAutoSendPromptSheetEvent;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.composer.polls.events.ActivatePollCreation;
import com.facebook.xapp.messaging.composer.text.event.ReplaceTextEvent;
import com.facebook.xapp.messaging.generatedsticker.fragment.GeneratedStickersSearchFragment;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.messaging.contextualtask.model.ContextualTaskParams;
import com.meta.metaai.messaging.contextualtask.model.Task;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KOM implements InterfaceC44492KxZ {

    /* renamed from: $t */
    public final int f2459$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    @NeverInline
    public KOM(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        this.f2459$t = i;
        this.A05 = obj;
        this.A01 = obj5;
        this.A04 = obj4;
        this.A03 = obj3;
        this.A02 = obj2;
        this.A00 = obj6;
    }

    @Override // p000X.InterfaceC44492KxZ
    public void onFailure(Throwable th) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC44492KxZ
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        ActivatePollCreation activatePollCreation;
        if (this.f2459$t == 0) {
            C200109dD c200109dD = (C200109dD) obj;
            C24750yX.A0G(c200109dD, 0);
            ((C39588Ire) this.A03).A03.invoke();
            FbUserSession fbUserSession = (FbUserSession) this.A01;
            View view = (View) this.A05;
            FragmentActivity fragmentActivity = (FragmentActivity) this.A02;
            C0X0 c0x0BH4 = fragmentActivity.BH4();
            C24750yX.A0C(c0x0BH4);
            AbstractC204149mZ.A00(fragmentActivity, view, c0x0BH4, fbUserSession, (ThreadKey) this.A04, (MigColorScheme) this.A00, c200109dD.A00, c200109dD.A01);
            return;
        }
        AbstractC40140J2e abstractC40140J2e = (AbstractC40140J2e) obj;
        C24750yX.A0G(abstractC40140J2e, 0);
        Object obj2 = this.A05;
        MigColorScheme migColorScheme = (MigColorScheme) this.A01;
        ThreadKey threadKey = (ThreadKey) this.A04;
        FbUserSession fbUserSession2 = (FbUserSession) this.A03;
        FragmentActivity fragmentActivity2 = (FragmentActivity) this.A02;
        C4H5 c4h5 = (C4H5) this.A00;
        AbstractC93764aE.A0j(0, obj2, migColorScheme, threadKey);
        C24750yX.A0G(fragmentActivity2, 5);
        C24750yX.A0G(c4h5, 6);
        if (abstractC40140J2e instanceof C39588Ire) {
            C39588Ire c39588Ire = (C39588Ire) abstractC40140J2e;
            String str = c39588Ire.A02;
            if (str == null) {
                str = c39588Ire.A01;
            }
            switch (c39588Ire.A00.intValue()) {
                case 7:
                    G00 g00A00 = GRJ.A00(fragmentActivity2, fbUserSession2, threadKey);
                    Task.AnalyzeMessages analyzeMessages = Task.AnalyzeMessages.A00;
                    long j = g00A00.A00;
                    boolean zA0q = ThreadKey.A0q(threadKey);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C17700kr c17700kr = C17700kr.A00;
                    C24750yX.A0G(analyzeMessages, 1);
                    C24750yX.A0G(c17700kr, 6);
                    ContextualTaskParams contextualTaskParams = new ContextualTaskParams();
                    contextualTaskParams.A03 = analyzeMessages;
                    contextualTaskParams.A01 = j;
                    contextualTaskParams.A07 = zA0q;
                    contextualTaskParams.A02 = jCurrentTimeMillis;
                    contextualTaskParams.A00 = 50;
                    contextualTaskParams.A06 = c17700kr;
                    contextualTaskParams.A05 = "One sec, pulling some insights together";
                    contextualTaskParams.A04 = C0RG.A1O;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C39661Isp c39661Isp = new C39661Isp(fbUserSession2, C0RG.A00, 16);
                    c39661Isp.A00 = fbUserSession2;
                    c39661Isp.A01 = contextualTaskParams;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC41147Jcw.A01(fragmentActivity2, fragmentActivity2, null, null, c39661Isp, "CONTEXTUAL_TASK_IMPLEMENTATION", true);
                    return;
                case 8:
                case 9:
                    String str2 = c39588Ire.A01;
                    Integer num = C0RG.A01;
                    String strA0n = AbstractC93744aC.A0n(threadKey);
                    String str3 = ThreadKey.A0q(threadKey) ? "ONE_TO_ONE" : "GROUP";
                    AbstractC93764aE.A0k(2, str2, str, num);
                    C39668Isw c39668Isw = new C39668Isw(fbUserSession2, C0RG.A00, 16);
                    c39668Isw.A00 = fbUserSession2;
                    c39668Isw.A02 = str2;
                    c39668Isw.A03 = str;
                    c39668Isw.A01 = num;
                    c39668Isw.A04 = strA0n;
                    c39668Isw.A05 = str3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC41147Jcw.A01(fragmentActivity2, fragmentActivity2, null, new KOO(c39588Ire, c4h5, 3), c39668Isw, "DEP_ASK_META_AI_IMPLEMENTATION", true);
                    return;
                case 10:
                    c39588Ire.A03.invoke();
                    String str4 = c39588Ire.A01;
                    C24750yX.A0G(str4, 1);
                    MetaAiAutoSendPromptSheetEvent metaAiAutoSendPromptSheetEvent = new MetaAiAutoSendPromptSheetEvent();
                    metaAiAutoSendPromptSheetEvent.A00 = str4;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    activatePollCreation = metaAiAutoSendPromptSheetEvent;
                    break;
                case 11:
                    ImagineSource imagineSource = ImagineSource.A0w;
                    String strA0i = C18P.A0i();
                    String strA0e = C18O.A0e();
                    AbstractC42014Jtp.A02(fragmentActivity2, fbUserSession2, new ImagineCanvasParams(null, ImageAspectRatio.A03, imagineSource, null, new MetaAILoggingParams(EnumC40066Izg.MISC, null, strA0e, strA0i, null, null, null, null, null, null, null), null, null, null, strA0e, strA0i, null, null, str, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, false), new KO1(fbUserSession2), new KOO(c39588Ire, c4h5, 4), C43887Kmx.A00);
                    return;
                case 12:
                    AJu aJu = new AJu(fbUserSession2, (BlueServiceOperationFactory) AbstractC272018e.A05(65947), EnumC147146tj.A07);
                    GeneratedStickersSearchFragment generatedStickersSearchFragmentA00 = AbstractC26600CgP.A00(threadKey, C18O.A0e(), str, true);
                    C0X0 c0x0BH42 = fragmentActivity2.BH4();
                    C24750yX.A0C(c0x0BH42);
                    generatedStickersSearchFragmentA00.A0x(c0x0BH42, "AI_STICKER_DETERMINISTIC_ENTRYPOINT");
                    if (fragmentActivity2 instanceof LifecycleOwner) {
                        c0x0BH42.A1M(new DG8(0, c39588Ire, c4h5, aJu), fragmentActivity2, AbstractC22351AkC.A00(187));
                        return;
                    }
                    return;
                case 13:
                default:
                    return;
                case 14:
                    D8g.A00(fragmentActivity2, threadKey, new C22558And(fragmentActivity2, fbUserSession2, threadKey, c39588Ire, obj2, migColorScheme, str, 3));
                    return;
                case 15:
                    C56772gW c56772gW = new C56772gW();
                    C56762gV c56762gV = InterfaceC56752gU.A00;
                    C33291be c33291be = new C33291be();
                    c33291be.A01 = false;
                    boolean zA1Z = AbstractC22362AkN.A1Z(c33291be, migColorScheme);
                    C56762gV c56762gV2 = C56762gV.A01;
                    c56772gW.A0T = zA1Z ? 1311083613590042L : 1445431836365195L;
                    c56772gW.A0S = 1445431836365195L;
                    AbstractC26362CcE.A00(threadKey, new ThreadThemeInfo(c56772gW), C18O.A0e(), str, new C21742AZd(c39588Ire, 35), false, true, false, false).A0x(fragmentActivity2.BH4(), "DETERMINISTIC_ENTRYPOINT_THEME_AI_SELECTION");
                    return;
                case 16:
                    C24750yX.A0G(str, 0);
                    ReplaceTextEvent replaceTextEvent = new ReplaceTextEvent();
                    replaceTextEvent.A00 = str;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c4h5.ARf(replaceTextEvent);
                    c39588Ire.A03.invoke();
                    return;
            }
        } else {
            if (abstractC40140J2e instanceof C39590Irg) {
                C39590Irg c39590Irg = (C39590Irg) abstractC40140J2e;
                int iIntValue = c39590Irg.A00.intValue();
                if (iIntValue == 8 || iIntValue == 9) {
                    c39590Irg.A05.invoke();
                    AbstractC42681u7.A02(null, null, new C29053DmF(fragmentActivity2, fbUserSession2, c39590Irg.A04, null, 31), AbstractC93754aD.A10(), 3);
                    return;
                }
                if (iIntValue == 10) {
                    c39590Irg.A05.invoke();
                    AbstractC26432CdN.A00(c4h5, c39590Irg.A04);
                    return;
                }
                if (iIntValue == 11) {
                    String str5 = c39590Irg.A04;
                    Integer num2 = C0RG.A00;
                    String str6 = c39590Irg.A03;
                    String strA0n2 = AbstractC93744aC.A0n(threadKey);
                    boolean zA1L = threadKey.A1L();
                    String str7 = c39590Irg.A01;
                    String str8 = c39590Irg.A02;
                    C22383Akj c22383Akj = new C22383Akj(34, c4h5, c39590Irg);
                    C22554AnZ c22554AnZ = new C22554AnZ(fragmentActivity2, 14);
                    C18Q.A0W(str5, num2, str6);
                    C18O.A1P(str7, 6, str8);
                    C40347JAq c40347JAq = new C40347JAq();
                    c40347JAq.A01 = str5;
                    c40347JAq.A00 = num2;
                    c40347JAq.A04 = str6;
                    c40347JAq.A05 = strA0n2;
                    c40347JAq.A08 = zA1L;
                    c40347JAq.A02 = str7;
                    c40347JAq.A03 = str8;
                    c40347JAq.A07 = c22383Akj;
                    c40347JAq.A06 = c22554AnZ;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C39660Iso c39660Iso = new C39660Iso(fbUserSession2, C0RG.A0N, 48);
                    c39660Iso.A00 = fbUserSession2;
                    c39660Iso.A01 = c40347JAq;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC41147Jcw.A01(fragmentActivity2, null, null, null, c39660Iso, "AI_MEDIA_IMPLEMENTATION", false);
                    return;
                }
                return;
            }
            if (!(abstractC40140J2e instanceof C39589Irf)) {
                throw C18N.A16();
            }
            C39589Irf c39589Irf = (C39589Irf) abstractC40140J2e;
            c39589Irf.A04.invoke();
            J9V j9v = c39589Irf.A00;
            activatePollCreation = new ActivatePollCreation(j9v.A00, j9v.A01);
        }
        c4h5.ARf(activatePollCreation);
    }
}
