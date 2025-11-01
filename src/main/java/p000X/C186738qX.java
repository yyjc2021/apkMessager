package p000X;

import android.animation.Animator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.Constants;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagelist.MessageListOnDataRenderStart;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.presence.note.animatedemoji.NotesAnimatedEmoji;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnDataFetchRenderStart;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.8qX */
/* loaded from: classes5.dex */
public final class C186738qX extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f457$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C186738qX(int i, Object obj, Object obj2, Object obj3) {
        super(0);
        this.f457$t = i;
        this.A00 = obj;
        this.A02 = obj2;
        this.A01 = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:286:0x0433  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        boolean z;
        InterfaceC17500kW c22440Alf;
        C130686Cw c130686Cw;
        switch (this.f457$t) {
            case 0:
                C168827uu c168827uu = (C168827uu) this.A01;
                C1512972b c1512972b = (C1512972b) this.A02;
                long jA0w = c1512972b.A01.A0w();
                C72W c72w = c1512972b.A07;
                String str = c72w != null ? c72w.A06 : null;
                if (c72w != null) {
                    z = c72w.A0C;
                }
                C168827uu.A00(c168827uu, str, "user_dismissed", jA0w, 6L, 2L, z);
                ((C2JG) this.A00).A01();
                return C0Es.A00;
            case 1:
                C168827uu c168827uu2 = (C168827uu) this.A01;
                C1512972b c1512972b2 = (C1512972b) this.A02;
                long jA0w2 = c1512972b2.A01.A0w();
                C72W c72w2 = c1512972b2.A07;
                C168827uu.A00(c168827uu2, c72w2 != null ? c72w2.A06 : null, "user_dismissed", jA0w2, 6L, 1L, false);
                ((C2JG) this.A00).A01();
                return C0Es.A00;
            case 2:
                C168827uu c168827uu3 = (C168827uu) this.A01;
                C1512972b c1512972b3 = (C1512972b) this.A02;
                long jA0w3 = c1512972b3.A01.A0w();
                C72W c72w3 = c1512972b3.A07;
                C168827uu.A00(c168827uu3, c72w3 != null ? c72w3.A06 : null, "user_dismissed", jA0w3, 6L, 3L, true);
                ((C2JG) this.A00).A01();
                return C0Es.A00;
            case 3:
                C144586p4 c144586p4 = (C144586p4) this.A02;
                InterfaceC22249AiT c130686Cw2 = (InterfaceC22249AiT) this.A01;
                c144586p4.A0s = c130686Cw2.Awf() == 2;
                c144586p4.A0W.Cjl(new OnDataFetchRenderStart(c130686Cw2));
                InterfaceC875945w interfaceC875945wA00 = C1ON.A00();
                ThreadKey threadKey = c144586p4.A0L;
                C130656Ct c130656Ct = (C130656Ct) c130686Cw2.B06().A00(C130656Ct.A01);
                interfaceC875945wA00.Cjl(new MessageListOnDataRenderStart(threadKey, c130656Ct != null ? c130656Ct.A00 : null));
                if (!C24750yX.areEqual(threadKey, c130686Cw2.BIw())) {
                    if (!c144586p4.A0u) {
                        ((C0NX) C273418w.A0D(c144586p4.A0H)).ACl("Rendering messages with different threadKeys", 408160247).report();
                        c144586p4.A0u = true;
                    }
                    C130556Cj c130556Cj = new C130556Cj(InterfaceC142656lo.A00);
                    c130556Cj.A00 = 2;
                    c130556Cj.A03 = threadKey;
                    return C144586p4.A00(c144586p4, new C130686Cw(c130556Cj), c144586p4.A0v);
                }
                Long l = c144586p4.A0r;
                ArrayList arrayListA0t = null;
                if (l != null) {
                    long jLongValue = l.longValue();
                    if ((c130686Cw2 instanceof C130686Cw) && (c130686Cw = (C130686Cw) c130686Cw2) != null) {
                        List list = c130686Cw.A0B;
                        if (list != null) {
                            arrayListA0t = AnonymousClass001.A0t();
                            for (Object obj : list) {
                                if (AbstractC165607oQ.A0w((InterfaceC21908AcS) obj).A02 >= jLongValue) {
                                    arrayListA0t.add(obj);
                                }
                            }
                        }
                        C130556Cj c130556Cj2 = new C130556Cj(c130686Cw);
                        c130556Cj2.A0B = arrayListA0t;
                        c130686Cw2 = new C130686Cw(c130556Cj2);
                    }
                }
                return C144586p4.A00(c144586p4, c130686Cw2, c144586p4.A0v);
            case 4:
                C1726284j c1726284j = (C1726284j) this.A02;
                C2JG c2jg = (C2JG) this.A01;
                C1075453g c1075453g = (C1075453g) this.A00;
                Long l2 = c1726284j.A07;
                if (l2 == null || l2.longValue() == -1 || c1726284j.A05 == null) {
                    c2jg.A03(EnumC1728985n.A05);
                } else {
                    c1075453g.A01(AbstractC42681u7.A02(null, null, new C22380Akg(c2jg, c1726284j, (InterfaceC09350Kg) null, 28), AbstractC93754aD.A10(), 3));
                }
                return new C2JO(new C22382Aki(c1075453g, 47));
            case 5:
                C1075453g c1075453g2 = (C1075453g) this.A00;
                AbstractC42311tU.A00();
                Object obj2 = c1075453g2.A00;
                C184518m3 c184518m3 = (C184518m3) this.A02;
                C8YD c8yd = c184518m3.A02;
                if (obj2 != c8yd && c8yd == C8YD.A03) {
                    C479229a c479229a = (C479229a) this.A01;
                    Context applicationContext = c479229a.A06.A0C.getApplicationContext();
                    C24750yX.A0C(applicationContext);
                    CharSequence charSequenceA05 = C184518m3.A05(c479229a, c184518m3);
                    Object systemService = applicationContext.getSystemService("accessibility");
                    AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
                    if (AbstractC879047q.A01(applicationContext, true) && accessibilityManager != null) {
                        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET);
                        accessibilityEventObtain.getText().add(charSequenceA05);
                        accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
                    }
                }
                c1075453g2.A01(c8yd);
                return null;
            case 6:
                NotesAnimatedEmoji notesAnimatedEmoji = (NotesAnimatedEmoji) this.A00;
                C123705s5 c123705s5 = (C123705s5) this.A02;
                FbUserSession fbUserSession = c123705s5.A02;
                String str2 = c123705s5.A05;
                int iA05 = AbstractC165637oT.A05((C479229a) this.A01, c123705s5.A00);
                C24750yX.A0I(fbUserSession, str2);
                C02M.A05("NotesAnimatedEmoji.getPlaceholder", -1424507817);
                try {
                    List listA00 = NotesAnimatedEmoji.A00(notesAnimatedEmoji, str2);
                    if (listA00.isEmpty()) {
                        C02M.A00(1018857403);
                        return null;
                    }
                    Drawable drawableAlb = AbstractC165627oS.A0y(notesAnimatedEmoji.A02).Alb((Emoji) AbstractC12100Xa.A0U(listA00), iA05);
                    C02M.A00(1584926445);
                    return drawableAlb;
                } catch (Throwable th) {
                    C02M.A00(1355781325);
                    throw th;
                }
            case 7:
                final C62S c62s = (C62S) this.A02;
                final C1075453g c1075453g3 = (C1075453g) this.A00;
                InterfaceC76183ed interfaceC76183ed = new InterfaceC76183ed() { // from class: X.62X
                    @Override // p000X.InterfaceC76183ed
                    public void CA3() {
                        C1075453g c1075453g4 = c1075453g3;
                        AbstractC42311tU.A00();
                        Animator animator = (Animator) c1075453g4.A00;
                        if (animator != null) {
                            animator.pause();
                        }
                    }

                    @Override // p000X.InterfaceC76183ed
                    public void CeO() {
                        C1075453g c1075453g4 = c1075453g3;
                        AbstractC42311tU.A00();
                        Animator animator = (Animator) c1075453g4.A00;
                        if (animator == null || !animator.isPaused()) {
                            return;
                        }
                        AbstractC42311tU.A00();
                        Animator animator2 = (Animator) c1075453g4.A00;
                        if (animator2 != null) {
                            animator2.resume();
                        }
                    }
                };
                C463322a c463322a = (C463322a) this.A01;
                c463322a.A00.add(interfaceC76183ed);
                return new C2JO(new C22688Apo(4, c463322a, interfaceC76183ed));
            case 8:
                C140626hx c140626hx = (C140626hx) this.A02;
                ThreadKey threadKeyBIw = c140626hx.BIw();
                HeterogeneousMap heterogeneousMapBIu = c140626hx.BIu();
                FbUserSession fbUserSessionAo4 = c140626hx.Ao4();
                InterfaceC22548AnS interfaceC22548AnS = (InterfaceC22548AnS) this.A01;
                C149256xQ c149256xQ = (C149256xQ) c140626hx.A07;
                InterfaceC22349AkA interfaceC22349AkA = c149256xQ.A0W;
                C4H5 c4h5Adn = interfaceC22349AkA.Adn();
                MigColorScheme migColorSchemeAf6 = c149256xQ.Af6();
                InterfaceC22348Ak9 interfaceC22348Ak9Af7 = interfaceC22349AkA.Af7();
                C0M4 c0m4 = ((C273418w) this.A00).A00;
                boolean zA1Q = ((C34781ei) c0m4.get()).A1Q(threadKeyBIw, true);
                c0m4.get();
                return new C170507xi(fbUserSessionAo4, threadKeyBIw, migColorSchemeAf6, interfaceC22548AnS, c4h5Adn, heterogeneousMapBIu, interfaceC22348Ak9Af7, zA1Q, !C34781ei.A0h(fbUserSessionAo4, threadKeyBIw));
            case 9:
                FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                C140626hx c140626hx2 = (C140626hx) this.A02;
                C0K4 c0k4 = (C0K4) this.A01;
                return new AN2(fbUserSession2, c0k4 != null ? (InterfaceC22189AhI) c0k4.getValue() : null, c140626hx2.AyX(), c140626hx2.BDt());
            case 10:
                JX1 jx1 = (JX1) AbstractC165607oQ.A14(this.A01);
                C140626hx c140626hx3 = (C140626hx) this.A02;
                return new AN3(c140626hx3.Af7(), (InterfaceC22151Agb) AbstractC165607oQ.A14(this.A00), jx1, c140626hx3.AyX(), c140626hx3.BDt());
            case 11:
                AbstractC272018e.A05(68057);
                C140626hx c140626hx4 = (C140626hx) this.A02;
                InterfaceC90084Ig interfaceC90084IgAr1 = c140626hx4.Ar1();
                ThreadKey threadKeyBIw2 = c140626hx4.BIw();
                C0K4 c0k42 = (C0K4) this.A01;
                C0K4 c0k43 = (C0K4) this.A00;
                InterfaceC22070Af6 interfaceC22070Af6 = c140626hx4.A07;
                C169637wI c169637wI = new C169637wI(threadKeyBIw2, c140626hx4.Amx(), ((C149256xQ) interfaceC22070Af6).A0W.BIu(), interfaceC90084IgAr1, c0k42, c0k43);
                InterfaceC22349AkA interfaceC22349AkA2 = (InterfaceC22349AkA) interfaceC22070Af6;
                C24750yX.A0G(interfaceC22349AkA2, 1);
                ThreadKey threadKeyBIw3 = interfaceC22349AkA2.BIw();
                return threadKeyBIw3.A1J() ? new ALP(threadKeyBIw3, c169637wI, interfaceC22349AkA2.Ar1(), AbstractC167417sT.A00(interfaceC22349AkA2)) : c169637wI;
            case 12:
                C43081up c43081upA01 = AbstractC42831uN.A01();
                C1728585j c1728585j = (C1728585j) this.A02;
                long j = C1728585j.A07;
                Set set = c1728585j.A03;
                if (set == null) {
                    InterfaceC17500kW interfaceC17500kWB3X = c1728585j.A01.B3X(c1728585j.A00);
                    if (interfaceC17500kWB3X != null) {
                        c22440Alf = new AnonymousClass189((Function2) new C36497HVq(this.A01, (InterfaceC09350Kg) null, 0, 42), interfaceC17500kWB3X, 4);
                    }
                    return new C2JO(new C22462Am2(c43081upA01, 12));
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    InterfaceC17500kW interfaceC17500kWB3X2 = c1728585j.A01.B3X(((Number) it.next()).longValue());
                    if (interfaceC17500kWB3X2 != null) {
                        arrayList.add(interfaceC17500kWB3X2);
                    }
                }
                c22440Alf = new C22440Alf(this.A00, AbstractC12100Xa.A0m(arrayList).toArray(new InterfaceC17500kW[0]), 40);
                C0B1.A03(c43081upA01, c22440Alf);
                return new C2JO(new C22462Am2(c43081upA01, 12));
            case 13:
                C43081up c43081upA012 = AbstractC42831uN.A01();
                C1730085z c1730085z = (C1730085z) this.A02;
                C0B1.A03(c43081upA012, new AnonymousClass189((Function2) new C22471AmB(this.A00, this.A01, (InterfaceC09350Kg) null, 40), (InterfaceC17500kW) C2X9.A00((C2X9) c1730085z.A01, c1730085z.A00), 4));
                return new C2JO(new C22462Am2(c43081upA012, 13));
            case 14:
                C41681s6 c41681s6 = ((C479229a) this.A01).A06;
                C170807yD c170807yD = new C170807yD(c41681s6, new C170797yC());
                C170777yA c170777yA = (C170777yA) this.A02;
                FbUserSession fbUserSession3 = c170777yA.A00;
                C170797yC c170797yC = c170807yD.A01;
                c170797yC.A01 = fbUserSession3;
                BitSet bitSet = c170807yD.A02;
                bitSet.set(1);
                c170807yD.A21(AnonymousClass277.VERTICAL, C01882._name_removed__res_0x7f190008);
                InterfaceC22208Ahj interfaceC22208Ahj = c170777yA.A03;
                Context context = c41681s6.A0C;
                C24750yX.A0C(context);
                c170797yC.A00 = interfaceC22208Ahj.B8n(context, C0RG.A00, c170777yA.A0A);
                bitSet.set(2);
                List list2 = (List) this.A00;
                if (list2 != null) {
                    if (c170797yC.A04.isEmpty()) {
                        c170797yC.A04 = list2;
                    } else {
                        c170797yC.A04.addAll(list2);
                    }
                }
                c170797yC.A05 = c170777yA.A09;
                c170797yC.A03 = c170777yA.A08;
                c170797yC.A02 = c170777yA.A05;
                bitSet.set(0);
                return c170807yD.A2N();
            case 15:
                return new AJu(((C147566uS) this.A02).A00, (BlueServiceOperationFactory) this.A00, (EnumC147146tj) this.A01);
            case 16:
                AnonymousClass857 anonymousClass857 = (AnonymousClass857) this.A02;
                C479229a c479229a2 = (C479229a) this.A01;
                InterfaceC22036AeY interfaceC22036AeY = anonymousClass857.A08;
                if (interfaceC22036AeY == null) {
                    return anonymousClass857.A0B;
                }
                AnonymousClass858 anonymousClass858 = AnonymousClass858.A00;
                Resources resources = c479229a2.A06.A0C.getResources();
                C24750yX.A0C(resources);
                return anonymousClass858.A00(resources, anonymousClass857.A07, interfaceC22036AeY, anonymousClass857.A0B, anonymousClass857.A02);
            default:
                return C6E1.A00(AbstractC130916Dv.A00(new C188038sz(0, this.A00, this.A01, this.A02), ZonePolicy.A0F), C0RG.A0H);
        }
    }
}
