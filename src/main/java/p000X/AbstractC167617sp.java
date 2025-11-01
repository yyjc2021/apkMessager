package p000X;

import android.app.Application;
import android.content.Context;
import android.text.SpannedString;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiAutoRephraseDeactivateEvent;
import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiEntryPointEvent;
import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiLaunchFlowEvent;
import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiOpenDrawerEvent;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.composer.activate.event.ActivateEvent;
import com.facebook.xapp.messaging.composer.softinput.event.UpdateSoftInputMode;
import com.facebook.xapp.messaging.composer.suggested.event.AfterSoftInputClosedEvent;
import com.facebook.xapp.messaging.composer.text.event.ActivateText;
import com.facebook.xapp.messaging.composer.text.event.FocusTextEvent;
import com.facebook.xapp.messaging.composer.text.event.TextFieldStateChangedEvent;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.7sp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC167617sp {
    public static final C273418w A00 = C273318u.A00(68069);
    public static final List A01 = AbstractC16250gj.A1H(C70z.A02, C70z.A03, C70z.A04, C70z.A0A, C70z.A0B, C70z.A08, C70z.A09, C70z.A05, C70z.A06);

    /* JADX WARN: Code restructure failed: missing block: B:49:0x01c3, code lost:
    
        if (p000X.C18N.A1X(p000X.C1CO.A08(), 36322976510791254L) != false) goto L50;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1, types: [X.9xm, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, ThreadKey threadKey, WriteWithAiLaunchFlowEvent writeWithAiLaunchFlowEvent, AnonymousClass710 anonymousClass710, AnonymousClass804 anonymousClass804, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, EBO ebo, InterfaceC90084Ig interfaceC90084Ig) {
        C0X0 c0x0BjJ;
        C0X0 c0x0BjJ2;
        WriteWithAiOpenDrawerEvent writeWithAiOpenDrawerEvent;
        boolean zA0Q = C24750yX.A0Q(0, c137236bs, interfaceC90084Ig);
        C24750yX.A0G(writeWithAiLaunchFlowEvent, 2);
        C18O.A1M(anonymousClass804, 3, fbUserSession);
        AbstractC93764aE.A14(threadKey, ebo, anonymousClass710);
        C24750yX.A0G(lifecycleOwner, 10);
        WriteWithAiEntryPointEvent writeWithAiEntryPointEvent = writeWithAiLaunchFlowEvent.A00;
        C271818c c271818cA00 = C271818c.A00(68070);
        Context context = c137236bs.A00;
        C143036mS c143036mS = (C143036mS) C273318u.A05(context, 82658);
        C23947BRy c23947BRyA0G = c143036mS.A0G(context, fbUserSession);
        C271818c c271818cA002 = C271818c.A00(68533);
        EnumC170477xf enumC170477xf = EnumC170477xf.A0A;
        boolean zA0V = c143036mS.A0V(enumC170477xf);
        boolean z = writeWithAiLaunchFlowEvent.A02;
        if (z && writeWithAiLaunchFlowEvent.A01 && !anonymousClass710.A04 && !zA0V) {
            Object obj = c271818cA002.get();
            C24750yX.A0G(obj, 4);
            C23947BRy c23947BRyA0G2 = ((C143036mS) AbstractC272018e.A07(context, 82658)).A0G(context, fbUserSession);
            Context applicationContext = context.getApplicationContext();
            C24750yX.A0K(applicationContext, AnonymousClass000.A00(2));
            AbstractC41149Jcy.A00((Application) applicationContext, lifecycleOwner, fbUserSession, EnumC39908Iwr.A0B, new C22419AlJ(23, threadKey, context, obj, fbUserSession, c23947BRyA0G2));
        }
        boolean z2 = writeWithAiEntryPointEvent.A05;
        if (z2) {
            List list = A01;
            C70z c70z = writeWithAiEntryPointEvent.A02;
            if (list.contains(c70z)) {
                c271818cA00.get();
                if (C146706t0.A01(fbUserSession, zA0Q)) {
                    ((C6SQ) c271818cA002.get()).A00 = AbstractC066106z.A00();
                    if (anonymousClass710.A04 && c70z != C70z.A0A) {
                        WriteWithAiAutoRephraseDeactivateEvent writeWithAiAutoRephraseDeactivateEvent = new WriteWithAiAutoRephraseDeactivateEvent();
                        writeWithAiAutoRephraseDeactivateEvent.A00 = zA0Q;
                        writeWithAiOpenDrawerEvent = writeWithAiAutoRephraseDeactivateEvent;
                    } else {
                        if (zA0V) {
                            C0X0 c0x0BjJ3 = interfaceC90084Ig.BjJ();
                            if (c0x0BjJ3 != null) {
                                ((C166767qn) C1C7.A05(fbUserSession, 68006)).A02(context, c0x0BjJ3, AnonymousClass804.A00(c70z), EnumC25928CKa.A0P, threadKey, enumC170477xf, new C22398Aky(36, c137236bs, writeWithAiEntryPointEvent), C21710AXx.A00, false);
                                return;
                            }
                            return;
                        }
                        ((C6SQ) c271818cA002.get()).A00 = AbstractC066106z.A00();
                        C0X0 c0x0BjJ4 = interfaceC90084Ig.BjJ();
                        if (c0x0BjJ4 == null) {
                            return;
                        }
                        if (!z) {
                            boolean z3 = c23947BRyA0G.A03;
                            if (!z3 && c70z != C70z.A0A) {
                                c143036mS.A0N(context, c0x0BjJ4, fbUserSession, threadKey, anonymousClass710.A00, C24750yX.A03(((C6SQ) c271818cA002.get()).A00), new C22398Aky(37, c137236bs, writeWithAiEntryPointEvent));
                            }
                            c271818cA00.get();
                            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                            if ((mobileConfigUnsafeContext.Ac4(36322976512101984L) || mobileConfigUnsafeContext.Ac4(36322976513412720L)) && !z3) {
                                return;
                            }
                        }
                        WriteWithAiOpenDrawerEvent writeWithAiOpenDrawerEvent2 = new WriteWithAiOpenDrawerEvent();
                        writeWithAiOpenDrawerEvent2.A00 = writeWithAiEntryPointEvent;
                        writeWithAiOpenDrawerEvent = writeWithAiOpenDrawerEvent2;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC167517se.A02(c137236bs, writeWithAiOpenDrawerEvent);
                    return;
                }
            }
        }
        if (!z2) {
            return;
        }
        ((C6SQ) c271818cA002.get()).A00 = AbstractC066106z.A00();
        ((C167637sr) C273418w.A0D(A00)).A00();
        C70z c70z2 = writeWithAiEntryPointEvent.A02;
        int iOrdinal = c70z2.ordinal();
        if (iOrdinal == 0) {
            c271818cA00.get();
            if (!C18N.A1X(C1CO.A08(), 36322976510791254L)) {
                c271818cA00.get();
                if (C18N.A1X(C1CO.A08(), 36322976510660181L)) {
                    if (!c23947BRyA0G.A03 && (c0x0BjJ2 = interfaceC90084Ig.BjJ()) != null) {
                        c143036mS.A0N(context, c0x0BjJ2, fbUserSession, threadKey, anonymousClass710.A00, C24750yX.A03(((C6SQ) c271818cA002.get()).A00), C21711AXy.A00);
                    }
                    interfaceC1518978u.Cvj(AnonymousClass710.A01(anonymousClass710, null, 4047, false, false, false, !anonymousClass710.A0A, false, false, false));
                    return;
                }
                c0x0BjJ = interfaceC90084Ig.BjJ();
                if (c0x0BjJ == null) {
                    return;
                }
                AbstractC202709jS.A00(c0x0BjJ, threadKey, c70z2, writeWithAiEntryPointEvent.A04);
                return;
            }
            String strA0i = C18P.A0i();
            Integer num = C0RG.A0E;
            String str = writeWithAiEntryPointEvent.A04;
            C21484AOm c21484AOm = new C21484AOm();
            c21484AOm.A00 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C40946JZb c40946JZb = new C40946JZb(EnumC39756IuP.A03, c21484AOm, str, null, null, "");
            C41751Jmw c41751Jmw = new C41751Jmw(C0RG.A00, zA0Q, zA0Q);
            boolean zA19 = threadKey.A19();
            String strA0e = C18O.A0e();
            MetaAILoggingParams metaAILoggingParams = new MetaAILoggingParams(EnumC40066Izg.MISC, null, strA0e, strA0i, null, null, null, null, null, null, null);
            ?? c209539xm = new Object() { // from class: X.9xm
                {
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }

                public boolean equals(Object obj2) {
                    return this == obj2 || (obj2 instanceof C209539xm);
                }

                public int hashCode() {
                    return AbstractC56782gY.A00();
                }

                public String toString() {
                    return AbstractC10760Rg.A0T("WriteWithAIPREQParams(streamingWithOptimisticResultsEnabled=", ')', false);
                }
            };
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC40521JHo.A00(context, fbUserSession, new C21478AOg(writeWithAiEntryPointEvent, c137236bs, zA0Q ? 1 : 0), null, new C40971Ja0(metaAILoggingParams, c40946JZb, c209539xm, c41751Jmw, num, strA0i, null, null, strA0e, null, null, C17700kr.A00, 4, zA0Q, zA0Q, false, false, false, zA19, zA19, false, false));
            return;
        }
        if (iOrdinal != 3) {
            return;
        }
        interfaceC1518978u.Cvj(AnonymousClass710.A01(anonymousClass710, ebo.getText().toString(), 4031, false, false, false, false, false, false, false));
        c0x0BjJ = interfaceC90084Ig.BjJ();
        if (c0x0BjJ == null) {
        } else {
            c271818cA00.get();
        }
    }

    @NeverInline
    public static final void A01(FbUserSession fbUserSession, ThreadKey threadKey, AnonymousClass711 anonymousClass711, AnonymousClass710 anonymousClass710, C167597sn c167597sn, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, C146906tL c146906tL, EBO ebo, C60X c60x, InterfaceC22242AiM interfaceC22242AiM) {
        if (anonymousClass710.A04) {
            WriteWithAiAutoRephraseDeactivateEvent writeWithAiAutoRephraseDeactivateEvent = new WriteWithAiAutoRephraseDeactivateEvent();
            writeWithAiAutoRephraseDeactivateEvent.A00 = true;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC167517se.A02(c137236bs, writeWithAiAutoRephraseDeactivateEvent);
        }
        ((C167637sr) C273418w.A0D(A00)).A00();
        A02(fbUserSession, threadKey, anonymousClass711, anonymousClass710, c167597sn, interfaceC1518978u, c137236bs, c146906tL, ebo, c60x, interfaceC22242AiM);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0151 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0156  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(FbUserSession fbUserSession, ThreadKey threadKey, AnonymousClass711 anonymousClass711, AnonymousClass710 anonymousClass710, C167597sn c167597sn, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, C146906tL c146906tL, EBO ebo, C60X c60x, InterfaceC22242AiM interfaceC22242AiM) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        HeterogeneousMap heterogeneousMapA00;
        HeterogeneousMap heterogeneousMapA002;
        C73Z c73z;
        String string = ebo.getText().toString();
        SpannedString spannedStringValueOf = SpannedString.valueOf(ebo.getText());
        C5WC[] c5wcArr = (C5WC[]) spannedStringValueOf.getSpans(0, spannedStringValueOf.length(), C5WC.class);
        if (c5wcArr == null) {
            c5wcArr = new C5WC[0];
        }
        C167497sc[] c167497scArr = (C167497sc[]) spannedStringValueOf.getSpans(0, spannedStringValueOf.length(), C167497sc.class);
        if (c167497scArr == null) {
            c167497scArr = new C167497sc[0];
        }
        boolean z7 = (c60x == null || (heterogeneousMapA002 = c60x.A00()) == null || (c73z = (C73Z) heterogeneousMapA002.A00(C73Z.A01)) == null) ? false : c73z.A00;
        if (c60x == null || (heterogeneousMapA00 = c60x.A00()) == null) {
            z = false;
        } else {
            z = true;
            if (heterogeneousMapA00.A00(C1515673h.A01) == null) {
            }
        }
        if (!z7) {
            String str = anonymousClass711.A00;
            C24750yX.A0G(string, 1);
            int length = c5wcArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z4 = false;
                    break;
                } else {
                    if (c5wcArr[i].A00.A00()) {
                        z4 = true;
                        break;
                    }
                    i++;
                }
            }
            if (length == 0) {
                boolean z8 = c167497scArr.length != 0;
                if (z4 || threadKey.A16() || !C167597sn.A00(c167597sn).A03(threadKey, true)) {
                    z2 = false;
                } else {
                    C167597sn.A00(c167597sn);
                    if (!C18N.A1X(C1CO.A08(), 36322976512757352L) || !z8) {
                        if (C167597sn.A02(c167597sn, string)) {
                            C167597sn.A00(c167597sn);
                            if (C18N.A1X(C1CO.A08(), 36322976513740404L)) {
                                C167597sn.A00(c167597sn);
                                if (!AbstractC12100Xa.A15(AbstractC18130li.A0M(C18O.A0k(C1CO.A08(), 36885926467077775L), new char[]{','}, 0), str)) {
                                    z5 = false;
                                }
                                if (C167597sn.A02(c167597sn, string) && z) {
                                    C167597sn.A00(c167597sn);
                                    z6 = true;
                                    if (!C146706t0.A02(threadKey, true)) {
                                    }
                                    if (!z5) {
                                    }
                                    z2 = true;
                                } else {
                                    z6 = false;
                                    if (!z5 || z6) {
                                        z2 = true;
                                    }
                                }
                            }
                            z5 = true;
                            if (C167597sn.A02(c167597sn, string)) {
                                z6 = false;
                                if (!z5) {
                                }
                                z2 = true;
                            }
                        }
                    }
                }
            }
        }
        c146906tL.A00 = null;
        boolean zA03 = c167597sn.A03(fbUserSession, threadKey, anonymousClass710.A00, string);
        if (z2) {
            z3 = anonymousClass710.A0A;
        }
        interfaceC1518978u.Cvj(AnonymousClass710.A01(anonymousClass710, null, 1993, zA03, z2, false, z3, false, false, false));
        A05(fbUserSession, threadKey, (AnonymousClass710) interfaceC1518978u.AW9(AnonymousClass710.class), c137236bs, (C1509270l) interfaceC1518978u.AW9(C1509270l.class), ebo, (C147186tn) interfaceC1518978u.AW9(C147186tn.class), interfaceC22242AiM, ((AnonymousClass705) interfaceC1518978u.AW9(AnonymousClass705.class)).A05);
    }

    public static final void A03(FbUserSession fbUserSession, ThreadKey threadKey, AnonymousClass710 anonymousClass710, AnonymousClass804 anonymousClass804, ActivateEvent activateEvent, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, InterfaceC30135E9v interfaceC30135E9v) {
        C24750yX.A0G(c137236bs, 0);
        C24750yX.A0G(anonymousClass710, 2);
        C24750yX.A0G(anonymousClass804, 4);
        C24750yX.A0G(fbUserSession, 6);
        if (anonymousClass710.A04) {
            C6SQ c6sq = (C6SQ) C272118f.A01(68533);
            C70z c70z = anonymousClass710.A00;
            String string = c6sq.A00.toString();
            Context context = c137236bs.A00;
            C24750yX.A0G(c70z, 0);
            AnonymousClass804.A03(context, fbUserSession, threadKey, new HK9(c70z, anonymousClass804, threadKey, string, 6));
            if (interfaceC30135E9v != null) {
                interfaceC30135E9v.AGj();
            }
            AbstractC167517se.A02(c137236bs, AfterSoftInputClosedEvent.A03);
            AbstractC167517se.A02(c137236bs, new UpdateSoftInputMode(16));
            if (activateEvent != null && activateEvent.BlA()) {
                AbstractC167517se.A02(c137236bs, ActivateText.A04);
                AbstractC167517se.A02(c137236bs, FocusTextEvent.A03);
            }
            interfaceC1518978u.Cvj(AnonymousClass710.A01(anonymousClass710, null, 3838, false, false, false, false, false, false, false));
            ((C167637sr) C273418w.A0D(A00)).A00();
        }
    }

    public static final void A04(FbUserSession fbUserSession, ThreadKey threadKey, AnonymousClass710 anonymousClass710, C167597sn c167597sn, C137236bs c137236bs, C1509270l c1509270l, TextFieldStateChangedEvent textFieldStateChangedEvent, EBO ebo, C147186tn c147186tn, InterfaceC22242AiM interfaceC22242AiM) {
        C24750yX.A0G(c137236bs, 0);
        C18Q.A0J(1, textFieldStateChangedEvent, fbUserSession, threadKey, interfaceC22242AiM);
        AbstractC93764aE.A14(ebo, c167597sn, anonymousClass710);
        AbstractC165637oT.A1O(c1509270l, c147186tn);
        A05(fbUserSession, threadKey, anonymousClass710, c137236bs, c1509270l, ebo, c147186tn, interfaceC22242AiM, textFieldStateChangedEvent.A00);
        if ((c167597sn.A06(C70z.A08) || c167597sn.A06(C70z.A09)) && anonymousClass710.A04) {
            WriteWithAiAutoRephraseDeactivateEvent writeWithAiAutoRephraseDeactivateEvent = new WriteWithAiAutoRephraseDeactivateEvent();
            writeWithAiAutoRephraseDeactivateEvent.A00 = false;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC167517se.A02(c137236bs, writeWithAiAutoRephraseDeactivateEvent);
        }
    }

    public static final void A05(FbUserSession fbUserSession, ThreadKey threadKey, AnonymousClass710 anonymousClass710, C137236bs c137236bs, C1509270l c1509270l, EBO ebo, C147186tn c147186tn, InterfaceC22242AiM interfaceC22242AiM, boolean z) {
        C271918d c271918dA00 = C271918d.A00(68072);
        C167597sn c167597sn = (C167597sn) c271918dA00.get();
        String string = ebo.getText().toString();
        C24750yX.A0G(string, 1);
        C70z c70z = c167597sn.A03(fbUserSession, threadKey, null, string) ? C70z.A06 : C70z.A05;
        if (((C167597sn) c271918dA00.get()).A06(c70z)) {
            boolean zA05 = ((C167597sn) c271918dA00.get()).A05(anonymousClass710, c70z, c1509270l, ebo.getText().toString(), z);
            String strName = c70z.name();
            C24750yX.A0G(strName, 0);
            boolean z2 = anonymousClass710.A08;
            int i = c147186tn.A00;
            C22368AkU c22368AkU = new C22368AkU(43, c137236bs, ebo, anonymousClass710, c70z);
            C22472AmC c22472AmC = new C22472AmC(5, c70z, anonymousClass710, c137236bs);
            C201579hQ c201579hQ = new C201579hQ();
            c201579hQ.A01 = strName;
            c201579hQ.A04 = zA05;
            c201579hQ.A00 = i;
            c201579hQ.A05 = z2;
            c201579hQ.A02 = c22368AkU;
            c201579hQ.A03 = c22472AmC;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC22242AiM.DJg(c201579hQ);
        }
    }

    public static final void A06(AnonymousClass710 anonymousClass710, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs) {
        C24750yX.A0G(c137236bs, 0);
        C24750yX.A0G(anonymousClass710, 1);
        if (!anonymousClass710.A04) {
            ((C167637sr) A00.A00.get()).A00();
            interfaceC1518978u.Cvj(AnonymousClass710.A01(anonymousClass710, null, 4047, false, false, false, false, false, false, false));
        } else {
            WriteWithAiAutoRephraseDeactivateEvent writeWithAiAutoRephraseDeactivateEvent = new WriteWithAiAutoRephraseDeactivateEvent();
            writeWithAiAutoRephraseDeactivateEvent.A00 = true;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC167517se.A02(c137236bs, writeWithAiAutoRephraseDeactivateEvent);
        }
    }
}
