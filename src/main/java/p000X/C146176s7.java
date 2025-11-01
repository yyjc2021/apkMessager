package p000X;

import android.content.Context;
import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.litho.sections.p019fb.fragment.LoggingConfiguration;
import com.facebook.messaging.composer.stax.theme.model.MigComposerColorTheme;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewQuickReplyTrayParamsMetadata;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.datasource.event.DataSourceComposerEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadpre.events.events.common.composer.ComposerCreateViewEnd;
import com.facebook.xapp.messaging.threadpre.events.events.common.composer.ComposerCreateViewStart;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.meta.metaai.imagine.model.PromptParams;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.6s7 */
/* loaded from: classes4.dex */
public final class C146176s7 {
    public C73I A00;
    public final C273418w A02 = C273518x.A00(68568);
    public final C273418w A01 = C273518x.A00(68586);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:238:0x06ac A[Catch: all -> 0x0926, TryCatch #0 {all -> 0x0926, blocks: (B:154:0x003c, B:156:0x0075, B:157:0x007e, B:159:0x0087, B:161:0x0096, B:166:0x00c6, B:168:0x00e0, B:170:0x00e6, B:176:0x0194, B:200:0x03cd, B:202:0x0416, B:204:0x041c, B:206:0x0422, B:208:0x0428, B:210:0x042e, B:280:0x08a7, B:282:0x08ad, B:283:0x08b4, B:290:0x08ff, B:294:0x091f, B:295:0x0925, B:279:0x08a0, B:175:0x0192, B:177:0x020b, B:179:0x0211, B:181:0x0217, B:183:0x021d, B:185:0x0223, B:187:0x0229, B:189:0x034a, B:190:0x034f, B:192:0x035b, B:193:0x0360, B:195:0x038e, B:196:0x0390, B:198:0x03c9, B:199:0x03cb, B:215:0x043c, B:217:0x0442, B:218:0x04cc, B:219:0x04d7, B:221:0x04dd, B:222:0x04e2, B:227:0x066b, B:229:0x0683, B:231:0x0689, B:232:0x0692, B:237:0x06a9, B:239:0x06b2, B:241:0x06bf, B:246:0x06d5, B:248:0x06f1, B:249:0x06f6, B:252:0x07a6, B:255:0x07bf, B:258:0x07ce, B:261:0x07de, B:264:0x0822, B:269:0x0835, B:273:0x084c, B:275:0x0896, B:276:0x0898, B:272:0x084a, B:250:0x0797, B:243:0x06cd, B:233:0x0697, B:235:0x069d, B:238:0x06ac, B:223:0x0657, B:163:0x00a5, B:165:0x00b1, B:173:0x0189, B:284:0x08d9, B:287:0x08f3, B:289:0x08f7), top: B:299:0x003c, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x06bf A[Catch: all -> 0x0926, TryCatch #0 {all -> 0x0926, blocks: (B:154:0x003c, B:156:0x0075, B:157:0x007e, B:159:0x0087, B:161:0x0096, B:166:0x00c6, B:168:0x00e0, B:170:0x00e6, B:176:0x0194, B:200:0x03cd, B:202:0x0416, B:204:0x041c, B:206:0x0422, B:208:0x0428, B:210:0x042e, B:280:0x08a7, B:282:0x08ad, B:283:0x08b4, B:290:0x08ff, B:294:0x091f, B:295:0x0925, B:279:0x08a0, B:175:0x0192, B:177:0x020b, B:179:0x0211, B:181:0x0217, B:183:0x021d, B:185:0x0223, B:187:0x0229, B:189:0x034a, B:190:0x034f, B:192:0x035b, B:193:0x0360, B:195:0x038e, B:196:0x0390, B:198:0x03c9, B:199:0x03cb, B:215:0x043c, B:217:0x0442, B:218:0x04cc, B:219:0x04d7, B:221:0x04dd, B:222:0x04e2, B:227:0x066b, B:229:0x0683, B:231:0x0689, B:232:0x0692, B:237:0x06a9, B:239:0x06b2, B:241:0x06bf, B:246:0x06d5, B:248:0x06f1, B:249:0x06f6, B:252:0x07a6, B:255:0x07bf, B:258:0x07ce, B:261:0x07de, B:264:0x0822, B:269:0x0835, B:273:0x084c, B:275:0x0896, B:276:0x0898, B:272:0x084a, B:250:0x0797, B:243:0x06cd, B:233:0x0697, B:235:0x069d, B:238:0x06ac, B:223:0x0657, B:163:0x00a5, B:165:0x00b1, B:173:0x0189, B:284:0x08d9, B:287:0x08f3, B:289:0x08f7), top: B:299:0x003c, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x06cd A[Catch: all -> 0x0926, TryCatch #0 {all -> 0x0926, blocks: (B:154:0x003c, B:156:0x0075, B:157:0x007e, B:159:0x0087, B:161:0x0096, B:166:0x00c6, B:168:0x00e0, B:170:0x00e6, B:176:0x0194, B:200:0x03cd, B:202:0x0416, B:204:0x041c, B:206:0x0422, B:208:0x0428, B:210:0x042e, B:280:0x08a7, B:282:0x08ad, B:283:0x08b4, B:290:0x08ff, B:294:0x091f, B:295:0x0925, B:279:0x08a0, B:175:0x0192, B:177:0x020b, B:179:0x0211, B:181:0x0217, B:183:0x021d, B:185:0x0223, B:187:0x0229, B:189:0x034a, B:190:0x034f, B:192:0x035b, B:193:0x0360, B:195:0x038e, B:196:0x0390, B:198:0x03c9, B:199:0x03cb, B:215:0x043c, B:217:0x0442, B:218:0x04cc, B:219:0x04d7, B:221:0x04dd, B:222:0x04e2, B:227:0x066b, B:229:0x0683, B:231:0x0689, B:232:0x0692, B:237:0x06a9, B:239:0x06b2, B:241:0x06bf, B:246:0x06d5, B:248:0x06f1, B:249:0x06f6, B:252:0x07a6, B:255:0x07bf, B:258:0x07ce, B:261:0x07de, B:264:0x0822, B:269:0x0835, B:273:0x084c, B:275:0x0896, B:276:0x0898, B:272:0x084a, B:250:0x0797, B:243:0x06cd, B:233:0x0697, B:235:0x069d, B:238:0x06ac, B:223:0x0657, B:163:0x00a5, B:165:0x00b1, B:173:0x0189, B:284:0x08d9, B:287:0x08f3, B:289:0x08f7), top: B:299:0x003c, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:245:0x06d4  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x06f1 A[Catch: all -> 0x0926, TryCatch #0 {all -> 0x0926, blocks: (B:154:0x003c, B:156:0x0075, B:157:0x007e, B:159:0x0087, B:161:0x0096, B:166:0x00c6, B:168:0x00e0, B:170:0x00e6, B:176:0x0194, B:200:0x03cd, B:202:0x0416, B:204:0x041c, B:206:0x0422, B:208:0x0428, B:210:0x042e, B:280:0x08a7, B:282:0x08ad, B:283:0x08b4, B:290:0x08ff, B:294:0x091f, B:295:0x0925, B:279:0x08a0, B:175:0x0192, B:177:0x020b, B:179:0x0211, B:181:0x0217, B:183:0x021d, B:185:0x0223, B:187:0x0229, B:189:0x034a, B:190:0x034f, B:192:0x035b, B:193:0x0360, B:195:0x038e, B:196:0x0390, B:198:0x03c9, B:199:0x03cb, B:215:0x043c, B:217:0x0442, B:218:0x04cc, B:219:0x04d7, B:221:0x04dd, B:222:0x04e2, B:227:0x066b, B:229:0x0683, B:231:0x0689, B:232:0x0692, B:237:0x06a9, B:239:0x06b2, B:241:0x06bf, B:246:0x06d5, B:248:0x06f1, B:249:0x06f6, B:252:0x07a6, B:255:0x07bf, B:258:0x07ce, B:261:0x07de, B:264:0x0822, B:269:0x0835, B:273:0x084c, B:275:0x0896, B:276:0x0898, B:272:0x084a, B:250:0x0797, B:243:0x06cd, B:233:0x0697, B:235:0x069d, B:238:0x06ac, B:223:0x0657, B:163:0x00a5, B:165:0x00b1, B:173:0x0189, B:284:0x08d9, B:287:0x08f3, B:289:0x08f7), top: B:299:0x003c, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0797 A[Catch: all -> 0x0926, TryCatch #0 {all -> 0x0926, blocks: (B:154:0x003c, B:156:0x0075, B:157:0x007e, B:159:0x0087, B:161:0x0096, B:166:0x00c6, B:168:0x00e0, B:170:0x00e6, B:176:0x0194, B:200:0x03cd, B:202:0x0416, B:204:0x041c, B:206:0x0422, B:208:0x0428, B:210:0x042e, B:280:0x08a7, B:282:0x08ad, B:283:0x08b4, B:290:0x08ff, B:294:0x091f, B:295:0x0925, B:279:0x08a0, B:175:0x0192, B:177:0x020b, B:179:0x0211, B:181:0x0217, B:183:0x021d, B:185:0x0223, B:187:0x0229, B:189:0x034a, B:190:0x034f, B:192:0x035b, B:193:0x0360, B:195:0x038e, B:196:0x0390, B:198:0x03c9, B:199:0x03cb, B:215:0x043c, B:217:0x0442, B:218:0x04cc, B:219:0x04d7, B:221:0x04dd, B:222:0x04e2, B:227:0x066b, B:229:0x0683, B:231:0x0689, B:232:0x0692, B:237:0x06a9, B:239:0x06b2, B:241:0x06bf, B:246:0x06d5, B:248:0x06f1, B:249:0x06f6, B:252:0x07a6, B:255:0x07bf, B:258:0x07ce, B:261:0x07de, B:264:0x0822, B:269:0x0835, B:273:0x084c, B:275:0x0896, B:276:0x0898, B:272:0x084a, B:250:0x0797, B:243:0x06cd, B:233:0x0697, B:235:0x069d, B:238:0x06ac, B:223:0x0657, B:163:0x00a5, B:165:0x00b1, B:173:0x0189, B:284:0x08d9, B:287:0x08f3, B:289:0x08f7), top: B:299:0x003c, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x07a6 A[Catch: all -> 0x0926, TryCatch #0 {all -> 0x0926, blocks: (B:154:0x003c, B:156:0x0075, B:157:0x007e, B:159:0x0087, B:161:0x0096, B:166:0x00c6, B:168:0x00e0, B:170:0x00e6, B:176:0x0194, B:200:0x03cd, B:202:0x0416, B:204:0x041c, B:206:0x0422, B:208:0x0428, B:210:0x042e, B:280:0x08a7, B:282:0x08ad, B:283:0x08b4, B:290:0x08ff, B:294:0x091f, B:295:0x0925, B:279:0x08a0, B:175:0x0192, B:177:0x020b, B:179:0x0211, B:181:0x0217, B:183:0x021d, B:185:0x0223, B:187:0x0229, B:189:0x034a, B:190:0x034f, B:192:0x035b, B:193:0x0360, B:195:0x038e, B:196:0x0390, B:198:0x03c9, B:199:0x03cb, B:215:0x043c, B:217:0x0442, B:218:0x04cc, B:219:0x04d7, B:221:0x04dd, B:222:0x04e2, B:227:0x066b, B:229:0x0683, B:231:0x0689, B:232:0x0692, B:237:0x06a9, B:239:0x06b2, B:241:0x06bf, B:246:0x06d5, B:248:0x06f1, B:249:0x06f6, B:252:0x07a6, B:255:0x07bf, B:258:0x07ce, B:261:0x07de, B:264:0x0822, B:269:0x0835, B:273:0x084c, B:275:0x0896, B:276:0x0898, B:272:0x084a, B:250:0x0797, B:243:0x06cd, B:233:0x0697, B:235:0x069d, B:238:0x06ac, B:223:0x0657, B:163:0x00a5, B:165:0x00b1, B:173:0x0189, B:284:0x08d9, B:287:0x08f3, B:289:0x08f7), top: B:299:0x003c, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x07be  */
    /* JADX WARN: Type inference failed for: r4v122, types: [X.6tA] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final LithoView A00(final Context context, Bundle bundle, FrameLayout frameLayout, Fragment fragment, final FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, InterfaceC22212Ahp interfaceC22212Ahp, C6BA c6ba, InterfaceC30163EAx interfaceC30163EAx, InterfaceC144396ol interfaceC144396ol, InterfaceC30097E8j interfaceC30097E8j, InterfaceC30152EAm interfaceC30152EAm, EB6 eb6, C137236bs c137236bs, C143526nJ c143526nJ, HeterogeneousMap heterogeneousMap, MailboxThreadSourceKey mailboxThreadSourceKey, InterfaceC22242AiM interfaceC22242AiM, String str, int i) {
        LithoView lithoView;
        Function1[] function1Arr;
        boolean zA15;
        InterfaceC146526si interfaceC146526si;
        InterfaceC90164Io interfaceC90164IoA0Q;
        long j;
        C140636i0 c140636i0;
        C24750yX.A0G(c6ba, 3);
        AbstractC93754aD.A1M(fbUserSession, fragment);
        AbstractC93744aC.A1L(c143526nJ, 8, abstractC90674Kz);
        C24750yX.A0G(str, 12);
        C24750yX.A0G(interfaceC22212Ahp, 13);
        C24750yX.A0G(interfaceC22242AiM, 19);
        C02M.A05("ComposerViewCreator.createView", -1363508476);
        try {
            ThreadKey threadKey = mailboxThreadSourceKey.A00;
            C24750yX.A0G(threadKey, 1);
            C25W.A01(null, new ComposerCreateViewStart(C18O.A03(threadKey)));
            C41681s6 c41681s6 = new C41681s6(context);
            C0M4 c0m4 = this.A01.A00;
            if (C18N.A1X(C1CO.A09(c0m4), 36325549195680360L)) {
                C56565SHw c56565SHw = new C56565SHw(c41681s6);
                c56565SHw.A02 = true;
                c56565SHw.A03 = true;
                lithoView = c56565SHw;
            } else {
                lithoView = new LithoView(c41681s6);
            }
            c0m4.get();
            if (C1CO.A0C(36325549195680360L) || (C18N.A1X(C1CO.A09(c0m4), 36325549195942507L) && !C18N.A1X(C1CO.A08(), 36325549196532334L))) {
                lithoView.A11(new C479929i());
                ComponentTree componentTree = lithoView.A00;
                if (componentTree != null) {
                    componentTree.A0R((C6F5) ((C1723583c) C273418w.A0D(this.A02)).A00.getValue());
                }
            }
            AbstractC272018e.A05(68726);
            if (C1CL.A02(fbUserSession).mIsPageContext && !threadKey.A18()) {
                ImmutableSet immutableSet = AbstractC22421AlL.A1Z;
                C146226sD c146226sD = new C146226sD();
                C4r c4r = new C4r(context, bundle, frameLayout, fragment, fbUserSession, abstractC90674Kz, c41681s6, lithoView, interfaceC22212Ahp, c6ba, (C141616ju) C272118f.A01(69237), eb6, c143526nJ, new C146306sM(), c146226sD, null, heterogeneousMap, mailboxThreadSourceKey, new C159817eQ(), str, null, null);
                c4r.A00 = context;
                c4r.A0C = c41681s6;
                c4r.A0M = c137236bs;
                c4r.A0J = c6ba;
                c4r.A0D = lithoView;
                c4r.A0Q = mailboxThreadSourceKey;
                c4r.A05 = fbUserSession;
                c4r.A03 = fragment;
                c4r.A02 = frameLayout;
                c4r.A0N = c143526nJ;
                c4r.A0P = heterogeneousMap;
                c4r.A06 = abstractC90674Kz;
                c4r.A0F = interfaceC22212Ahp;
                c4r.A01 = bundle;
                c4r.A0K = interfaceC30152EAm;
                c4r.A0L = eb6;
                c4r.A0O = c146226sD;
                c4r.A0B = C273518x.A00(66068);
                c4r.A0S = new C149536xs(new C22382Aki(c4r, 15));
                C0X0 childFragmentManager = fragment.getChildFragmentManager();
                C24750yX.A0C(childFragmentManager);
                c4r.A04 = childFragmentManager;
                C125525vW c125525vW = (C125525vW) AbstractC272018e.A05(82808);
                c4r.A0G = c125525vW;
                ThreadKey threadKey2 = c4r.A0a;
                c4r.A0H = new C142436lS(c125525vW.A05(threadKey2, c4r.A11() ? null : AbstractC22421AlL.A1Z), C160437fV.A00);
                c4r.A09 = C273518x.A00(83233);
                c4r.A0A = C273518x.A00(67118);
                c4r.A07 = C273318u.A00(69120);
                MigColorScheme migColorScheme = ((MigComposerColorTheme) c4r.A15.getValue()).A03;
                C24750yX.A0C(migColorScheme);
                c4r.A0E = new C146776t8(context, (C146766t7) c4r.A07.A00.get(), threadKey2, migColorScheme);
                c4r.A08 = C273318u.A01(context, 98777);
                AJc aJc = new AJc();
                aJc.A01 = fbUserSession;
                aJc.A00 = fragment;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c4r.A0I = aJc;
                c4r.A0R = new C22473AmD(c4r, 1);
                c4r.A0T = AnonymousClass016.A00(C0RG.A0C, new C22382Aki(c4r, 16));
                c140636i0 = c4r;
            } else if (ThreadKey.A0Y(threadKey) || ThreadKey.A0r(threadKey) || threadKey.A1H() || threadKey.A1V()) {
                InterfaceC163937lJ aJd = threadKey.A1H() ? new AJd() : new C146226sD();
                ImmutableSet immutableSet2 = AbstractC22421AlL.A1Z;
                C141616ju c141616ju = (C141616ju) C272118f.A01(69237);
                AbstractC272018e.A05(82082);
                final int dimensionPixelSize = c41681s6.A0C.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19009c);
                final C140636i0 c140636i02 = new C140636i0(context, bundle, frameLayout, fragment, fbUserSession, abstractC90674Kz, c41681s6, lithoView, interfaceC22212Ahp, c6ba, c141616ju, eb6, c143526nJ, new C146306sM(), aJd, new AbstractC22422AlM(fbUserSession, dimensionPixelSize) { // from class: X.6sE
                    public final FbUserSession A00;

                    {
                        super(dimensionPixelSize);
                        this.A00 = fbUserSession;
                    }

                    @Override // p000X.AbstractC22422AlM
                    public boolean A00() {
                        return true;
                    }

                    @Override // p000X.AbstractC22422AlM
                    public boolean A01() {
                        return true;
                    }

                    @Override // p000X.AbstractC22422AlM
                    public boolean A02(FbUserSession fbUserSession2, CKJ ckj) {
                        InterfaceC90164Io interfaceC90164IoA09;
                        long j2;
                        C24750yX.A0G(fbUserSession2, 0);
                        if (ckj == null) {
                            return false;
                        }
                        int iOrdinal = ckj.ordinal();
                        if (iOrdinal == 3) {
                            interfaceC90164IoA09 = C273418w.A09(this.A02);
                            j2 = 36320725946811131L;
                        } else if (iOrdinal == 2) {
                            interfaceC90164IoA09 = C273418w.A09(this.A02);
                            j2 = 36320725946876668L;
                        } else {
                            if (iOrdinal != 0 && iOrdinal != 5 && iOrdinal != 4) {
                                return false;
                            }
                            interfaceC90164IoA09 = C273418w.A09(this.A02);
                            j2 = 36320725946483447L;
                        }
                        return C18N.A1X(interfaceC90164IoA09, j2);
                    }
                }, heterogeneousMap, mailboxThreadSourceKey, interfaceC22242AiM, str, AnonymousClass016.A01(new C22382Aki(fbUserSession, 17)), AnonymousClass016.A01(C160447fW.A00));
                c140636i02.A02 = context;
                c140636i02.A0T = c41681s6;
                c140636i02.A0n = c137236bs;
                c140636i02.A0g = c6ba;
                c140636i02.A0U = lithoView;
                c140636i02.A0u = mailboxThreadSourceKey;
                c140636i02.A07 = fbUserSession;
                c140636i02.A05 = fragment;
                c140636i02.A04 = frameLayout;
                c140636i02.A0o = c143526nJ;
                c140636i02.A0s = heterogeneousMap;
                c140636i02.A08 = abstractC90674Kz;
                c140636i02.A00 = i;
                c140636i02.A0X = interfaceC22212Ahp;
                c140636i02.A03 = bundle;
                c140636i02.A0l = interfaceC30152EAm;
                c140636i02.A0m = eb6;
                c140636i02.A0q = aJd;
                c140636i02.A0v = interfaceC22242AiM;
                c140636i02.A0A = C273318u.A00(68497);
                c140636i02.A09 = C273318u.A01(context, 82658);
                c140636i02.A0D = C273518x.A00(83233);
                c140636i02.A0K = C273518x.A00(68692);
                c140636i02.A0E = C273518x.A00(66149);
                c140636i02.A0Q = C273518x.A00(68494);
                c140636i02.A0J = C273518x.A00(68262);
                c140636i02.A0L = C273518x.A00(67118);
                c140636i02.A0F = C273318u.A00(68202);
                c140636i02.A0S = C273518x.A00(68070);
                c140636i02.A0R = C273318u.A00(82908);
                c140636i02.A0N = C273518x.A00(68199);
                c140636i02.A0H = C273518x.A00(68452);
                c140636i02.A0M = C273518x.A00(68683);
                c140636i02.A0C = C273318u.A00(83239);
                c140636i02.A0B = C273318u.A00(69120);
                c140636i02.A0e = (C146576sn) C272118f.A01(147867);
                c140636i02.A0P = C273318u.A00(67730);
                c140636i02.A0O = C273318u.A00(68200);
                C0X0 childFragmentManager2 = fragment.getChildFragmentManager();
                C24750yX.A0C(childFragmentManager2);
                c140636i02.A06 = childFragmentManager2;
                c140636i02.A0G = AbstractC29061Hl.A02(fbUserSession, 68022);
                C34377GKq c34377GKq = (C34377GKq) C272118f.A01(99834);
                c140636i02.A0h = c34377GKq;
                ThreadKey threadKey3 = ((AbstractC22421AlL) c140636i02).A0a;
                boolean zA19 = threadKey3.A19();
                c140636i02.A01 = c34377GKq.A00(zA19);
                c140636i02.A18 = C18N.A1X(C273418w.A09(c140636i02.A0K), zA19 ? 36320476837986704L : 36320476838314385L);
                c140636i02.A1A = true;
                c140636i02.A0I = C273518x.A00(83235);
                boolean z = false;
                if (c140636i02.A10()) {
                    function1Arr = new Function1[]{C5va.A00};
                    c140636i02.A0p = new C125575vc(function1Arr);
                    zA15 = threadKey3.A15();
                    if (!zA15 || ((C146606sq) C273418w.A0D(c140636i02.A0H)).A02()) {
                        boolean z2 = threadKey3.A16() ? false : true;
                        c140636i02.A16 = z2;
                        c140636i02.A11 = zA15;
                        C273418w.A0G(c140636i02.A0C);
                        c140636i02.A0y = C18N.A1X(C1CO.A03(), 72341319577508616L);
                        if (c140636i02.A16) {
                            interfaceC146526si = InterfaceC146526si.A01;
                            C24750yX.A0K(interfaceC146526si, AbstractC22351AkC.A00(661));
                        } else {
                            interfaceC146526si = new InterfaceC146526si(context) { // from class: X.6ss
                                public final C273418w A00;

                                {
                                    this.A00 = C273318u.A01(context, 99397);
                                }

                                @Override // p000X.InterfaceC146526si
                                public ListenableFuture AWD(Bundle bundle2) {
                                    SettableFuture settableFutureA0f = C18N.A0f();
                                    C0M4 c0m42 = this.A00.A00;
                                    ((C34704Gdw) c0m42.get()).A00 = new C34691Gdj(settableFutureA0f, 1);
                                    ((C34704Gdw) c0m42.get()).A00(new JFN());
                                    return settableFutureA0f;
                                }
                            };
                        }
                        c140636i02.A0r = interfaceC146526si;
                        c140636i02.A15 = true;
                        c140636i02.A10 = C18N.A1X(C1CO.A03(), 72340675332413145L);
                        c140636i02.A0t = (C146636st) AbstractC272018e.A05(68579);
                        c140636i02.A13 = C18N.A1X(C1CO.A03(), 72340675332478682L);
                        c140636i02.A14 = C18N.A1X(C273418w.A09(c140636i02.A0G), 36326163375741918L);
                        ((MobileConfigUnsafeContext) C273418w.A09(c140636i02.A0G)).Ac4(36326163375676381L);
                        c140636i02.A0k = (C146646su) C273418w.A0D(c140636i02.A0N);
                        c140636i02.A0i = new C146676sx(fragment, fbUserSession, (C131586Hi) C273418w.A0D(c140636i02.A0F), c137236bs, new C4H5() { // from class: X.6sv
                            @Override // p000X.C4H5
                            public final void ARf(ComposerEvent composerEvent) {
                                C24750yX.A0G(composerEvent, 0);
                                C140636i0 c140636i03 = c140636i02;
                                ImmutableSet immutableSet3 = AbstractC22421AlL.A1Z;
                                c140636i03.A0o.ARc(composerEvent);
                            }
                        }, (C146666sw) C273418w.A0D(c140636i02.A0Q));
                        c140636i02.A0f = new C146686sy();
                        c140636i02.A0j = (C146696sz) C273418w.A0D(c140636i02.A0O);
                        if (!C18N.A1X(C1CO.A03(), 72341538621234212L)) {
                            boolean z3 = C18N.A1X(C31991Xn.A01((C31991Xn) C273418w.A0D(c140636i02.A0J)), 72340009621196688L) ? false : true;
                            c140636i02.A17 = z3;
                            C273418w.A0G(((AbstractC22421AlL) c140636i02).A0Q);
                            boolean zA1S = threadKey3.A1S();
                            if (zA1S || (zA15 && C18N.A1X(c140636i02.A0Q(), 36315739497507013L))) {
                                z = true;
                            }
                            c140636i02.A12 = z;
                            c140636i02.A0Z = new C146716t1(fbUserSession, ((C146706t0) C273418w.A0D(c140636i02.A0S)).A03(threadKey3, true));
                            c140636i02.A0Y = new C146726t2(c143526nJ, ((C146706t0) C273418w.A0D(c140636i02.A0S)).A03(threadKey3, true));
                            c140636i02.A19 = C18N.A1X(C1CO.A03(), 72342152801493328L);
                            c140636i02.A0w = new C22473AmD(c140636i02, 2);
                            c140636i02.A0z = zA15 || (zA1S && C18N.A1X(c140636i02.A0Q(), 36317410236576250L));
                            C125525vW c125525vW2 = (C125525vW) AbstractC272018e.A05(82808);
                            c140636i02.A0b = c125525vW2;
                            C142436lS c142436lS = new C142436lS(c125525vW2.A05(threadKey3, c140636i02.A11() ? null : AbstractC22421AlL.A1Z), C146736t3.A00);
                            c140636i02.A0d = c142436lS;
                            MigColorScheme migColorScheme2 = ((MigComposerColorTheme) ((AbstractC22421AlL) c140636i02).A15.getValue()).A03;
                            C24750yX.A0C(migColorScheme2);
                            c140636i02.A0V = new C146776t8(context, (C146766t7) C273418w.A0D(c140636i02.A0B), threadKey3, migColorScheme2);
                            c140636i02.A0c = c142436lS;
                            c140636i02.A0W = new InterfaceC164227ln() { // from class: X.6t9
                                @Override // p000X.InterfaceC164227ln
                                public void Bd5(Context context2, FbUserSession fbUserSession2, BSV bsv, ThreadKey threadKey4, CKZ ckz, PromptParams promptParams, String str2, Function1 function1, boolean z4) {
                                    C18P.A1I(fbUserSession2, ckz);
                                    C22367AkT c22367AkTA0G = C18O.A0G();
                                    if (c22367AkTA0G != null) {
                                        C140636i0 c140636i03 = c140636i02;
                                        ImmutableSet immutableSet3 = AbstractC22421AlL.A1Z;
                                        c22367AkTA0G.A0A(context2, c140636i03.A06, bsv, threadKey4, ckz, promptParams, str2, function1, false, z4);
                                    }
                                }

                                @Override // p000X.InterfaceC164227ln
                                public void BdI(Context context2, FbUserSession fbUserSession2, ThreadKey threadKey4, CKZ ckz, String str2, Function1 function1) {
                                    C24750yX.A0G(ckz, 2);
                                    C22367AkT c22367AkTA0G = C18O.A0G();
                                    if (c22367AkTA0G != null) {
                                        C140636i0 c140636i03 = c140636i02;
                                        ImmutableSet immutableSet3 = AbstractC22421AlL.A1Z;
                                        c22367AkTA0G.A09(context2, c140636i03.A06, fbUserSession2, threadKey4, ckz, str2, function1);
                                    }
                                }

                                @Override // p000X.InterfaceC164227ln
                                public void BdJ(Context context2, FbUserSession fbUserSession2, BSV bsv, ThreadKey threadKey4, CKZ ckz, String str2, Function1 function1) {
                                    boolean zA1W = AbstractC93744aC.A1W(fbUserSession2);
                                    C24750yX.A0G(ckz, 3);
                                    C22367AkT c22367AkTA0G = C18O.A0G();
                                    if (c22367AkTA0G != null) {
                                        C140636i0 c140636i03 = c140636i02;
                                        ImmutableSet immutableSet3 = AbstractC22421AlL.A1Z;
                                        c22367AkTA0G.A0B(context2, c140636i03.A06, bsv, threadKey4, ckz, str2, C18O.A0e(), new C22595AoE(function1, 3), zA1W);
                                    }
                                }
                            };
                            c140636i02.A0a = new Object() { // from class: X.6tA
                            };
                            c140636i02.A0x = ((C131626Ho) C272118f.A01(69506)).A00(c140636i02.A07) ? C146806tB.A00 : null;
                            c140636i0 = c140636i02;
                        }
                    }
                } else {
                    if (threadKey3.A1L()) {
                        interfaceC90164IoA0Q = c140636i02.A0Q();
                        j = 36320811845436260L;
                    } else {
                        if (threadKey3.A15()) {
                            interfaceC90164IoA0Q = c140636i02.A0Q();
                            j = 36320811845698408L;
                        }
                        function1Arr = new Function1[]{C5va.A00};
                        c140636i02.A0p = new C125575vc(function1Arr);
                        zA15 = threadKey3.A15();
                        if (!zA15) {
                            if (threadKey3.A16()) {
                            }
                            c140636i02.A16 = z2;
                            c140636i02.A11 = zA15;
                            C273418w.A0G(c140636i02.A0C);
                            c140636i02.A0y = C18N.A1X(C1CO.A03(), 72341319577508616L);
                            if (c140636i02.A16) {
                            }
                            c140636i02.A0r = interfaceC146526si;
                            c140636i02.A15 = true;
                            c140636i02.A10 = C18N.A1X(C1CO.A03(), 72340675332413145L);
                            c140636i02.A0t = (C146636st) AbstractC272018e.A05(68579);
                            c140636i02.A13 = C18N.A1X(C1CO.A03(), 72340675332478682L);
                            c140636i02.A14 = C18N.A1X(C273418w.A09(c140636i02.A0G), 36326163375741918L);
                            ((MobileConfigUnsafeContext) C273418w.A09(c140636i02.A0G)).Ac4(36326163375676381L);
                            c140636i02.A0k = (C146646su) C273418w.A0D(c140636i02.A0N);
                            c140636i02.A0i = new C146676sx(fragment, fbUserSession, (C131586Hi) C273418w.A0D(c140636i02.A0F), c137236bs, new C4H5() { // from class: X.6sv
                                @Override // p000X.C4H5
                                public final void ARf(ComposerEvent composerEvent) {
                                    C24750yX.A0G(composerEvent, 0);
                                    C140636i0 c140636i03 = c140636i02;
                                    ImmutableSet immutableSet3 = AbstractC22421AlL.A1Z;
                                    c140636i03.A0o.ARc(composerEvent);
                                }
                            }, (C146666sw) C273418w.A0D(c140636i02.A0Q));
                            c140636i02.A0f = new C146686sy();
                            c140636i02.A0j = (C146696sz) C273418w.A0D(c140636i02.A0O);
                            if (!C18N.A1X(C1CO.A03(), 72341538621234212L)) {
                            }
                        }
                    }
                    if (C18N.A1X(interfaceC90164IoA0Q, j)) {
                        function1Arr = new Function1[0];
                    }
                    c140636i02.A0p = new C125575vc(function1Arr);
                    zA15 = threadKey3.A15();
                    if (!zA15) {
                    }
                }
            } else if (threadKey.A16()) {
                ImmutableSet immutableSet3 = AbstractC22421AlL.A1Z;
                C6i1 c6i1 = new C6i1(context, bundle, frameLayout, fragment, fbUserSession, abstractC90674Kz, c41681s6, lithoView, interfaceC22212Ahp, c6ba, (C141616ju) C272118f.A01(69237), eb6, c143526nJ, new DYY(), new C146226sD(), null, heterogeneousMap, mailboxThreadSourceKey, new C159817eQ(), str, null, null);
                ((C4s) c6i1).A00 = context;
                ((C4s) c6i1).A08 = c41681s6;
                ((C4s) c6i1).A0C = c6ba;
                ((C4s) c6i1).A09 = lithoView;
                ((C4s) c6i1).A0O = mailboxThreadSourceKey;
                ((C4s) c6i1).A04 = fbUserSession;
                ((C4s) c6i1).A03 = fragment;
                ((C4s) c6i1).A02 = frameLayout;
                ((C4s) c6i1).A0J = c143526nJ;
                ((C4s) c6i1).A0N = heterogeneousMap;
                ((C4s) c6i1).A05 = abstractC90674Kz;
                ((C4s) c6i1).A0P = str;
                ((C4s) c6i1).A0D = interfaceC30163EAx;
                ((C4s) c6i1).A0A = interfaceC22212Ahp;
                ((C4s) c6i1).A0H = interfaceC30152EAm;
                ((C4s) c6i1).A01 = bundle;
                ((C4s) c6i1).A0I = eb6;
                ((C4s) c6i1).A0F = interfaceC144396ol;
                ((C4s) c6i1).A0G = interfaceC30097E8j;
                ((C4s) c6i1).A0M = D2C.A00(c6i1.A0q);
                ((C4s) c6i1).A0L = D2C.A00(c6i1.A0p);
                Integer num = C0RG.A0C;
                ((C4s) c6i1).A0R = AnonymousClass016.A00(num, new C22382Aki(c6i1, 13));
                ((C4s) c6i1).A06 = C273318u.A01(context, 82658);
                ((C4s) c6i1).A0Q = AnonymousClass016.A00(num, C160427fU.A00);
                ((C4s) c6i1).A07 = C273318u.A00(82908);
                ((C4s) c6i1).A0E = AbstractC84663wf.A01;
                InterfaceC164527mK interfaceC164527mKA00 = C147046tZ.A00(new C29973E3o(c6i1, 10));
                C24750yX.A0C(interfaceC164527mKA00);
                ((C4s) c6i1).A0K = interfaceC164527mKA00;
                ((C4s) c6i1).A0B = new C27748D2j(c6i1);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c6i1.A00 = context;
                c6i1.A07 = c41681s6;
                c6i1.A0F = c6ba;
                c6i1.A08 = lithoView;
                c6i1.A0O = mailboxThreadSourceKey;
                c6i1.A04 = fbUserSession;
                c6i1.A03 = fragment;
                c6i1.A02 = frameLayout;
                c6i1.A0L = c143526nJ;
                c6i1.A0N = heterogeneousMap;
                c6i1.A05 = abstractC90674Kz;
                c6i1.A0P = str;
                c6i1.A0G = interfaceC30163EAx;
                c6i1.A0A = interfaceC22212Ahp;
                c6i1.A0J = interfaceC30152EAm;
                c6i1.A01 = bundle;
                c6i1.A0K = eb6;
                c6i1.A0H = interfaceC144396ol;
                c6i1.A0I = interfaceC30097E8j;
                c6i1.A0C = C18N.A1X(c6i1.A0Q(), 36322589962292366L) ? new C146716t1(fbUserSession, false) : null;
                c6i1.A0B = C18N.A1X(c6i1.A0Q(), 36322589962292366L) ? new C146726t2(c143526nJ, false) : null;
                c6i1.A0R = new C149536xs(new C22382Aki(c6i1, 14));
                C273418w c273418wA00 = C273318u.A00(82808);
                c6i1.A06 = c273418wA00;
                c6i1.A0Q = new C22473AmD(c6i1, 0);
                C142436lS c142436lS2 = new C142436lS(((C125525vW) C273418w.A0D(c273418wA00)).A05(c6i1.A0a, c6i1.A11() ? null : AbstractC22421AlL.A1Z), C160267fE.A00);
                c6i1.A0E = c142436lS2;
                c6i1.A0D = c142436lS2;
                c6i1.A09 = new C28162DOm(c6i1);
                InterfaceC164527mK interfaceC164527mK = (InterfaceC164527mK) new C29973E3o(c6i1, 12).invoke(new C149636y2());
                C24750yX.A0C(interfaceC164527mK);
                c6i1.A0M = interfaceC164527mK;
                ThreadViewQuickReplyTrayParamsMetadata threadViewQuickReplyTrayParamsMetadata = (ThreadViewQuickReplyTrayParamsMetadata) heterogeneousMap.A00(ThreadViewQuickReplyTrayParamsMetadata.A02);
                c6i1.A0S = threadViewQuickReplyTrayParamsMetadata != null ? threadViewQuickReplyTrayParamsMetadata.A01 : false;
                c140636i0 = c6i1;
            } else if (threadKey.A1D()) {
                ImmutableSet immutableSet4 = AbstractC22421AlL.A1Z;
                C25695C4q c25695C4q = new C25695C4q(context, bundle, frameLayout, fragment, fbUserSession, abstractC90674Kz, c41681s6, lithoView, interfaceC22212Ahp, c6ba, null, new C146196s9(), c143526nJ, new DYY(), new C146226sD(), null, heterogeneousMap, mailboxThreadSourceKey, new C159817eQ(), str, null, null);
                c25695C4q.A01 = context;
                c25695C4q.A09 = c41681s6;
                c25695C4q.A0C = c6ba;
                c25695C4q.A0A = lithoView;
                c25695C4q.A0H = mailboxThreadSourceKey;
                c25695C4q.A06 = fbUserSession;
                c25695C4q.A04 = fragment;
                c25695C4q.A03 = frameLayout;
                c25695C4q.A0F = c143526nJ;
                c25695C4q.A0G = heterogeneousMap;
                c25695C4q.A07 = abstractC90674Kz;
                c25695C4q.A0B = interfaceC22212Ahp;
                c25695C4q.A02 = bundle;
                c25695C4q.A08 = C273318u.A00(68051);
                C0X0 childFragmentManager3 = fragment.getChildFragmentManager();
                C24750yX.A0C(childFragmentManager3);
                c25695C4q.A05 = childFragmentManager3;
                C34377GKq c34377GKq2 = (C34377GKq) C272118f.A01(99834);
                c25695C4q.A0D = c34377GKq2;
                c25695C4q.A00 = c34377GKq2.A00(c25695C4q.A0a.A19());
                c25695C4q.A0E = AbstractC84663wf.A05;
                c140636i0 = c25695C4q;
            } else {
                DXA dxa = new DXA();
                dxa.A00 = c41681s6;
                dxa.A01 = lithoView;
                c140636i0 = dxa;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C146826tD c146826tD = InterfaceC146816tC.A00;
            C146826tD c146826tD2 = C146826tD.A01;
            C146836tE c146836tE = new C146836tE();
            c146836tE.A01 = c137236bs;
            c146836tE.A03 = c143526nJ;
            c146836tE.A02 = c140636i0;
            c146836tE.A04 = true;
            c146836tE.A00 = threadKey;
            InterfaceC146816tC interfaceC146816tCA00 = c146836tE.A00(context);
            final AnonymousClass734 anonymousClass734A00 = AnonymousClass733.A00(context, fbUserSession, heterogeneousMap, mailboxThreadSourceKey);
            AnonymousClass736 anonymousClass736 = AnonymousClass736.A00;
            AnonymousClass738 anonymousClass738 = AnonymousClass738.A00;
            final AnonymousClass739 anonymousClass739 = AnonymousClass739.A00;
            final InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            InterfaceC164357m1 interfaceC164357m1 = new InterfaceC164357m1(interfaceC90164IoA08, anonymousClass739) { // from class: X.73A
                public final boolean A00;
                public final /* synthetic */ Function1 A01;

                {
                    this.A01 = anonymousClass739;
                    this.A00 = ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36320884859945920L);
                }

