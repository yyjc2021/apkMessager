package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.844, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass844 implements InterfaceC22350AkB {
    public static final Set A08;
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final ThreadKey A06;
    public final EnumC93794aH A07;

    static {
        Set setSingleton = Collections.singleton("xma_open_native");
        C24750yX.A0C(setSingleton);
        A08 = setSingleton;
    }

    public AnonymousClass844(Context context, FbUserSession fbUserSession, ThreadKey threadKey, EnumC93794aH enumC93794aH) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(context, 2);
        C24750yX.A0G(enumC93794aH, 3);
        C24750yX.A0G(threadKey, 4);
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A07 = enumC93794aH;
        this.A06 = threadKey;
        this.A04 = C273318u.A00(66261);
        this.A02 = C273518x.A00(69414);
        this.A03 = C273318u.A00(69385);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 100088);
    }

    @Override // p000X.InterfaceC22078AfE
    public /* synthetic */ boolean Buz(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf) {
        return AbstractC204309mp.A00(view, interfaceC1519178w, c113955Wf, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0140 A[EDGE_INSN: B:82:0x0140->B:55:0x0140 BREAK  A[LOOP:0: B:51:0x012e->B:84:?], SYNTHETIC] */
    @Override // p000X.InterfaceC22350AkB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean Bv0(View view, C130906Du c130906Du, C113955Wf c113955Wf) throws NoSuchMethodException, SecurityException {
        boolean z;
        List list;
        C186318pn c186318pn;
        InterfaceC21909AcT interfaceC21909AcT;
        Iterator it;
        Object next;
        C194969Hl c194969Hl;
        AbstractC187648sH abstractC187648sH;
        ImmutableList immutableListA07;
        Iterator<E> it2;
        Uri uri;
        Integer num;
        boolean zA0Q = C24750yX.A0Q(0, view, c113955Wf);
        C24750yX.A0G(c130906Du, 2);
        Set set = A08;
        String str = c130906Du.A06;
        boolean zContains = set.contains(str);
        FbUserSession fbUserSession = this.A01;
        if (C18N.A1X(C1CO.A08(), 36319136814414856L)) {
            z = set.contains(C24750yX.A04(str));
        }
        if (!zContains && !z) {
            return false;
        }
        String str2 = ((AbstractC187088rA) c113955Wf).A08;
        C0M4 c0m4 = this.A02.A00;
        c0m4.get();
        String strA01 = C34421GQn.A01();
        int iA01 = AbstractC187088rA.A01(c113955Wf, (C34421GQn) c0m4.get(), str2, strA01);
        boolean zA1S = AnonymousClass001.A1S(c113955Wf.B09(AnonymousClass690.A00));
        C34421GQn c34421GQn = (C34421GQn) c0m4.get();
        ThreadKey threadKey = this.A06;
        c34421GQn.A02(threadKey, str2, str, iA01, zA1S, zA0Q);
        Uri uri2 = c130906Du.A00;
        if ((uri2 == null || ((uri = c130906Du.A01) != null && (((num = c113955Wf.A09) != null && num.intValue() == zA0Q) || AbstractC18130li.A0V(C24750yX.A03(uri), "fb://timeline_review", false)))) && (uri2 = c130906Du.A01) == null) {
            ((C34421GQn) c0m4.get()).A03(null, str2, "empty_url", false);
            return false;
        }
        C18150lk c18150lk = C0l9.A00;
        Context context = this.A00;
        if (c18150lk.A05(context, threadKey, C24750yX.A03(uri2), "MessengerPostCtaHandler") && AbstractC165637oT.A1Z((C34421GQn) c0m4.get(), str2)) {
            AbstractC165607oQ.A1D(context, 2132034929, zA0Q ? 1 : 0);
            return false;
        }
        C0M4 c0m42 = this.A05.A00;
        GRb gRb = (GRb) c0m42.get();
        EnumC93794aH enumC93794aH = this.A07;
        Uri uriA04 = gRb.A04(uri2, threadKey, enumC93794aH, c113955Wf);
        if (!((GRb) c0m42.get()).A05(uriA04, threadKey, new C21204ACi(this, c113955Wf, strA01), enumC93794aH, c113955Wf)) {
            Integer num2 = c113955Wf.A09;
            if (num2 == null || num2.intValue() != zA0Q) {
                C186288pk c186288pk = (C186288pk) c113955Wf.B09(C69U.A00);
                if (c186288pk != null && (list = (List) c186288pk.A00) != null && (c186318pn = (C186318pn) list.get(0)) != null && (interfaceC21909AcT = (InterfaceC21909AcT) c186318pn.A01) != null && (interfaceC21909AcT instanceof C142726lw)) {
                    List list2 = ((C142726lw) interfaceC21909AcT).A00;
                    if ((list2 instanceof Collection) && list2.isEmpty()) {
                        it = list2.iterator();
                        do {
                            next = null;
                            if (it.hasNext()) {
                            }
                        } while (!C194969Hl.A00(6, next));
                        if (C194969Hl.A00(6, next)) {
                            immutableListA07 = abstractC187648sH.A07("sections", C9DB.class);
                            if (immutableListA07 instanceof Collection) {
                                it2 = immutableListA07.iterator();
                                while (it2.hasNext()) {
                                }
                            }
                        }
                    } else {
                        Iterator it3 = list2.iterator();
                        while (it3.hasNext()) {
                            if (C194969Hl.A00(2, it3.next())) {
                                break;
                            }
                        }
                        it = list2.iterator();
                        do {
                            next = null;
                            if (it.hasNext()) {
                                break;
                            }
                            next = it.next();
                        } while (!C194969Hl.A00(6, next));
                        if (C194969Hl.A00(6, next) && (c194969Hl = (C194969Hl) next) != null && (abstractC187648sH = (AbstractC187648sH) c194969Hl.A00) != null) {
                            immutableListA07 = abstractC187648sH.A07("sections", C9DB.class);
                            if ((immutableListA07 instanceof Collection) || !immutableListA07.isEmpty()) {
                                it2 = immutableListA07.iterator();
                                while (it2.hasNext()) {
                                    if (C83s.A01(new C9DY(AbstractC93744aC.A11(it2)).A0D())) {
                                        if (((GQO) C273418w.A0D(this.A03)).A02(context, uriA04, fbUserSession, C0RG.A0T, strA01)) {
                                            ((C34421GQn) c0m4.get()).A03(C0RG.A00, str2, null, zA0Q);
                                            return zA0Q;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                ((C187228rQ) C273418w.A0D(this.A04)).A03(context, uriA04, fbUserSession, threadKey, enumC93794aH, c113955Wf, strA01);
            } else {
                if (((GQO) C273418w.A0D(this.A03)).A02(context, uriA04, fbUserSession, C0RG.A0T, strA01)) {
                }
                ((C187228rQ) C273418w.A0D(this.A04)).A03(context, uriA04, fbUserSession, threadKey, enumC93794aH, c113955Wf, strA01);
            }
        }
        return zA0Q;
    }
}
