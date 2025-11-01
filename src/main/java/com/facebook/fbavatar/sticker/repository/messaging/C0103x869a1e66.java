package com.facebook.fbavatar.sticker.repository.messaging;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.Either;
import com.facebook.common.util.TriState;
import com.facebook.fbavatar.sticker.fetch.MsgrAvatarStickerDataSource;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.tigon.tigonhuc.HucClient;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC12100Xa;
import p000X.AbstractC16250gj;
import p000X.AbstractC18180ln;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22355AkG;
import p000X.AbstractC29061Hl;
import p000X.AbstractC36435HSq;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.BTQ;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C141816kF;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18P;
import p000X.C1CO;
import p000X.C22641Ap3;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C36550HYd;
import p000X.C40208J4w;
import p000X.C40596JKn;
import p000X.C40597JKo;
import p000X.C40973Ja3;
import p000X.C40988JaI;
import p000X.C41009Jag;
import p000X.C41700Jm2;
import p000X.C41790Jnc;
import p000X.EYh;
import p000X.EYi;
import p000X.EYj;
import p000X.FWL;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC44422KwQ;
import p000X.InterfaceC44507Kxp;
import p000X.J46;
import p000X.J7T;
import p000X.JKm;
import p000X.JQZ;
import p000X.JST;
import redex.C$StoreFenceHelper;

