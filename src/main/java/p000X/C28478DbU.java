package p000X;

import android.content.Context;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* renamed from: X.DbU, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28478DbU implements InterfaceC163157jz {
    public final FbUserSession A00;
    public final C273418w A01 = AbstractC22354AkF.A0G();
    public final ThreadKey A02;

    public C28478DbU(FbUserSession fbUserSession, ThreadKey threadKey) {
        this.A02 = threadKey;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00c8  */
    @Override // p000X.InterfaceC163157jz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List Cj5(Context context, InterfaceC21890AcA interfaceC21890AcA, C6D4 c6d4, List list) {
        int i;
        C6FX c6fx;
        C6FX c6fx2;
        C24750yX.A0G(list, 3);
        C6FX c6fx3 = (C6FX) AbstractC12100Xa.A0a(list, 1);
        if (c6fx3 == null) {
            return list;
        }
        long j = this.A02.A02;
        C0M4 c0m4 = this.A01.A00;
        if (AbstractC22355AkG.A0R(c0m4).A1T(String.valueOf(j))) {
            c0m4.get();
            FbUserSession fbUserSession = this.A00;
            if (C34781ei.A04(fbUserSession) instanceof C113505Ud) {
                C23947BRy c23947BRyA0H = AbstractC22358AkJ.A0Y(context).A0H(context, fbUserSession, CKV.A0A);
                Parcelable.Creator creator = HeterogeneousMap.CREATOR;
                C35821gg c35821ggA01 = C35811gf.A01(c6fx3.A01);
                c35821ggA01.A01(D2T.A01, D2T.A00);
                AnonymousClass289 anonymousClass289 = C23920BQx.A02;
                CQ1 cq1 = (CQ1) c23947BRyA0H.A02;
                boolean z = c23947BRyA0H.A05;
                C24750yX.A0G(cq1, 1);
                C23920BQx c23920BQx = new C23920BQx();
                c23920BQx.A00 = cq1;
                c23920BQx.A01 = z;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c35821ggA01.A01(anonymousClass289, c23920BQx);
                HeterogeneousMap heterogeneousMapA00 = c35821ggA01.A00();
                CharSequence charSequence = (CharSequence) c23947BRyA0H.A00;
                int i2 = c6fx3.A00;
                Function3 function3 = c6fx3.A04;
                C24750yX.A0G(charSequence, 0);
                i = 4;
                C24750yX.A0G(heterogeneousMapA00, 4);
                c6fx = new C6FX(heterogeneousMapA00, charSequence, Integer.MAX_VALUE, function3, i2);
            } else {
                C272118f.A01(101327);
                MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(context);
                FbUserSession fbUserSession2 = this.A00;
                CharSequence charSequence2 = c6fx3.A02;
                C24750yX.A0G(migColorSchemeA0Y, 1);
                C24750yX.A0G(charSequence2, 3);
                C273418w c273418wA00 = C273318u.A00(66052);
                String str = C1CL.A02(fbUserSession2).mUserId;
                if (str != null) {
                    String strA14 = AbstractC165627oS.A14(context, charSequence2, 2132034102);
                    SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(strA14);
                    spannableStringBuilderA0A.setSpan(new C23033Avm(fbUserSession2, c273418wA00, migColorSchemeA0Y, str, j), AbstractC22358AkJ.A06(charSequence2.toString()), strA14.length(), 34);
                    charSequence2 = spannableStringBuilderA0A;
                }
                Parcelable.Creator creator2 = HeterogeneousMap.CREATOR;
                C35821gg c35821ggA012 = C35811gf.A01(c6fx3.A01);
                c35821ggA012.A01(D2T.A01, D2T.A00);
                HeterogeneousMap heterogeneousMapA002 = c35821ggA012.A00();
                int i3 = c6fx3.A00;
                Integer num = c6fx3.A03;
                Function3 function32 = c6fx3.A04;
                i = 4;
                C24750yX.A0G(heterogeneousMapA002, 4);
                c6fx = new C6FX(heterogeneousMapA002, charSequence2, num, function32, i3);
            }
        }
        ArrayList arrayListA0v = AnonymousClass001.A0v(list);
        arrayListA0v.set(1, c6fx);
        if (C18N.A1X(C1CO.A09(c0m4), 36321052385625301L) && (c6fx2 = (C6FX) AbstractC12100Xa.A0a(list, 0)) != null) {
            String strA0k = C18O.A0k(C1CO.A09(c0m4), 36884002339096067L);
            int i4 = c6fx2.A00;
            Integer num2 = c6fx2.A03;
            Function3 function33 = c6fx2.A04;
            HeterogeneousMap heterogeneousMap = c6fx2.A01;
            C24750yX.A0G(heterogeneousMap, i);
            arrayListA0v.set(0, new C6FX(heterogeneousMap, strA0k, num2, function33, i4));
        }
        return arrayListA0v;
    }
}
