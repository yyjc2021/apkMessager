package p000X;

import android.graphics.Rect;
import com.facebook.litho.ComponentHost;
import com.facebook.litho.TestItem;
import com.facebook.rendercore.RenderTreeNode;
import java.util.Deque;
import java.util.List;
import java.util.Map;

/* renamed from: X.35R, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C35R extends C4BG {
    public C2HB A00;
    public C42131sw A01;
    public Map A02;

    @Override // p000X.C4BG
    public /* bridge */ /* synthetic */ Object A0A() {
        return null;
    }

    @Override // p000X.C4BG
    public /* bridge */ /* synthetic */ void A0B(Rect rect, C459220a c459220a, Object obj) {
        this.A00 = (C2HB) obj;
    }

    @Override // p000X.C4BG
    public void A0C(C459220a c459220a) {
        List list;
        C69823Hn c69823Hn;
        Map map = this.A02;
        map.clear();
        C2HB c2hb = this.A00;
        if (c2hb == null || (list = c2hb.A09.A0I) == null) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            List list2 = c2hb.A09.A0I;
            if (list2 != null && (c69823Hn = (C69823Hn) list2.get(i)) != null) {
                long j = c69823Hn.A00;
                TestItem testItem = new TestItem();
                C2HB c2hb2 = this.A00;
                ComponentHost componentHost = null;
                if (c2hb2 != null) {
                    int size2 = c2hb2.A09.A0H.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= size2) {
                            break;
                        }
                        RenderTreeNode renderTreeNodeA02 = c2hb2.A02(i2);
                        if (renderTreeNodeA02.A07.A0M() == c69823Hn.A00) {
                            RenderTreeNode renderTreeNode = renderTreeNodeA02.A06;
                            if (renderTreeNode != null) {
                                componentHost = (ComponentHost) this.A01.A0D(renderTreeNode.A07.A0M());
                            }
                        } else {
                            i2++;
                        }
                    }
                }
                testItem.A00 = componentHost;
                Rect rect = c69823Hn.A02;
                C24750yX.A0G(rect, 0);
                testItem.A03.set(rect);
                testItem.A02 = c69823Hn.A01;
                testItem.A01 = this.A01.A0D(j);
                Deque dequeA11 = (Deque) map.get(c69823Hn.A01);
                if (dequeA11 == null) {
                    dequeA11 = C18N.A11();
                }
                dequeA11.add(testItem);
                map.put(c69823Hn.A01, dequeA11);
            }
        }
    }
}
