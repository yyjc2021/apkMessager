package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.model.art.ArtItem;
import com.facebook.messaging.montage.model.art.ArtPickerCategory;
import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.lang.ref.WeakReference;
import java.util.Collections;

/* renamed from: X.Jzi, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42225Jzi implements View.OnClickListener {
    public final WeakReference A00;
    public final /* synthetic */ C37528HsN A01;

    public ViewOnClickListenerC42225Jzi(C37528HsN c37528HsN, WeakReference weakReference) {
        this.A01 = c37528HsN;
        this.A00 = weakReference;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0092  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(View view) {
        int i;
        Integer num;
        int iA05 = C0DX.A05(1385020060);
        JN5 jn5 = this.A01.A06;
        if (jn5 == null) {
            i = -2016493100;
        } else {
            C37598HtX c37598HtX = (C37598HtX) this.A00.get();
            if (c37598HtX != null) {
                ArtItem artItem = c37598HtX.A00;
                C37627Hu0 c37627Hu0 = jn5.A00;
                JN0 jn0 = c37627Hu0.A0G;
                if (jn0 != null) {
                    C41707JmA c41707JmA = jn0.A00;
                    if (c41707JmA.A0J != null) {
                        c41707JmA.A01();
                        JVM jvm = c41707JmA.A0J;
                        if (jvm != null) {
                            EnumC39878IwN enumC39878IwN = artItem.A03;
                            if (enumC39878IwN == null || enumC39878IwN != EnumC39878IwN.LOCATION) {
                                C42041JuR c42041JuR = jvm.A00;
                                JVU jvu = c42041JuR.A0S;
                                if (jvu == null) {
                                    num = C0RG.A0N;
                                } else {
                                    C42349K4c c42349K4c = jvu.A00;
                                    CallerContext callerContext = C42349K4c.A1j;
                                    num = KDC.A00(c42349K4c) ? C0RG.A01 : C0RG.A00;
                                }
                                c42041JuR.A0p(artItem, new CompositionInfo(c42041JuR.A0W(), num, artItem.A09, null, null, null, null, JE0.A00(C0RG.A00), null, null, -1, 0, 0, 0, 0, 0, -1, -1, -1, 0, -1), null, false);
                            } else {
                                C42041JuR c42041JuR2 = jvm.A00;
                                if (c42041JuR2.A0T != null) {
                                    ArtPickerCategory artPickerCategory = new ArtPickerCategory(C8I3.EFFECT, JE0.A00(C0RG.A00), "", "", "", false, false);
                                    Preconditions.checkNotNull(ImmutableList.m410of());
                                    c42041JuR2.A0T.A00(artItem, artPickerCategory, Collections.EMPTY_MAP);
                                }
                            }
                        }
                    }
                    if (!AbstractC40428JDx.A00(artItem) || AbstractC1277960g.A00(c37627Hu0.A05)) {
                        Context context = c37627Hu0.A04;
                        C24750yX.A0C(context);
                        C37528HsN c37528HsN = (C37528HsN) C28231Dh.A01(context, 114802);
                        FbUserSession fbUserSession = c37627Hu0.A05;
                        C24750yX.A0G(fbUserSession, 0);
                        C37528HsN.A01(fbUserSession, new C41896JrH(c37528HsN, artItem), c37528HsN);
                    }
                }
            }
            i = 1413571613;
        }
        C0DX.A0B(i, iA05);
    }
}
