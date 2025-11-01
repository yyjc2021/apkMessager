package p000X;

import android.content.Context;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Djd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28960Djd implements InterfaceC17470kT {
    public final /* synthetic */ long A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ C27305CsL A02;
    public final /* synthetic */ List A03;
    public final /* synthetic */ Function1 A04;

    public C28960Djd(Context context, C27305CsL c27305CsL, List list, Function1 function1, long j) {
        this.A02 = c27305CsL;
        this.A01 = context;
        this.A00 = j;
        this.A04 = function1;
        this.A03 = list;
    }

    @Override // p000X.InterfaceC17470kT
    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C27305CsL c27305CsL = this.A02;
        C43081up c43081upA10 = AbstractC93754aD.A10();
        Context context = this.A01;
        long j = this.A00;
        c27305CsL.A03 = AbstractC42681u7.A02(null, null, new C29029Dlr(context, c27305CsL, this.A03, null, this.A04, j), c43081upA10, 3);
        return C0Es.A00;
    }
}
