package p000X;

import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.stickers.model.Sticker;
import java.util.HashMap;

/* renamed from: X.HyP, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37830HyP extends C36821iQ {
    public final GraphQLResult A00;
    public final C201629hV A01;
    public final /* synthetic */ AbstractC36548HYb A02;

    public C37830HyP(GraphQLResult graphQLResult, C201629hV c201629hV, AbstractC36548HYb abstractC36548HYb) {
        C24750yX.A0G(c201629hV, 3);
        this.A02 = abstractC36548HYb;
        this.A00 = graphQLResult;
        this.A01 = c201629hV;
    }

    @Override // p000X.C36821iQ, p000X.C4G2
    public /* bridge */ /* synthetic */ void CCM(Object obj, Object obj2) {
        Throwable th = (Throwable) obj2;
        C24750yX.A0G(th, 1);
        AbstractC36548HYb abstractC36548HYb = this.A02;
        C201629hV c201629hV = this.A01;
        abstractC36548HYb.A0B(c201629hV);
        (c201629hV.A0K ? abstractC36548HYb.A03 : abstractC36548HYb.A04).execute(new RunnableC43053KWb(c201629hV, abstractC36548HYb, th));
    }

    @Override // p000X.C36821iQ, p000X.C4G2
    public /* bridge */ /* synthetic */ void CCl(Object obj, Object obj2) {
        J2M j2m = (J2M) obj2;
        C24750yX.A0G(j2m, 1);
        AbstractC36548HYb abstractC36548HYb = this.A02;
        C201629hV c201629hV = this.A01;
        abstractC36548HYb.A0C(c201629hV);
        HashMap mapA0w = AnonymousClass001.A0w();
        for (Sticker sticker : j2m.A00) {
            mapA0w.put(sticker.A0D, sticker);
        }
        AbstractC36548HYb.A00(this.A00, c201629hV, abstractC36548HYb, mapA0w);
    }
}