                @Override // p000X.InterfaceC164357m1
                public boolean ApN() {
                    return this.A00;
                }

                @Override // p000X.InterfaceC164357m1
                public boolean B9X() {
                    return true;
                }

                @Override // p000X.InterfaceC164357m1
                public /* bridge */ /* synthetic */ Object DFZ(Object obj) {
                    C24750yX.A0G(obj, 0);
                    return this.A01.invoke(obj);
                }
            };
            final C73B c73b = C73B.A00;
            final InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
            final C73I c73i = new C73I(LoggingConfiguration.A00("TincanComposer").A00(), new C73F(fbUserSession, interfaceC146816tCA00, anonymousClass736, anonymousClass738, interfaceC164357m1, new InterfaceC164357m1(interfaceC90164IoA082, c73b) { // from class: X.73A
                public final boolean A00;
                public final /* synthetic */ Function1 A01;

                {
                    this.A01 = c73b;
                    this.A00 = ((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(36320884859945920L);
                }

                @Override // p000X.InterfaceC164357m1
                public boolean ApN() {
                    return this.A00;
                }

                @Override // p000X.InterfaceC164357m1
                public boolean B9X() {
                    return true;
                }

                @Override // p000X.InterfaceC164357m1
                public /* bridge */ /* synthetic */ Object DFZ(Object obj) {
                    C24750yX.A0G(obj, 0);
                    return this.A01.invoke(obj);
                }
            }, C73C.A00, (threadKey.A1J() || threadKey.A16() || threadKey.A12() || ThreadKey.A0q(threadKey) || threadKey.A1G() || threadKey.A1P()) ? new C73E(C73D.A00) : null, threadKey.A1P() ? new C73E(C160637fp.A00) : null));
            C02M.A05("DataFetchContainer.init", -1974824304);
            try {
                c73i.A02 = anonymousClass734A00;
                c73i.A00 = context;
                c73i.A01 = AbstractC145366qZ.A01(context, anonymousClass734A00);
                fragment.getLifecycle().addObserver(c73i);
                String str2 = c73i.A03.A05;
                final String str3 = str2 != null ? str2 : "";
                InterfaceC164817mo interfaceC164817mo = c73i.A01;
                if (interfaceC164817mo != null) {
                    interfaceC164817mo.D1s(new InterfaceC163837l8() { // from class: X.749
                        @Override // p000X.InterfaceC163837l8
                        public void ClC(Object obj) {
                            C73I c73i2 = c73i;
                            if (c73i2.A00 != null) {
                                C73F c73f = c73i2.A04;
                                if (obj != null) {
                                    C73H c73h = c73f.A01;
                                    FbUserSession fbUserSession2 = c73f.A00;
                                    Capabilities capabilities = (Capabilities) c73h.A01.DFZ(obj);
                                    List<InterfaceC164357m1> list = c73h.A02;
                                    ArrayList arrayList = new ArrayList();
                                    for (InterfaceC164357m1 interfaceC164357m12 : list) {
                                        Object objDFZ = interfaceC164357m12.DFZ(obj);
                                        boolean zApN = interfaceC164357m12.ApN();
                                        boolean zB9X = interfaceC164357m12.B9X();
                                        if (objDFZ != null) {
                                            arrayList.add(new DataSourceComposerEvent(objDFZ, zApN, zB9X));
                                        }
                                    }
                                    C146846tF c146846tF = (C146846tF) c73h.A00;
                                    boolean z4 = false;
                                    if (capabilities != null) {
                                        synchronized (c146846tF.A0A) {
                                            if (!C24750yX.areEqual(c146846tF.A0I, capabilities)) {
                                                c146846tF.A0I = capabilities;
                                                z4 = true;
                                                c146846tF.A0J = true;
                                            }
                                        }
                                        if (z4) {
                                            C146846tF.A01(fbUserSession2, c146846tF, AbstractC12100Xa.A0f(new DataSourceComposerEvent(capabilities, false, false), arrayList));
                                            return;
                                        }
                                    }
                                    C146846tF.A01(fbUserSession2, c146846tF, arrayList);
                                }
                            }
                        }

                        @Override // p000X.InterfaceC163837l8
                        public void ClG(Object obj) {
                            ClC(obj);
                        }
                    });
                }
                C02M.A00(790868523);
                this.A00 = c73i;
                C25W.A01(null, new ComposerCreateViewEnd(C18O.A03(threadKey)));
                C02M.A00(2031139481);
                return lithoView;
            } catch (Throwable th) {
                C02M.A00(1239809918);
                throw th;
            }
        } catch (Throwable th2) {
            C02M.A00(-40778701);
            throw th2;
        }
    }
}
