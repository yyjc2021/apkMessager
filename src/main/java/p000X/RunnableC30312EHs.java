package p000X;

import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.google.common.base.Preconditions;

/* renamed from: X.EHs, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC30312EHs implements Runnable {
    public static final String __redex_internal_original_name = "MontageViewerPageFragment$8";
    public final /* synthetic */ EGJ A00;

    public RunnableC30312EHs(EGJ egj) {
        this.A00 = egj;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        MontageMetadata montageMetadata;
        EGJ egj = this.A00;
        C30348EJf c30348EJf = (C30348EJf) egj.A1j.get();
        Preconditions.checkNotNull(egj.A0E);
        String string = Long.toString(egj.A1X());
        MontageCard montageCard = egj.A0T;
        if (montageCard == null || (montageMetadata = montageCard.A0A) == null || (str = montageMetadata.A0I) == null) {
            str = "";
        }
        C0M4 c0m4 = egj.A0L;
        String strA00 = c0m4 != null ? ((EIW) c0m4.get()).A00() : "";
        C24750yX.A0G(string, 1);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c30348EJf.A01), "stories_interactive_feedback");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("viewer_session_id", strA00);
            c62112rgA0A.A5q(EnumC30349EJg.A09, "action");
            c62112rgA0A.A7f("bucket_id", string);
            c62112rgA0A.A6X("unix_timestamp", Long.valueOf(C273418w.A00(c30348EJf.A00)));
            c62112rgA0A.A7f("thread_id", str);
            c62112rgA0A.A7f("tray_session_id", "");
            c62112rgA0A.A7f("story_bucket_type", "STORY");
            c62112rgA0A.Beo();
        }
    }
}
