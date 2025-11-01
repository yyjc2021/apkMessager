package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.forked.model.viewer.ViewerPollVoteInfo;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.base.Preconditions;

/* loaded from: classes11.dex */
public final class TCy {
    public final C58401TDe A00;
    public final EKZ A01;
    public final String A02;
    public final /* synthetic */ TVv A03;

    /* JADX WARN: Removed duplicated region for block: B:34:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TCy(FbUserSession fbUserSession, TVv tVv, C58540TMl c58540TMl, InterfaceC36408HRi interfaceC36408HRi) {
        EKZ ekzA02;
        ViewerPollVoteInfo viewerPollVoteInfo;
        this.A03 = tVv;
        EJK ejkA01 = AbstractC34428GQz.A01(interfaceC36408HRi);
        C58462jc c58462jcA0w = ejkA01.A0w();
        Preconditions.checkNotNull(c58462jcA0w);
        String strA0m = c58462jcA0w.A0m();
        Preconditions.checkNotNull(strA0m);
        this.A02 = strA0m;
        int[] iArr = TVv.A0U;
        Preconditions.checkNotNull(tVv.A05);
        EIM eimAyG = interfaceC36408HRi.AyG();
        Preconditions.checkNotNull(eimAyG);
        int i = eimAyG.A02;
        EIM eimAyG2 = interfaceC36408HRi.AyG();
        Preconditions.checkNotNull(eimAyG2);
        IFC ifc = new IFC(i, eimAyG2.A01, 0);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A03();
        if (mobileConfigUnsafeContext.Ac4(72340842837055440L)) {
            HTD htd = (HTD) C272118f.A01(67301);
            int iA07 = htd.A07();
            int iA05 = htd.A05();
            int i2 = (iA07 * 16) / 9;
            boolean zAc4 = mobileConfigUnsafeContext.Ac4(72341044699601354L);
            if (zAc4) {
                boolean z = i2 <= iA05;
                IFC ifc2 = new IFC(iA07, i2, 0);
                EKY eky = (EKY) tVv.A0E.get();
                Context context = tVv.A05.getContext();
                C58462jc c58462jcBOS = ejkA01.BOS();
                Preconditions.checkNotNull(c58462jcBOS);
                ekzA02 = eky.A01(context, fbUserSession, c58462jcBOS, ifc, z ? ifc2 : tVv.A0F, Boolean.valueOf(zAc4), tVv.A04.getDimensionPixelSize(C01882._name_removed__res_0x7f19002f) * 2);
            }
        } else {
            EKY eky2 = (EKY) tVv.A0E.get();
            View view = tVv.A05;
            C58462jc c58462jcBOS2 = ejkA01.BOS();
            Preconditions.checkNotNull(c58462jcBOS2);
            ekzA02 = eky2.A02(view, fbUserSession, c58462jcBOS2, ifc, tVv.A04.getDimensionPixelSize(C01882._name_removed__res_0x7f19002f) * 2);
        }
        this.A01 = ekzA02;
        String strA0x = ejkA01.A0x();
        Preconditions.checkNotNull(strA0x);
        C58540TMl c58540TMl2 = (C58540TMl) C1C7.A04(fbUserSession, 163908);
        if (c58462jcA0w.getBooleanValue(-282985720)) {
            String strA0m2 = c58462jcA0w.A0m();
            Preconditions.checkNotNull(strA0m2);
            C24750yX.A0G(strA0m2, 0);
            if (c58540TMl2.A09.containsKey(strA0m2)) {
                viewerPollVoteInfo = c58540TMl2.A01(strA0m2);
            } else {
                String strA0m3 = c58462jcA0w.A0m();
                Preconditions.checkNotNull(strA0m3);
                C2N6.A07(strA0m3, "pollId");
                viewerPollVoteInfo = new ViewerPollVoteInfo(0, c58462jcA0w.getBooleanValue(-282985720) ? -1 : c58462jcA0w.getIntValue(1760627594), strA0m3, 0L);
            }
        }
        this.A00 = new C58401TDe(c58462jcA0w, viewerPollVoteInfo, this, c58540TMl, interfaceC36408HRi, strA0x, ejkA01.getBooleanValue(-1456068130));
    }
}
