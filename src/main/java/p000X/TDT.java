package p000X;

/* loaded from: classes11.dex */
public final class TDT {
    public C59779TxW A00;
    public C59779TxW A01;
    public C59779TxW A02;
    public C59779TxW A03;
    public UCE A04;
    public boolean A05;

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:42:0x008b, B:33:0x0069], limit reached: 62 */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009f A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r8v3, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [X.TbZ] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x009a -> B:9:0x001b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(p000X.AbstractC58722TbZ r8, p000X.C57099Sdq r9, java.util.Set r10) {
        /*
            X.TbZ r7 = r8.A03
            boolean r0 = r7.A09
            if (r0 != 0) goto L10
            java.lang.String r0 = "visitSubtreeIf called on an unattached node"
            p000X.AbstractC58463THh.A01(r0)
            X.0RU r0 = p000X.C0RU.createAndThrow()
            throw r0
        L10:
            X.TxW r6 = p000X.C59779TxW.A01()
            X.TbZ r0 = r7.A02
            if (r0 == 0) goto L9a
            r6.A0E(r0)
        L1b:
            int r0 = r6.A00
            if (r0 == 0) goto L9f
            r5 = 1
            X.TbZ r7 = p000X.C59779TxW.A03(r6, r0)
            int r0 = r7.A00
            r0 = r0 & 32
            if (r0 == 0) goto L9a
            r0 = r7
        L2b:
            int r1 = r0.A01
            r1 = r1 & 32
            if (r1 == 0) goto L95
            r4 = 0
            r8 = r0
        L33:
            boolean r1 = r8 instanceof p000X.UCK
            if (r1 == 0) goto L5f
            X.UCK r8 = (p000X.UCK) r8
            boolean r1 = r8 instanceof p000X.S61
            if (r1 == 0) goto L54
            r1 = r8
            X.S61 r1 = (p000X.S61) r1
            X.UCB r1 = r1.A00
            boolean r1 = r1 instanceof p000X.UC9
            if (r1 == 0) goto L54
            r1 = r8
            X.S61 r1 = (p000X.S61) r1
            java.util.HashSet r1 = r1.A02
            boolean r1 = r1.contains(r9)
            if (r1 == 0) goto L54
            r10.add(r8)
        L54:
            X.SkI r1 = r8.B83()
            boolean r1 = r1.A01(r9)
            if (r1 == 0) goto L8b
            goto L1b
        L5f:
            int r1 = r8.A01
            r1 = r1 & 32
            if (r1 == 0) goto L8b
            boolean r1 = r8 instanceof p000X.AbstractC56408S5c
            if (r1 == 0) goto L8b
            r1 = r8
            X.S5c r1 = (p000X.AbstractC56408S5c) r1
            X.TbZ r3 = r1.A00
            r2 = 0
        L6f:
            if (r3 == 0) goto L90
            int r1 = r3.A01
            r1 = r1 & 32
            if (r1 == 0) goto L7c
            int r2 = r2 + 1
            if (r2 != r5) goto L7f
            r8 = r3
        L7c:
            X.TbZ r3 = r3.A02
            goto L6f
        L7f:
            X.TxW r4 = p000X.AbstractC56225RyY.A0V(r4)
            X.TbZ r8 = p000X.AbstractC56225RyY.A0W(r4, r8)
            r4.A0E(r3)
            goto L7c
        L8b:
            X.TbZ r8 = p000X.TVU.A00(r4)
            goto L92
        L90:
            if (r2 != r5) goto L8b
        L92:
            if (r8 == 0) goto L95
            goto L33
        L95:
            X.TbZ r0 = r0.A02
            if (r0 == 0) goto L9a
            goto L2b
        L9a:
            p000X.TVU.A06(r6, r7)
            goto L1b
        L9f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.TDT.A00(X.TbZ, X.Sdq, java.util.Set):void");
    }
}
