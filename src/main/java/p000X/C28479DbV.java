package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.dataclasses.threadmetadata.ThreadMetadata;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R;
import com.facebook.pando.TreeWithGraphQL;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.DbV, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28479DbV implements InterfaceC163157jz {
    public final C273418w A00 = C273318u.A00(69317);
    public final C273418w A01;
    public final ThreadKey A02;
    public final Context A03;
    public final FbUserSession A04;

    public C28479DbV(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        this.A03 = context;
        this.A02 = threadKey;
        this.A04 = fbUserSession;
        this.A01 = C273318u.A01(context, 67097);
    }

    @Override // p000X.InterfaceC163157jz
    public List Cj5(Context context, InterfaceC21890AcA interfaceC21890AcA, C6D4 c6d4, List list) throws Resources.NotFoundException {
        C6FX c6fx;
        TreeWithGraphQL treeWithGraphQLA02;
        String str;
        boolean zA1a = AbstractC22357AkI.A1a(list);
        FbUserSession fbUserSession = this.A04;
        ThreadMetadata threadMetadata = c6d4.A02;
        C6FX c6fx2 = null;
        if (threadMetadata != null && (treeWithGraphQLA02 = threadMetadata.A00.A02(-1104702842)) != null) {
            TreeWithGraphQL treeWithGraphQLA01 = treeWithGraphQLA02.A01(-2092665867);
            C24750yX.A0G(treeWithGraphQLA01, zA1a ? 1 : 0);
            TreeWithGraphQL treeWithGraphQLA022 = treeWithGraphQLA01.A02(983597686);
            if (treeWithGraphQLA022 != null) {
                TreeWithGraphQL treeWithGraphQLA012 = treeWithGraphQLA022.A01(-1879690805);
                C24750yX.A0G(treeWithGraphQLA012, zA1a ? 1 : 0);
                double dA0E = treeWithGraphQLA012.A0E(-2001122949);
                int iA00 = treeWithGraphQLA012.A00(-331154451);
                C5W0 c5w0 = (C5W0) AbstractC12100Xa.A0V(((C6D5) C273418w.A0D(this.A01)).A08(fbUserSession, interfaceC21890AcA, c6d4.A01));
                if (c5w0 != null && iA00 > 0 && (str = c5w0.A0A) != null && C18N.A1X(C1CO.A08(), 36319136810810343L)) {
                    C0DK c0dk = new C0DK(C18N.A0F(context), new SpannableStringBuilder());
                    Drawable drawableA0B = AbstractC93754aD.A0O().A0B(EnumC34131dQ.A73, EnumC45771zl.SIZE_16, -16089857);
                    int iA04 = AbstractC81593qX.A04(C18N.A0F(context), C8t6.A00(C0RG.A01));
                    drawableA0B.setBounds(0, 0, iA04, iA04);
                    CG1 cg1 = new CG1(drawableA0B, zA1a ? 1 : 0);
                    cg1.A00 = drawableA0B;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c0dk.A05(cg1, 17);
                    c0dk.A03(" ");
                    c0dk.A01();
                    c0dk.A03(" ");
                    Resources resources = context.getResources();
                    Double dValueOf = Double.valueOf(dA0E);
                    C24750yX.A0G(dValueOf, zA1a ? 1 : 0);
                    String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%.1f", dValueOf);
                    C24750yX.A0C(strLocaleSafe);
                    c0dk.A03(resources.getQuantityString(R.plurals._name_removed__res_0x7f120063, iA00, strLocaleSafe, String.valueOf(iA00), str));
                    SpannableString spannableStringA00 = c0dk.A00();
                    Parcelable.Creator creator = HeterogeneousMap.CREATOR;
                    c6fx2 = new C6FX(C35811gf.A02(), spannableStringA00, null, null, zA1a ? 1 : 0);
                }
            }
        }
        if (C18N.A1X(C1CO.A08(), 36325437525285342L)) {
            String strA0k = AbstractC93744aC.A0k(context.getResources(), 2132020720);
            C44048Kpk c44048Kpk = new C44048Kpk(13, C273318u.A00(83292), this);
            Parcelable.Creator creator2 = HeterogeneousMap.CREATOR;
            c6fx = new C6FX(C35811gf.A02(), strA0k, null, c44048Kpk, zA1a ? 1 : 0);
        } else {
            c6fx = null;
        }
        ArrayList arrayListA0v = AnonymousClass001.A0v(list);
        if (c6fx2 != null) {
            arrayListA0v.add(0, c6fx2);
        }
        if (c6fx != null) {
            arrayListA0v.add(c6fx);
        }
        return !arrayListA0v.isEmpty() ? AbstractC12100Xa.A0m(arrayListA0v) : list;
    }
}
