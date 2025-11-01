package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.common.callercontext.CallerContext;
import java.lang.ref.Reference;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public final class NCR {
    public final N98 A00;

    public NCR() {
        N98 n98 = N98.A00;
        C24750yX.A0G(n98, 1);
        this.A00 = n98;
    }

    public static final void A00(C46875MTz c46875MTz, NCR ncr, C47968MrJ c47968MrJ, List list, Function0 function0, int i, boolean z) {
        View view;
        if (i >= list.size()) {
            function0.invoke();
            return;
        }
        MRG mrg = (MRG) list.get(i);
        OS5 os5 = mrg.A00;
        Mp4 mp4 = c46875MTz.A01;
        C24750yX.A0G(os5, 0);
        Reference reference = (Reference) mp4.A00.get(os5);
        if (reference == null || (view = (View) reference.get()) == null || !view.isAttachedToWindow() || view.getVisibility() != 0) {
            return;
        }
        c46875MTz.A03.get(os5);
        c47968MrJ.A01 = true;
        C48075MtC c48075MtC = c46875MTz.A02;
        Context context = c46875MTz.A00;
        C50318OMa c50318OMa = new C50318OMa(i, c47968MrJ, ncr, list, c46875MTz, function0);
        C24750yX.A0G(context, 0);
        C41915Jre c41915Jre = new C41915Jre(context);
        c41915Jre.A06(false);
        c41915Jre.A04(c48075MtC.A01);
        String str = mrg.A01;
        J6U j6u = c41915Jre.A00;
        j6u.A07 = str;
        j6u.A06 = Boolean.valueOf(z);
        c41915Jre.A05(c48075MtC.A02);
        j6u.A03 = new K7O(c50318OMa, 1);
        CallerContext callerContext = C48075MtC.A03;
        C24750yX.A0D(callerContext);
        AbstractC42488K9m abstractC42488K9mA02 = c41915Jre.A02(callerContext);
        abstractC42488K9mA02.A02(view, 0, 0);
        c47968MrJ.A00 = new C47834Mp5(abstractC42488K9mA02);
    }
}
