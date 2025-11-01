package p000X;

import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.customthreads.threadsettings.picker.customtheme.fragment.GeneratedThemeCreationFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.secure.securewebview.SecureWebView;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.generativeai.suggestions.model.GeneratedStickerSuggestion;
import com.facebook.xapp.messaging.generativeai.suggestions.model.GeneratedThemeSuggestion;
import com.facebook.xapp.messaging.powerups.composer.event.SendPowerUpEvent;
import com.facebook.xapp.messaging.powerups.events.OnDoubleTapPowerUpInThread;
import com.facebook.xapp.messaging.powerups.events.OnRenderPowerup;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.facebook.xapp.messaging.xma.event.XmaClickEvent;
import com.facebook.xapp.messaging.xma.event.XmaImpressionEvent;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.8rE */
/* loaded from: classes5.dex */
public final class C187128rE extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f472$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C187128rE(int i, Object obj, Object obj2) {
        super(1);
        this.f472$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    public static C187128rE A00(Object obj, Object obj2, int i) {
        return new C187128rE(i, obj, obj2);
    }

    private final void A01() {
        C9L6 c9l6 = (C9L6) this.A01;
        Object obj = this.A00;
        C71W c71w = c9l6.A03;
        C200949g7 c200949g7 = c9l6.A01;
        EnumC113145Sj enumC113145SjA00 = c200949g7.A00();
        C24750yX.A0I(obj, enumC113145SjA00);
        if ((!AbstractC18130li.A0Q(c71w.A00)) && enumC113145SjA00.isAvatarType) {
            C0M4 c0m4 = c71w.A01.A00;
            C41913Jrc c41913Jrc = (C41913Jrc) c0m4.get();
            ThreadKey threadKey = c71w.A02;
            c41913Jrc.A02(threadKey);
            ((C41913Jrc) c0m4.get()).A04(threadKey, enumC113145SjA00, c71w.A00);
        }
        C4H5 c4h5 = c9l6.A02;
        SendPowerUpEvent sendPowerUpEvent = new SendPowerUpEvent();
        sendPowerUpEvent.A00 = c200949g7;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c4h5.ARf(sendPowerUpEvent);
    }

    private final void A02() {
        C169947wn c169947wn = (C169947wn) this.A01;
        InterfaceC875945w interfaceC875945w = c169947wn.A03;
        Integer num = C0RG.A0N;
        InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) this.A00;
        C24750yX.A0K(interfaceC164647mX, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.xma.XmaMessage");
        C113955Wf c113955Wf = (C113955Wf) interfaceC164647mX;
        C18P.A1I(num, c113955Wf);
        XmaClickEvent xmaClickEvent = new XmaClickEvent();
        xmaClickEvent.A01 = num;
        xmaClickEvent.A00 = c113955Wf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC875945w.Cjl(xmaClickEvent);
        C0M4 c0m4 = c169947wn.A01.A00;
        if (((C111455Kn) c0m4.get()).A08() && ((C111455Kn) c0m4.get()).A09()) {
            ((C111455Kn) c0m4.get()).A06(c169947wn.A00, "com.instagram.barcelona");
        } else {
            ((C06I) C273418w.A0D(c169947wn.A02)).A03().A0B(c169947wn.A00, AbstractC93734aB.A0D(Uri.parse("https://play.google.com/store/apps/details?id=com.instagram.barcelona")));
        }
    }

    private final void A03() {
        ANU anu = (ANU) this.A01;
        InterfaceC875945w interfaceC875945w = anu.A01;
        InterfaceC22136AgM interfaceC22136AgM = anu.A02;
        InterfaceC21908AcS interfaceC21908AcS = (InterfaceC21908AcS) this.A00;
        C24750yX.A0G(interfaceC21908AcS, 2);
        OnDoubleTapPowerUpInThread onDoubleTapPowerUpInThread = new OnDoubleTapPowerUpInThread();
        onDoubleTapPowerUpInThread.A00 = interfaceC22136AgM;
        onDoubleTapPowerUpInThread.A01 = interfaceC21908AcS;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC875945w.Cjl(onDoubleTapPowerUpInThread);
    }

