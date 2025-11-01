package p000X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.TypedValue;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.Mailbox;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.emoji.model.EmojiSet;
import com.facebook.xapp.messaging.composer.aibot.event.AddAiBotCommandsWithNux;
import com.facebook.xapp.messaging.composer.mention.event.SelectCompletionEvent;
import com.facebook.xapp.messaging.composer.text.event.ActivateText;
import com.facebook.xapp.messaging.composer.text.event.FocusTextEvent;
import com.facebook.xapp.messaging.composer.text.event.InsertTextEvent;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionCount;
import com.facebook.xapp.messaging.reactions.reactors.model.Reactor;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMultimap;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.8rc */
/* loaded from: classes5.dex */
public final class C187348rc extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f492$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C187348rc(int i, Object obj, Object obj2, Object obj3) {
        super(0);
        this.f492$t = i;
        this.A01 = obj;
        this.A00 = obj2;
        this.A02 = obj3;
    }

    public static Object A00(C187348rc c187348rc) {
        EnumC78663l7 enumC78663l7;
        AbstractCollection abstractCollection = (AbstractCollection) c187348rc.A00;
        C479229a c479229a = (C479229a) c187348rc.A01;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = abstractCollection.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            EmojiSet emojiSet = (EmojiSet) next;
            EnumC681738u enumC681738u = emojiSet.A03.A00;
            if (enumC681738u != EnumC681738u.A08 && enumC681738u != EnumC681738u.A09) {
                switch (enumC681738u.ordinal()) {
                    case 0:
                        enumC78663l7 = EnumC78663l7.A0M;
                        break;
                    case 1:
                    default:
                        throw C18P.A0d(enumC681738u, "Unsupported category: ", AnonymousClass001.A0k());
                    case 2:
                        enumC78663l7 = EnumC78663l7.A0U;
                        break;
                    case 3:
                        enumC78663l7 = EnumC78663l7.A0B;
                        break;
                    case 4:
                        enumC78663l7 = EnumC78663l7.A0Y;
                        break;
                    case 5:
                        enumC78663l7 = EnumC78663l7.A0L;
                        break;
                    case 6:
                        enumC78663l7 = EnumC78663l7.A0A;
                        break;
                    case 7:
                        enumC78663l7 = EnumC78663l7.A0E;
                        break;
                    case 8:
                        enumC78663l7 = EnumC78663l7.A1S;
                        break;
                    case 9:
                        enumC78663l7 = EnumC78663l7.A0X;
                        break;
                }
                arrayListA0t.add(new BS2(null, null, enumC78663l7, EnumC198579Zr.A02, C0RG.A0N, AbstractC480029j.A08(c479229a, emojiSet.A00), "", i));
            }
            i = i2;
        }
        return arrayListA0t;
    }

    public static Object A01(C187348rc c187348rc) {
        Object next;
        C1075453g c1075453g = (C1075453g) c187348rc.A00;
        AbstractC42311tU.A00();
        ImmutableMultimap immutableMultimap = (ImmutableMultimap) c1075453g.A00;
        ImmutableMultimap immutableMultimap2 = ((IN0) c187348rc.A02).A04;
        if (immutableMultimap != null && immutableMultimap2 != null && !immutableMultimap.equals(immutableMultimap2)) {
            ImmutableCollection immutableCollectionA0H = immutableMultimap.A0H();
            C24750yX.A0C(immutableCollectionA0H);
            HashSet hashSetA0x = AnonymousClass001.A0x();
            Iterator<E> it = immutableCollectionA0H.iterator();
            while (it.hasNext()) {
                hashSetA0x.add(((Reactor) it.next()).A00);
            }
            ImmutableCollection immutableCollectionAS3 = immutableMultimap2.AS3();
            C24750yX.A0C(immutableCollectionAS3);
            Iterator<E> it2 = immutableCollectionAS3.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                Map.Entry entry = (Map.Entry) next;
                C24750yX.A0F(entry);
                if (!hashSetA0x.contains(((Reactor) entry.getValue()).A00)) {
                    break;
                }
            }
            Map.Entry entry2 = (Map.Entry) next;
            if (entry2 != null) {
                String str = ((Reaction) entry2.getKey()).A01;
                Object value = entry2.getValue();
                C24750yX.A0C(value);
                ((C2JG) c187348rc.A01).A03(new BTR((Reactor) value, str, 28));
                return null;
            }
        }
        c1075453g.A01(immutableMultimap2);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A02(C187348rc c187348rc) {
        boolean z;
        C140626hx c140626hx = (C140626hx) c187348rc.A02;
        InterfaceC22348Ak9 interfaceC22348Ak9Af7 = c140626hx.Af7();
        InterfaceC875945w interfaceC875945wAmx = c140626hx.Amx();
        C273418w.A0G((C273418w) c187348rc.A01);
        FbUserSession fbUserSessionA00 = C186848qi.A00(c140626hx);
        boolean zA1T = ((C34781ei) AbstractC165617oR.A0o(c187348rc.A00)).A1T(C18O.A0g(c140626hx.BIw()));
        C24750yX.A0G(fbUserSessionA00, 0);
        if (zA1T) {
            z = C18N.A1X(C1CO.A08(), 36324655841171238L);
        }
        C21736AYx c21736AYx = C21736AYx.A00;
        C18P.A1I(interfaceC22348Ak9Af7, interfaceC875945wAmx);
        C24750yX.A0G(c21736AYx, 5);
        C21424AMe c21424AMe = new C21424AMe();
        c21424AMe.A02 = interfaceC22348Ak9Af7;
        c21424AMe.A01 = interfaceC875945wAmx;
        c21424AMe.A04 = z;
        c21424AMe.A00 = AnonymousClass709.A0d;
        AJv aJv = new AJv();
        aJv.A00 = c21736AYx;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c21424AMe.A03 = aJv;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c21424AMe;
    }

    public static Object A03(C187348rc c187348rc) {
        C170807yD c170807yD = new C170807yD(((C479229a) c187348rc.A01).A06, new C170797yC());
        C196419Nk c196419Nk = (C196419Nk) c187348rc.A02;
        FbUserSession fbUserSession = c196419Nk.A01;
        C170797yC c170797yC = c170807yD.A01;
        c170797yC.A01 = fbUserSession;
        BitSet bitSet = c170807yD.A02;
        bitSet.set(1);
        c170807yD.A1O(C01882._name_removed__res_0x7f190008);
        c170797yC.A00 = 0;
        bitSet.set(2);
        List list = (List) c187348rc.A00;
        if (list != null) {
            if (c170797yC.A04.isEmpty()) {
                c170797yC.A04 = list;
            } else {
                c170797yC.A04.addAll(list);
            }
        }
        c170797yC.A02 = c196419Nk.A05;
        bitSet.set(0);
        return c170807yD.A2N();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object A04(C187348rc c187348rc, int i) {
        C273418w c273418w;
        InterfaceC22139AgP interfaceC22139AgP;
        int i2;
        C195929Ln c195929Ln;
        C8ZJ c8zj;
        String str;
        InterfaceC22139AgP interfaceC22139AgP2;
        switch (i) {
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C1075453g c1075453g = (C1075453g) c187348rc.A00;
                C9O0 c9o0 = (C9O0) c187348rc.A02;
                C273418w c273418w2 = (C273418w) c187348rc.A01;
                return new C22988Auz(c273418w2, c1075453g, new B6V(c273418w2, c1075453g, c9o0), c9o0);
            case 36:
                c8zj = (C8ZJ) c187348rc.A00;
                str = ((C195569Kd) c187348rc.A02).A02;
                interfaceC22139AgP2 = (C28456Db4) c187348rc.A01;
                c8zj.A01(interfaceC22139AgP2, str);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c8zj = (C8ZJ) AbstractC165617oR.A0o(c187348rc.A00);
                str = ((C9LW) c187348rc.A02).A04;
                interfaceC22139AgP2 = (C28457Db5) c187348rc.A01;
                c8zj.A01(interfaceC22139AgP2, str);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                c273418w = (C273418w) c187348rc.A00;
                C8ZJ c8zj2 = (C8ZJ) C273418w.A0D(c273418w);
                C9LW c9lw = (C9LW) c187348rc.A02;
                String str2 = c9lw.A04;
                interfaceC22139AgP = (C28457Db5) c187348rc.A01;
                c8zj2.A00(interfaceC22139AgP, str2);
                i2 = 37;
                c195929Ln = c9lw;
                return new C2JO(new C187348rc(i2, interfaceC22139AgP, c273418w, c195929Ln));
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                c8zj = (C8ZJ) AbstractC165617oR.A0o(c187348rc.A00);
                str = ((C195909Ll) c187348rc.A02).A05;
                interfaceC22139AgP2 = (C28457Db5) c187348rc.A01;
                c8zj.A01(interfaceC22139AgP2, str);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                c273418w = (C273418w) c187348rc.A00;
                C8ZJ c8zj3 = (C8ZJ) C273418w.A0D(c273418w);
                C195909Ll c195909Ll = (C195909Ll) c187348rc.A02;
                String str3 = c195909Ll.A05;
                interfaceC22139AgP = (C28457Db5) c187348rc.A01;
                c8zj3.A00(interfaceC22139AgP, str3);
                i2 = 39;
                c195929Ln = c195909Ll;
                return new C2JO(new C187348rc(i2, interfaceC22139AgP, c273418w, c195929Ln));
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                c8zj = (C8ZJ) AbstractC165617oR.A0o(c187348rc.A00);
                str = ((C195919Lm) c187348rc.A02).A05;
                interfaceC22139AgP2 = (AKu) c187348rc.A01;
                c8zj.A01(interfaceC22139AgP2, str);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                c273418w = (C273418w) c187348rc.A00;
                C8ZJ c8zj4 = (C8ZJ) C273418w.A0D(c273418w);
                C195919Lm c195919Lm = (C195919Lm) c187348rc.A02;
                String str4 = c195919Lm.A05;
                interfaceC22139AgP = (AKu) c187348rc.A01;
                c8zj4.A00(interfaceC22139AgP, str4);
                i2 = 41;
                c195929Ln = c195919Lm;
                return new C2JO(new C187348rc(i2, interfaceC22139AgP, c273418w, c195929Ln));
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                c8zj = (C8ZJ) AbstractC165617oR.A0o(c187348rc.A00);
                str = ((C195929Ln) c187348rc.A02).A05;
                interfaceC22139AgP2 = (AKu) c187348rc.A01;
                c8zj.A01(interfaceC22139AgP2, str);
                return C0Es.A00;
            case 44:
                c273418w = (C273418w) c187348rc.A00;
                C8ZJ c8zj5 = (C8ZJ) C273418w.A0D(c273418w);
                C195929Ln c195929Ln2 = (C195929Ln) c187348rc.A02;
                String str5 = c195929Ln2.A05;
                interfaceC22139AgP = (AKu) c187348rc.A01;
                c8zj5.A00(interfaceC22139AgP, str5);
                i2 = 43;
                c195929Ln = c195929Ln2;
                return new C2JO(new C187348rc(i2, interfaceC22139AgP, c273418w, c195929Ln));
            case 45:
                return A01(c187348rc);
            case 46:
                return new C37011Hh6(1, c187348rc.A00, c187348rc.A01, c187348rc.A02);
            case 47:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            default:
                C27857DAn c27857DAn = (C27857DAn) c187348rc.A02;
                c27857DAn.A01.removeObserver((Observer) c187348rc.A01);
                c27857DAn.A00.removeObserver((Observer) c187348rc.A00);
                C40979Ja9 c40979Ja9 = (C40979Ja9) C273418w.A0D(c27857DAn.A05);
                DIP dip = c27857DAn.A0D;
                C24750yX.A0G(dip, 0);
                c40979Ja9.A07.remove(dip);
                return C0Es.A00;
            case 49:
                return A03(c187348rc);
        }
    }

    public static final void A05(C273418w c273418w, C1075453g c1075453g, C9O0 c9o0) {
        AbstractC42311tU.A00();
        if (((BTC) c1075453g.A00).A01) {
            C8ZJ c8zj = (C8ZJ) C273418w.A0D(c273418w);
            String str = c9o0.A01;
            C24750yX.A0G(str, 0);
            c8zj.A01.add(str);
            if (c8zj.A00.contains(str)) {
                c8zj.A02(str);
            }
        }
    }

    private final void A06() {
        AddAiBotCommandsWithNux addAiBotCommandsWithNux = (AddAiBotCommandsWithNux) this.A01;
        for (C22571Anq c22571Anq : addAiBotCommandsWithNux.A01) {
            if (!((ThreadKey) this.A02).A16() || c22571Anq.A00 != EnumC134246Ry.A03) {
                AbstractC167517se.A02((C137236bs) this.A00, new SelectCompletionEvent(new C154407Jd((EnumC134246Ry) c22571Anq.A00, 0), true));
            }
        }
        String str = addAiBotCommandsWithNux.A00;
        if (str != null) {
            C137236bs c137236bs = (C137236bs) this.A00;
            InsertTextEvent insertTextEvent = new InsertTextEvent();
            insertTextEvent.A00 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC167517se.A02(c137236bs, insertTextEvent);
        }
        C137236bs c137236bs2 = (C137236bs) this.A00;
        AbstractC167517se.A02(c137236bs2, ActivateText.A04);
        AbstractC167517se.A02(c137236bs2, FocusTextEvent.A03);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        int i = this.f492$t;
        switch (i) {
            case 0:
                C38531IOy c38531IOy = (C38531IOy) this.A02;
                MZH mzh = c38531IOy.A01;
                mzh.A01(c38531IOy.A02, -1L);
                C41681s6 c41681s6 = ((C479229a) this.A01).A06;
                C2JG c2jg = (C2JG) this.A00;
                AbstractC272018e.A05(69343);
                C21309AGp c21309AGp = new C21309AGp(c2jg, c38531IOy, mzh);
                AbstractC165607oQ.A1O(c41681s6);
                C210129zM.A00(c38531IOy.A00, c21309AGp);
                return AbstractC165627oS.A0S(27);
            case 1:
                C38532IOz c38532IOz = (C38532IOz) this.A02;
                MZH mzh2 = c38532IOz.A01;
                mzh2.A01(c38532IOz.A02, -1L);
                C41681s6 c41681s62 = ((C479229a) this.A01).A06;
                C2JG c2jg2 = (C2JG) this.A00;
                AbstractC272018e.A05(69343);
                C21310AGq c21310AGq = new C21310AGq(c2jg2, c38532IOz, mzh2);
                AbstractC165607oQ.A1O(c41681s62);
                C210129zM.A00(c38532IOz.A00, c21310AGq);
                return AbstractC165627oS.A0S(28);
            case 2:
                return AbstractC204049mP.A00(C18N.A0F(((C479229a) this.A01).A06.A0C), (EnumC25927CJz) this.A00, ((C9LS) this.A02).A00);
            case 3:
                C479229a c479229a = (C479229a) this.A01;
                C50122Iq c50122Iq = (C50122Iq) this.A00;
                C24750yX.A0F(c50122Iq);
                return C25275Btc.A05(c50122Iq, c479229a, "00:00");
            case 4:
                C50122Iq c50122Iq2 = new C50122Iq();
                c50122Iq2.A0A(C2H6.A00(((C479229a) this.A00).BAl(), AbstractC165637oT.A0A(((C25275Btc) this.A02).A01)));
                c50122Iq2.A0D((Typeface) this.A01);
                return c50122Iq2;
            case 5:
                A06();
                return C0Es.A00;
            case 6:
                C1075453g c1075453g = (C1075453g) this.A00;
                c1075453g.A01(AbstractC42681u7.A02(null, null, new C22416AlG(this.A01, this.A02, null, 37), AbstractC93754aD.A10(), 3));
                return new C2JO(new C29675DwU(c1075453g, 30));
            case 7:
                return A00(this);
            case 8:
                C24708Bk9 c24708Bk9 = (C24708Bk9) this.A02;
                C479229a c479229a2 = (C479229a) this.A01;
                int i2 = c24708Bk9.A01;
                int size = ((List) this.A00).size();
                Resources resourcesA09 = AbstractC165607oQ.A09(c479229a2.A06);
                return Integer.valueOf((resourcesA09.getDimensionPixelSize(C01882._name_removed__res_0x7f19000b) + (resourcesA09.getDimensionPixelSize(C01882._name_removed__res_0x7f19000e) * 2)) * ((int) Math.ceil(size / i2)));
            case 9:
            case 13:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 44:
            case 45:
            case 46:
            default:
                return A04(this, i);
            case 10:
                C21096A8d c21096A8d = new C21096A8d(this.A01, 3);
                C21096A8d c21096A8d2 = new C21096A8d(this.A00, 2);
                C27857DAn c27857DAn = (C27857DAn) this.A02;
                c27857DAn.A01.observeForever(c21096A8d);
                c27857DAn.A00.observeForever(c21096A8d2);
                c27857DAn.A07();
                return new C2JO(new C187348rc(9, c21096A8d, c21096A8d2, c27857DAn));
            case 11:
                C25092BqL c25092BqL = (C25092BqL) this.A02;
                if (!c25092BqL.A08) {
                    return null;
                }
                AbstractC120835mm.A01((C479229a) this.A01, (C120855mo) this.A00, C0RG.A0Y, Integer.valueOf(c25092BqL.A02));
                return null;
            case 12:
                C167927tO c167927tO = (C167927tO) this.A01;
                c167927tO.A01 = null;
                c167927tO.A02.set(false);
                InterfaceC22131AgH interfaceC22131AgH = (InterfaceC22131AgH) this.A02;
                WeakReference weakReferenceA1C = AbstractC93734aB.A1C(this.A00);
                Integer num = C0RG.A0Y;
                Bundle bundle = Bundle.EMPTY;
                C24750yX.A0D(bundle);
                interfaceC22131AgH.ATq(c167927tO.AWD(bundle), num, AbstractC93724aA.A00(340), weakReferenceA1C);
                return C0Es.A00;
            case 14:
                C27857DAn c27857DAn2 = (C27857DAn) this.A02;
                c27857DAn2.A09("");
                C21096A8d c21096A8d3 = new C21096A8d(this.A01, 5);
                C21096A8d c21096A8d4 = new C21096A8d(this.A00, 4);
                c27857DAn2.A01.observeForever(c21096A8d3);
                c27857DAn2.A00.observeForever(c21096A8d4);
                c27857DAn2.A07();
                return new C2JO(new C187348rc(13, c21096A8d3, c21096A8d4, c27857DAn2));
            case 15:
                return new C23204Ayw(1, this.A01, this.A00, this.A02);
            case 16:
                C1GB c1gb = (C1GB) this.A00;
                C41681s6 c41681s63 = ((C479229a) this.A01).A06;
                C44301x5 c44301x5 = new C44301x5();
                c1gb.measure(c41681s63, 0, 0, c44301x5);
                return Integer.valueOf(c44301x5.A00 / 2);
            case 17:
                C140626hx c140626hx = (C140626hx) this.A02;
                return new C173918Ac(c140626hx.BIw(), c140626hx.Af7(), (InterfaceC22033AeV) ((C0K4) this.A00).getValue(), (InterfaceC22133AgJ) ((C0K4) this.A01).getValue());
            case 18:
                Map map = C9X7.A08;
                C140626hx c140626hx2 = (C140626hx) this.A02;
                return new C9X7(c140626hx2.AZ5(), c140626hx2.BIw(), (InterfaceC22548AnS) this.A00, (InterfaceC22034AeW) this.A01, c140626hx2.Amx());
            case 19:
                C140626hx c140626hx3 = (C140626hx) this.A02;
                return new C21446ANa(c140626hx3.BIw(), (C149226xN) AbstractC165617oR.A0o(this.A00), c140626hx3.AqS(), c140626hx3.Af7(), (C167127rl) this.A01);
            case 20:
                return new C21443AMx(((C140626hx) this.A02).Amx(), (C2YN) this.A01, (InterfaceC22078AfE) ((Function0) this.A00).invoke());
            case 21:
                C86F c86f = (C86F) ((C186848qi) this.A02).A07;
                final InterfaceC22348Ak9 interfaceC22348Ak9 = c86f.A0B;
                final InterfaceC147926v3 interfaceC147926v3 = c86f.A0D;
                final boolean z = c86f.A0I;
                final InterfaceC21904AcO interfaceC21904AcO = c86f.A07;
                C0K4 c0k4 = (C0K4) this.A00;
                final InterfaceC22189AhI interfaceC22189AhI = c0k4 != null ? (InterfaceC22189AhI) c0k4.getValue() : null;
                C0K4 c0k42 = (C0K4) this.A01;
                final C1727985d c1727985d = c0k42 != null ? (C1727985d) c0k42.getValue() : null;
                return new InterfaceC22152Agc(interfaceC21904AcO, interfaceC22348Ak9, interfaceC22189AhI, interfaceC147926v3, c1727985d, z) { // from class: X.86a
                    public final InterfaceC21904AcO A02;
                    public final InterfaceC22290AjA A03;
                    public final InterfaceC22189AhI A04;
                    public final InterfaceC147926v3 A05;
                    public final C1727985d A06;
                    public final boolean A07;
                    public final AnonymousClass709 A01 = AnonymousClass709.A0U;
                    public final TypedValue A00 = new TypedValue();

                    {
                        this.A03 = interfaceC22348Ak9;
                        this.A05 = interfaceC147926v3;
                        this.A07 = z;
                        this.A02 = interfaceC21904AcO;
                        this.A04 = interfaceC22189AhI;
                        this.A06 = c1727985d;
                    }

                    @Override // p000X.InterfaceC22152Agc
                    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
                        return this.A01;
                    }

                    @Override // p000X.InterfaceC22152Agc
                    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i3) throws Resources.NotFoundException {
                        C24750yX.A0G(c44101wk, 0);
                        C24750yX.A0G(c6ba, 1);
                        C24750yX.A0G(interfaceC21908AcS, 2);
                        C24750yX.A0G(list, 4);
                        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                        if (((C5WZ) interfaceC164647mX).A01.size() != 1) {
                            interfaceC164647mX = null;
                        }
                        C5WZ c5wz = (C5WZ) interfaceC164647mX;
                        if (c5wz == null) {
                            return null;
                        }
                        ImmutableList immutableList = c5wz.A01;
                        Photo photo = (Photo) AbstractC12100Xa.A0U(immutableList);
                        String string = c5wz.A0A;
                        if (string == null || string.length() == 0) {
                            string = immutableList.toString();
                            C24750yX.A0C(string);
                        }
                        Context context = c44101wk.A0C;
                        C24750yX.A0C(context);
                        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
                        FbUserSession fbUserSession = C19p.A07;
                        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                        C29Y c29y = C29X.A02;
                        TypedValue typedValue = this.A00;
                        if (typedValue.data == 0) {
                            context.getResources().getValue(C01882._name_removed__res_0x7f19010e, typedValue, true);
                        }
                        C29X c29x = new C29X(new C29X(new C29X(AbstractC120875mq.A00(c29y, typedValue.getFloat()), new C61682qx(C0RG.A15, 0, AbstractC480029j.A05(new C479229a(c44101wk), C01882._name_removed__res_0x7f19011b))), new C61682qx(C0RG.A0j, 0, AbstractC480029j.A05(new C479229a(c44101wk), C01882._name_removed__res_0x7f19011c))), new C61682qx(C0RG.A0Y, 0, AbstractC480029j.A05(new C479229a(c44101wk), C01882._name_removed__res_0x7f190025)));
                        C24750yX.A0F(photo);
                        Map mapAyZ = this.A05.AyZ(fbUserSessionA06, c5wz, photo);
                        InterfaceC22290AjA interfaceC22290AjA = this.A03;
                        int iB5R = interfaceC22290AjA.B5R(context);
                        String strA08 = AbstractC480029j.A08(new C479229a(c44101wk), 2132030456);
                        int iBMQ = interfaceC22290AjA.BMQ(context, c5wz);
                        InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A01;
                        C24750yX.A0D(interfaceC84623wX);
                        boolean z2 = this.A07;
                        C1728385h c1728385h = new C1728385h(fbUserSessionA06, new ContextChain((ContextChain) null, MDo.__redex_internal_original_name, "SinglePhotoMessageRepliedToRenderer"), interfaceC84623wX, null, null, null, c29x, C6BA.A01, null, null, AbstractC148466w3.A00, this.A02, C2ZY.A05, photo, this.A04, null, this.A06, null, AnonymousClass277.RIGHT, null, null, strA08, null, null, null, null, null, mapAyZ, null, null, null, iB5R, iBMQ, false, z2, false, false, false, false, true, false, true);
                        AbstractC138016dJ.A01(c1728385h, string);
                        return c1728385h;
                    }
                };
            case 22:
                C140626hx c140626hx4 = (C140626hx) this.A02;
                C149256xQ c149256xQ = (C149256xQ) c140626hx4.A07;
                MigColorScheme migColorScheme = c149256xQ.BJF().A0E;
                C24750yX.A0C(migColorScheme);
                return new AN1((FbUserSession) this.A00, migColorScheme, c140626hx4.Af7(), c149256xQ.A0C, C18N.A1X(c140626hx4.A06(), 36322894905232895L) ? (C08Q) this.A01 : null);
            case 23:
                C140626hx c140626hx5 = (C140626hx) this.A01;
                return new C167777t8(c140626hx5.AZ5(), (FbUserSession) this.A00, c140626hx5.BIw(), null, c140626hx5.Adn(), c140626hx5.Af7(), c140626hx5.Ar1(), C0RG.A00, new C22393Akt(40, c140626hx5, this.A02));
            case 24:
                return new C21444AMy(((C140626hx) this.A02).Amx(), (InterfaceC22078AfE) ((Function0) this.A01).invoke(), (C166287pm) this.A00);
            case 25:
                return A02(this);
            case 26:
                C87A c87a = C87A.A06;
                return new C87A((AbstractC187958sr) this.A00, (Function1) this.A01, ((C140626hx) this.A02).BIw().A15());
            case 27:
                AnonymousClass709 anonymousClass709 = AnonymousClass709.A0A;
                C167757t6 c167757t6 = new C167757t6();
                Object obj = this.A00;
                Object obj2 = this.A02;
                return AbstractC16250gj.A1H(C186848qi.A02(anonymousClass709, c167757t6, new C187348rc(26, this.A01, obj, obj2)), C186848qi.A02(AnonymousClass709.A0e, C149366xb.A00, new C187258rT(obj2, 37)));
            case 28:
                return Integer.valueOf(C09670Ly.A01(((HTD) AbstractC165617oR.A0o(this.A00)).A05() / C18O.A08(AbstractC165617oR.A09(this.A01)).density));
            case 29:
                return Integer.valueOf(C09670Ly.A01(((HTD) AbstractC165617oR.A0o(this.A00)).A07() / C18O.A08(AbstractC165617oR.A09(this.A01)).density));
            case 30:
                C1075453g c1075453g2 = (C1075453g) this.A01;
                AbstractC42311tU.A00();
                Runnable runnable = (Runnable) c1075453g2.A00;
                if (runnable != null) {
                    ((C9OK) this.A02).A01.removeCallbacks(runnable);
                }
                C1075453g c1075453g3 = (C1075453g) this.A00;
                AbstractC42311tU.A00();
                Runnable runnable2 = (Runnable) c1075453g3.A00;
                if (runnable2 != null) {
                    ((C9OK) this.A02).A01.removeCallbacks(runnable2);
                }
                return C0Es.A00;
            case 31:
                C1075453g c1075453g4 = (C1075453g) this.A00;
                AbstractC42311tU.A00();
                ValueAnimator valueAnimator = (ValueAnimator) c1075453g4.A00;
                valueAnimator.setFloatValues(C18N.A00(((C45441zC) this.A01).A00), ((AnonymousClass867) this.A02).A00);
                C0ID.A00(valueAnimator);
                return new C2JO(new C22462Am2(valueAnimator, 10));
            case 32:
                ((Mailbox) this.A00).removeStoredProcedureChangedListener((AbstractC63362tn) this.A01);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                ((C8ZJ) AbstractC165617oR.A0o(this.A00)).A01((AKu) this.A01, ((C9O0) this.A02).A01);
                return C0Es.A00;
            case 34:
                C273418w c273418w = (C273418w) this.A00;
                C8ZJ c8zj = (C8ZJ) C273418w.A0D(c273418w);
                C9O0 c9o0 = (C9O0) this.A02;
                String str = c9o0.A01;
                AKu aKu = (AKu) this.A01;
                c8zj.A00(aKu, str);
                return new C2JO(new C187348rc(33, aKu, c273418w, c9o0));
            case 47:
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Set set = (Set) this.A01;
                if (C24750yX.areEqual(set, this.A00)) {
                    return linkedHashSet;
                }
                Iterator<E> it = ((C94K) this.A02).A06.iterator();
                while (it.hasNext()) {
                    MessageReactionCount messageReactionCount = (MessageReactionCount) it.next();
                    if (!messageReactionCount.A05) {
                        String str2 = messageReactionCount.A02;
                        if (!set.contains(str2) && str2 != null) {
                            linkedHashSet.add(str2);
                        }
                    }
                }
                return linkedHashSet;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                Set set2 = (Set) this.A01;
                if (C24750yX.areEqual(set2, this.A00)) {
                    return linkedHashSet2;
                }
                Iterator<E> it2 = ((C94K) this.A02).A06.iterator();
                while (it2.hasNext()) {
                    MessageReactionCount messageReactionCount2 = (MessageReactionCount) it2.next();
                    if (messageReactionCount2.A05) {
                        String str3 = messageReactionCount2.A02;
                        if (!set2.contains(str3) && str3 != null) {
                            linkedHashSet2.add(str3);
                        }
                    }
                }
                return linkedHashSet2;
        }
    }
}
