package p000X;

import android.content.Context;
import android.text.SpannedString;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.memu.intent.MemuOnboardingIntentHandler;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.aibot.imagine.event.ImagineAppliedEvent;
import com.facebook.messaging.msys.thread.aibot.imagine.event.ImagineUpdateIconEvent;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.aibot.event.ActivateAiBotImagineEvent;
import com.facebook.xapp.messaging.composer.aibot.event.AiBotImagineComposerMenuImpressionEvent;
import com.facebook.xapp.messaging.composer.aibot.event.LaunchAiImagineCanvasCreateEvent;
import com.facebook.xapp.messaging.composer.aibot.event.LaunchAiImagineCanvasInspirationEvent;
import com.facebook.xapp.messaging.composer.aibot.event.LaunchAiImagineCreateEvent;
import com.facebook.xapp.messaging.composer.aibot.event.LaunchAiImagineCreateForSuggestedActionEvent;
import com.facebook.xapp.messaging.composer.aibot.event.LaunchEditWithAiEvent;
import com.facebook.xapp.messaging.composer.aibot.event.LaunchMemuOnboardingOrMimicry;
import com.facebook.xapp.messaging.composer.aibot.event.LaunchMemuRetakePhotosEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.send.event.MessageSentEvent;
import com.facebook.xapp.messaging.composer.text.event.TextChangedEventInternal;
import com.facebook.xapp.messaging.threadview.model.aigenerated.AIGeneratedMetadata;
import com.facebook.xapp.messaging.threadview.model.botresponse.AIImagineMediaInfo;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;
import com.meta.metaai.imagine.creation.model.ImagineCanvasImage;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import com.meta.metaai.imagine.model.PromptParams;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* renamed from: X.6xj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C149446xj implements InterfaceC164527mK {
    public C0M4 A00;
    public HashSet A01 = null;
    public boolean A02;
    public final Fragment A03;
    public final FbUserSession A04;
    public final ThreadKey A05;
    public final InterfaceC164227ln A06;
    public final EBO A07;
    public final Function1 A08;

    public C149446xj(Fragment fragment, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC164227ln interfaceC164227ln, EBO ebo, Function1 function1) {
        this.A03 = fragment;
        this.A05 = threadKey;
        this.A08 = function1;
        this.A06 = interfaceC164227ln;
        this.A07 = ebo;
        this.A04 = fbUserSession;
    }

    private void A00(C137236bs c137236bs) {
        if (this.A02) {
            return;
        }
        this.A00 = new C271918d(c137236bs.A00, 67768);
        this.A02 = true;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A01;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(TextChangedEventInternal.class, ImagineAppliedEvent.class, LaunchAiImagineCreateEvent.class, LaunchMemuOnboardingOrMimicry.class, ActivateAiBotImagineEvent.class, LaunchAiImagineCanvasInspirationEvent.class, LaunchAiImagineCreateForSuggestedActionEvent.class, LaunchEditWithAiEvent.class, ImagineUpdateIconEvent.class, MessageSentEvent.class, LaunchMemuRetakePhotosEvent.class, AiBotImagineComposerMenuImpressionEvent.class, LaunchAiImagineCanvasCreateEvent.class));
        this.A01 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "AiImaginePlugin";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0049  */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v8, types: [X.0kr] */
    @Override // p000X.InterfaceC164527mK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        AnonymousClass714 anonymousClass714;
        CKZ ckz;
        AnonymousClass714 anonymousClass7142;
        ComposerEvent composerEventA00;
        AIGeneratedMetadata aIGeneratedMetadata;
        List list;
        String strA06;
        C5WZ c5wz;
        ImmutableList immutableList;
        List listA08;
        String strA062;
        ?? A0t;
        String string;
        EnumC40013Iyc enumC40013Iyc;
        C5WZ c5wz2;
        Object obj;
        Integer numValueOf;
        List listA082;
        AIImagineMediaInfo aIImagineMediaInfo;
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        if (composerEvent instanceof LaunchAiImagineCreateEvent) {
            A00(c137236bs);
            FbUserSession fbUserSession = this.A04;
            ThreadKey threadKey = this.A05;
            LaunchAiImagineCreateEvent launchAiImagineCreateEvent = (LaunchAiImagineCreateEvent) composerEvent;
            InterfaceC164227ln interfaceC164227ln = this.A06;
            C24750yX.A0G(c137236bs, 0);
            AbstractC93764aE.A0j(1, fbUserSession, threadKey, launchAiImagineCreateEvent);
            ((C2J8) C273418w.A0D(A0A.A01)).A0r(threadKey, A0A.A00);
            C273418w c273418wA00 = C273518x.A00(67762);
            boolean zA13 = threadKey.A13();
            if (zA13) {
                z = ((C34781ei) C273418w.A0D(c273418wA00)).A1T(C18O.A0g(threadKey));
            }
            CKZ ckz2 = launchAiImagineCreateEvent.A00;
            if (ckz2 != CKZ.A0E) {
                z2 = ckz2 == CKZ.A0D;
            }
            if (ckz2 == CKZ.A07 && z) {
                z3 = true;
                if (!C18N.A1X(C1CO.A03(), 72341001749993762L)) {
                }
            } else {
                z3 = false;
            }
            boolean z4 = !zA13 && C18N.A1X(C1CO.A03(), 72341001750714663L);
            if (!z2 && (z3 || z4)) {
                if (interfaceC164227ln != null) {
                    interfaceC164227ln.BdI(c137236bs.A00, fbUserSession, threadKey, ckz2, A0A.A00, new C22409Al9(6, c137236bs, z));
                    return;
                }
                return;
            } else {
                String str = launchAiImagineCreateEvent.A01;
                PromptParams promptParams = str != null ? new PromptParams(str, str, false, false, true, true) : null;
                if (interfaceC164227ln != null) {
                    interfaceC164227ln.Bd5(c137236bs.A00, fbUserSession, null, threadKey, ckz2, promptParams, A0A.A00, new C22660ApM(27, c137236bs, launchAiImagineCreateEvent), false);
                    return;
                }
                return;
            }
        }
        if (composerEvent instanceof LaunchAiImagineCreateForSuggestedActionEvent) {
            A00(c137236bs);
            ThreadKey threadKey2 = this.A05;
            FbUserSession fbUserSession2 = this.A04;
            InterfaceC164227ln interfaceC164227ln2 = this.A06;
            Fragment fragment = this.A03;
            Function1 function1 = this.A08;
            LaunchAiImagineCreateForSuggestedActionEvent launchAiImagineCreateForSuggestedActionEvent = (LaunchAiImagineCreateForSuggestedActionEvent) composerEvent;
            C24750yX.A0G(c137236bs, 0);
            C24750yX.A0H(threadKey2, 1, fbUserSession2);
            C18P.A1K(fragment, function1);
            C24750yX.A0G(launchAiImagineCreateForSuggestedActionEvent, 6);
            String str2 = launchAiImagineCreateForSuggestedActionEvent.A01.A00;
            PromptParams promptParams2 = new PromptParams(str2, str2, false, false, true, true);
            ((C2J8) C273418w.A0D(A0A.A01)).A0r(threadKey2, A0A.A00);
            C22419AlJ c22419AlJ = new C22419AlJ(21, (Object) null, fbUserSession2, c137236bs, fragment, function1);
            C272118f.A01(67762);
            if (!C18N.A1X(C1CO.A08(), 36321052387329248L)) {
                if (interfaceC164227ln2 != null) {
                    interfaceC164227ln2.Bd5(c137236bs.A00, fbUserSession2, null, threadKey2, launchAiImagineCreateForSuggestedActionEvent.A00, promptParams2, A0A.A00, c22419AlJ, false);
                    return;
                }
                return;
            } else {
                if (interfaceC164227ln2 != null) {
                    Context context = c137236bs.A00;
                    CKZ ckz3 = launchAiImagineCreateForSuggestedActionEvent.A00;
                    String str3 = A0A.A00;
                    C18O.A1N(ckz3, 2, str2);
                    C22367AkT c22367AkTA0G = C18O.A0G();
                    if (c22367AkTA0G != null) {
                        c22367AkTA0G.A0M(context, fbUserSession2, threadKey2, ckz3, str3, str2, c22419AlJ);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        if (composerEvent instanceof LaunchEditWithAiEvent) {
            A00(c137236bs);
            FbUserSession fbUserSession3 = this.A04;
            ThreadKey threadKey3 = this.A05;
            InterfaceC164227ln interfaceC164227ln3 = this.A06;
            LaunchEditWithAiEvent launchEditWithAiEvent = (LaunchEditWithAiEvent) composerEvent;
            C24750yX.A0G(c137236bs, 0);
            C24750yX.A0H(fbUserSession3, 1, threadKey3);
            C24750yX.A0G(launchEditWithAiEvent, 4);
            InterfaceC164647mX interfaceC164647mX = launchEditWithAiEvent.A01;
            Integer numValueOf2 = null;
            if (!(interfaceC164647mX instanceof C5WZ) || (c5wz2 = (C5WZ) interfaceC164647mX) == null) {
                return;
            }
            Photo photo = c5wz2.A00;
            if (photo == null && (photo = (Photo) AbstractC12100Xa.A0V(c5wz2.A01)) == null) {
                return;
            }
            Long lA04 = C6EI.A04(c5wz2);
            if (lA04 == null) {
                obj = photo.A0D;
                C24750yX.A0C(obj);
            } else {
                obj = lA04;
            }
            int i2 = photo.A02;
            if (i2 <= 0 || (i = photo.A01) <= 0) {
                numValueOf = null;
            } else {
                numValueOf2 = Integer.valueOf(i2);
                numValueOf = Integer.valueOf(i);
            }
            String string2 = obj.toString();
            String str4 = photo.A0G;
            C24750yX.A0C(str4);
            String strA063 = C6EI.A06(interfaceC164647mX);
            boolean z5 = false;
            if (C6EI.A0C(interfaceC164647mX) && (listA082 = C6EI.A08(interfaceC164647mX)) != null && (aIImagineMediaInfo = (AIImagineMediaInfo) AbstractC12100Xa.A0V(listA082)) != null) {
                z5 = aIImagineMediaInfo.A03;
            }
            BSV bsv = new BSV(numValueOf2, numValueOf, string2, str4, strA063, 64, z5);
            C273418w c273418wA002 = C273518x.A00(67762);
            if (threadKey3.A15() && lA04 == null) {
                C273418w.A0G(c273418wA002);
                if (C34781ei.A0b(fbUserSession3)) {
                    D43.A00.A00(fbUserSession3, obj.toString(), new HTP(1, interfaceC164227ln3, c137236bs, fbUserSession3, threadKey3, bsv, launchEditWithAiEvent), Long.parseLong(c5wz2.A08));
                    return;
                }
            }
            A0A.A00(fbUserSession3, bsv, threadKey3, interfaceC164227ln3, launchEditWithAiEvent, c137236bs);
            return;
        }
        if (composerEvent instanceof LaunchAiImagineCanvasCreateEvent) {
            A00(c137236bs);
            FbUserSession fbUserSession4 = this.A04;
            ThreadKey threadKey4 = this.A05;
            LaunchAiImagineCanvasCreateEvent launchAiImagineCanvasCreateEvent = (LaunchAiImagineCanvasCreateEvent) composerEvent;
            InterfaceC164227ln interfaceC164227ln4 = this.A06;
            C24750yX.A0G(c137236bs, 0);
            C18Q.A0W(fbUserSession4, threadKey4, launchAiImagineCanvasCreateEvent);
            InterfaceC164647mX interfaceC164647mX2 = launchAiImagineCanvasCreateEvent.A01;
            if (!(interfaceC164647mX2 instanceof C5WZ) || (c5wz = (C5WZ) interfaceC164647mX2) == null || (immutableList = c5wz.A01) == null || (listA08 = C6EI.A08(interfaceC164647mX2)) == null || (strA062 = C6EI.A06(interfaceC164647mX2)) == null) {
                return;
            }
            if (immutableList.size() != listA08.size()) {
                A0t = C17700kr.A00;
            } else {
                ArrayList arrayListA0d = AbstractC12100Xa.A0d(immutableList, listA08);
                A0t = AnonymousClass001.A0t();
                Iterator it = arrayListA0d.iterator();
                while (it.hasNext()) {
                    C03R c03r = (C03R) it.next();
                    Photo photo2 = (Photo) c03r.first;
                    AIImagineMediaInfo aIImagineMediaInfo2 = (AIImagineMediaInfo) c03r.second;
                    Long l = aIImagineMediaInfo2.A01;
                    if (l != null && (string = l.toString()) != null) {
                        EnumC198359Yq enumC198359Yq = aIImagineMediaInfo2.A00;
                        if (enumC198359Yq == EnumC198359Yq.MEMU) {
                            enumC40013Iyc = EnumC40013Iyc.A04;
                        } else if (enumC198359Yq == EnumC198359Yq.SYNTHETIC) {
                            enumC40013Iyc = EnumC40013Iyc.A02;
                        }
                        String str5 = photo2.A0G;
                        C24750yX.A0C(str5);
                        A0t.add(new ImagineCanvasImage(C24750yX.areEqual(photo2.A0F, "image/gif") ? EnumC39826IvX.A07 : EnumC39826IvX.A04, enumC40013Iyc, string, str5, null, aIImagineMediaInfo2.A02, null, null, null, str5, null, null, photo2.A02, photo2.A01, false));
                    }
                }
            }
            if (A0t.isEmpty() || interfaceC164227ln4 == null) {
                return;
            }
            Context context2 = c137236bs.A00;
            CKZ ckz4 = launchAiImagineCanvasCreateEvent.A00;
            String str6 = A0A.A00;
            C160627fo c160627fo = C160627fo.A00;
            C18O.A1P(ckz4, 2, c160627fo);
            C22367AkT c22367AkTA0G2 = C18O.A0G();
            if (c22367AkTA0G2 != null) {
                c22367AkTA0G2.A0M(context2, fbUserSession4, threadKey4, ckz4, str6, strA062, c160627fo);
                return;
            }
            return;
        }
        if (composerEvent instanceof LaunchAiImagineCanvasInspirationEvent) {
            A00(c137236bs);
            FbUserSession fbUserSession5 = this.A04;
            ThreadKey threadKey5 = this.A05;
            LaunchAiImagineCanvasInspirationEvent launchAiImagineCanvasInspirationEvent = (LaunchAiImagineCanvasInspirationEvent) composerEvent;
            InterfaceC164227ln interfaceC164227ln5 = this.A06;
            C24750yX.A0G(c137236bs, 0);
            C18Q.A0W(fbUserSession5, threadKey5, launchAiImagineCanvasInspirationEvent);
            if (interfaceC164227ln5 != null) {
                interfaceC164227ln5.BdI(c137236bs.A00, fbUserSession5, threadKey5, launchAiImagineCanvasInspirationEvent.A00, A0A.A00, new C29959E3a(c137236bs, 47));
                return;
            }
            return;
        }
        if (composerEvent instanceof LaunchMemuOnboardingOrMimicry) {
            A00(c137236bs);
            FbUserSession fbUserSession6 = this.A04;
            ThreadKey threadKey6 = this.A05;
            LaunchMemuOnboardingOrMimicry launchMemuOnboardingOrMimicry = (LaunchMemuOnboardingOrMimicry) composerEvent;
            C24750yX.A0G(c137236bs, 0);
            AbstractC93764aE.A0j(1, fbUserSession6, threadKey6, launchMemuOnboardingOrMimicry);
            C45401z8 c45401z8 = (C45401z8) C272118f.A01(67779);
            if (!c45401z8.A0L()) {
                Context context3 = c137236bs.A00;
                if (AbstractC31971Xk.A00(context3)) {
                    AbstractC10200Or.A0A(context3, MemuOnboardingIntentHandler.A00);
                    return;
                } else {
                    AbstractC42014Jtp.A05(context3, fbUserSession6, new ImagineMEmuParams(EnumC56830SXs.A05, null, null, C0RG.A00, null, C18P.A0i(), null, null, null, null, C17700kr.A00, C18O.A0x("thread_type", threadKey6.A06.toString()), false, false, false, false, true, true), new C21478AOg(fbUserSession6, c45401z8, 0));
                    return;
                }
            }
            InterfaceC164647mX interfaceC164647mX3 = launchMemuOnboardingOrMimicry.A00;
            if (C6EI.A09(interfaceC164647mX3)) {
                strA06 = C6EI.A06(interfaceC164647mX3);
            } else if (interfaceC164647mX3 == null || (aIGeneratedMetadata = (AIGeneratedMetadata) interfaceC164647mX3.B09(C5WY.A00)) == null || (list = aIGeneratedMetadata.A04) == null) {
                return;
            } else {
                strA06 = (String) AbstractC12100Xa.A0V(list);
            }
            if (strA06 == null) {
                return;
            } else {
                composerEventA00 = A2a.A00(c137236bs.A00, strA06);
            }
        } else {
            if (composerEvent instanceof LaunchMemuRetakePhotosEvent) {
                A00(c137236bs);
                FbUserSession fbUserSession7 = this.A04;
                ThreadKey threadKey7 = this.A05;
                C24750yX.A0G(c137236bs, 0);
                AbstractC93764aE.A0j(1, fbUserSession7, threadKey7, composerEvent);
                if (((C45401z8) C272118f.A01(67779)).A0L()) {
                    AbstractC42014Jtp.A05(c137236bs.A00, fbUserSession7, new ImagineMEmuParams(EnumC56830SXs.A05, null, null, C0RG.A0C, null, C18P.A0i(), null, null, null, null, C17700kr.A00, C18O.A0x("thread_type", threadKey7.A06.toString()), false, false, false, false, true, true), new InterfaceC44492KxZ() { // from class: X.7ec
                        @Override // p000X.InterfaceC44492KxZ
                        public void onFailure(Throwable th) {
                        }

                        @Override // p000X.InterfaceC44492KxZ
                        public /* bridge */ /* synthetic */ void onSuccess(Object obj2) {
                        }
                    });
                    return;
                }
                return;
            }
            if (!(composerEvent instanceof ActivateAiBotImagineEvent)) {
                if (composerEvent instanceof AiBotImagineComposerMenuImpressionEvent) {
                    A00(c137236bs);
                    ThreadKey threadKey8 = this.A05;
                    A0A.A00 = C18O.A0e();
                    ((C2J8) C273418w.A0D(A0A.A01)).A0s(threadKey8, A0A.A00);
                    return;
                }
                if (!(composerEvent instanceof TextChangedEventInternal)) {
                    if (composerEvent instanceof ImagineUpdateIconEvent) {
                        A00(c137236bs);
                        AnonymousClass714 anonymousClass7143 = (AnonymousClass714) interfaceC1518978u.AW9(AnonymousClass714.class);
                        ImagineUpdateIconEvent imagineUpdateIconEvent = (ImagineUpdateIconEvent) composerEvent;
                        C24750yX.A0G(anonymousClass7143, 0);
                        C24750yX.A0G(imagineUpdateIconEvent, 2);
                        anonymousClass7142 = new AnonymousClass714(anonymousClass7143.A00, imagineUpdateIconEvent.A00);
                    } else {
                        if (composerEvent instanceof MessageSentEvent) {
                            A00(c137236bs);
                            anonymousClass714 = (AnonymousClass714) interfaceC1518978u.AW9(AnonymousClass714.class);
                            C24750yX.A0G(anonymousClass714, 0);
                            ckz = null;
                        } else {
                            if (!(composerEvent instanceof ImagineAppliedEvent)) {
                                return;
                            }
                            A00(c137236bs);
                            ImagineAppliedEvent imagineAppliedEvent = (ImagineAppliedEvent) composerEvent;
                            anonymousClass714 = (AnonymousClass714) InterfaceC1518978u.A00(interfaceC1518978u, AnonymousClass714.class);
                            C18P.A1I(imagineAppliedEvent, anonymousClass714);
                            ckz = imagineAppliedEvent.A00;
                        }
                        anonymousClass7142 = new AnonymousClass714(ckz, anonymousClass714.A01);
                    }
                    interfaceC1518978u.Cvj(anonymousClass7142);
                    return;
                }
                A00(c137236bs);
                EBO ebo = this.A07;
                Object obj2 = this.A00.get();
                boolean zA1Z = false;
                C24750yX.A0G(c137236bs, 0);
                C24750yX.A0G(ebo, 1);
                C24750yX.A0G(obj2, 2);
                SpannedString spannedStringValueOf = SpannedString.valueOf(ebo.getText());
                C5WC[] c5wcArr = (C5WC[]) spannedStringValueOf.getSpans(0, spannedStringValueOf.length(), C5WC.class);
                if (c5wcArr == null) {
                    c5wcArr = new C5WC[0];
                }
                Context context4 = c137236bs.A00;
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(context4, 65552);
                FbUserSession fbUserSession8 = C19p.A07;
                C24750yX.A0G(C1BN.A06(interfaceC90234Iy), 0);
                for (C5WC c5wc : c5wcArr) {
                    EnumC134246Ry enumC134246Ry = c5wc.A00;
                    if (enumC134246Ry == EnumC134246Ry.A04 || enumC134246Ry == EnumC134246Ry.A05) {
                        if (!AbstractC31971Xk.A00(context4)) {
                            zA1Z = AbstractC93754aD.A1Z(C1CO.A03(), 72341001749928225L);
                        }
                        AbstractC167517se.A02(c137236bs, new ImagineUpdateIconEvent(zA1Z));
                        return;
                    }
                }
                AbstractC167517se.A02(c137236bs, new ImagineUpdateIconEvent(zA1Z));
                return;
            }
            A00(c137236bs);
            C24750yX.A0G(c137236bs, 0);
            composerEventA00 = AbstractC26581Cg6.A00(CKZ.A0A, null);
        }
        AbstractC167517se.A02(c137236bs, composerEventA00);
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z) {
            return;
        }
        A00(c137236bs);
    }
}
