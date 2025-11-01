package com.facebook.xapp.messaging.reactions.customreactions.data;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.p116ui.emoji.model.EmojiSet;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.facebook.xapp.messaging.reactions.model.ReactionSet;
import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p000X.ALB;
import p000X.ALD;
import p000X.AbstractC12100Xa;
import p000X.AbstractC16250gj;
import p000X.AbstractC204819nj;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C02M;
import p000X.C0AV;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0RG;
import p000X.C0WC;
import p000X.C146636st;
import p000X.C165697oZ;
import p000X.C169537w7;
import p000X.C17700kr;
import p000X.C18170lm;
import p000X.C18N;
import p000X.C1C4;
import p000X.C1CO;
import p000X.C201289gp;
import p000X.C24750yX;
import p000X.C28998Dko;
import p000X.C42811uK;
import p000X.EnumC681738u;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17500kW;
import p000X.InterfaceC22346Ak7;
import p000X.InterfaceC77103i2;

/* loaded from: classes5.dex */
public final class ReactionsRepository {
    public static final List A09;
    public FbUserSession A00;
    public C165697oZ A01;
    public InterfaceC77103i2 A02;
    public C201289gp A03;
    public C169537w7 A04;
    public C146636st A05;
    public ImmutableList A06;
    public InterfaceC17500kW A07;
    public C0WC A08;

    static {
        Integer num = C0RG.A0C;
        A09 = AbstractC16250gj.A1H(new Reaction("\u1f44d", num), new Reaction("\u2764", num), new Reaction("\u2764", C0RG.A0N), new Reaction("\u1f606", num), new Reaction("\u1f62e", num), new Reaction("\u1f622", num), new Reaction("\u1f621", num));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final ImmutableList A00(ReactionsRepository reactionsRepository, int i, int i2) {
        ImmutableList.Builder builder = ImmutableList.builder();
        if (i < reactionsRepository.A06.size()) {
            int size = 0;
            while (size < i2 && i < reactionsRepository.A06.size()) {
                ReactionSet reactionSet = (ReactionSet) reactionsRepository.A06.get(i);
                List list = reactionSet.A03.A01;
                List listSubList = list.subList(0, Math.min(list.size(), i2 - size));
                size += listSubList.size();
                builder.add((Object) new ReactionSet(new ReactionSet.Metadata(reactionSet.A03.A00, listSubList), reactionSet.A01, reactionSet.A00, reactionSet.A02));
                i++;
            }
        }
        return C1C4.A01(builder);
    }

    public static final ImmutableList A01(List list) {
        C24750yX.A0G(list, 0);
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            A03(arrayListA1R, it);
        }
        return AbstractC93734aB.A0y(new ReactionSet(new ReactionSet.Metadata(EnumC681738u.A0B, arrayListA1R), 0, 0, list.isEmpty() ? 2132029146 : 2132032695));
    }

