package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.groupchatupgrades.dismissthreadviewbannerclicklistener.C0133x9b59f80e;
import com.facebook.messaging.composer.ComposerActionBar;
import com.facebook.messaging.cutover.plugins.defaulte2eecomposerblock.DefaultE2EEComposerBlockImplementation;
import com.facebook.messaging.groups.plugins.core.banner.highlightssetting.dismissclicklistener.C0143x9bcdd23e;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.advancedcrypto.threadsettings.AdvancedCryptoThreadOpener;
import com.facebook.messaging.nativepagereply.plugins.highmessagespersecond.hintcard.HMPSHintCardImplementation;
import com.facebook.messaging.wellbeing.enforcementfairness.plugins.hintcard.featurelimits.ReadOnlyFeatureLimitHintCardImplementation;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public final class A7j implements View.OnClickListener {

    /* renamed from: $t */
    public final int f724$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public A7j(Object obj, Object obj2, int i) {
        this.f724$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0108  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        int iA05;
        int i;
        ReadOnlyFeatureLimitHintCardImplementation readOnlyFeatureLimitHintCardImplementation;
        Iterator it;
        Object next;
        C51012Nm c51012Nm;
        switch (this.f724$t) {
            case 0:
                iA05 = C0DX.A05(1140469425);
                C143036mS.A04((C143036mS) this.A01).A0D();
                Function1 function1 = (Function1) this.A00;
                C24750yX.A0F(view);
                function1.invoke(view);
                i = 2002643486;
                break;
            case 1:
                iA05 = C0DX.A05(2141366398);
                InterfaceC22212Ahp interfaceC22212Ahp = ((C144476ot) this.A01).A00;
                C174088Ay c174088Ay = (C174088Ay) this.A00;
                int i2 = c174088Ay.A00;
                HeterogeneousMap heterogeneousMapA00 = c174088Ay.A00();
                C24750yX.A0C(heterogeneousMapA00);
                interfaceC22212Ahp.Br6(heterogeneousMapA00, i2);
                i = -1823283405;
                break;
            case 2:
                iA05 = C0DX.A05(-908421130);
                ((C2S9) AbstractC29061Hl.A06(((C0133x9b59f80e) this.A01).A00, 65705)).A07(null, AbstractC10760Rg.A0W("MSGGCUCountdownBannerDismissal_", ((ThreadKey) this.A00).A04), true);
                i = -519131958;
                break;
            case 3:
                iA05 = C0DX.A05(-458190351);
                C867141t c867141t = ((ComposerActionBar) this.A00).A04;
                Preconditions.checkNotNull(c867141t);
                C180058dK c180058dK = (C180058dK) this.A01;
                C136996bR c136996bR = c867141t.A00.A0S.A00.A0E;
                C179938d4 c179938d4 = c136996bR.A01;
                if (c179938d4 != null) {
                    String str = c180058dK.A06;
                    if (AbstractC180128dW.A00(c179938d4, str, c136996bR.A06)) {
                        c179938d4.A00.A00.Buo(str);
                    }
                }
                i = -1821424634;
                break;
            case 4:
                iA05 = C0DX.A05(-762585052);
                AbstractC165627oS.A0c().A02((Context) this.A00, AbstractC93734aB.A0G("https://www.facebook.com/help/1518695669102556/?helpref=uf_share&ref=learn_more"), (FbUserSession) this.A01);
                i = -1445183469;
                break;
            case 5:
                iA05 = C0DX.A05(-1691701058);
                DefaultE2EEComposerBlockImplementation defaultE2EEComposerBlockImplementation = (DefaultE2EEComposerBlockImplementation) this.A01;
                User user = defaultE2EEComposerBlockImplementation.A05;
                if (user == null) {
                    C18960nH.A0E("DefaultE2EEComposerBlockImplementation", "otherUser is null");
                    i = -372777488;
                    break;
                } else {
                    ((AdvancedCryptoThreadOpener) AbstractC29061Hl.A06(defaultE2EEComposerBlockImplementation.A01, 82943)).A04(defaultE2EEComposerBlockImplementation.A00, (EnumC28021Bz) this.A00, user);
                    i = -112489565;
                    break;
                }
            case 6:
                iA05 = C0DX.A05(1746578505);
                FbUserSession fbUserSession = ((C0143x9bcdd23e) this.A01).A00;
                C140226hG c140226hG = (C140226hG) AbstractC29061Hl.A06(fbUserSession, 69307);
                C27489Cvy c27489Cvy = (C27489Cvy) AbstractC29061Hl.A06(fbUserSession, 69493);
                ThreadKey threadKey = (ThreadKey) this.A00;
                long j = threadKey.A04;
                c140226hG.A03(j);
                c140226hG.A02(j);
                c27489Cvy.A00(threadKey);
                i = 81182542;
                break;
            case 7:
                iA05 = C0DX.A05(-1204077037);
                InterfaceC164647mX interfaceC164647mX = ((C131016Ek) ((InterfaceC21908AcS) this.A00)).A00;
                AbstractC165637oT.A1M(C6EI.A09(interfaceC164647mX) ? CKZ.A0K : CKZ.A0L, ((C1732687b) this.A01).A01, interfaceC164647mX);
                i = -803148098;
                break;
            case 8:
                iA05 = C0DX.A05(-1535161723);
                C170267xJ c170267xJ = (C170267xJ) this.A01;
                AbstractC165637oT.A1M(CKZ.A0B, c170267xJ.A01, ((C131016Ek) ((InterfaceC21908AcS) this.A00)).A00);
                C2J8 c2j8A10 = AbstractC165627oS.A10();
                ThreadKey threadKey2 = c170267xJ.A00;
                C2J8.A0B(C2ON.A0s, C2J9.A00(threadKey2), c2j8A10, Boolean.valueOf(threadKey2.A15()), "meta_ai_edit_with_ai_remix_mustache_text", C18O.A0g(threadKey2), 0, 8);
                i = 989387920;
                break;
            case 9:
                iA05 = C0DX.A05(-1169096759);
                C205829pb c205829pb = (C205829pb) this.A00;
                HMPSHintCardImplementation hMPSHintCardImplementation = (HMPSHintCardImplementation) this.A01;
                FbUserSession fbUserSession2 = hMPSHintCardImplementation.A01;
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c205829pb.A00), "messenger_business_high_messages_per_second_hint_card_click");
                if (c62112rgA0A.isSampled()) {
                    C62112rg.A06(c62112rgA0A, C18M.A00(72));
                    C62112rg.A03(new C9BM(), c62112rgA0A, fbUserSession2);
                }
                AbstractC68983Dw.A00(hMPSHintCardImplementation.A00);
                i = 1374129997;
                break;
            case 10:
                iA05 = C0DX.A05(437320557);
                AGS ags = (AGS) this.A00;
                if (ags != null) {
                    ((C176178Kg) this.A01).A0d(ags);
                }
                i = -728082618;
                break;
            case 11:
                iA05 = C0DX.A05(-661642217);
                InterfaceC22212Ahp interfaceC22212Ahp2 = (InterfaceC22212Ahp) this.A00;
                C142566lf c142566lf = (C142566lf) this.A01;
                int i3 = c142566lf.A01;
                String str2 = c142566lf.A0J;
                C24750yX.A0C(str2);
                Long l = c142566lf.A0E;
                HeterogeneousMap heterogeneousMapA002 = c142566lf.A00();
                C24750yX.A0C(heterogeneousMapA002);
                interfaceC22212Ahp2.AOv(heterogeneousMapA002, l, str2, i3);
                i = 993372940;
                break;
            case 12:
                iA05 = C0DX.A05(-1336158098);
                InterfaceC22212Ahp interfaceC22212Ahp3 = (InterfaceC22212Ahp) this.A00;
                C142566lf c142566lf2 = (C142566lf) this.A01;
                int i4 = c142566lf2.A01;
                HeterogeneousMap heterogeneousMapA003 = c142566lf2.A00();
                C24750yX.A0C(heterogeneousMapA003);
                interfaceC22212Ahp3.Br9(heterogeneousMapA003, i4);
                i = 296915981;
                break;
            case 13:
                iA05 = C0DX.A05(334799301);
                List list = (List) this.A00;
                if ((list instanceof Collection) && list.isEmpty()) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    while (r4.hasNext()) {
                    }
                    it = arrayListA0t.iterator();
                    if (it.hasNext()) {
                    }
                    c51012Nm = (C51012Nm) next;
                    if (c51012Nm != null) {
                    }
                    readOnlyFeatureLimitHintCardImplementation = (ReadOnlyFeatureLimitHintCardImplementation) this.A01;
                    List list2 = ReadOnlyFeatureLimitHintCardImplementation.A0D;
                    if (C18N.A1X(AbstractC165637oT.A0f(readOnlyFeatureLimitHintCardImplementation.A03), 36317461773365792L)) {
                    }
                    i = 405510904;
                } else {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (((C51012Nm) it2.next()).A04 == C21j.A04) {
                            ReadOnlyFeatureLimitHintCardImplementation readOnlyFeatureLimitHintCardImplementation2 = (ReadOnlyFeatureLimitHintCardImplementation) this.A01;
                            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                            for (Object obj : list) {
                                if (((C51012Nm) obj).A04 != C21j.A05) {
                                    arrayListA0t2.add(obj);
                                }
                            }
                            C51012Nm[] c51012NmArr = (C51012Nm[]) arrayListA0t2.toArray(new C51012Nm[0]);
                            ReadOnlyFeatureLimitHintCardImplementation.A01(readOnlyFeatureLimitHintCardImplementation2, (C51012Nm[]) Arrays.copyOf(c51012NmArr, c51012NmArr.length));
                            readOnlyFeatureLimitHintCardImplementation = (ReadOnlyFeatureLimitHintCardImplementation) this.A01;
                            List list22 = ReadOnlyFeatureLimitHintCardImplementation.A0D;
                            if (C18N.A1X(AbstractC165637oT.A0f(readOnlyFeatureLimitHintCardImplementation.A03), 36317461773365792L)) {
                                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                                for (Object obj2 : list) {
                                    if (((C51012Nm) obj2).A04 == C21j.A05) {
                                        arrayListA0t3.add(obj2);
                                    }
                                }
                                Iterator it3 = arrayListA0t3.iterator();
                                while (it3.hasNext()) {
                                    ReadOnlyFeatureLimitHintCardImplementation.A01(readOnlyFeatureLimitHintCardImplementation, (C51012Nm) it3.next());
                                }
                            }
                            i = 405510904;
                            break;
                        }
                    }
                    ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                    for (Object obj3 : list) {
                        if (((C51012Nm) obj3).A04 == C21j.A03) {
                            arrayListA0t4.add(obj3);
                        }
                    }
                    it = arrayListA0t4.iterator();
                    if (it.hasNext()) {
                        next = null;
                    } else {
                        next = it.next();
                        if (it.hasNext()) {
                            long j2 = ((C51012Nm) next).A00;
                            do {
                                Object next2 = it.next();
                                long j3 = ((C51012Nm) next2).A00;
                                if (j2 < j3) {
                                    next = next2;
                                    j2 = j3;
                                }
                            } while (it.hasNext());
                        }
                    }
                    c51012Nm = (C51012Nm) next;
                    if (c51012Nm != null) {
                        ReadOnlyFeatureLimitHintCardImplementation readOnlyFeatureLimitHintCardImplementation3 = (ReadOnlyFeatureLimitHintCardImplementation) this.A01;
                        List list3 = ReadOnlyFeatureLimitHintCardImplementation.A0D;
                        ((C182778iv) readOnlyFeatureLimitHintCardImplementation3.A0C.getValue()).A00(c51012Nm.A01);
                        ((C209309xK) C273418w.A0D(readOnlyFeatureLimitHintCardImplementation3.A08)).A00(readOnlyFeatureLimitHintCardImplementation3.A00, c51012Nm);
                    }
                    readOnlyFeatureLimitHintCardImplementation = (ReadOnlyFeatureLimitHintCardImplementation) this.A01;
                    List list222 = ReadOnlyFeatureLimitHintCardImplementation.A0D;
                    if (C18N.A1X(AbstractC165637oT.A0f(readOnlyFeatureLimitHintCardImplementation.A03), 36317461773365792L)) {
                    }
                    i = 405510904;
                }
                break;
            case 14:
                iA05 = C0DX.A05(1975421651);
                ((C8tG) this.A01).A08((FbUserSession) this.A00);
                i = -1223215354;
                break;
            default:
                return;
        }
        C0DX.A0B(i, iA05);
    }
}
