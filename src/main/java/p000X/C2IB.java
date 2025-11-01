package p000X;

import com.facebook.rendercore.RenderTreeNode;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* renamed from: X.2IB */
/* loaded from: classes2.dex */
public final class C2IB {
    public final int A00;
    public final long A01;
    public final RenderTreeNode A02;
    public final Object A03;
    public final List A04;
    public final RenderTreeNode[] A05;
    public final AnonymousClass033 A06;

    public C2IB(AnonymousClass033 anonymousClass033, RenderTreeNode renderTreeNode, Object obj, List list, RenderTreeNode[] renderTreeNodeArr, int i, long j) {
        C24750yX.A0G(renderTreeNodeArr, 2);
        this.A02 = renderTreeNode;
        this.A05 = renderTreeNodeArr;
        this.A01 = j;
        this.A00 = i;
        this.A04 = list;
        this.A03 = obj;
        if (anonymousClass033 != null) {
            this.A06 = anonymousClass033;
            return;
        }
        int length = renderTreeNodeArr.length;
        this.A06 = new AnonymousClass033(length);
        for (int i2 = 0; i2 < length; i2++) {
            AnonymousClass033 anonymousClass0332 = this.A06;
            RenderTreeNode[] renderTreeNodeArr2 = this.A05;
            RenderTreeNode renderTreeNode2 = renderTreeNodeArr2[i2];
            int iIntValue = ((Number) anonymousClass0332.A07(-1, renderTreeNode2.A07.A0M())).intValue();
            if (iIntValue != -1) {
                RenderTreeNode renderTreeNode3 = renderTreeNodeArr2[iIntValue];
                long jA0M = renderTreeNode2.A07.A0M();
                Locale locale = Locale.US;
                Integer numValueOf = Integer.valueOf(i2);
                String strA01 = renderTreeNode2.A01(null);
                Integer numValueOf2 = Integer.valueOf(iIntValue);
                String strA012 = renderTreeNode3.A01(null);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("RenderTree details:\n");
                sbA0k.append(C18N.A0x(locale, "Full child list (size = %d):\n", Arrays.copyOf(AnonymousClass001.A1Z(renderTreeNodeArr2.length), 1)));
                for (RenderTreeNode renderTreeNode4 : renderTreeNodeArr2) {
                    int i3 = 0;
                    for (RenderTreeNode renderTreeNode5 = renderTreeNode4.A06; renderTreeNode5 != null; renderTreeNode5 = renderTreeNode5.A06) {
                        i3++;
                    }
                    sbA0k.append(AbstractC18140lj.A0X("  ", i3));
                    sbA0k.append(C18N.A0x(locale, "%s\n", Arrays.copyOf(new Object[]{renderTreeNode4.A01(this)}, 1)));
                }
                throw new C683239n(jA0M, C18N.A0x(locale, "RenderTrees must not have RenderUnits with the same ID:\nAttempted to add item with existing ID at index %d: %s\nExisting item at index %d: %s\nFull RenderTree: %s", Arrays.copyOf(new Object[]{numValueOf, strA01, numValueOf2, strA012, sbA0k.toString()}, 5)));
            }
            this.A06.A0D(this.A05[i2].A07.A0M(), Integer.valueOf(i2));
        }
    }

    @NeverInline
    public final int A00() {
        return this.A02.A03.height();
    }

    @NeverInline
    public final int A01() {
        return this.A02.A03.width();
    }

    public final int A02(long j) {
        return ((Number) this.A06.A07(-1, j)).intValue();
    }
}
