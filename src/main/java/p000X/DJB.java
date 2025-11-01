package p000X;

import kotlin.jvm.functions.Function3;

/* loaded from: classes6.dex */
public final class DJB implements C4JQ {
    public final /* synthetic */ C27429Cuw A00;
    public final /* synthetic */ C45441zC A01;
    public final /* synthetic */ Object A02;
    public final /* synthetic */ Function3 A03;

    public DJB(C27429Cuw c27429Cuw, C45441zC c45441zC, Object obj, Function3 function3) {
        this.A02 = obj;
        this.A01 = c45441zC;
        this.A00 = c27429Cuw;
        this.A03 = function3;
    }

    @Override // p000X.C4JQ
    public final void CdD(C45441zC c45441zC) {
        AbstractC42311tU.A00();
        Object obj = this.A02;
        Object obj2 = this.A01.A00;
        C27429Cuw c27429Cuw = this.A00;
        if (c27429Cuw != null) {
            this.A03.invoke(c27429Cuw, obj, obj2);
        }
    }
}
