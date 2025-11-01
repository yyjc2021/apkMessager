package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.selfremediation.restrict.bottomsheet.data.RestrictUserBottomSheetUserModel;
import com.facebook.messaging.wellbeing.selfremediation.restrict.plugins.hintcard.RestrictHintCardPluginImplementation;

/* loaded from: classes5.dex */
public final class A7q implements View.OnClickListener {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ FNA A02;
    public final /* synthetic */ RestrictHintCardPluginImplementation A03;

    public A7q(C273418w c273418w, FNA fna, RestrictHintCardPluginImplementation restrictHintCardPluginImplementation, long j) {
        this.A03 = restrictHintCardPluginImplementation;
        this.A02 = fna;
        this.A00 = j;
        this.A01 = c273418w;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ThreadKey threadKey;
        ThreadKey threadKey2;
        Long l;
        int iA05 = C0DX.A05(-945756831);
        RestrictHintCardPluginImplementation restrictHintCardPluginImplementation = this.A03;
        C273418w.A0G(restrictHintCardPluginImplementation.A05);
        Long l2 = null;
        if (C180958fI.A01()) {
            Context context = restrictHintCardPluginImplementation.A00;
            FbUserSession fbUserSession = restrictHintCardPluginImplementation.A02;
            RestrictUserBottomSheetUserModel restrictUserBottomSheetUserModelA00 = AbstractC33444Fpj.A00(restrictHintCardPluginImplementation.A08);
            FNA fna = this.A02;
            GBl gBl = (GBl) C273418w.A0D(this.A01);
            ThreadSummary threadSummary = restrictHintCardPluginImplementation.A06;
            EnumC32502FMu enumC32502FMuA01 = gBl.A01(fbUserSession, threadSummary != null ? threadSummary.A0i : null);
            if (threadSummary != null) {
                threadKey2 = threadSummary.A0i;
                l = threadSummary.A1Y;
            } else {
                threadKey2 = null;
                l = null;
            }
            new C27551CxK(context, fbUserSession, threadKey2, fna, enumC32502FMuA01, new AEQ(restrictHintCardPluginImplementation), restrictUserBottomSheetUserModelA00, l).A00(restrictHintCardPluginImplementation.A01, null);
        } else {
            long j = this.A00;
            String strA00 = restrictHintCardPluginImplementation.A08.A0a.A00();
            FOX foxA01 = this.A02.A01();
            ThreadSummary threadSummary2 = restrictHintCardPluginImplementation.A06;
            if (threadSummary2 != null) {
                threadKey = threadSummary2.A0i;
                l2 = threadSummary2.A1Y;
            } else {
                threadKey = null;
            }
            ((GLK) C273418w.A0D(restrictHintCardPluginImplementation.A03)).A03(new C31761EsB(foxA01, null, threadKey, l2, strA00, 48, j));
            restrictHintCardPluginImplementation.A07.A00();
        }
        C0DX.A0B(-2047015564, iA05);
    }
}
