package p000X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.Collection;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class H6Y implements C2YB {
    public FbUserSession A00;
    public C34079G3r A01;
    public C34080G3s A02;
    public ThreadKey A03;
    public HO5 A04;
    public MigColorScheme A05;

    @Override // p000X.C2YB
    public /* bridge */ /* synthetic */ C1GB Cpm(C41681s6 c41681s6, Object obj, Object obj2) {
        Object objA2N;
        C1GB c1gbA2N;
        CharSequence charSequenceA01;
        C2HE c2heA0n;
        C31786EtM c31786EtM = (C31786EtM) obj;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, c31786EtM);
        C22571Anq c22571Anq = c31786EtM.A00;
        if (!C22571Anq.A00(18, c22571Anq)) {
            throw C18N.A0k();
        }
        HeterogeneousMap heterogeneousMap = c31786EtM.A02;
        boolean zA1S = AnonymousClass001.A1S(heterogeneousMap.A00(GHN.A01));
        C5TQ c5tq = (C5TQ) heterogeneousMap.A00(C5TQ.A01);
        String str = c5tq != null ? c5tq.A00 : null;
        C5TR c5tr = (C5TR) heterogeneousMap.A00(C5TR.A01);
        String str2 = c5tr != null ? c5tr.A00 : null;
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        C32025Exl c32025Exl = new C32025Exl();
        C31868Eul c31868Eul = new C31868Eul(c32025Exl, c41681s6, 0, 0);
        c31868Eul.A03 = new String[]{"colorScheme", "fbUserSession", "isVerified", "tile", "title"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        c31868Eul.A02 = bitSetA1D;
        c31868Eul.A01 = c32025Exl;
        c31868Eul.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FbUserSession fbUserSession = this.A00;
        c32025Exl.A00 = fbUserSession;
        bitSetA1D.set(zA0Q ? 1 : 0);
        BTR btr = c31786EtM.A01;
        C5TN c5tn = new C5TN(null, AbstractC07670Bu.A00((Iterable) btr.A00), btr.A01, -1L);
        C32025Exl c32025Exl2 = c31868Eul.A01;
        c32025Exl2.A05 = c5tn;
        BitSet bitSet = c31868Eul.A02;
        bitSet.set(4);
        c32025Exl2.A07 = (InterfaceC78183kB) c22571Anq.A00;
        bitSet.set(3);
        MigColorScheme migColorScheme = this.A05;
        c32025Exl2.A06 = migColorScheme;
        bitSet.set(0);
        c32025Exl2.A0C = c31786EtM.A05;
        bitSet.set(2);
        c32025Exl2.A0A = str;
        c32025Exl2.A0B = zA1S;
        c32025Exl2.A09 = str2;
        ImmutableList.Builder builder = ImmutableList.builder();
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) c31786EtM.A04);
        ThreadKey threadKey = this.A03;
        if (threadKey == null || !(threadKey.A1K() || threadKey.A17())) {
            boolean zA0f = ThreadKey.A0f(threadKey);
            C2HE c2heA05 = C2H9.A05(c41681s6, 0);
            c2heA05.A2q(AbstractC29281Ij.A01("\n", immutableListCopyOf));
            if (zA0f) {
                c2heA05.A2b();
                ECH.A1S(migColorScheme, c2heA05);
                c2heA05.A2H(zA0Q);
                c2heA05.A2v(false);
            } else {
                c2heA05.A2Z();
                c2heA05.A2V();
                c2heA05.A2p(migColorScheme);
                c2heA05.A2Q();
                c2heA05.A2v(zA0Q);
            }
            EnumC45451zD enumC45451zD = EnumC45451zD.A07;
            c2heA05.A2e(AbstractC165607oQ.A02(enumC45451zD));
            AbstractC93744aC.A1E(c2heA05, enumC45451zD);
            c2heA05.A2g(5);
            objA2N = c2heA05.A2N();
        } else {
            C32005ExR c32005ExR = new C32005ExR();
            C31867Euk c31867Euk = new C31867Euk(c32005ExR, c41681s6, 0, 0);
            String[] strArr = {"colorScheme", "communityId", "contextSubheadings", "fbUserSession"};
            c31867Euk.A03 = strArr;
            BitSet bitSetA1D2 = AbstractC93734aB.A1D(4);
            c31867Euk.A02 = bitSetA1D2;
            c31867Euk.A01 = c32005ExR;
            c31867Euk.A00 = c41681s6;
            bitSetA1D2.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c32005ExR.A00 = fbUserSession;
            bitSetA1D2.set(3);
            c32005ExR.A01 = migColorScheme;
            bitSetA1D2.set(0);
            c32005ExR.A02 = immutableListCopyOf;
            bitSetA1D2.set(2);
            c32005ExR.A03 = C18O.A0g(threadKey);
            AbstractC93744aC.A1G(c31867Euk, bitSetA1D2, strArr, zA0Q ? 1 : 0, 4);
            objA2N = c31867Euk.A01;
        }
        builder.add(objA2N);
        if (threadKey != null && threadKey.A13() == zA0Q) {
            C5TO c5to = (C5TO) heterogeneousMap.A00(C5TO.A0D);
            String strA0n = AbstractC93744aC.A0n(threadKey);
            GGV ggvA01 = AbstractC30428EMr.A00().A01();
            C272118f.A01(67762);
            C26u c26uA0Q = AbstractC22353AkE.A0Q(c41681s6, 0);
            C34371GKh c34371GKh = (C34371GKh) C272118f.A01(101327);
            String str3 = strA0n != null ? strA0n : "";
            C24750yX.A0G(fbUserSession, 0);
            if (C24750yX.areEqual(strA0n, C34781ei.A0E(fbUserSession))) {
                c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
                charSequenceA01 = C18N.A1X(C1CO.A08(), 36326275043908627L) ? c34371GKh.A01(c41681s6.A0C, fbUserSession, migColorScheme, c5to, C0RG.A0C, str3) : c34371GKh.A02(fbUserSession, c5to, str3);
            } else {
                if (ggvA01 != null) {
                    Context context = c41681s6.A0C;
                    C24750yX.A0G(context, 0);
                    C24750yX.A0G(migColorScheme, 4);
                    CharSequence charSequenceA012 = C18N.A1X(C273418w.A09(c34371GKh.A01), 36326275043908627L) ? c34371GKh.A01(context, fbUserSession, migColorScheme, c5to, C0RG.A0C, str3) : c34371GKh.A02(fbUserSession, c5to, str3);
                    Ev4 ev4 = new Ev4();
                    ev4.A01 = charSequenceA012;
                    ev4.A00 = migColorScheme;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c26uA0Q.A2P(ev4);
                    if (c5to != null) {
                        charSequenceA01 = c5to.A07;
                        if (!AbstractC29281Ij.A0A(charSequenceA01) && !AbstractC29281Ij.A09(charSequenceA01)) {
                            c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
                        }
                    }
                }
                builder.add((Object) c26uA0Q.A00);
            }
            c2heA0n.A2q(charSequenceA01);
            c2heA0n.A2o(C29T.A0A);
            c2heA0n.A2g(zA0Q ? 1 : 0);
            c2heA0n.A2R();
            c2heA0n.A2V();
            AbstractC165607oQ.A1L(c26uA0Q, c2heA0n);
            builder.add((Object) c26uA0Q.A00);
        }
        C31746Erl c31746Erl = (C31746Erl) heterogeneousMap.A00(C31746Erl.A01);
        if (c31746Erl != null) {
            ImmutableList immutableListA00 = AbstractC07670Bu.A00(c31746Erl.A00);
            C26u c26uA01 = C26D.A01(c41681s6, null, 0);
            c26uA01.A0T();
            c26uA01.A2U();
            C4GG it = immutableListA00.iterator();
            while (it.hasNext()) {
                C34207GCl c34207GCl = (C34207GCl) it.next();
                CharSequence charSequence = c34207GCl.A02;
                CharSequence charSequence2 = c34207GCl.A01;
                View.OnClickListener onClickListener = c34207GCl.A00;
                if (!TextUtils.isEmpty(charSequence) && onClickListener != null) {
                    if (c34207GCl.A03) {
                        C114035Wo c114035WoA06 = C114025Wn.A06(c41681s6);
                        c114035WoA06.A2Q(fbUserSession);
                        c114035WoA06.A2R(migColorScheme);
                        c114035WoA06.A2T(charSequence);
                        c114035WoA06.A2L(charSequence2);
                        c114035WoA06.A01.A01 = onClickListener;
                        c1gbA2N = c114035WoA06.A2N();
                    } else {
                        C22978Aup c22978AupA05 = C22977Auo.A05(c41681s6);
                        c22978AupA05.A2Q(migColorScheme);
                        c22978AupA05.A2S(charSequence);
                        c22978AupA05.A2L(charSequence2);
                        c22978AupA05.A01.A00 = onClickListener;
                        c1gbA2N = c22978AupA05.A2N();
                    }
                    c26uA01.A2P(c1gbA2N);
                }
            }
            builder.add((Object) c26uA01.A00);
        }
        ImmutableList immutableListBuild = builder.build();
        C32025Exl c32025Exl3 = c31868Eul.A01;
        c32025Exl3.A08 = immutableListBuild;
        c32025Exl3.A04 = this.A04;
        c32025Exl3.A01 = this.A01;
        c32025Exl3.A02 = this.A02;
        c32025Exl3.A03 = threadKey;
        AbstractC88894Cm.A05(c31868Eul.A02, c31868Eul.A03, 5);
        c31868Eul.A0D();
        anonymousClass273A01.A2P(c31868Eul.A01);
        anonymousClass273A01.A1B(2);
        return anonymousClass273A01.A00;
    }
}
