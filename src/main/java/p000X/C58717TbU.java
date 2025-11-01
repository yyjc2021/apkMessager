package p000X;

/* renamed from: X.TbU, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58717TbU implements UAU {
    public final S1G A00;
    public final /* synthetic */ C58602TZa A01;
    public final /* synthetic */ Object A02;

    public C58717TbU(C58602TZa c58602TZa, Object obj) {
        this.A01 = c58602TZa;
        this.A02 = obj;
        int[] iArr = S1T.A00;
        this.A00 = new S1G(6);
    }

    @Override // p000X.UAU
    public int B5m() {
        C58734Tbl c58734Tbl = (C58734Tbl) this.A01.A06.A04(this.A02);
        if (c58734Tbl != null) {
            return C59779TxW.A00(c58734Tbl.A0E());
        }
        return 0;
    }

    @Override // p000X.UAU
    public void CiP(int i, long j) {
        C58602TZa c58602TZa = this.A01;
        C58734Tbl c58734Tbl = (C58734Tbl) c58602TZa.A06.A04(this.A02);
        if (c58734Tbl == null || c58734Tbl.A0F == null) {
            return;
        }
        int iA00 = C59779TxW.A00(c58734Tbl.A0E());
        if (i < 0 || i >= iA00) {
            throw new IndexOutOfBoundsException(AbstractC10760Rg.A0g("Index (", ") is out of bound of [0, ", ')', i, iA00));
        }
        if (c58734Tbl.A0Y.A06.A0L) {
            throw AnonymousClass001.A0L("Pre-measure called on node that is not placed");
        }
        C58734Tbl c58734Tbl2 = c58602TZa.A0E;
        c58734Tbl2.A0L = true;
        TIq.A00(c58734Tbl).Bjw((C58734Tbl) c58734Tbl.A0E().A07().get(i), j);
        c58734Tbl2.A0L = false;
        this.A00.A05(i);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:32:0x0067, B:40:0x007a], limit reached: 72 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a7 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v0, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v2, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x00a3 -> B:15:0x0035). Please report as a decompilation issue!!! */
    @Override // p000X.UAU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DFu(kotlin.jvm.functions.Function1 r12) {
        /*
            r11 = this;
            java.lang.String r8 = "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode"
            X.TZa r0 = r11.A01
            X.1sv r1 = r0.A06
            java.lang.Object r0 = r11.A02
            java.lang.Object r0 = r1.A04(r0)
            X.Tbl r0 = (p000X.C58734Tbl) r0
            if (r0 == 0) goto La7
            X.TV7 r0 = r0.A0a
            if (r0 == 0) goto La7
            X.TbZ r0 = r0.A03
            if (r0 == 0) goto La7
            r10 = 262144(0x40000, float:3.67342E-40)
            X.TbZ r7 = r0.A03
            boolean r0 = r7.A09
            if (r0 != 0) goto L2a
            java.lang.String r0 = "visitSubtreeIf called on an unattached node"
            p000X.AbstractC58463THh.A01(r0)
            X.0RU r0 = p000X.C0RU.createAndThrow()
            throw r0
        L2a:
            X.TxW r6 = p000X.C59779TxW.A01()
            X.TbZ r0 = r7.A02
            if (r0 == 0) goto La3
            r6.A0E(r0)
        L35:
            int r0 = r6.A00
            if (r0 == 0) goto La7
            r5 = 1
            X.TbZ r7 = p000X.C59779TxW.A03(r6, r0)
            int r0 = r7.A00
            r0 = r0 & r10
            if (r0 == 0) goto La3
            r0 = r7
        L44:
            int r1 = r0.A01
            r1 = r1 & r10
            if (r1 == 0) goto L9e
            r4 = 0
            r9 = r0
        L4b:
            boolean r1 = r9 instanceof p000X.InterfaceC60171UCb
            if (r1 == 0) goto L71
            X.UCb r9 = (p000X.InterfaceC60171UCb) r9
            java.lang.Object r1 = r9.BKz()
            boolean r1 = r8.equals(r1)
            if (r1 == 0) goto L6e
            java.lang.Object r2 = r12.invoke(r9)
        L5f:
            X.SUC r1 = p000X.SUC.A02
            if (r2 == r1) goto La7
            X.SUC r1 = p000X.SUC.A04
            if (r2 == r1) goto L35
        L67:
            X.TbZ r9 = p000X.TVU.A00(r4)
        L6b:
            if (r9 == 0) goto L9e
            goto L4b
        L6e:
            X.SUC r2 = p000X.SUC.A03
            goto L5f
        L71:
            int r1 = r9.A01
            r1 = r1 & r10
            if (r1 == 0) goto L67
            boolean r1 = r9 instanceof p000X.AbstractC56408S5c
            if (r1 == 0) goto L67
            r1 = r9
            X.S5c r1 = (p000X.AbstractC56408S5c) r1
            X.TbZ r3 = r1.A00
            r2 = 0
        L80:
            if (r3 == 0) goto L9b
            int r1 = r3.A01
            r1 = r1 & r10
            if (r1 == 0) goto L8c
            int r2 = r2 + 1
            if (r2 != r5) goto L8f
            r9 = r3
        L8c:
            X.TbZ r3 = r3.A02
            goto L80
        L8f:
            X.TxW r4 = p000X.AbstractC56225RyY.A0V(r4)
            X.TbZ r9 = p000X.AbstractC56225RyY.A0W(r4, r9)
            r4.A0E(r3)
            goto L8c
        L9b:
            if (r2 != r5) goto L67
            goto L6b
        L9e:
            X.TbZ r0 = r0.A02
            if (r0 == 0) goto La3
            goto L44
        La3:
            p000X.TVU.A06(r6, r7)
            goto L35
        La7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.C58717TbU.DFu(kotlin.jvm.functions.Function1):void");
    }

    @Override // p000X.UAU
    public void dispose() {
        String str;
        C58602TZa c58602TZa = this.A01;
        Object obj = this.A02;
        c58602TZa.A06();
        Object objA0A = c58602TZa.A06.A0A(obj);
        if (objA0A != null) {
            if (c58602TZa.A02 > 0) {
                C58734Tbl c58734Tbl = c58602TZa.A0E;
                int iIndexOf = c58734Tbl.A0Z.A00.A07().indexOf(objA0A);
                C57126Sev c57126Sev = c58734Tbl.A0Z;
                int iA00 = C59779TxW.A00(c57126Sev.A00);
                int i = c58602TZa.A02;
                if (iIndexOf >= iA00 - i) {
                    c58602TZa.A03++;
                    c58602TZa.A02 = i - 1;
                    c58602TZa.A05.A04(objA0A);
                    int iA002 = (C59779TxW.A00(c57126Sev.A00) - c58602TZa.A02) - c58602TZa.A03;
                    C58602TZa.A02(c58602TZa, iIndexOf, iA002);
                    c58602TZa.A07(iA002);
                    return;
                }
                str = "Item is not in pre-composed item range";
            } else {
                str = "No pre-composed items to dispose";
            }
            AbstractC58463THh.A01(str);
            throw C0RU.createAndThrow();
        }
    }
}