@DebugMetadata(m488c = "com.facebook.fbavatar.sticker.repository.messaging.MessagingAvatarStickerPaginatedStrategy$retrieveNextStickerPage$1", m489f = "MessagingAvatarStickerPaginatedStrategy.kt", i = {}, m490l = {HucClient.BODY_UPLOAD_TIMEOUT_SECONDS}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: com.facebook.fbavatar.sticker.repository.messaging.MessagingAvatarStickerPaginatedStrategy$retrieveNextStickerPage$1 */
/* loaded from: classes8.dex */
public final class C0103x869a1e66 extends C0NU implements Function2 {
    public final /* synthetic */ boolean $allowTagsFetchingForNonE2EE;
    public final /* synthetic */ C41790Jnc $avatarStickerTrayTtrc;
    public final /* synthetic */ InterfaceC44422KwQ $closeablePerf;
    public final /* synthetic */ Integer $customizedPageSize;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ List $otherUsersIds;
    public final /* synthetic */ ThreadKey $threadKey;
    public int label;
    public final /* synthetic */ C41700Jm2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0103x869a1e66(FbUserSession fbUserSession, C41700Jm2 c41700Jm2, InterfaceC44422KwQ interfaceC44422KwQ, C41790Jnc c41790Jnc, ThreadKey threadKey, Integer num, List list, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        super(2, interfaceC09350Kg);
        this.this$0 = c41700Jm2;
        this.$fbUserSession = fbUserSession;
        this.$customizedPageSize = num;
        this.$threadKey = threadKey;
        this.$allowTagsFetchingForNonE2EE = z;
        this.$otherUsersIds = list;
        this.$avatarStickerTrayTtrc = c41790Jnc;
        this.$closeablePerf = interfaceC44422KwQ;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C41700Jm2 c41700Jm2 = this.this$0;
        FbUserSession fbUserSession = this.$fbUserSession;
        Integer num = this.$customizedPageSize;
        ThreadKey threadKey = this.$threadKey;
        boolean z = this.$allowTagsFetchingForNonE2EE;
        List list = this.$otherUsersIds;
        return new C0103x869a1e66(fbUserSession, c41700Jm2, this.$closeablePerf, this.$avatarStickerTrayTtrc, threadKey, num, list, interfaceC09350Kg, z);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C0103x869a1e66) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00db  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        int iA01;
        int iA07;
        int i;
        C0Es c0Es;
        List list;
        JKm jKm;
        Integer numA0e;
        C41790Jnc c41790Jnc;
        Integer num;
        String str;
        C40596JKn c40596JKn;
        Object objA00 = obj;
        C0AY c0ay = C0AY.A02;
        int i2 = this.label;
        if (i2 == 0) {
            C0AX.A01(objA00);
            MsgrAvatarStickerDataSource msgrAvatarStickerDataSource = (MsgrAvatarStickerDataSource) C273418w.A0D(this.this$0.A05);
            FbUserSession fbUserSession = this.$fbUserSession;
            Integer num2 = this.$customizedPageSize;
            if (num2 != null) {
                iA01 = num2.intValue();
            } else {
                C273418w.A0G(this.this$0.A04);
                iA01 = C141816kF.A01(this.$fbUserSession, this.$threadKey);
            }
            C41700Jm2 c41700Jm2 = this.this$0;
            String str2 = c41700Jm2.A01.A00;
            C273418w.A0G(c41700Jm2.A04);
            boolean zA1X = C18N.A1X(C1CO.A0B(this.$fbUserSession, 0), 36317483246957137L);
            boolean z = ((C141816kF) C273418w.A0D(this.this$0.A04)).A04(this.$threadKey) || (this.$threadKey.A1T() && this.$allowTagsFetchingForNonE2EE);
            C41700Jm2 c41700Jm22 = this.this$0;
            ThreadKey threadKey = this.$threadKey;
            if (!ThreadKey.A0q(threadKey)) {
                boolean z2 = threadKey.A12();
                if (z2) {
                    boolean z3 = C18P.A1Z(c41700Jm22.A08);
                    List list2 = this.$otherUsersIds;
                    ThreadKey threadKey2 = this.$threadKey;
                    this.label = 1;
                    objA00 = msgrAvatarStickerDataSource.A00(fbUserSession, threadKey2, str2, list2, this, iA01, zA1X, z, z3);
                    if (objA00 == c0ay) {
                        return c0ay;
                    }
                }
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        Either either = (Either) objA00;
        if (either.A02) {
            Object obj2 = either.A00;
            if (obj2 instanceof EYj) {
                c41790Jnc = this.$avatarStickerTrayTtrc;
                num = C0RG.A0N;
                str = "timeout";
            } else {
                if (!(obj2 instanceof EYh)) {
                    if (obj2 instanceof EYi) {
                        c41790Jnc = this.$avatarStickerTrayTtrc;
                        num = C0RG.A0N;
                        str = "invalid";
                    }
                    this.$closeablePerf.ATC();
                    this.this$0.A07.set(false);
                    c40596JKn = this.this$0.A02;
                    if (c40596JKn != null) {
                        Set setKeySet = c40596JKn.A00.A07.keySet();
                        C24750yX.A0C(setKeySet);
                        Iterator it = setKeySet.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC44507Kxp) it.next()).C1Z();
                        }
                    }
                    return C0Es.A00;
                }
                c41790Jnc = this.$avatarStickerTrayTtrc;
                num = C0RG.A0N;
                str = "generic_error";
            }
            c41790Jnc.A04(num, str);
            this.$closeablePerf.ATC();
            this.this$0.A07.set(false);
            c40596JKn = this.this$0.A02;
            if (c40596JKn != null) {
            }
            return C0Es.A00;
        }
        J7T j7t = (J7T) AbstractC29061Hl.A06(this.$fbUserSession, 115556);
        C41700Jm2 c41700Jm23 = this.this$0;
        ThreadKey threadKey3 = this.$threadKey;
        synchronized (j7t) {
            Preconditions.checkState(!either.A02);
            Object obj3 = either.A01;
            C24750yX.A0C(obj3);
            JST jst = (JST) obj3;
            FWL fwl = jst.A02;
            C273418w.A0G(c41700Jm23.A04);
            int iA012 = C141816kF.A01(c41700Jm23.A00, threadKey3);
            int i3 = 0;
            if (iA012 != 0) {
                String str3 = fwl.A01;
                if (str3 == null || (numA0e = AbstractC18180ln.A0e(str3)) == null) {
                    i = 0;
                } else {
                    int iIntValue = numA0e.intValue();
                    i = iIntValue / iA012;
                    if ((iIntValue ^ iA012) < 0 && i * iA012 != iIntValue) {
                        i--;
                    }
                }
                iA07 = AbstractC36435HSq.A07(jst.A00 / iA012);
            } else {
                iA07 = 0;
                i = 0;
            }
            List list3 = jst.A03;
            for (Object obj4 : list3) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    AbstractC16250gj.A1L();
                    throw C0RU.createAndThrow();
                }
                C36550HYd c36550HYd = (C36550HYd) obj4;
                int i5 = jst.A00;
                C40208J4w c40208J4w = new C40208J4w();
                c40208J4w.A00 = i;
                c40208J4w.A01 = i3;
                c40208J4w.A03 = iA07;
                c40208J4w.A02 = i5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ((JKm) c36550HYd.A00).A00 = c40208J4w;
                C22641Ap3 c22641Ap3 = (C22641Ap3) c36550HYd.A01;
                if (c22641Ap3 != null && (jKm = c22641Ap3.A04) != null) {
                    jKm.A00 = c40208J4w;
                }
                i3 = i4;
            }
            C40597JKo c40597JKo = c41700Jm23.A03;
            if (c40597JKo != null) {
                int size = list3.size();
                for (JQZ jqz : c40597JKo.A00.A09) {
                    C40988JaI c40988JaI = (C40988JaI) C273418w.A0D(jqz.A01.A0B);
                    if (jqz.A00.A1T()) {
                        ((C40973Ja3) C273418w.A0D(c40988JaI.A03)).A03(C0RG.A00, c40988JaI.A01(), i, size, iA07);
                    }
                }
            }
            BTQ btq = new BTQ(jst.A01, threadKey3, list3);
            ThreadKey threadKey4 = (ThreadKey) btq.A02;
            AtomicReference atomicReference = j7t.A03;
            BTQ btq2 = (BTQ) atomicReference.get();
            if (C24750yX.areEqual(threadKey4, btq2 != null ? (ThreadKey) btq2.A02 : null)) {
                TriState triState = (TriState) btq.A00;
                TriState triState2 = TriState.YES;
                if (triState == triState2) {
                    BTQ btq3 = (BTQ) atomicReference.get();
                    if (btq3 == null || (list = (List) btq3.A01) == null) {
                        list = C17700kr.A00;
                    }
                    C273418w.A0G(j7t.A02);
                    List<C36550HYd> list4 = (List) btq.A01;
                    C24750yX.A0G(list, 0);
                    ArrayList arrayListA0v = AbstractC22355AkG.A0v(list4, 1);
                    for (C36550HYd c36550HYd2 : list4) {
                        C22641Ap3 c22641Ap32 = (C22641Ap3) c36550HYd2.A01;
                        if (c22641Ap32 != null) {
                            String str4 = c36550HYd2.A02;
                            C24750yX.A0G(str4, 1);
                            J46 j46 = new J46();
                            j46.A02 = str4;
                            j46.A01 = c22641Ap32;
                            j46.A00 = 0;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0v.add(j46);
                        }
                    }
                    ArrayList arrayListA0g = AbstractC12100Xa.A0g((List) C41009Jag.A00(list, arrayListA0v).A01);
                    ArrayList arrayListA1S = AnonymousClass177.A1S(arrayListA0g);
                    Iterator it2 = arrayListA0g.iterator();
                    while (it2.hasNext()) {
                        arrayListA1S.add(((C36550HYd) it2.next()).A02);
                    }
                    Set setA0x = AbstractC12100Xa.A0x(arrayListA1S);
                    ArrayList<C36550HYd> arrayListA0t = AnonymousClass001.A0t();
                    for (Object obj5 : list4) {
                        if (!setA0x.contains(((C36550HYd) obj5).A02)) {
                            arrayListA0t.add(obj5);
                        }
                    }
                    ArrayList arrayListA1S2 = AnonymousClass177.A1S(arrayListA0t);
                    for (C36550HYd c36550HYd3 : arrayListA0t) {
                        arrayListA1S2.add(new C36550HYd((C22641Ap3) c36550HYd3.A01, c36550HYd3.A02));
                    }
                    arrayListA0g.addAll(arrayListA1S2);
                    btq = new BTQ(triState2, threadKey4, (List) arrayListA0g);
                }
            }
            j7t.A00(btq);
            c41700Jm23.A01 = fwl;
            c41700Jm23.A07.set(false);
            c0Es = C0Es.A00;
        }
        this.$closeablePerf.DE1();
        return c0Es;
    }
}
