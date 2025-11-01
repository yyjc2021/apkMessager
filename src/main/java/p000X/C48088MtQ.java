package p000X;

import android.content.Context;
import android.content.Intent;
import java.lang.ref.WeakReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.MtQ, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48088MtQ {
    public final NOT A00;
    public final MTO A01;
    public final C46831MRw A02;
    public final C0K4 A03;

    public C48088MtQ(Context context, Intent intent, MTM mtm) {
        C18Q.A0W(context, intent, mtm);
        NOT notA00 = NOT.A00();
        this.A00 = notA00;
        String str = mtm.A03;
        C46831MRw c46831MRw = new C46831MRw();
        c46831MRw.A00 = str;
        c46831MRw.A01 = AbstractC93734aB.A1C(intent);
        Integer num = C0RG.A00;
        c46831MRw.A02 = AnonymousClass016.A00(num, new HTR(5, notA00, c46831MRw));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c46831MRw;
        MTO mto = new MTO();
        WeakReference weakReferenceA1C = AbstractC93734aB.A1C(context);
        mto.A02 = weakReferenceA1C;
        WeakReference weakReferenceA1C2 = AbstractC93734aB.A1C(intent);
        mto.A03 = weakReferenceA1C2;
        mto.A00 = (Context) weakReferenceA1C.get();
        mto.A01 = (Intent) weakReferenceA1C2.get();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = mto;
        this.A03 = AnonymousClass016.A00(num, new L72(this, 32));
    }
}
