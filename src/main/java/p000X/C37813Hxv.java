package p000X;

import com.facebook.graphql.executor.GraphQLResult;

/* renamed from: X.Hxv */
/* loaded from: classes8.dex */
public final class C37813Hxv extends C45I {
    public final C201629hV A00;
    public final /* synthetic */ AbstractC36548HYb A01;

    public C37813Hxv(C201629hV c201629hV, AbstractC36548HYb abstractC36548HYb) {
        this.A01 = abstractC36548HYb;
        this.A00 = c201629hV;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        Object obj2;
        GraphQLResult graphQLResult = (GraphQLResult) obj;
        if (graphQLResult == null || (obj2 = ((AbstractC1519679d) graphQLResult).A03) == null) {
            this.A01.A05();
            return;
        }
        AbstractC36548HYb abstractC36548HYb = this.A01;
        C201629hV c201629hV = this.A00;
        abstractC36548HYb.A06();
        C125375vG c125375vG = abstractC36548HYb.A01;
        if (c125375vG != null) {
            c125375vG.A00 = new C37830HyP(graphQLResult, c201629hV, abstractC36548HYb);
        }
        C156977Xi c156977XiA04 = abstractC36548HYb.A04(obj2);
        if (c156977XiA04.A00.isEmpty()) {
            AbstractC36548HYb.A00(graphQLResult, c201629hV, abstractC36548HYb, AnonymousClass001.A0w());
        } else if (c125375vG != null) {
            c125375vG.A00(c156977XiA04);
        }
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        AbstractC36548HYb abstractC36548HYb = this.A01;
        C201629hV c201629hV = this.A00;
        abstractC36548HYb.A05();
        if (th != null) {
            (c201629hV.A0K ? abstractC36548HYb.A03 : abstractC36548HYb.A04).execute(new RunnableC43053KWb(c201629hV, abstractC36548HYb, th));
        }
    }
}
