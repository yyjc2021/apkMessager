package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.plugins.suggestedreply.model.ReplyEntry;
import com.facebook.messaging.business.plugins.suggestedreply.model.SuggestedReplyOpenTopSheetParams;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.JUq */
/* loaded from: classes8.dex */
public final class C40839JUq {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractC63432tz A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, SuggestedReplyOpenTopSheetParams suggestedReplyOpenTopSheetParams, MigColorScheme migColorScheme, Map map) {
        AbstractC63432tz abstractC63432tzA2N;
        int size;
        int i;
        C24750yX.A0G(fbUserSession, 0);
        AbstractC93764aE.A0k(1, context, migColorScheme, c0x0);
        ImmutableList immutableList = suggestedReplyOpenTopSheetParams.A02;
        C24750yX.A0C(immutableList);
        if ((immutableList instanceof Collection) && immutableList.isEmpty()) {
            C22957AuU c22957AuUA05 = C22945AuI.A05(AbstractC22352AkD.A0L(context));
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            ImmutableList immutableList2 = suggestedReplyOpenTopSheetParams.A02;
            C24750yX.A0C(immutableList2);
            size = immutableList2.size();
            while (i < size) {
            }
            c22957AuUA05.A2O(C1C4.A01(builderA0x));
            AbstractC22353AkE.A1G(c22957AuUA05, migColorScheme);
            C2SW c2sw = new C2SW();
            c2sw.A07 = new C2SY(new C44241wy(null, null, null, EnumC44251wz.A04, null, null, 2.0f, 0, 0, 0, false, false, false, false, true), null, null, false, false);
            c22957AuUA05.A01.A02 = c2sw.ACS();
            c22957AuUA05.A1C(1);
            c22957AuUA05.A0D();
            abstractC63432tzA2N = c22957AuUA05.A01;
        } else {
            Iterator<E> it = immutableList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((ReplyEntry) it.next()).A01 == EnumC39794Iv1.A04) {
                    C272118f.A01(101350);
                    if (C18N.A1X(C1CO.A08(), 36315919877876162L)) {
                        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
                        C26u c26uA00 = C26D.A00(c41681s6A0L);
                        ImmutableList immutableList3 = suggestedReplyOpenTopSheetParams.A02;
                        int size2 = immutableList3.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            InterfaceC44436Kwe interfaceC44436Kwe = (InterfaceC44436Kwe) map.get(((ReplyEntry) immutableList3.get(i2)).A01);
                            if (interfaceC44436Kwe == null) {
                                throw AnonymousClass001.A0O();
                            }
                            IHI ihiA06 = C38699IVo.A06(c41681s6A0L);
                            ihiA06.A01.A00 = fbUserSession;
                            ihiA06.A02.set(0);
                            ReplyEntry replyEntry = (ReplyEntry) AbstractC93744aC.A0g(immutableList3, i2);
                            int size3 = immutableList3.size();
                            String str = suggestedReplyOpenTopSheetParams.A03;
                            Preconditions.checkNotNull(replyEntry);
                            Preconditions.checkArgument(AnonymousClass001.A1N(size3));
                            C5AO c5ao = new C5AO();
                            c5ao.A05 = migColorScheme;
                            c5ao.A04 = replyEntry;
                            c5ao.A03 = interfaceC44436Kwe;
                            c5ao.A02 = c0x0;
                            c5ao.A01 = size3;
                            c5ao.A00 = i2;
                            c5ao.A06 = str;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            ihiA06.A01.A01 = c5ao;
                            BitSet bitSet = ihiA06.A02;
                            bitSet.set(1);
                            AbstractC88894Cm.A00(bitSet, ihiA06.A03);
                            ihiA06.A0D();
                            c26uA00.A2P(ihiA06.A01);
                        }
                        C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s6A0L);
                        c22826AsKA05.A2Q(c26uA00);
                        abstractC63432tzA2N = c22826AsKA05.A2N();
                    }
                }
            }
            C22957AuU c22957AuUA052 = C22945AuI.A05(AbstractC22352AkD.A0L(context));
            ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
            ImmutableList immutableList22 = suggestedReplyOpenTopSheetParams.A02;
            C24750yX.A0C(immutableList22);
            size = immutableList22.size();
            for (i = 0; i < size; i++) {
                InterfaceC44436Kwe interfaceC44436Kwe2 = (InterfaceC44436Kwe) map.get(((ReplyEntry) immutableList22.get(i)).A01);
                if (interfaceC44436Kwe2 == null) {
                    throw AnonymousClass001.A0O();
                }
                boolean zA1N = AnonymousClass001.A1N(i);
                int iA00 = 0;
                int iA002 = 0;
                LightColorScheme.A00();
                if (zA1N) {
                    EnumC45451zD enumC45451zD = EnumC45451zD.A03;
                    iA00 = enumC45451zD.A00();
                    iA002 = enumC45451zD.A00();
                }
                builderA0x2.add((Object) new C1087458v(migColorScheme, 0, 0, iA00, iA002));
                ReplyEntry replyEntry2 = (ReplyEntry) AbstractC93744aC.A0g(immutableList22, i);
                int size4 = immutableList22.size();
                String str2 = suggestedReplyOpenTopSheetParams.A03;
                Preconditions.checkNotNull(replyEntry2);
                Preconditions.checkArgument(AnonymousClass001.A1N(size4));
                C5AO c5ao2 = new C5AO();
                c5ao2.A05 = migColorScheme;
                c5ao2.A04 = replyEntry2;
                c5ao2.A03 = interfaceC44436Kwe2;
                c5ao2.A02 = c0x0;
                c5ao2.A01 = size4;
                c5ao2.A00 = i;
                c5ao2.A06 = str2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builderA0x2.add((Object) c5ao2);
            }
            c22957AuUA052.A2O(C1C4.A01(builderA0x2));
            AbstractC22353AkE.A1G(c22957AuUA052, migColorScheme);
            C2SW c2sw2 = new C2SW();
            c2sw2.A07 = new C2SY(new C44241wy(null, null, null, EnumC44251wz.A04, null, null, 2.0f, 0, 0, 0, false, false, false, false, true), null, null, false, false);
            c22957AuUA052.A01.A02 = c2sw2.ACS();
            c22957AuUA052.A1C(1);
            c22957AuUA052.A0D();
            abstractC63432tzA2N = c22957AuUA052.A01;
        }
        C24750yX.A0C(abstractC63432tzA2N);
        return abstractC63432tzA2N;
    }
}