    private final void A04() {
        InterfaceC875945w interfaceC875945w = ((ANU) this.A01).A01;
        InterfaceC22206Ahh interfaceC22206Ahh = (InterfaceC22206Ahh) this.A00;
        C24750yX.A0G(interfaceC22206Ahh, 1);
        OnRenderPowerup onRenderPowerup = new OnRenderPowerup();
        onRenderPowerup.A00 = interfaceC22206Ahh;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC875945w.Cjl(onRenderPowerup);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:364:0x066f A[PHI: r0
      0x066f: PHI (r0v80 kotlin.jvm.functions.Function0) = 
      (r0v14 kotlin.jvm.functions.Function0)
      (r0v67 kotlin.jvm.functions.Function0)
      (r0v70 kotlin.jvm.functions.Function0)
      (r0v79 kotlin.jvm.functions.Function0)
      (r0v85 kotlin.jvm.functions.Function0)
     binds: [B:363:0x066d, B:323:0x04d6, B:320:0x04c3, B:317:0x0499, B:316:0x048a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C49412Fr c49412Fr;
        Object[] objArrA1Z;
        Object obj2;
        int i;
        Function0 function0;
        C45441zC c45441zC;
        Float fValueOf;
        InterfaceC22043Aef interfaceC22043Aef;
        String promptText;
        C25257BtD c25257BtD;
        Photo photo;
        InterfaceC147926v3 interfaceC147926v3;
        FbUserSession fbUserSession;
        String str;
        boolean zA1U;
        Object obj3;
        Function2 function2;
        AbstractC62992t9 abstractC62992t9;
        ImmutableList immutableListA0c;
        switch (this.f472$t) {
            case 0:
                C26822Ck7 c26822Ck7 = ((C24447Bfw) this.A01).A01;
                CXI cxi = (CXI) this.A00;
                C24750yX.A0G(cxi, 0);
                GeneratedThemeCreationFragment generatedThemeCreationFragment = c26822Ck7.A00;
                generatedThemeCreationFragment.A0K = cxi;
                EditText editText = generatedThemeCreationFragment.A02;
                if (editText != null) {
                    editText.setText(cxi.A04);
                }
                GeneratedThemeCreationFragment.A0L(generatedThemeCreationFragment);
                return C0Es.A00;
            case 1:
                c49412Fr = (C49412Fr) obj;
                C24750yX.A0G(c49412Fr, 0);
                C25265BtL c25265BtL = (C25265BtL) this.A01;
                objArrA1Z = AnonymousClass001.A1Z(c25265BtL.A01);
                obj2 = this.A00;
                i = 8;
                c25257BtD = c25265BtL;
                c49412Fr.A02(new C36627Hac(i, obj2, c25257BtD), objArrA1Z);
                return C0Es.A00;
            case 2:
                C9OK c9ok = (C9OK) this.A01;
                interfaceC22043Aef = c9ok.A04;
                if (interfaceC22043Aef != null) {
                    promptText = ((InterfaceC22042Aee) c9ok.A05.get(AbstractC165627oS.A08((C2JG) this.A00))).getPromptText();
                    interfaceC22043Aef.BvY(promptText);
                }
                return C0Es.A00;
            case 3:
                interfaceC22043Aef = (InterfaceC22043Aef) this.A01;
                promptText = ((GeneratedStickerSuggestion) this.A00).prompt;
                interfaceC22043Aef.BvY(promptText);
                return C0Es.A00;
            case 4:
                interfaceC22043Aef = (InterfaceC22043Aef) this.A01;
                promptText = ((GeneratedThemeSuggestion) this.A00).prompt;
                interfaceC22043Aef.BvY(promptText);
                return C0Es.A00;
            case 5:
                C49412Fr c49412Fr2 = (C49412Fr) obj;
                C24750yX.A0G(c49412Fr2, 0);
                C49352Fl.A01(((C196639Oi) this.A01).A00, c49412Fr2, C21847AbM.A00);
                return C0Es.A00;
            case 6:
                C4b5 c4b5A0F = AbstractC165617oR.A0F(obj);
                C9N7 c9n7 = (C9N7) this.A01;
                c9n7.A01.Bud(AbstractC480329m.A00((C479229a) this.A00), c4b5A0F.A00(), c9n7.A02);
                return C0Es.A00;
            case 7:
                A04();
                return C0Es.A00;
            case 8:
                A03();
                return C0Es.A00;
            case 9:
                A01();
                return C0Es.A00;
            case 10:
                ((InterfaceC22056Aes) this.A01).CNu((Reaction) this.A00);
                return C0Es.A00;
            case 11:
                AbstractC165617oR.A0F(obj).A00().getLocationOnScreen(new int[2]);
                C95U c95u = (C95U) this.A01;
                InterfaceC22059Aev interfaceC22059Aev = c95u.A04;
                if (interfaceC22059Aev != null) {
                    interfaceC22059Aev.Bna(((C479229a) this.A00).A06, c95u.A05);
                }
                return C0Es.A00;
            case 12:
                C208549vb c208549vb = (C208549vb) obj;
                C24750yX.A0G(c208549vb, 0);
                C94M c94m = (C94M) this.A01;
                long j = C94M.A0F;
                if (c94m.A0C) {
                    c208549vb.A00().performHapticFeedback(0);
                }
                InterfaceC22142AgS interfaceC22142AgS = c94m.A03;
                if (interfaceC22142AgS != null) {
                    return Boolean.valueOf(interfaceC22142AgS.CNx(c94m.A06));
                }
                throw AnonymousClass001.A0O();
            case 13:
                float fA00 = C18N.A00(obj);
                C45441zC c45441zC2 = (C45441zC) this.A00;
                c45441zC = (C45441zC) this.A01;
                fValueOf = Float.valueOf(fA00);
                c45441zC2.A00(fValueOf);
                c45441zC.A00(fValueOf);
                return C0Es.A00;
            case 14:
                float fA002 = C18N.A00(obj) * AbstractC165617oR.A02((C479229a) this.A01, C94M.A0F);
                c45441zC = (C45441zC) this.A00;
                fValueOf = Float.valueOf(fA002);
                c45441zC.A00(fValueOf);
                return C0Es.A00;
            case 15:
                List list = (List) obj;
                if (list == null || list.isEmpty()) {
                    abstractC62992t9 = (AbstractC62992t9) this.A00;
                    immutableListA0c = C18N.A0c();
                } else {
                    abstractC62992t9 = (AbstractC62992t9) this.A00;
                    Object objA0p = C18N.A0p(list);
                    if (objA0p == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    List list2 = (List) objA0p;
                    Object obj4 = list.get(1);
                    if (obj4 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    List<Sticker> list3 = (List) obj4;
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    Iterator it = list2.iterator();
                    int i2 = 40;
                    while (true) {
                        if (it.hasNext()) {
                            Sticker sticker = (Sticker) it.next();
                            if (AbstractC184588mE.A00(sticker)) {
                                arrayListA0t.add(sticker);
                                hashSetA0x.add(sticker.A0D);
                                i2--;
                                if (i2 <= 0) {
                                }
                            }
                        } else {
                            for (Sticker sticker2 : list3) {
                                if (!hashSetA0x.contains(sticker2.A0D)) {
                                    arrayListA0t.add(sticker2);
                                    i2--;
                                    if (i2 == 0) {
                                    }
                                }
                            }
                        }
                    }
                    immutableListA0c = C18N.A0d(arrayListA0t);
                }
                zA1U = abstractC62992t9.set(new C27201CqW(immutableListA0c, null));
                return Boolean.valueOf(zA1U);
            case 16:
                C196519Nu c196519Nu = (C196519Nu) this.A01;
                if (c196519Nu.A08 == C0RG.A00) {
                    A1Z.A00.A00((FbUserSession) this.A00, c196519Nu.A00, c196519Nu.A02, c196519Nu.A03, c196519Nu.A05, c196519Nu.A07);
                }
                return C0Es.A00;
            case 17:
                ((AnonymousClass806) C273318u.A05(AbstractC480329m.A00((InterfaceC881248q) this.A00), 67096)).A0B(EnumC1720081a.A0B);
                return C0Es.A00;
            case 18:
                ((C2JG) this.A00).A01();
                function0 = ((C195599Kg) this.A01).A02;
                function0.invoke();
                return C0Es.A00;
            case 19:
                ((C2JG) this.A00).A01();
                function0 = ((C195619Ki) this.A01).A02;
                function0.invoke();
                return C0Es.A00;
            case 20:
                C188528ud c188528ud = (C188528ud) this.A01;
                c188528ud.A01.CF9((FbUserSession) this.A00, c188528ud.A04);
                return C0Es.A00;
            case 21:
                C24819Blw c24819Blw = (C24819Blw) this.A01;
                C2H4 c2h4 = (C2H4) this.A00;
                function0 = c24819Blw.A06;
                if (function0 == null) {
                    C272118f.A01(101306);
                    AbstractC480329m.A00(c2h4);
                } else {
                    function0.invoke();
                }
                return C0Es.A00;
            case 22:
                function0 = ((C24819Blw) this.A01).A07;
                if (function0 != null) {
                }
                return C0Es.A00;
            case 23:
                return C0Es.A00;
            case 24:
                ((C9M4) this.A01).A06.invoke(AbstractC480329m.A00((C2H4) this.A00));
                return C0Es.A00;
            case 25:
                C27632Cyy c27632Cyy = (C27632Cyy) obj;
                AbstractC165637oT.A1C(c27632Cyy);
                Integer num = ((C9M5) this.A01).A05;
                if (num != null) {
                    AccessibilityNodeInfoCompat accessibilityNodeInfoCompatA02 = c27632Cyy.A02();
                    C0QJ c0qj = C0QJ.A04;
                    AbstractC165627oS.A1D(accessibilityNodeInfoCompatA02, AbstractC480029j.A08((C479229a) this.A00, num.intValue()));
                }
                return C0Es.A00;
            case 26:
                photo = (Photo) obj;
                C24750yX.A0G(photo, 0);
                C188078te c188078te = (C188078te) this.A01;
                interfaceC147926v3 = c188078te.A0C;
                fbUserSession = c188078te.A00;
                return interfaceC147926v3.AyZ(fbUserSession, (AbstractC187088rA) this.A00, photo);
            case 27:
                photo = (Photo) obj;
                C24750yX.A0G(photo, 0);
                C21426AMg c21426AMg = (C21426AMg) this.A01;
                interfaceC147926v3 = c21426AMg.A0B;
                fbUserSession = c21426AMg.A00;
                return interfaceC147926v3.AyZ(fbUserSession, (AbstractC187088rA) this.A00, photo);
            case 28:
            case 29:
            default:
                zA1U = false;
                C24750yX.A0G(obj, 0);
                obj3 = this.A00;
                if (obj3 != null) {
                    function2 = ((C190398xt) this.A01).A0C;
                    zA1U = AnonymousClass001.A1U(function2.invoke(obj3, obj));
                }
                return Boolean.valueOf(zA1U);
            case 30:
                zA1U = false;
                C24750yX.A0G(obj, 0);
                obj3 = this.A00;
                if (obj3 != null) {
                    function2 = ((C189378w3) this.A01).A0L;
                    zA1U = AnonymousClass001.A1U(function2.invoke(obj3, obj));
                }
                return Boolean.valueOf(zA1U);
            case 31:
                C207509t3 c207509t3 = (C207509t3) obj;
                C24750yX.A0G(c207509t3, 0);
                C9MV c9mv = (C9MV) this.A01;
                C479229a c479229a = (C479229a) this.A00;
                FbUserSession fbUserSession2 = c9mv.A04;
                C5WZ c5wz = c9mv.A07;
                InterfaceC147926v3 interfaceC147926v32 = c9mv.A0B;
                int i3 = c9mv.A00;
                InterfaceC22151Agb interfaceC22151Agb = c9mv.A09;
                JX1 jx1 = c9mv.A0A;
                int i4 = c9mv.A03;
                int i5 = c9mv.A02;
                int i6 = c9mv.A01;
                boolean z = c9mv.A0C;
                C6BA c6ba = c9mv.A05;
                InterfaceC21908AcS interfaceC21908AcS = c9mv.A08;
                boolean z2 = c9mv.A0D;
                float[] fArr = c207509t3.A02;
                if (fArr != null) {
                    Photo photo2 = c207509t3.A01;
                    if (photo2 != null) {
                        int i7 = c207509t3.A00;
                        C9JQ c9jqA05 = C9Q7.A05(c479229a.A06);
                        C9Q7 c9q7 = c9jqA05.A01;
                        c9q7.A04 = fbUserSession2;
                        BitSet bitSet = c9jqA05.A02;
                        bitSet.set(0);
                        c9jqA05.A0V(1.0f);
                        c9q7.A00 = i3;
                        c9jqA05.A0Y(1.0f);
                        c9q7.A0E = z;
                        c9q7.A0F = true;
                        c9jqA05.A1D(i7);
                        c9q7.A08 = c5wz;
                        c9q7.A01 = i6;
                        c9q7.A09 = photo2;
                        bitSet.set(1);
                        c9q7.A0C = jx1;
                        Map mapAyZ = interfaceC147926v32.AyZ(fbUserSession2, c5wz, photo2);
                        C9Q7 c9q72 = c9jqA05.A01;
                        c9q72.A0D = mapAyZ;
                        c9q72.A02 = i5;
                        c9q72.A0B = interfaceC22151Agb;
                        c9q72.A03 = i4;
                        c9q72.A0A = interfaceC21908AcS;
                        C127185yz c127185yz = new C127185yz();
                        C0CO.A05(AnonymousClass001.A1P(fArr.length, 8), AbstractC93724aA.A00(1519));
                        float[] fArr2 = c127185yz.A07;
                        if (fArr2 == null) {
                            fArr2 = new float[8];
                            c127185yz.A07 = fArr2;
                        }
                        System.arraycopy(fArr, 0, fArr2, 0, 8);
                        if (z) {
                            c127185yz.A02(AbstractC165607oQ.A09(r0).getDimensionPixelSize(C01882._name_removed__res_0x7f19002f), i3);
                        }
                        if (photo2.A0K) {
                            c127185yz.A03 = i6;
                            c127185yz.A04 = C0RG.A00;
                        }
                        C9Q7 c9q73 = c9jqA05.A01;
                        c9q73.A06 = c127185yz;
                        c9q73.A05 = InterfaceC84623wX.A01;
                        c9q73.A07 = c6ba;
                        c9q73.A0G = z2;
                        AbstractC88894Cm.A00(c9jqA05.A02, c9jqA05.A03);
                        c9jqA05.A0D();
                        C9Q7 c9q74 = c9jqA05.A01;
                        C24750yX.A0C(c9q74);
                        return c9q74;
                    }
                    str = "photo";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "corners";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 32:
                Map map = (Map) obj;
                LinkedHashMap linkedHashMap = map != null ? new LinkedHashMap(map) : C18N.A10();
                linkedHashMap.put("message", this.A01);
                linkedHashMap.put("entry_point", "THREAD");
                InterfaceC44356KvJ interfaceC44356KvJ = (InterfaceC44356KvJ) this.A00;
                if (interfaceC44356KvJ != null) {
                    interfaceC44356KvJ.Bnd(EnumC39805IvC.A04, linkedHashMap);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                photo = (Photo) obj;
                C24750yX.A0G(photo, 0);
                AN8 an8 = (AN8) this.A01;
                interfaceC147926v3 = an8.A06;
                fbUserSession = an8.A00;
                return interfaceC147926v3.AyZ(fbUserSession, (AbstractC187088rA) this.A00, photo);
            case 34:
                C207509t3 c207509t32 = (C207509t3) obj;
                C24750yX.A0G(c207509t32, 0);
                C9MX c9mx = (C9MX) this.A01;
                Function1 function1 = c9mx.A0A;
                FbUserSession fbUserSession3 = c9mx.A02;
                C6BA c6ba2 = c9mx.A05;
                int i8 = c9mx.A01;
                int i9 = c9mx.A00;
                JZA jza = c9mx.A03;
                boolean z3 = c9mx.A0F;
                C4ZN c4zn = c9mx.A04;
                Boolean bool = c9mx.A09;
                Function2 function22 = c9mx.A0B;
                boolean z4 = c9mx.A0C;
                InterfaceC21904AcO interfaceC21904AcO = c9mx.A06;
                float[] fArr3 = c207509t32.A02;
                if (fArr3 != null) {
                    Photo photo3 = c207509t32.A01;
                    if (photo3 != null) {
                        int i10 = c207509t32.A00;
                        C29Y c29y = C29X.A02;
                        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A0Y, 1.0f, 1)), C0RG.A01, 1.0f, 1);
                        long jA07 = AbstractC165617oR.A07(i10);
                        Integer num2 = C0RG.A0j;
                        C29X c29xA0P = AbstractC165637oT.A0P(C61682qx.A00(c29xA00, num2, 0, jA07), num2, 0);
                        Map map2 = (Map) function1.invoke(photo3);
                        InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A01;
                        C24750yX.A0D(interfaceC84623wX);
                        return new C1728385h(fbUserSession3, new ContextChain((ContextChain) null, MDo.__redex_internal_original_name, "VitoPhotoGridWrapperComponent"), interfaceC84623wX, jza, photo3.A0K ? null : C53U.A03(fArr3, true), c4zn, c29xA0P, c6ba2, null, null, AbstractC148466w3.A00, interfaceC21904AcO, C2ZY.A05, photo3, null, null, null, null, AnonymousClass277.RIGHT, bool, null, null, null, null, null, null, null, map2, null, function22, null, i9, i8, z4, z3, false, false, false, false, false, true, true);
                    }
                    str = "photo";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "corners";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                ((C2JG) this.A00).A02();
                C1728385h c1728385h = (C1728385h) this.A01;
                String str2 = c1728385h.A0O;
                if (str2 != null && str2.length() != 0) {
                    AnonymousClass861.A01(str2, c1728385h.A0Z);
                    AnonymousClass861.A00(str2, "Overlay_Image_Clicked");
                }
                return C0Es.A00;
            case 36:
                C133776Qc c133776Qc = (C133776Qc) obj;
                C24750yX.A0G(c133776Qc, 0);
                MotionEvent motionEventA00 = c133776Qc.A00();
                if (motionEventA00.getAction() == 0) {
                    ((C23950we) this.A00).element = motionEventA00.getX();
                    ((C23950we) this.A01).element = motionEventA00.getY();
                } else if (motionEventA00.getAction() == 2 && AbstractC165607oQ.A01(motionEventA00.getX(), ((C23950we) this.A00).element) > AbstractC165607oQ.A01(motionEventA00.getY(), ((C23950we) this.A01).element)) {
                    c133776Qc.A01().getParent().requestDisallowInterceptTouchEvent(true);
                    return false;
                }
                c133776Qc.A01().getParent().requestDisallowInterceptTouchEvent(false);
                return false;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C9XF c9xf = (C9XF) this.A01;
                View viewA00 = ((C4b5) obj).A00();
                C113955Wf c113955Wf = (C113955Wf) this.A00;
                C9XF.A00(viewA00, c113955Wf.A04, c113955Wf, c9xf);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                CharSequence charSequence = (CharSequence) obj;
                C24750yX.A0G(charSequence, 0);
                return C9OO.A05((C479229a) this.A00, (C9OO) this.A01, charSequence);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                c49412Fr = (C49412Fr) obj;
                C24750yX.A0G(c49412Fr, 0);
                c49412Fr.A01 = true;
                C196669Ol c196669Ol = (C196669Ol) this.A01;
                c49412Fr.A02(new C36628Had(c196669Ol, 1), new Object[]{c196669Ol.A00});
                C1GB c1gb = c196669Ol.A01;
                obj2 = this.A00;
                objArrA1Z = new Object[]{c1gb, obj2};
                i = 12;
                c25257BtD = c196669Ol;
                c49412Fr.A02(new C36627Hac(i, obj2, c25257BtD), objArrA1Z);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C4b5 c4b5A0F2 = AbstractC165617oR.A0F(obj);
                AnonymousClass834 anonymousClass834 = ((C8y1) this.A01).A00.A04;
                if (anonymousClass834 != null) {
                    C479229a c479229a2 = (C479229a) this.A00;
                    if (anonymousClass834.A07) {
                        anonymousClass834.A04.Bus(c4b5A0F2.A00(), c479229a2.A06, C21255AEk.A00, anonymousClass834);
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                InterfaceC22044Aeg interfaceC22044Aeg = ((C190478y3) this.A01).A00;
                C0X0 c0x0 = (C0X0) this.A00;
                if (c0x0 == null) {
                    throw AnonymousClass001.A0O();
                }
                interfaceC22044Aeg.D9c(c0x0);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C9OQ c9oq = (C9OQ) this.A01;
                View viewA002 = ((C4b5) obj).A00();
                C113955Wf c113955Wf2 = c9oq.A03;
                C9OQ.A05(viewA002, c113955Wf2.A04, c113955Wf2, c9oq, null);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C4b5 c4b5A0F3 = AbstractC165617oR.A0F(obj);
                C188288uF c188288uF = (C188288uF) this.A01;
                View.OnClickListener onClickListener = c188288uF.A00;
                if (onClickListener != null) {
                    onClickListener.onClick(c4b5A0F3.A00());
                } else {
                    C188728ux c188728ux = (C188728ux) C272118f.A01(69208);
                    C6J9 c6j9 = c188288uF.A01;
                    C24750yX.A0B(c6j9.A01);
                    c188728ux.A00(c6j9.A03().hashCode(), true);
                    AbstractC165627oS.A0z().A0E();
                    c188288uF.A02.A0A(new C6JU(EnumC105054wK.A2g, -1));
                    ((C2JG) this.A00).A02();
                }
                return C0Es.A00;
            case 44:
                A02();
                return C0Es.A00;
            case 45:
                InterfaceC875945w interfaceC875945w = ((C169947wn) this.A01).A03;
                InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) this.A00;
                C24750yX.A0K(interfaceC164647mX, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.xma.XmaMessage");
                interfaceC875945w.Cjl(new XmaImpressionEvent((C113955Wf) interfaceC164647mX, C0RG.A0N));
                return C0Es.A00;
            case 46:
                C25109Bqc c25109Bqc = (C25109Bqc) this.A01;
                long j2 = C25109Bqc.A0A;
                C41668JlR c41668JlR = c25109Bqc.A03;
                C41668JlR.A00(c41668JlR);
                SecureWebView secureWebView = c41668JlR.A00;
                if (secureWebView != null) {
                    secureWebView.loadUrl(AbstractC44809L6o.A00(9));
                }
                function0 = c25109Bqc.A06;
                function0.invoke();
                return C0Es.A00;
            case 47:
                c49412Fr = (C49412Fr) obj;
                C24750yX.A0G(c49412Fr, 0);
                C25257BtD c25257BtD2 = (C25257BtD) this.A01;
                objArrA1Z = new Object[]{c25257BtD2.A05};
                obj2 = this.A00;
                i = 13;
                c25257BtD = c25257BtD2;
                c49412Fr.A02(new C36627Hac(i, obj2, c25257BtD), objArrA1Z);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                boolean zA1U2 = AnonymousClass001.A1U(obj);
                Boolean boolA0g = C18N.A0g();
                C35694Gys c35694Gys = C35694Gys.A05;
                FGQ fgq = (FGQ) this.A01;
                Boolean boolValueOf = Boolean.valueOf(((FbUserSessionImpl) ((FbUserSession) this.A00)).A04);
                if (zA1U2) {
                    c35694Gys.A01(fgq, boolValueOf, boolA0g, true);
                    fgq.ARE(null);
                } else {
                    c35694Gys.A01(fgq, boolValueOf, boolA0g, boolA0g);
                    AbstractC59312mB.A04.A01(true);
                    fgq.ATB(null, null);
                }
                return C0Es.A00;
            case 49:
                C85723yy c85723yy = (C85723yy) this.A00;
                c85723yy.A00.A02(c85723yy.A01);
                return C0Es.A00;
        }
    }
}
