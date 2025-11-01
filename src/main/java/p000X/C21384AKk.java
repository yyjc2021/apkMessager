package p000X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionCount;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionsCount;
import com.facebook.xapp.messaging.reactions.reactors.model.Reactor;
import com.facebook.xapp.messaging.reactions.sendbar.colorstrategy.ReactionsBarColorStrategyParams;
import com.facebook.xapp.messaging.reactions.sendbar.fragment.ReactionsBarFragment;
import com.facebook.xapp.messaging.reactions.sendbar.fragment.ReactionsBarParams;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMultimap;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.AKk, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21384AKk implements InterfaceC22137AgN {
    public int A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public ThreadKey A05;
    public C6BA A06;
    public C167107rj A07;
    public InterfaceC22130AgG A08;
    public C4H5 A09;
    public C47E A0A;
    public InterfaceC22284Aj4 A0B;
    public C169547w8 A0C;
    public C167057re A0D;
    public InterfaceC22143AgT A0E;
    public InterfaceC22061Aex A0F;
    public C143536nK A0G;
    public C169457vz A0H;
    public C169467w0 A0I;
    public C145006pl A0J;
    public InterfaceC90084Ig A0K;
    public C144636p9 A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;

    public static final LinkedHashSet A00(InterfaceC164647mX interfaceC164647mX, boolean z) {
        MessageReactionsCount messageReactionsCount;
        ImmutableList immutableList;
        ImmutableMultimap immutableMultimap;
        ImmutableCollection immutableCollectionAS3;
        Object next;
        Reaction reaction;
        String str;
        LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
        C6EP c6ep = (C6EP) interfaceC164647mX.B09(C69P.A00);
        if (c6ep != null && (immutableMultimap = c6ep.A00) != null && (immutableCollectionAS3 = immutableMultimap.AS3()) != null) {
            Iterator<E> it = immutableCollectionAS3.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                Map.Entry entry = (Map.Entry) next;
                C24750yX.A0F(entry);
                if (((Reactor) entry.getValue()).A03) {
                    break;
                }
            }
            Map.Entry entry2 = (Map.Entry) next;
            if (entry2 != null && (reaction = (Reaction) entry2.getKey()) != null && (str = reaction.A01) != null) {
                linkedHashSetA1B.add(str);
            }
        }
        if (z && (messageReactionsCount = (MessageReactionsCount) interfaceC164647mX.B09(C6EO.A00)) != null && (immutableList = messageReactionsCount.A01) != null) {
            Iterator<E> it2 = immutableList.iterator();
            while (it2.hasNext()) {
                MessageReactionCount messageReactionCount = (MessageReactionCount) it2.next();
                if (messageReactionCount.A05) {
                    String str2 = messageReactionCount.A02;
                    C24750yX.A0C(str2);
                    linkedHashSetA1B.add(str2);
                }
            }
        }
        return linkedHashSetA1B;
    }

    public static final void A01(C0X0 c0x0, C21384AKk c21384AKk, ReactionsBarParams reactionsBarParams, InterfaceC21908AcS interfaceC21908AcS) {
        Capabilities capabilities = ((C131016Ek) interfaceC21908AcS).A01.A00;
        C5EZ c5ez = new C5EZ(c21384AKk.A0G);
        ReactionsBarFragment reactionsBarFragmentA00 = AbstractC26607CgW.A00(reactionsBarParams);
        InterfaceC22130AgG interfaceC22130AgG = c21384AKk.A08;
        C24750yX.A0G(interfaceC22130AgG, 0);
        reactionsBarFragmentA00.A03 = interfaceC22130AgG;
        reactionsBarFragmentA00.A07 = interfaceC21908AcS;
        C6BA c6ba = c21384AKk.A06;
        C24750yX.A0G(c6ba, 0);
        reactionsBarFragmentA00.A01 = c6ba;
        reactionsBarFragmentA00.A02 = c21384AKk.A07;
        reactionsBarFragmentA00.A1K(c5ez);
        reactionsBarFragmentA00.A08 = c21384AKk.A0L;
        reactionsBarFragmentA00.A04 = c21384AKk.A09;
        reactionsBarFragmentA00.A05 = capabilities.A00(294) ? c21384AKk.A0C : null;
        reactionsBarFragmentA00.A0A = c21384AKk.A0N;
        C0A7 c0a7 = new C0A7(c0x0);
        c0a7.A0S(reactionsBarFragmentA00, C18M.A00(233), c21384AKk.A00);
        c0a7.A07();
    }

    @Override // p000X.InterfaceC22137AgN
    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
        return C18N.A1X(C1CO.A08(), 36322061680986655L);
    }

    @Override // p000X.InterfaceC22137AgN
    public void CDX(Context context, MotionEvent motionEvent, View view, FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
        C144636p9 c144636p9;
        C6EA c6ea;
        Photo photo;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(interfaceC21908AcS, 4);
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
        if (C6E4.A00(interfaceC164647mX)) {
            return;
        }
        C131006Ej c131006Ej = c131016Ek.A01;
        C142676lq c142676lq = (C142676lq) c131006Ej.A01.A00(C142676lq.A01);
        if ((!(interfaceC164647mX instanceof C5WZ) && !(interfaceC164647mX instanceof C113945We)) || c142676lq == null || c142676lq.A00 == EnumC142686lr.A04) {
            InterfaceC22061Aex interfaceC22061Aex = this.A0F;
            ThreadKey threadKey = this.A05;
            Capabilities capabilities = c131006Ej.A00;
            Integer numB6r = interfaceC22061Aex.B6r(threadKey, capabilities, interfaceC164647mX);
            if (numB6r != C0RG.A00) {
                C130746Dc c130746Dc = (C130746Dc) interfaceC164647mX.B09(C6AZ.A00);
                if (c130746Dc == null || !c130746Dc.A00) {
                    C145006pl c145006pl = this.A0J;
                    if (c145006pl != null) {
                        c145006pl.A00 = view;
                    }
                    C0X0 c0x0BjJ = this.A0K.BjJ();
                    if (c0x0BjJ == null || c0x0BjJ.A1S() || c0x0BjJ.A0a(C18M.A00(233)) != null) {
                        return;
                    }
                    Integer num = null;
                    boolean zA19 = threadKey.A19();
                    if (!zA19) {
                        C167057re c167057re = this.A0D;
                        List listA01 = c167057re.A01();
                        List listA00 = c167057re.A00();
                        if (!(listA00 instanceof Collection) || !listA00.isEmpty()) {
                            Iterator it = listA00.iterator();
                            while (it.hasNext() && listA01.contains(it.next())) {
                            }
                        }
                    }
                    InterfaceC22284Aj4 interfaceC22284Aj4 = this.A0B;
                    interfaceC22284Aj4.Bg7("long_tap", "enter_reaction_tray", null, null, interfaceC22284Aj4.AVX(interfaceC164647mX));
                    if ((numB6r == C0RG.A0N || numB6r == C0RG.A0C) && (c144636p9 = this.A0L) != null) {
                        c144636p9.A0A.ChU((AnonymousClass806) C273418w.A0D(c144636p9.A09));
                    }
                    view.performHapticFeedback(3);
                    C47E c47e = this.A0A;
                    int iBEh = c47e.BYe() ? c47e.BEh() : 0;
                    C03G c03g = new C03G();
                    C167057re c167057re2 = this.A0D;
                    c03g.element = c167057re2.A01();
                    C169547w8 c169547w8 = this.A0C;
                    if (c169547w8 != null) {
                        c169547w8.A00();
                        c03g.element = c167057re2.A00();
                    }
                    StickerPackMetadata stickerPackMetadataA0g = AbstractC165617oR.A0g(interfaceC164647mX);
                    String str = stickerPackMetadataA0g != null ? stickerPackMetadataA0g.A04 : null;
                    if ((interfaceC164647mX instanceof C6EA) && (c6ea = (C6EA) interfaceC164647mX) != null && (photo = c6ea.A00) != null) {
                        num = photo.A0C;
                    }
                    boolean zA1W = C18O.A1W(num, C0RG.A01);
                    if (this.A0M) {
                        Object systemService = view.getContext().getSystemService("input_method");
                        C24750yX.A0K(systemService, AbstractC22351AkC.A00(3));
                        ((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0);
                    }
                    boolean zA02 = ((C1281061o) C273418w.A0D(this.A04)).A02(fbUserSession, threadKey, capabilities);
                    C169467w0 c169467w0 = this.A0I;
                    if (c169467w0 != null && str != null && str.length() > 0 && this.A0H != null) {
                        c169467w0.A01(fbUserSession, new C21397ALd(context, motionEvent, c0x0BjJ, fbUserSession, this, interfaceC164647mX, interfaceC21908AcS, numB6r, c03g, iBEh, zA02), str, zA1W, zA19);
                        return;
                    }
                    List list = (List) c03g.element;
                    LinkedHashSet linkedHashSetA00 = A00(interfaceC164647mX, zA02);
                    int rawY = ((int) motionEvent.getRawY()) + iBEh;
                    String str2 = ((AbstractC187088rA) interfaceC164647mX).A08;
                    boolean z = this.A0O;
                    InterfaceC22143AgT interfaceC22143AgT = this.A0E;
                    C24750yX.A0G(interfaceC22143AgT, 0);
                    int iB8l = interfaceC22143AgT.B8l(context);
                    int iBCq = interfaceC22143AgT.BCq(context);
                    ReactionsBarColorStrategyParams reactionsBarColorStrategyParams = new ReactionsBarColorStrategyParams();
                    reactionsBarColorStrategyParams.A00 = iB8l;
                    reactionsBarColorStrategyParams.A01 = iBCq;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C273418w.A0G(this.A03);
                    A01(c0x0BjJ, this, new ReactionsBarParams(reactionsBarColorStrategyParams, numB6r, str2, new EnumMap(C9Y6.class), list, linkedHashSetA00, rawY, 0, z, C165767og.A00(fbUserSession, true), ((C166507qN) C273418w.A0D(this.A02)).A02(fbUserSession)), interfaceC21908AcS);
                }
            }
        }
    }
}