    public static final List A02(List list) {
        ArrayList arrayListA1S = AnonymousClass177.A1S(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            EmojiSet emojiSet = (EmojiSet) it.next();
            List list2 = emojiSet.A03.A01;
            ArrayList arrayListA1S2 = AnonymousClass177.A1S(list2);
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                A03(arrayListA1S2, it2);
            }
            arrayListA1S.add(new ReactionSet(new ReactionSet.Metadata(emojiSet.A03.A00, arrayListA1S2), emojiSet.A01, emojiSet.A00, emojiSet.A02));
        }
        return arrayListA1S;
    }

    public static void A03(AbstractCollection abstractCollection, Iterator it) {
        abstractCollection.add(new Reaction(((Emoji) it.next()).A00(), C0RG.A00));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0117 A[Catch: all -> 0x0187, TryCatch #0 {all -> 0x0187, blocks: (B:3:0x000e, B:5:0x0017, B:7:0x0022, B:8:0x002c, B:9:0x003e, B:10:0x0046, B:12:0x004e, B:13:0x0052, B:15:0x0063, B:17:0x0067, B:19:0x0076, B:20:0x0087, B:22:0x0091, B:32:0x00d2, B:33:0x00d4, B:35:0x00e0, B:37:0x00e6, B:38:0x00ef, B:40:0x00f5, B:42:0x00fd, B:44:0x0103, B:45:0x010d, B:47:0x0113, B:52:0x012d, B:53:0x0132, B:48:0x0117, B:49:0x0123, B:51:0x0129, B:56:0x0159, B:57:0x015d, B:59:0x0161, B:60:0x0164, B:62:0x0168, B:63:0x016c, B:65:0x0172, B:67:0x0178, B:68:0x017c, B:54:0x014a, B:26:0x00a3, B:27:0x00be, B:29:0x00c4, B:31:0x00ce, B:55:0x014f), top: B:74:0x000e }] */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r12v2, types: [X.0kr] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ImmutableList A04(ImmutableList immutableList, ImmutableList immutableList2, boolean z) {
        ReactionSet reactionSet;
        ?? A02;
        ?? A0t;
        ArrayList arrayListA1S;
        C24750yX.A0G(immutableList2, 1);
        C02M.A05("ReactionsRepository.createEmojisList", 78637478);
        try {
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            int i = 0;
            if (immutableList != null) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                int size = immutableList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    arrayListA0t.add(AbstractC93744aC.A0g(immutableList, i2));
                }
                builderA0x.add((Object) new ReactionSet(new ReactionSet.Metadata(EnumC681738u.A08, arrayListA0t), 0, 0, 2132035665));
            }
            ArrayList arrayListA1S2 = AnonymousClass177.A1S(immutableList2);
            Iterator it = immutableList2.iterator();
            while (true) {
                reactionSet = null;
                if (!it.hasNext()) {
                    break;
                }
                A03(arrayListA1S2, it);
            }
            EnumC681738u enumC681738u = EnumC681738u.A0A;
            ReactionSet reactionSet2 = new ReactionSet(new ReactionSet.Metadata(enumC681738u, arrayListA1S2), 0, 0, 2132031465);
            if (z && this.A01 != null && C18N.A1X(C1CO.A03(), 72343402636781491L)) {
                reactionSet = new ReactionSet(new ReactionSet.Metadata(EnumC681738u.A04, A09), 0, 0, 2132022478);
            }
            int iA00 = this.A03.A00();
            if (this.A01 == null || !C18N.A1X(C1CO.A03(), 72343402636781491L)) {
                A02 = A02(this.A02.AKD(iA00));
            } else {
                if (immutableList == null) {
                    A0t = C17700kr.A00;
                } else {
                    List listAjH = ((InterfaceC22346Ak7) AbstractC29061Hl.A06(this.A00, 66588)).AjH();
                    A0t = AnonymousClass001.A0t();
                    Set setA0x = AbstractC12100Xa.A0x(immutableList);
                    for (Object obj : listAjH) {
                        if (!setA0x.contains(obj)) {
                            A0t.add(obj);
                        }
                    }
                }
                List<EmojiSet> listAKD = this.A02.AKD(iA00);
                if (listAKD.isEmpty() || A0t.isEmpty()) {
                    A02 = A02(listAKD);
                } else {
                    A02 = AnonymousClass001.A0t();
                    boolean z2 = true;
                    for (EmojiSet emojiSet : listAKD) {
                        if (z2) {
                            EmojiSet.Metadata metadata = emojiSet.A03;
                            if (metadata.A00 != enumC681738u) {
                                List list = metadata.A01;
                                ArrayList arrayListA1S3 = AnonymousClass177.A1S(list);
                                Iterator it2 = list.iterator();
                                while (it2.hasNext()) {
                                    A03(arrayListA1S3, it2);
                                }
                                arrayListA1S = AbstractC12100Xa.A0e(arrayListA1S3, A0t);
                                z2 = false;
                            } else {
                                List list2 = emojiSet.A03.A01;
                                arrayListA1S = AnonymousClass177.A1S(list2);
                                Iterator it3 = list2.iterator();
                                while (it3.hasNext()) {
                                    A03(arrayListA1S, it3);
                                }
                            }
                        }
                        A02.add(new ReactionSet(new ReactionSet.Metadata(emojiSet.A03.A00, arrayListA1S), emojiSet.A01, emojiSet.A00, emojiSet.A02));
                    }
                }
            }
            ReactionSet[] reactionSetArr = {reactionSet2, reactionSet};
            do {
                ReactionSet reactionSet3 = reactionSetArr[i];
                if (reactionSet3 != null) {
                    builderA0x.add((Object) reactionSet3);
                }
                i++;
            } while (i < 2);
            for (Object obj2 : A02) {
                if (obj2 != null) {
                    builderA0x.add(obj2);
                }
            }
            ImmutableList immutableListA01 = C1C4.A01(builderA0x);
            C02M.A00(-1688282379);
            return immutableListA01;
        } catch (Throwable th) {
            C02M.A00(-681380021);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A05(ImmutableList immutableList, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        C28998Dko c28998Dko;
        ReactionsRepository reactionsRepository;
        if (C28998Dko.A00(5, interfaceC09350Kg)) {
            c28998Dko = (C28998Dko) interfaceC09350Kg;
            int i = c28998Dko.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28998Dko.A00 = i - Integer.MIN_VALUE;
            } else {
                c28998Dko = new C28998Dko(this, interfaceC09350Kg, 5);
            }
        }
        Object objA0F = c28998Dko.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28998Dko.A00;
        if (i2 == 0) {
            C0AX.A01(objA0F);
            c28998Dko.A01 = this;
            c28998Dko.A02 = immutableList;
            c28998Dko.A04 = z;
            c28998Dko.A00 = 1;
            String str = C42811uK.__redex_internal_original_name;
            C42811uK c42811uK = new C42811uK(1, C0AV.A02(c28998Dko));
            c42811uK.A0G();
            this.A04.A01(this.A00, new ALB(c42811uK));
            objA0F = c42811uK.A0F();
            if (objA0F == c0ay) {
                return c0ay;
            }
            reactionsRepository = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            z = c28998Dko.A04;
            immutableList = (ImmutableList) c28998Dko.A02;
            reactionsRepository = (ReactionsRepository) c28998Dko.A01;
            C0AX.A01(objA0F);
        }
        reactionsRepository.A06 = reactionsRepository.A04(immutableList, (ImmutableList) objA0F, z);
        reactionsRepository.A08.D60(A00(reactionsRepository, 0, 50));
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A06(String str, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        C28998Dko c28998Dko;
        ReactionsRepository reactionsRepository;
        if (C28998Dko.A00(4, interfaceC09350Kg)) {
            c28998Dko = (C28998Dko) interfaceC09350Kg;
            int i = c28998Dko.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28998Dko.A00 = i - Integer.MIN_VALUE;
            } else {
                c28998Dko = new C28998Dko(this, interfaceC09350Kg, 4);
            }
        }
        Object objA0F = c28998Dko.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28998Dko.A00;
        if (i2 == 0) {
            C0AX.A01(objA0F);
            c28998Dko.A01 = this;
            c28998Dko.A02 = str;
            c28998Dko.A04 = z;
            c28998Dko.A00 = 1;
            String str2 = C42811uK.__redex_internal_original_name;
            C42811uK c42811uK = new C42811uK(1, C0AV.A02(c28998Dko));
            c42811uK.A0G();
            this.A05.A00(this.A00, new ALD(c42811uK, 2), str, z ? AbstractC204819nj.A00 : C18170lm.A00);
            objA0F = c42811uK.A0F();
            if (objA0F == c0ay) {
                return c0ay;
            }
            reactionsRepository = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            reactionsRepository = (ReactionsRepository) c28998Dko.A01;
            C0AX.A01(objA0F);
        }
        reactionsRepository.A06 = A01((List) objA0F);
        reactionsRepository.A08.D60(A00(reactionsRepository, 0, 50));
        return C0Es.A00;
    }
}
